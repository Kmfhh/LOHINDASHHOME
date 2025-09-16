package com.example.secondmission;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation); // ✅ Correct ID
        bottomNavigationView.setSelectedItemId(R.id.home); // ✅ Default selected

                    bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(MenuItem item) {
                    int itemId = item.getItemId();

                    if (itemId == R.id.home) {
                        startActivity(new Intent(getApplicationContext(), MainActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    } else if (itemId == R.id.dash) {
                        startActivity(new Intent(getApplicationContext(), dashactivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    } else if (itemId == R.id.login) {
                        startActivity(new Intent(getApplicationContext(), loginactivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    }

                    return false;
                }
            });

        }
    }

