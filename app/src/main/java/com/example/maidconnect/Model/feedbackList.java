package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class feedbackList {

    private String message;
    @SerializedName("feedback List")
    @Expose
    private List<FeedbackResponse> categorylist ;


    public feedbackList(){

    }

    public feedbackList(String message, List<FeedbackResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<FeedbackResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<FeedbackResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
