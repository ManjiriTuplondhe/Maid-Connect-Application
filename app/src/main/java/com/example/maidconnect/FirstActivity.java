package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class FirstActivity extends AppCompatActivity {

    CardView iduser,idagent;
    Button idregister,idlogin;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        iduser = findViewById(R.id.iduser);
        idagent = findViewById(R.id.idagent);
        idregister = findViewById(R.id.idregister);
        idlogin = findViewById(R.id.idlogin);

        iduser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(FirstActivity.this, UserDashboard.class);
                startActivity(i);
            }
        });
        idagent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(FirstActivity.this, AgentList.class);
                startActivity(i);
            }
        });
        idregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(FirstActivity.this, AgentRegister.class);
                startActivity(i);
            }
        });
        idlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent  i= new Intent(FirstActivity.this, LoginActivity.class);
                startActivity(i);
            }
        });
    }
}