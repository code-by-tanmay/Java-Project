package com.example.guardianshield;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class SignInActivity extends AppCompatActivity {

    private EditText etMobileNumber, etPassword;
    private Button btnSignIn;
    private String baseUrl; // Variable to store base URL
    private static final String TAG = "SignInActivity"; // Log Tag for debugging

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        // Initialize Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Guardian Shield");
        }

        // Initialize Views
        etMobileNumber = findViewById(R.id.etMobileNumber);
        etPassword = findViewById(R.id.etPassword);
        btnSignIn = findViewById(R.id.btnSignIn);
        baseUrl = getResources().getString(R.string.base_url);

        // Set click listener for the Sign In button
        btnSignIn.setOnClickListener(v -> signInUser());

        // Handle back arrow in the toolbar
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void signInUser() {
        String mobileNumber = etMobileNumber.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validate inputs
        if (mobileNumber.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // API URL for login
        String url = baseUrl + "Userlogin";

        // Make API call using Volley
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    Log.d(TAG, "Response: " + response); // Debugging API Response
                    try {
                        if (response == null || response.trim().isEmpty()) {
                            Toast.makeText(SignInActivity.this, "Empty response from server", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        JSONObject jsonObject = new JSONObject(response);

                        if (jsonObject.optBoolean("success", false)) { // Safe checking of success
                            // Store user details in SharedPreferences
                            SharedPreferences preferences = getSharedPreferences("user_preferences", MODE_PRIVATE);
                            SharedPreferences.Editor editor = preferences.edit();

                            if (jsonObject.has("contact")) {
                                editor.putString("user_contact", jsonObject.getString("contact"));
                            }

                            editor.apply();

                            Toast.makeText(SignInActivity.this, "Sign In Successful!", Toast.LENGTH_SHORT).show();

                            // Navigate to UserDashboardActivity
                            Intent intent = new Intent(SignInActivity.this, UserDashboardActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(SignInActivity.this, "Sign In Failed! Invalid credentials.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        Log.e(TAG, "JSON Parsing error: " + e.getMessage());
                        Toast.makeText(SignInActivity.this, "Error processing response!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e(TAG, "Volley Error: " + error.toString()); // Log error details
                    Toast.makeText(SignInActivity.this, "Network Error! Please check your connection.", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("key_mobile", mobileNumber);
                params.put("key_pass", password);
                Log.d(TAG, "Request Params: " + params.toString()); // Debugging request params
                return params;
            }
        };

        queue.add(stringRequest);
    }
}
