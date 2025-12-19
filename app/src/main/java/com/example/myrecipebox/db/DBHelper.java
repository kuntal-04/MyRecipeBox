package com.example.myrecipebox.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.myrecipebox.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "dbhelper";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create users table
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT, password TEXT)");

        // Create recipes table
        db.execSQL("CREATE TABLE recipes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, " +
                "ingredients TEXT, " +
                "instructions TEXT, " +
                "videoUrl TEXT, " +
                "isSaved INTEGER, " +
                "imageRes INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS recipes");
        onCreate(db);
    }

    // Method to fetch all saved recipes
    public List<Recipe> getSavedRecipes() {
        List<Recipe> savedList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM recipes WHERE isSaved = 1", null);

        if (cursor.moveToFirst()) {
            do {
                Recipe recipe = new Recipe(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        cursor.getString(cursor.getColumnIndexOrThrow("ingredients")),
                        cursor.getString(cursor.getColumnIndexOrThrow("instructions")),
                        cursor.getString(cursor.getColumnIndexOrThrow("videoUrl")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("isSaved")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("imageRes"))
                );
                savedList.add(recipe);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return savedList;
    }

    // Insert new user
    public void insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("INSERT INTO users (name, email, password) VALUES (?, ?, ?)",
                new Object[]{name, email, password});
        db.close();
    }

    // Check if user exists for login
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }
}
