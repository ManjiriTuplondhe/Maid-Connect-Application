package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.maidconnect.API.APIService;
import com.example.maidconnect.API.APIUrl;
import com.example.maidconnect.Model.UserLoginResponse;
import com.example.maidconnect.Utility.Constants;
import com.example.maidconnect.Utility.SessionManager;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginActivity extends AppCompatActivity {
    TextView idregister;
    EditText idemail,idpass;
    Button idlogin;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        idemail = findViewById(R.id.idemail);
        idpass = findViewById(R.id.idpass);
        idregister = findViewById(R.id.idregister);

        idlogin = findViewById(R.id.idlogin);


        sessionManager = new SessionManager(this);

        // Check if the user is already logged in, redirect to DashboardActivity
//        if (sessionManager.isLoggedIn()) {
//            startActivity(new Intent(PatientLogin.this, PatientHome.class));
//            finish();
//        }

        idregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(LoginActivity.this, AgentRegister.class);
                startActivity(i);
            }
        });
        idlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username=idemail.getText().toString().trim();
                String password=idpass.getText().toString().trim();

                if (TextUtils.isEmpty(username)) {
                    idemail.setError("Please enter Email ");
                    idemail.requestFocus();
                    return;
                }
                else if(TextUtils.isEmpty(password)) {
                    idpass.setError("please enter password");
                    idpass.requestFocus();
                    return;

                }else {
                    login(username,password);

                }
            }
        });

    }
    private void login(String username, String password) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(APIUrl.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        APIService api = retrofit.create(APIService.class);
        Call<UserLoginResponse> call = api.userLogin( username, password);
        call.enqueue(new Callback<UserLoginResponse>() {
            @Override
            public void onResponse(Call<UserLoginResponse> call, Response<UserLoginResponse> response) {
                DialogInterface process_dialog;
                if (response.isSuccessful()) {

                    UserLoginResponse resp = response.body();
                    if (resp != null) {
                        if (resp.getMessage().equals("success")) {
                         //   sessionManager.setLoggedIn(true);
                            sessionManager.putStringData(Constants.KEY_ID, resp.getA_email());

                            Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(LoginActivity.this, AgentHome.class);
                            intent.putExtra("email",username);
                            startActivity(intent);
                            finish();

                        } else {
                            Toast.makeText(LoginActivity.this, "Invalid Details", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "No user found", Toast.LENGTH_SHORT).show();
                    }
                } else {

                    System.out.println("Error" + response.errorBody());
                    switch (response.code()) {
                        case 404:
                            Toast.makeText(LoginActivity.this, "Server error 404", Toast.LENGTH_SHORT).show();
                            break;
                        case 500:
                            Toast.makeText(LoginActivity.this, "Server broken", Toast.LENGTH_SHORT).show();
                            break;
                        default:
                            Toast.makeText(LoginActivity.this, "unknown error", Toast.LENGTH_SHORT).show();
                            break;
                    }
                }

            }

            @Override
            public void onFailure(Call<UserLoginResponse> call, Throwable t) {

                Toast.makeText(LoginActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }



}