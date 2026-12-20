package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class  MaidModel {

    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("pk_id")
    @Expose
    private String pkid;
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("number")
    @Expose
    private String number;
    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("desc")
    @Expose
    private String desc;

    @SerializedName("maidtype")
    @Expose
    private String maidtype;
    @SerializedName("gender")
    @Expose
    private String gender;

    @SerializedName("password")
    @Expose
    private String password;

    @SerializedName("details")
    @Expose
    private String details;


    public  MaidModel(){

    }

    public MaidModel(String message, String pkid, String name, String number, String address, String desc, String maidtype, String gender, String password, String details) {
        this.message = message;
        this.pkid = pkid;
        this.name = name;
        this.number = number;
        this.address = address;
        this.desc = desc;
        this.maidtype = maidtype;
        this.gender = gender;
        this.password = password;
        this.details = details;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPkid() {
        return pkid;
    }

    public void setPkid(String pkid) {
        this.pkid = pkid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getMaidtype() {
        return maidtype;
    }

    public void setMaidtype(String maidtype) {
        this.maidtype = maidtype;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
