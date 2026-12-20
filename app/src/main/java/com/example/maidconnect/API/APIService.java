package com.example.maidconnect.API;



import com.example.maidconnect.Model.DataModel;
import com.example.maidconnect.Model.FeedbackModel;
import com.example.maidconnect.Model.MaidList;
import com.example.maidconnect.Model.RegisterResponse;
import com.example.maidconnect.Model.UserLoginResponse;
import com.example.maidconnect.Model.ViewAgentList;
import com.example.maidconnect.Model.feedbackList;

import javax.xml.transform.Result;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface APIService {
 @FormUrlEncoded
    @POST("getMaidList.php")
    Call<MaidList> MaidListApi(
            @Field("maidtype") String maidtype
    );
    @FormUrlEncoded
    @POST("register_agent.php")
    Call<RegisterResponse> userSignup(
            @Field("a_name") String name,
            @Field("a_email")String email,
            @Field("a_mobile")String mobile,
            @Field("a_password") String password
    );


    @FormUrlEncoded
    @POST("addHousekeeper.php")
    Call<DataModel> addHouseleeper(
            @Field("name") String name,
            @Field("number") String number,
            @Field("address") String address,
            @Field("desc") String desc,
            @Field("maidtype") String maidtype,
            @Field("gender") String gender
    );
   @GET("view_agent.php")
   Call<ViewAgentList> getalldata();

    @FormUrlEncoded
    @POST("agentlogin.php")
    Call<UserLoginResponse> userLogin(
            @Field("a_email") String a_email ,
            @Field("a_password") String a_password
    );

    @FormUrlEncoded
    @POST("feedback.php")
    Call<FeedbackModel> addfeedback(
            @Field("a_id") String id,
            @Field("f_name") String name,
            @Field("f_email") String email,
            @Field("f_mobile") String mobileno,
            @Field("f_services") String service,
            @Field("no_of_person") String persons,
            @Field("f_emssage") String msg

    );
    @FormUrlEncoded
    @POST("view_feedback.php")
    Call<feedbackList> getallfeedback(@Field("a_email") String a_email);
}
