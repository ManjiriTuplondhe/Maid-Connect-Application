package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Person;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.maidconnect.API.APIService;
import com.example.maidconnect.API.APIUrl;
import com.example.maidconnect.Model.FeedbackModel;
import com.example.maidconnect.Model.RegisterResponse;
import com.example.maidconnect.Utility.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class enquiryform extends AppCompatActivity {

    EditText idname, idemail, idmobile, idservice,idnoperson,idmessage;
    Button btnsend;
    SessionManager sessionManager;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enquiryform);

        idname = findViewById(R.id.idname);
        idemail = findViewById(R.id.idemail);
        idmobile = findViewById(R.id.idmobile);
        idservice = findViewById(R.id.idservice);
        idnoperson = findViewById(R.id.idnoperson);
        idmessage = findViewById(R.id.idmessage);
        btnsend = findViewById(R.id.btnsend);
        String aid = getIntent().getStringExtra("id");
        btnsend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = idname.getText().toString().trim();
                String mobile = idmobile.getText().toString().trim();
                String email = idemail.getText().toString().trim();
                String service = idservice.getText().toString().trim();
                String Persons = idnoperson.getText().toString().trim();
                String msg = idmessage.getText().toString().trim();

                if (name.isEmpty() || mobile.isEmpty() || email.isEmpty()) {
                    Toast.makeText(enquiryform.this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show();
                    return;
                }



                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl(APIUrl.BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
                APIService api = retrofit.create(APIService.class);

                Call<FeedbackModel> call = api.addfeedback(aid,name, email, mobile, service, Persons,msg);
                call.enqueue(new Callback<FeedbackModel>() {
                    @Override
                    public void onResponse(Call<FeedbackModel> call, Response<FeedbackModel> response) {


                        if (response.isSuccessful()) {
                            FeedbackModel resp = response.body();
                            if (resp != null && resp.getMessage() != null && resp.getMessage().equals("Inserted Successfully")) {
                                Toast.makeText(enquiryform.this, "Success.....", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                //User Register but dont show success message directly show this toast i.e. below write("Success")
                                ////need to change
                                Toast.makeText(enquiryform.this, "Success...", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Log.e("AgentRegister", "Error: " + response.errorBody());
                            Toast.makeText(enquiryform.this, "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<FeedbackModel> call, Throwable t) {

                        Toast.makeText(enquiryform.this, "API Call Failed: " + t.getMessage(), Toast.LENGTH_LONG).show();
                        t.printStackTrace();
                    }
                });
            }
        });
    }
}