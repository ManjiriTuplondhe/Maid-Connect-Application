package com.example.maidconnect.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ViewAgentList {  private String message;
    @SerializedName("agentlist")
    @Expose
    private List<AgentResponse> categorylist ;


    public ViewAgentList(){

    }

    public ViewAgentList(String message, List<AgentResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<AgentResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<AgentResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
