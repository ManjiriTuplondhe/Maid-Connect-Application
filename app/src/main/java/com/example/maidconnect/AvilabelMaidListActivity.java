package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.maidconnect.API.APIService;
import com.example.maidconnect.API.APIUrl;
import com.example.maidconnect.Adapter.MaidListAdapter;
import com.example.maidconnect.Model.MaidList;
import com.example.maidconnect.Model.MaidModel;
import com.example.maidconnect.Utility.InternetConnection;
import com.example.maidconnect.Utility.SessionManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AvilabelMaidListActivity extends AppCompatActivity {
    ProgressDialog progressDialog;
    RecyclerView recyclerView1;
    String maidtype;
    MaidListAdapter maidListAdapter;
    List<MaidModel> maidList = new ArrayList<MaidModel>();
    SwipeRefreshLayout swipetorefresh;
    LinearLayout linearnoitem;
    SessionManager sessionManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_avilabel_maid_list);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Intent intent=getIntent();

        setTitle(intent.getStringExtra("cat"));
        maidtype=intent.getExtras().getString("type");

        sessionManager= new SessionManager(this);
        progressDialog = new ProgressDialog(getApplicationContext());
        recyclerView1=findViewById(R.id.maid_list1);
        swipetorefresh=findViewById(R.id.swipetorefresh1);
        linearnoitem=findViewById(R.id.linearnoitem1);

        if (InternetConnection.isInternetAvailable(getApplicationContext())) {
            swipetorefresh.setRefreshing(true);
            loadJSONshop(maidtype);
        } else {
            Toast.makeText(getApplicationContext(), "Please check your internet connection", Toast.LENGTH_SHORT).show();
        }

        swipetorefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                if (InternetConnection.isInternetAvailable(getApplicationContext())) {
                    swipetorefresh.setRefreshing(true);
                    loadJSONshop(maidtype);
                } else {
                    Toast.makeText(getApplicationContext(), "Please check your internet connection", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void loadJSONshop(String maidtype) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(APIUrl.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create()) //Here we are using the GsonConverterFactory to directly convert json data to object
                .build();
        APIService api = retrofit.create(APIService.class);
        Call<MaidList> call = api.MaidListApi(maidtype);
        call.enqueue(new Callback<MaidList>() {
            @Override
            public void onResponse(Call<MaidList> call, Response<MaidList> response) {
                if (response.isSuccessful()){
                    List<MaidModel> categoryItems= response.body().getMaidList();
                    recyclerView1.removeAllViews();
                    maidList.clear();
                    System.out.println(categoryItems);
                    if (categoryItems != null && categoryItems.size() > 0) {
                        swipetorefresh.setRefreshing(false);
                        linearnoitem.setVisibility(View.GONE);
                        recyclerView1.setVisibility(View.VISIBLE);
                        maidList.addAll(categoryItems);
                        maidListAdapter = new MaidListAdapter(getApplicationContext(), maidList,sessionManager);
                        LinearLayoutManager manager = new LinearLayoutManager(getApplicationContext());
                        recyclerView1.setLayoutManager(manager);
                        recyclerView1.setHasFixedSize(true);
                        recyclerView1.setAdapter(maidListAdapter);
                        //System.out.println("ItemCount : "+studentListAdapter.getItemCount());
                    }else{
                        swipetorefresh.setRefreshing(false);
                        linearnoitem.setVisibility(View.VISIBLE);
                        recyclerView1.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "No Data Found", Toast.LENGTH_SHORT).show();
                    }

                }
                else {
                    // error case
                    swipetorefresh.setRefreshing(false);
                    linearnoitem.setVisibility(View.VISIBLE);
                    recyclerView1.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "failed to retrieve data", Toast.LENGTH_SHORT).show();

                    System.out.println("Error : " + response.errorBody());
                    switch (response.code()) {
                        case 404:
                            Toast.makeText(getApplicationContext(), "server error 404", Toast.LENGTH_SHORT).show();
                            //Toast.makeText(LoginActivity.this, "not found", Toast.LENGTH_SHORT).show();
                            break;
                        case 500:
                            //Toast.makeText(LoginActivity.this, "Error 500", Toast.LENGTH_SHORT).show();
                            Toast.makeText(getApplicationContext(), "server broken", Toast.LENGTH_SHORT).show();
                            break;
                        default:
                            Toast.makeText(getApplicationContext(), "unknown error", Toast.LENGTH_SHORT).show();
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<MaidList> call, Throwable t) {

            }
        });
    }
}