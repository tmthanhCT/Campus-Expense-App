package com.budgetwise.campusexpense.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.budgetwise.campusexpense.data.model.Budget;
import com.budgetwise.campusexpense.data.model.Category;
import com.budgetwise.campusexpense.data.model.User;

@Database(entities = {User.class, Category.class, Budget.class}, version = 4, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;
    private static final String DATABASE_NAME = "budgetwise_db";

    public abstract UserDao userDao();
    public abstract CategoryDao categoryDao();
    public abstract BudgetDao budgetDao();


    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    DATABASE_NAME
            )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();

        }
        return instance;
    }


}
