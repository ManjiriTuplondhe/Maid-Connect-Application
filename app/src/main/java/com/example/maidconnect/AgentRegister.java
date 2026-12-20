package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.maidconnect.API.APIService;
import com.example.maidconnect.API.APIUrl;
import com.example.maidconnect.Model.RegisterResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AgentRegister extends AppCompatActivity {

    EditText idname, idemail, idmobile, idpass;
    Button btsubmit;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agent_register);

        idname = findViewById(R.id.idname);
        idemail = findViewById(R.id.idemail);
        idmobile = findViewById(R.id.idmobile);
        idpass = findViewById(R.id.idpass);
        btsubmit = findViewById(R.id.btsubmit);

        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Registering, please wait...");
        progressDialog.setCancelable(false);

        btsubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = idname.getText().toString().trim();
                String mobile = idmobile.getText().toString().trim();
                String email = idemail.getText().toString().trim();
                String pass = idpass.getText().toString().trim();

                if (name.isEmpty() || mobile.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(AgentRegister.this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show();
                    return;
                }

                progressDialog.show();

                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl(APIUrl.BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
                APIService api = retrofit.create(APIService.class);

                Call<RegisterResponse> call = api.userSignup(name, email, mobile, pass);
                call.enqueue(new Callback<RegisterResponse>() {
                    @Override
                    public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                        progressDialog.dismiss();

                        if (response.isSuccessful()) {
                            RegisterResponse resp = response.body();
                            if (resp != null && resp.getMessage() != null && resp.getMessage().equals("Inserted Successfully")) {
                                Toast.makeText(AgentRegister.this, "Success.....", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                //User Register but dont show success message directly show this toast i.e. below write("Success")
                                ////need to change
                                Toast.makeText(AgentRegister.this, "Success...", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Log.e("AgentRegister", "Error: " + response.errorBody());
                            Toast.makeText(AgentRegister.this, "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<RegisterResponse> call, Throwable t) {
                        progressDialog.dismiss();
                        Toast.makeText(AgentRegister.this, "API Call Failed: " + t.getMessage(), Toast.LENGTH_LONG).show();
                        t.printStackTrace();
                    }
                });
            }
        });
    }
}
