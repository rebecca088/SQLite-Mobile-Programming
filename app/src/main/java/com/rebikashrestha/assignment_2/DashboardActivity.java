package com.rebikashrestha.assignment_2;


import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome, tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvDetails = findViewById(R.id.tvDetails);

        // Get data from Intent
        String name = getIntent().getStringExtra("name");
        String program = getIntent().getStringExtra("program");
        String semester = getIntent().getStringExtra("semester");

        tvWelcome.setText("Welcome, " + name );
        tvDetails.setText("Program: " + program + " | Semester: " + semester);

        // Load Announcements Fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.announcementFragment, new AnnouncementsFragment())
                .commit();

        // Load Events Fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.eventsFragment, new EventsFragment())
                .commit();
    }
}