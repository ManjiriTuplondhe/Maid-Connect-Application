package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!isFinishing()) {  // Check if the activity is still finishing or not
                    startActivity(new Intent(MainActivity.this, FirstActivity.class));  // Use the activity context
                    finish();
                }
            }
        }, 4000);

    }
}