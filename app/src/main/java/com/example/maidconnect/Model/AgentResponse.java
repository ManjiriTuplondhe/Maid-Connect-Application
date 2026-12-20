package com.example.maidconnect.Model;

public class AgentResponse {
    private String id;
    private String a_name;
    private String a_email;
    private String a_mobile;
    private String a_password;

    public AgentResponse(String id, String a_name, String a_email, String a_mobile, String a_password) {
        this.id = id;
        this.a_name = a_name;
        this.a_email = a_email;
        this.a_mobile = a_mobile;
        this.a_password = a_password;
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
