package com.example.myrecipebox.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myrecipebox.R;
import com.example.myrecipebox.adapters.RecipeAdapter;
import com.example.myrecipebox.db.DBHelper;
import com.example.myrecipebox.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class SavedRecipesActivity extends AppCompatActivity {
    ListView listView;
    DBHelper db;
    ArrayList<Recipe> saved;
    RecipeAdapter adapter;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_saved_recipes);
        listView = findViewById(R.id.listViewSaved);
        db = new DBHelper(this);

        List<Recipe> saved;
        saved = db.getSavedRecipes();
        adapter = new RecipeAdapter(this, new ArrayList<>(saved));
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((p,v,pos,id)->{
            Recipe r = saved.get(pos);
            startActivity(new Intent(SavedRecipesActivity.this, RecipeDetailActivity.class).putExtra("recipeId", r.id));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        saved.clear();
        saved.addAll(db.getSavedRecipes());
        adapter.notifyDataSetChanged();
    }
}
