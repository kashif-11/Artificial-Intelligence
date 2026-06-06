package com.example.theskill_exchangenetwork;

import com.google.gson.annotations.SerializedName;

public class ChatModel {
    @SerializedName("sender")
    private String sender;
    
    @SerializedName("receiver")
    private String receiver;
    
    @SerializedName("message")
    private String message;

    public ChatModel() {
    }

    public ChatModel(String sender, String receiver, String message) {
        this.sender = sender;
        this.receiver = receiver;
        this.message = message;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
