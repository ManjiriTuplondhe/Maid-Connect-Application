package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FeedbackModel {
    @SerializedName("message")
    @Expose
    private String message;

    public FeedbackModel(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
