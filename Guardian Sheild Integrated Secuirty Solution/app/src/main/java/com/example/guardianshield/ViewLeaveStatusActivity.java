package com.example.guardianshield;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ViewLeaveStatusActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private TextView tvHeading;
    private RecyclerView recyclerViewLeave;
    private LeaveAdapter leaveAdapter;
    private List<Leave> leaveList;
    private String userContact; // Variable to hold user contact
    private String baseUrl; // Variable to store base URL

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_leave_status);

        // Initialize the toolbar and set it up
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("User Dashboard");

       /* // Enable the "back" button in the toolbar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);*/

        // Initialize the heading TextView
        tvHeading = findViewById(R.id.tvHeading);

        // Set up RecyclerView
        recyclerViewLeave = findViewById(R.id.recyclerViewLeave);
        recyclerViewLeave.setLayoutManager(new LinearLayoutManager(this));
        baseUrl = getResources().getString(R.string.base_url);

        leaveList = new ArrayList<>();
        leaveAdapter = new LeaveAdapter(leaveList);
        recyclerViewLeave.setAdapter(leaveAdapter);

        // Fetch leave data for the signed-in user
        fetchLeaveData();
    }

    private void fetchLeaveData() {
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

        // Server URL to fetch leave data for the specific user
//        String url = "http://192.168.29.92:8081/GuardianShield/ViewLeaveStatus?contact=" + userContact;
        String url = baseUrl + "ViewLeaveStatus?contact=" + userContact;

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            leaveList.clear(); // Clear previous data
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject leaveObject = response.getJSONObject(i);

                                String dateFrom = leaveObject.getString("dateFrom");
                                String dateTo = leaveObject.getString("dateTo");
                                String typeOfLeave = leaveObject.getString("type");
                                String subtypeOfLeave = leaveObject.getString("subType");
                                String reason = leaveObject.getString("reason");
                                String status = leaveObject.getString("status");

                                Leave leave = new Leave(dateFrom, dateTo, typeOfLeave, subtypeOfLeave, reason, status);
                                leaveList.add(leave);
                            }
                            leaveAdapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            Toast.makeText(ViewLeaveStatusActivity.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(ViewLeaveStatusActivity.this, "Failed to load data: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(jsonArrayRequest);
    }

    // Inflate the menu with the logout and home options
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu); // Inflate the menu
        return true;
    }

    // Handle menu item clicks
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        /*// Handle "back" button click (Home navigation)
        if (id == android.R.id.home) {
            onBackPressed();  // Go back to the previous activity
            return true;
        }*/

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
        Intent intent = new Intent(ViewLeaveStatusActivity.this, SignInActivity.class);
        startActivity(intent);
        finish();  // Close the current activity
    }

    // Navigate to the home screen (or Dashboard)
    private void navigateHome() {
        Intent intent = new Intent(ViewLeaveStatusActivity.this, UserDashboardActivity.class); // Assuming DashboardActivity is your home screen
        startActivity(intent);
        finish();  // Close the current activity
    }
}
