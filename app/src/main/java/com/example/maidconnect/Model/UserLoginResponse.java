package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UserLoginResponse {
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("a_name ")
    @Expose
    private String a_name ;

    @SerializedName("a_email ")
    @Expose
    private String a_email ;

    @SerializedName("a_mobile ")
    @Expose
    private String a_mobile ;
    @SerializedName("a_password ")
    @Expose
    private String a_password ;

    public UserLoginResponse(String message, String id, String a_name, String a_email, String a_mobile, String a_password) {
        this.message = message;
        this.id = id;
        this.a_name = a_name;
        this.a_email = a_email;
        this.a_mobile = a_mobile;
        this.a_password = a_password;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getA_name() {
        return a_name;
    }

    public void setA_name(String a_name) {
        this.a_name = a_name;
    }

    public String getA_email() {
        return a_email;
    }

    public void setA_email(String a_email) {
        this.a_email = a_email;
    }

    public String getA_mobile() {
        return a_mobile;
    }

    public void setA_mobile(String a_mobile) {
        this.a_mobile = a_mobile;
    }

    public String getA_password() {
        return a_password;
    }

    public void setA_password(String a_password) {
        this.a_password = a_password;
    }
}
