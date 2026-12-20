package com.example.maidconnect.Model;

public class FeedbackResponse {
    private String id;
    private String a_name;
    private String a_email;
    private String a_mobile;
    private String a_password;
    private String a_id;
    private String f_name;
    private String f_email;
    private String f_mobile;
    private String f_services;
    private String no_of_person;
    private String f_emssage;

    public FeedbackResponse(String id, String a_name, String a_email, String a_mobile, String a_password, String a_id, String f_name, String f_email, String f_mobile, String f_services, String no_of_person, String f_emssage) {
        this.id = id;
        this.a_name = a_name;
        this.a_email = a_email;
        this.a_mobile = a_mobile;
        this.a_password = a_password;
        this.a_id = a_id;
        this.f_name = f_name;
        this.f_email = f_email;
        this.f_mobile = f_mobile;
        this.f_services = f_services;
        this.no_of_person = no_of_person;
        this.f_emssage = f_emssage;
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

    public String getA_id() {
        return a_id;
    }

    public void setA_id(String a_id) {
        this.a_id = a_id;
    }

    public String getF_name() {
        return f_name;
    }

    public void setF_name(String f_name) {
        this.f_name = f_name;
    }

    public String getF_email() {
        return f_email;
    }

    public void setF_email(String f_email) {
        this.f_email = f_email;
    }

    public String getF_mobile() {
        return f_mobile;
    }

    public void setF_mobile(String f_mobile) {
        this.f_mobile = f_mobile;
    }

    public String getF_services() {
        return f_services;
    }

    public void setF_services(String f_services) {
        this.f_services = f_services;
    }

    public String getNo_of_person() {
        return no_of_person;
    }

    public void setNo_of_person(String no_of_person) {
        this.no_of_person = no_of_person;
    }

    public String getF_emssage() {
        return f_emssage;
    }

    public void setF_emssage(String f_emssage) {
        this.f_emssage = f_emssage;
    }
}