package com.budgetwise.campusexpense.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity (tableName = "budget")
public class Budget {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int UserId;
    private int CategoryId;
    private double Amount;
    private String period;
    private long createdAt;


    public Budget(){}
    public Budget(int userId, int categoryId, double amount, String period){
        this.UserId = userId;
        this.CategoryId = categoryId;
        this.Amount = amount;
        this.period = period;
        this.createdAt = System.currentTimeMillis();
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getUserId() {
        return UserId;
    }
    public void setUserId(int userId) {
        UserId = userId;
    }
    public int getCategoryId() {
        return CategoryId;
    }
    public void setCategoryId(int categoryId) {
        CategoryId = categoryId;
    }
    public double getAmount() {
        return Amount;
    }
    public void setAmount(double amount) {
        Amount = amount;
    }
    public void setPeriod(String period) {
        this.period = period;
    }
    public String getPeriod() {
        return period;
        }
    public long getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Long createAt) {
        this.createdAt = createAt;
    }
}
