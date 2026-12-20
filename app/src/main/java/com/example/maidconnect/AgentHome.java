package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.FragmentManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.maidconnect.API.APIService;
import com.example.maidconnect.API.APIUrl;
import com.example.maidconnect.Adapter.EnquiryAdapter;
import com.example.maidconnect.Model.FeedbackResponse;
import com.example.maidconnect.Model.feedbackList;
import com.example.maidconnect.Utility.Constants;
import com.example.maidconnect.Utility.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AgentHome extends AppCompatActivity {
    FloatingActionButton fabaddgatepass;
    ProgressDialog progressDialog;
    RecyclerView employee_list;
    LinearLayout linearnoitem;
    //SwipeRefreshLayout mSwipeRefreshLayout;
    EnquiryAdapter categoryAdapter;
    SessionManager sessionManager;
    BottomNavigationView bottomNavigationView;
    List<FeedbackResponse> categorylist = new ArrayList<FeedbackResponse>();

    //OnClickShowStudentDetails onClickShowStudentDetails;
    @SuppressLint("MissingInflatedId")
    @android.support.RequiresApi(api = Build.VERSION_CODES.HONEYCOMB)


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agent_home);
        sessionManager = new SessionManager(this);

        Intent intent=getIntent();
        //id=intent.getStringExtra("id");
        //String email = sessionManager.getStringData(Constants.KEY_ID);
        String email = intent.getStringExtra("email");
        Toast.makeText(this, "id"+email, Toast.LENGTH_SHORT).show();


        employee_list = (RecyclerView) findViewById(R.id.employee_list);

        progressDialog = new ProgressDialog(this);////
        //onClickShowStudentDetails = this;
        employee_list = (RecyclerView) findViewById(R.id.employee_list);
        linearnoitem = (LinearLayout) findViewById(R.id.linearnoitem);
        //mSwipeRefreshLayout = (SwipeRefreshLayout)findViewById(R.id.swipetorefresh);
        FragmentManager fragmentManager = getFragmentManager();
        loadJSONCategory(email);
    }



    private void loadJSONCategory(String email) {

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(APIUrl.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create()) //Here we are using the GsonConverterFactory to directly convert json data to object
                .build();


        APIService api = retrofit.create(APIService.class);
        Call<feedbackList> call=api.getallfeedback(email);

        call.enqueue(new Callback<feedbackList>() {
            @Override
            public void onResponse(Call<feedbackList> call, Response<feedbackList> response) {
                if (response.isSuccessful()) {
                    List<FeedbackResponse> categoryItems = response.body().getCategorylist();
                    employee_list.removeAllViews();

                    categorylist.clear();
                    System.out.println("Data :   " + categoryItems);


                    if (categoryItems != null && categoryItems.size() > 0) {
                        for (int i = 0;i < categoryItems.size();i++){
                            categorylist.add(categoryItems.get(i));
                        }
                        linearnoitem.setVisibility(View.GONE);
                        employee_list.setVisibility(View.VISIBLE);

                        categoryAdapter = new EnquiryAdapter(getApplicationContext(),categorylist);
                        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(AgentHome.this,1);
                        employee_list.setLayoutManager(mLayoutManager);
                        employee_list.setAdapter(categoryAdapter);
                        employee_list.setLayoutManager(mLayoutManager);
                        System.out.println("ItemCount : "+categoryAdapter.getItemCount());
                        //  mSwipeRefreshLayout.setRefreshing(false);
                    }else{
                        //   mSwipeRefreshLayout.setRefreshing(false);
                        linearnoitem.setVisibility(View.VISIBLE);
                        employee_list.setVisibility(View.GONE);
                        showSnack("No Data Found");
                    }
                }
                else {
                    // error case
                    linearnoitem.setVisibility(View.VISIBLE);
                    employee_list.setVisibility(View.GONE);
                    // mSwipeRefreshLayout.setRefreshing(false);
                    showSnack("Failed to Retrive Data ");

                    System.out.println("Error : " + response.body());
                    switch (response.code()) {
                        case 404:
                            showSnack("Server Error 404");
                            //Toast.makeText(LoginActivity.this, "not found", Toast.LENGTH_SHORT).show();
                            break;
                        case 500:
                            //Toast.makeText(LoginActivity.this, "Error 500", Toast.LENGTH_SHORT).show();
                            showSnack("server broken");
                            break;
                        default:
                            showSnack("unknown error");
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<feedbackList> call, Throwable t) {

            }
        });
    }


    public void showSnack(String message){
//        TSnackbar snackbar = TSnackbar.make(findViewById(android.R.id.content), message, TSnackbar.LENGTH_LONG);
//        View snackbarView = snackbar.getView();
//        snackbarView.setBackgroundColor(getResources().getColor(R.color.black));
//        TextView textView = (TextView) snackbarView.findViewById(com.androidadvance.topsnackbar.R.id.snackbar_text);
//        textView.setTextColor(Color.WHITE);
//        snackbar.show();

        Snackbar snack = Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG);
        View view = snack.getView();
        FrameLayout.LayoutParams params =(FrameLayout.LayoutParams)view.getLayoutParams();
        params.gravity = Gravity.TOP;
        view.setLayoutParams(params);
        snack.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    public void showToast(String message){
        Toast toast = Toast.makeText(getApplicationContext(),message,Toast.LENGTH_LONG);
        toast.setGravity(Gravity.TOP|Gravity.CENTER_HORIZONTAL, 0, 0);
        toast.show();
    }
}



