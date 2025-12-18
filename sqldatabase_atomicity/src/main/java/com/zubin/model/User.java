package com.zubin.model;

public class User {

    public static final String COL_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_POSTCOUNT = "postcount";

    private long id;
    private String username;
    private int postCount;

    public User(long id, String username, int postCount) {
        this.id = id;
        this.username = username;
        this.postCount = postCount;
    }

    public long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getPostCount() {
        return postCount;
    }

    @Override
    public String toString() {
        return "User{id=" + id +
                ", name='" + username + '\'' +
                ", postCount=" + postCount +
                '}';
    }
}