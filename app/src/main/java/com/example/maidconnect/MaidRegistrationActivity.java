package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;


import com.example.maidconnect.API.APIService;
import com.example.maidconnect.API.APIUrl;
import com.example.maidconnect.Model.DataModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MaidRegistrationActivity extends AppCompatActivity {
    EditText et_ownername,et_mobilenumber,et_maidaddress,et_desc;
    Spinner photographytype,spinnerGender;
    ProgressDialog progressDialog;
    Button bt_signup;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maid_registration);

        et_ownername=findViewById(R.id.et_ownername);
        et_mobilenumber=findViewById(R.id.et_mobilenumber);
        et_maidaddress=findViewById(R.id.et_maidaddress);
        et_desc=findViewById(R.id.et_desc);
        photographytype=findViewById(R.id.photographytype);
        spinnerGender=findViewById(R.id.spinnerGender);
        bt_signup=findViewById(R.id.bt_signup);
        progressDialog =new ProgressDialog(this);


        bt_signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name=et_ownername.getText().toString();
                String number=et_mobilenumber.getText().toString();
                String address=et_maidaddress.getText().toString();
                String desc=et_desc.getText().toString();
                String maidtype=photographytype.getSelectedItem().toString();
                String gender=spinnerGender.getSelectedItem().toString();


                if (TextUtils.isEmpty(name)||TextUtils.isEmpty(number)||TextUtils.isEmpty(address)||
                        TextUtils.isEmpty(desc)||maidtype.equals("Select Housekeeper Type")||gender.equals("Select Gender")){
                    Toast.makeText(MaidRegistrationActivity.this, "Please fill all details properly", Toast.LENGTH_SHORT).show();
                }else {
                    progressDialog.setMessage("Please Wait....");
                    progressDialog.show();
                    addUsser(name,number,address,desc,maidtype,gender);
                }
            }
        });
    }

    private void addUsser(String name, String number, String address, String desc, String maidtype, String gender) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(APIUrl.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create()) //Here we are using the GsonConverterFactory to directly convert json data to object
                .build();
        APIService api = retrofit.create(APIService.class);
        Call<DataModel> call=api.addHouseleeper(name, number, address, desc, maidtype, gender);
        call.enqueue(new Callback<DataModel>() {
            @Override
            public void onResponse(Call<DataModel> call, Response<DataModel> response) {
                if (response.isSuccessful()) {
                    DataModel resp = response.body();
                    if (resp != null ) {
                        if (resp.getRegistrationResult().getMessage().equals("Inserted Successfully")) {
                            Toast.makeText(MaidRegistrationActivity.this, "Success.....", Toast.LENGTH_SHORT).show();
                            finish();

                        } else {
                            Toast.makeText(MaidRegistrationActivity.this, "Something went wrong...", Toast.LENGTH_SHORT).show();

                        }
                    } else {
                        Toast.makeText(MaidRegistrationActivity.this, "No User Found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // error case
                    System.out.println("Error : " + response.errorBody());
                    switch (response.code()) {
                        case 404:
                            Toast.makeText(MaidRegistrationActivity.this, "Server Error 404", Toast.LENGTH_SHORT).show();
                            break;
                        case 500:
                            Toast.makeText(MaidRegistrationActivity.this, "server broken", Toast.LENGTH_SHORT).show();
                            break;
                        default:
                            Toast.makeText(MaidRegistrationActivity.this, "unknown error", Toast.LENGTH_SHORT).show();
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<DataModel> call, Throwable t) {

            }
        });
    }
}