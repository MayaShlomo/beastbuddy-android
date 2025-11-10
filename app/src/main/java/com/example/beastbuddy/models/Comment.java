package com.example.beastbuddy.models;

public class Comment {
    private String id;
    private String userId;    // id של המשתמש שהגיב
    private String userEmail; // אימייל / שם משתמש (לצורך תצוגה)
    private String text;      // תוכן התגובה
    private long timestamp;   // חותמת זמן (System.currentTimeMillis())

    public Comment() {
    }

    public Comment(String id, String userId, String userEmail, String text, long timestamp) {
        this.id = id;
        this.userId = userId;
        this.userEmail = userEmail;
        this.text = text;
        this.timestamp = timestamp;
    }

    // Getters & Setters
    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getText() {
        return text;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
