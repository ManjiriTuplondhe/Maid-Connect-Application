package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MaidList {

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("MaidList")
    @Expose
    private List<MaidModel> MaidList = null;

    public  MaidList(){

    }

    public MaidList(String message, List<MaidModel> maidList) {
        this.message = message;
        MaidList = maidList;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<MaidModel> getMaidList() {
        return MaidList;
    }
    public void setMaidList(List<MaidModel> maidList) {
        MaidList = maidList;
    }
}
