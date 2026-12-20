package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.maidconnect.Model.CustomerModel;
import com.example.maidconnect.Utility.Constants;
import com.example.maidconnect.Utility.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class UserDashboard extends AppCompatActivity {
    CardView cd_maid,cd_babysitter,cd_elderlycare,cd_office,cd_housecleaner,cd_gardner,cd_patirentcare,cd_petcare;
    TextView pkid2,tv_name;
    SessionManager sessionManager;
    //SwipeRefreshLayout mSwipeRefreshLayout;
    RecyclerView recyclerView2;
    Button my_history;

    List<CustomerModel> CustomerList= new ArrayList<CustomerModel>();
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Intent intent=getIntent();
        setTitle(intent.getStringExtra("cat"));
        sessionManager=new SessionManager(this);


        pkid2=(TextView) findViewById(R.id.pkid2);
        //tv_name=(TextView) findViewById(R.id.tv_name);
        // recyclerView2=findViewById(R.id.recyclerView2);
        cd_maid=(CardView)findViewById(R.id.cd_maid);
        cd_babysitter=(CardView)findViewById(R.id.cd_babysitter);
        cd_elderlycare=(CardView)findViewById(R.id.cd_elderlycare);
        cd_office=(CardView)findViewById(R.id.cd_office);
        cd_housecleaner=(CardView)findViewById(R.id.cd_housecleaner);
        cd_gardner=(CardView)findViewById(R.id.cd_gardner);
        cd_patirentcare=(CardView)findViewById(R.id.cd_patirentcare);
        cd_petcare=(CardView)findViewById(R.id.cd_petcare);
        my_history=(Button)findViewById(R.id.my_history);

        pkid2.setText(sessionManager.getStringData(Constants.KEY_PKID));
        // loadProfile(sessionManager.getStringData(Constants.KEY_PHONE));


        my_history.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), MaidRegistrationActivity.class);
                intent.putExtra("type","Housekeeper SignUp");
                startActivity(intent);
            }
        });

        cd_maid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Cook");
                startActivity(intent);
            }
        });
        cd_babysitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","House cleaning");
                startActivity(intent);
            }
        });
        cd_elderlycare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Clothes washing ");
                startActivity(intent);
            }
        });
        cd_office.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Pot cleaning");
                startActivity(intent);
            }
        });
        cd_housecleaner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Gardener");
                startActivity(intent);
            }
        });
        cd_gardner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Baby caretaker");
                startActivity(intent);
            }
        });
        cd_patirentcare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Elderly caretaker");
                startActivity(intent);
            }
        });
        cd_petcare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(), AvilabelMaidListActivity.class);
                intent.putExtra("type","Commercial");
                startActivity(intent);
            }
        });

    }
}