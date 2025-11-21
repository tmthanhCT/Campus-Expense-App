package com.budgetwise.campusexpense.data.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.budgetwise.campusexpense.data.model.Budget;

import java.util.List;

@Dao
public interface BudgetDao {

    @Insert
    long insert(Budget budget);
    @Update
    void update(Budget budget);
    @Delete
    void delete(Budget budget);
    @Query("SELECT * FROM budget WHERE userId = :userId ORDER BY createdAt DESC")
    List<Budget>getAllBudgetsByUser(int userId);

    @Query("SELECT * FROM budget WHERE userId = :userId AND categoryId = :categoryId")
    Budget getBudgetByCategoryAndUser(int userId, int categoryId);

    @Query("SELECT * FROM budget WHERE id = :id")
    Budget getBudgetById(int id);


}
