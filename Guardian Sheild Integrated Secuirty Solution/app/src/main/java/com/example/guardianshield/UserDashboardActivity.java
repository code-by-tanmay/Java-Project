package com.example.guardianshield;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class UserDashboardActivity extends AppCompatActivity {

    private CardView cardMarkAttendance,cardExitAttendance, cardApplyLeave, cardViewLeaveStatus;
    private String userContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        // Set up the toolbar
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Retrieve user contact from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("user_preferences", MODE_PRIVATE);
        userContact = sharedPreferences.getString("user_contact", null);

        // Check if userContact is null (session expired or not logged in)
        if (userContact == null) {
            Toast.makeText(this, "User Contact is missing, please login again.", Toast.LENGTH_SHORT).show();
            logout(); // Redirect to login
            return;
        }

        // Initialize CardViews
        cardMarkAttendance = findViewById(R.id.cardMarkAttendance);
        cardApplyLeave = findViewById(R.id.cardApplyLeave);
        cardViewLeaveStatus = findViewById(R.id.cardViewLeaveStatus);
        cardExitAttendance =findViewById(R.id.cardExitAttendance);
        // Set click listeners for CardViews
        cardMarkAttendance.setOnClickListener(v -> {
            Toast.makeText(UserDashboardActivity.this, "Navigating to Mark Attendance / Scan QR", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(UserDashboardActivity.this, MarkAttendanceActivity.class);
            intent.putExtra("user_contact", userContact);
            startActivity(intent);
        });
// Set click listeners for CardViews
        cardExitAttendance.setOnClickListener(v -> {
            Toast.makeText(UserDashboardActivity.this, "Navigating to Exit Attendance / Scan QR", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(UserDashboardActivity.this, ExitAttendanceActivity.class);
            intent.putExtra("user_contact", userContact);
            startActivity(intent);
        });
        cardApplyLeave.setOnClickListener(v -> {
            Toast.makeText(UserDashboardActivity.this, "Navigating to Apply Leave", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(UserDashboardActivity.this, ApplyLeaveActivity.class);
            intent.putExtra("user_contact", userContact);
            startActivity(intent);
        });

        cardViewLeaveStatus.setOnClickListener(v -> {
            Toast.makeText(UserDashboardActivity.this, "Navigating to View Leave Status", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(UserDashboardActivity.this, ViewLeaveStatusActivity.class));
        });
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

        if (id == R.id.logout) {
            logout();
            return true;
        }

        if (id == R.id.home) {
            navigateHome();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Logout method (clear session and redirect to LoginActivity)
    private void logout() {
        SharedPreferences sharedPreferences = getSharedPreferences("user_preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Intent intent = new Intent(UserDashboardActivity.this, SignInActivity.class);
        startActivity(intent);
        finish();
    }

    // Navigate to the home screen
    private void navigateHome() {
        Intent intent = new Intent(UserDashboardActivity.this, UserDashboardActivity.class);
        startActivity(intent);
        finish();
    }
}
