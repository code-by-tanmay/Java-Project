package com.example.guardianshield;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MarkAttendanceActivity extends AppCompatActivity {

    private static final String SERVER_URL = "http://192.168.29.92:8081/GuardianShield/MarkAttendance";
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 100;
    private static final double MAX_DISTANCE = 0.5; // 100 meters in kilometers
   private TextView textView, resultTextView;
    private double currentLatitude;
    private double currentLongitude;
    private String userContact;
    private FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mark_attendance);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        textView = findViewById(R.id.textView);
        //resultTextView = findViewById(R.id.resultTextView);
        Button scanQRButton = findViewById(R.id.scanQRButton);

        // Retrieve user contact from Intent
        Intent intent = getIntent();
        userContact = intent.getStringExtra("user_contact");

        if (userContact == null || userContact.isEmpty()) {
            // Fallback: Check SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("user_preferences", MODE_PRIVATE);
            userContact = sharedPreferences.getString("user_contact", "");

            if (userContact.isEmpty()) {
                Toast.makeText(this, "User contact is missing. Please log in again.", Toast.LENGTH_SHORT).show();
                finish(); // Close the activity if user contact is unavailable
                return;
            }
        }

        Log.d("User Contact", "User Contact: " + userContact);
        // Initialize the FusedLocationProviderClient
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Request location permissions
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            getCurrentLocation();
        }

        // Initialize QR Code scanner
        scanQRButton.setOnClickListener(v -> {
            IntentIntegrator integrator = new IntentIntegrator(this);
            integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE);
            integrator.setPrompt("Scan QR Code");
            integrator.setCameraId(0);  // Use rear camera
            integrator.setBeepEnabled(false);
            integrator.setBarcodeImageEnabled(true);
            integrator.setOrientationLocked(true);  // Force portrait mode
            integrator.initiateScan();
        });
    }

    // Get the current location dynamically
    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            currentLatitude = location.getLatitude();
                            currentLongitude = location.getLongitude();
                        } else {
                            Toast.makeText(MarkAttendanceActivity.this, "Unable to get current location", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    // Handle permission request result
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getCurrentLocation();
            } else {
                Toast.makeText(this, "Location permission is required to mark attendance", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Handling QR code scan result
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);

        if (result != null) {
            if (result.getContents() != null) {
                String qrData = result.getContents();
                // Example QR Data: "Label|lat|long"
                String[] qrInfo = qrData.split("\\|");

                // Check if QR data is valid
                if (qrInfo.length == 3) {
                    String label = qrInfo[0];
                    double qrLatitude = Double.parseDouble(qrInfo[1]);
                    double qrLongitude = Double.parseDouble(qrInfo[2]);

                    // Calculate the distance between scanned location and current location
                    double distance = calculateDistance(currentLatitude, currentLongitude, qrLatitude, qrLongitude);

                    // Only mark attendance if the distance is less than 100 meters
                    if (distance <= MAX_DISTANCE) {
                        // Send attendance data
                        sendAttendanceData(userContact, label, qrLatitude, qrLongitude, distance);

                    } else {
                        Toast.makeText(this, "You are not able to mark attendance.", Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(this, "Invalid QR code format", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show();
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    // Calculate distance between two points (latitude, longitude)
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double earthRadius = 6371; // Radius of Earth in km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return earthRadius * c; // Return distance in kilometers
    }

    // Send attendance data to the server
    private void sendAttendanceData(String userContact, String label, double qrLatitude, double qrLongitude, double distance) {
        // Check if userContact is null or empty
        if (userContact == null || userContact.isEmpty()) {
            Toast.makeText(MarkAttendanceActivity.this, "User contact is missing", Toast.LENGTH_SHORT).show();
            return; // Do not proceed if user contact is missing
        }

        if (label == null || label.isEmpty()) {
            Toast.makeText(MarkAttendanceActivity.this, "QR label is missing", Toast.LENGTH_SHORT).show();
            return; // Do not proceed if label is missing
        }

        // Get the current date and time formatted as a string
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = sdf.format(new Date());

        // Proceed with sending the data
        RequestQueue requestQueue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, SERVER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        //resultTextView.setText("Server Response: " + response);
                        Toast.makeText(MarkAttendanceActivity.this, "Attendance Marked Successfully", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                       // resultTextView.setText("Error: " + error.getMessage());
                        Toast.makeText(MarkAttendanceActivity.this, "Error while marking attendance", Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("userContact", userContact);
                params.put("label", label);
                params.put("qr_latitude", String.valueOf(qrLatitude));
                params.put("qr_longitude", String.valueOf(qrLongitude));
                params.put("scan_latitude", String.valueOf(currentLatitude));
                params.put("scan_longitude", String.valueOf(currentLongitude));
                params.put("dateTime", formattedDateTime); // Use the formatted date-time
                params.put("distance", String.valueOf(distance));
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }
    // Inflate the menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu); // Inflate the menu file
        return true;
    }

    // Handle menu item clicks
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        // Handle "logout" item click
        if (id == R.id.logout) {
            logout();  // Call the logout method
            return true;
        }

        // Handle "home" item click
        if (id == R.id.home) {
            navigateHome();  // Navigate to the home screen
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Logout method (clear session or preferences, then redirect to LoginActivity)
    private void logout() {
        // Clear session or preferences (e.g., SharedPreferences, Firebase auth, etc.)
        SharedPreferences sharedPreferences = getSharedPreferences("user_preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();  // Clear user session
        editor.apply();

        // Redirect to login activity
        Intent intent = new Intent(MarkAttendanceActivity.this, SignInActivity.class);
        startActivity(intent);
        finish();  // Close the current activity
    }

    // Navigate to the home screen (or Dashboard)
    private void navigateHome() {
        Intent intent = new Intent(MarkAttendanceActivity.this, UserDashboardActivity.class); // Assuming DashboardActivity is your home screen
        startActivity(intent);
        finish();  // Close the current activity
    }
}































/*
package com.example.guardianshield;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MarkAttendanceActivity extends AppCompatActivity {

    private static final String SERVER_URL = "http://192.168.29.92:8081/GuardianShield/MarkAttendance";
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;

    private TextView textView;
    private double currentLatitude = 0.0;
    private double currentLongitude = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mark_attendance);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        textView = findViewById(R.id.textView);

        // Example QR Data for testing
        String qrData = "Gate1QR";

        // Check for Location Permissions
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            // Assuming example coordinates
            currentLatitude = 28.6139;
            currentLongitude = 77.2090;

            // Send Attendance Data
            sendAttendanceData(qrData, currentLatitude, currentLongitude);
        }
    }

    private void sendAttendanceData(String qrData, double latitude, double longitude) {
        RequestQueue requestQueue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, SERVER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        textView.setText("Attendance Marked: " + response);
                        Toast.makeText(MarkAttendanceActivity.this, "Attendance Marked Successfully", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        textView.setText("Error: " + error.getMessage());
                        Toast.makeText(MarkAttendanceActivity.this, "Error while marking attendance", Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("empid", "12345"); // Fetch dynamically in production
                params.put("label", qrData);
                params.put("qr_latitude", String.valueOf(latitude));
                params.put("qr_longitude", String.valueOf(longitude));
                params.put("scan_latitude", String.valueOf(latitude)); // Assuming same location
                params.put("scan_longitude", String.valueOf(longitude));
                params.put("dateTime", getCurrentDateTime()); // Proper datetime format
                params.put("distance", "0"); // Update with calculated distance if required
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }

    private String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Assuming example coordinates if permission is granted
                currentLatitude = 25.6139;
                currentLongitude = 71.2090;

                // Send Attendance Data
                String qrData = "Gate1QR";
                sendAttendanceData(qrData, currentLatitude, currentLongitude);
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
*/
