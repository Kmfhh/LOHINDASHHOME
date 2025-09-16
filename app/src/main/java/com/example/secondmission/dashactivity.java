package com.example.secondmission;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class dashactivity extends AppCompatActivity {

    TextView welcomeText;
    Button btnLogout, btnReturn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashactivity);

        // Ensure layout has android:id="@+id/main"
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        btnLogout = findViewById(R.id.btnLogout);
        btnReturn = findViewById(R.id.btnExit); // This button is now "Return to Home"

        // Get username from intent (sent from loginactivity)
        String username = getIntent().getStringExtra("username");
        if (username == null) {
            username = "Guest"; // fallback in case username isn't passed
        }

        // Set welcome message
        welcomeText.setText("Welcome " + username);

        // Logout button: go back to home
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashactivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // prevent returning to dashboard via back
            }
        });

        // Return button: also go back to home
        btnReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashactivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // prevent returning to dashboard via back
            }
        });
    }
}
