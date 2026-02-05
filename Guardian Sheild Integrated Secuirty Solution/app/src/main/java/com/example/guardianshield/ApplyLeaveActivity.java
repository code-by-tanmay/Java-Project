package com.example.guardianshield;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class ApplyLeaveActivity extends AppCompatActivity {

    private EditText etDateFrom, etDateTo, etReason;
    private Spinner spTypeOfLeave, spSubTypeOfLeave;
    private Button btnSubmit;
    private String baseUrl; // Variable to store base URL
    private String userContact; // Variable to hold user contact

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apply_leave);

        // Initialize Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Guardian Shield");
        }

        // Initialize Views
        etDateFrom = findViewById(R.id.etDateFrom);
        etDateTo = findViewById(R.id.etDateTo);
        etReason = findViewById(R.id.etReason);
        spTypeOfLeave = findViewById(R.id.spTypeOfLeave);
        spSubTypeOfLeave = findViewById(R.id.spSubTypeOfLeave);
        btnSubmit = findViewById(R.id.btnSubmit);
        baseUrl = getResources().getString(R.string.base_url);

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

        // Set Spinner Adapters
        ArrayAdapter<String> typeOfLeaveAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new String[]{"Half", "Full"});
        typeOfLeaveAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTypeOfLeave.setAdapter(typeOfLeaveAdapter);

        ArrayAdapter<String> subTypeOfLeaveAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new String[]{"First Half", "Second Half", "Full Day"});
        subTypeOfLeaveAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSubTypeOfLeave.setAdapter(subTypeOfLeaveAdapter);

        // Date Pickers
        etDateFrom.setOnClickListener(v -> showDatePickerDialog(etDateFrom));
        etDateTo.setOnClickListener(v -> showDatePickerDialog(etDateTo));

        // Submit Button Click Listener
        btnSubmit.setOnClickListener(v -> submitLeaveApplication());
    }

    private void showDatePickerDialog(EditText editText) {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, selectedYear, selectedMonth, selectedDay) -> {
            String date = String.format("%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear);
            editText.setText(date);
        }, year, month, day);
        datePickerDialog.show();
    }

    private void submitLeaveApplication() {
        String dateFrom = etDateFrom.getText().toString().trim();
        String dateTo = etDateTo.getText().toString().trim();
        String typeOfLeave = spTypeOfLeave.getSelectedItem().toString();
        String subTypeOfLeave = spSubTypeOfLeave.getSelectedItem().toString();
        String reason = etReason.getText().toString().trim();
        String status = "Pending"; // Default status

        // Validate Inputs
        if (dateFrom.isEmpty() || dateTo.isEmpty() || reason.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // API URL
       // String url = "http://192.168.29.92:8081/GuardianShield/ApplyLeave";
        String url=baseUrl+"ApplyLeave";
        // Volley Request
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    Toast.makeText(ApplyLeaveActivity.this, "Leave Application Submitted!", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(ApplyLeaveActivity.this, "Failed to Submit: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("date_from", dateFrom);
                params.put("date_to", dateTo);
                params.put("type_of_leave", typeOfLeave);
                params.put("sub_type_of_leave", subTypeOfLeave);
                params.put("reason", reason);
                params.put("status", status);
                params.put("contact", userContact); // Send the user's contact
                return params;
            }
        };

        queue.add(stringRequest);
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
        Intent intent = new Intent(ApplyLeaveActivity.this, SignInActivity.class);
        startActivity(intent);
        finish();  // Close the current activity
    }

    // Navigate to the home screen (or Dashboard)
    private void navigateHome() {
        Intent intent = new Intent(ApplyLeaveActivity.this, UserDashboardActivity.class); // Assuming DashboardActivity is your home screen
        startActivity(intent);
        finish();  // Close the current activity
    }
}
