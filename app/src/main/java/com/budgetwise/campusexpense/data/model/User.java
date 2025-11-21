package com.budgetwise.campusexpense.data.model;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "users", indices = {@Index(value = {"username"}, unique = true)})


public class User {
    @PrimaryKey (autoGenerate = true)
    private int id;
    private String username;
    private String password;
    private long createAt;

    public User(){}
    public User(String name, String password){
        this.username = name;
        this.password = password;
        this.createAt = System.currentTimeMillis();
    }

    public int getId() {return id;}

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getCreateAt() {
        return createAt;
    }

    public void setCreateAt(long createAt) {
        this.createAt = createAt;
    }

}
