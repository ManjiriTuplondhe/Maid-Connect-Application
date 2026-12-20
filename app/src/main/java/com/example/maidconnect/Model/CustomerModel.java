package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CustomerModel {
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

    @SerializedName("password")
    @Expose
    private String password;

    public CustomerModel(){

    }

    public CustomerModel(String message, String pkid, String name, String number, String address, String password) {
        this.message = message;
        this.pkid = pkid;
        this.name = name;
        this.number = number;
        this.address = address;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
