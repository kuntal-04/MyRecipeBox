package com.example.myrecipebox.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myrecipebox.R;
import com.example.myrecipebox.adapters.RecipeAdapter;
import com.example.myrecipebox.models.Recipe;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<Recipe> recipeList;
    RecipeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.recipeListView);
        recipeList = new ArrayList<>();

        // 🥘 Sample Recipes (You can replace or add more)
        recipeList.add(new Recipe(
                1,
                "Vada Pav",
                "Potato patty, pav, chutney, spices",
                "1. Mash potatoes and add indian spcies to it \n2. Make round patty & fry\n3. Assemble with pav & chutney",
                "vadapav",
                0,
                R.drawable.vadapav
        ));

        recipeList.add(new Recipe(
                2,
                "Masala Tea",
                "Milk, tea leaves, sugar, spices",
                "1. Boil water & spices\n2. Add tea leaves & milk then add sugar \n3. Strain & serve hot",
                "tea",
                1,
                R.drawable.tea
        ));

        recipeList.add(new Recipe(
                3,
                "Pasta",
                "Pasta, cheese, tomato sauce, herbs",
                "1. Boil pasta\n2. Add sauce & herbs\n3. Mix and serve",
                "pasta",
                0,
                R.drawable.pasta
        ));

        // Adapter setup
        adapter = new RecipeAdapter(this, recipeList);
        listView.setAdapter(adapter);

        // Item click → open RecipeDetailActivity
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Recipe selected = recipeList.get(position);
            Intent intent = new Intent(MainActivity.this, com.example.myrecipebox.activities.RecipeDetailActivity.class);
            intent.putExtra("recipe", selected);
            intent.putExtra("videoName", selected.videoName);
            intent.putExtra("videoName", "pasta");
            startActivity(intent);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Recipe selected = recipeList.get(position);
            Intent intent = new Intent(MainActivity.this, com.example.myrecipebox.activities.RecipeDetailActivity.class);
            intent.putExtra("recipe", selected);
            startActivity(intent);
        });

    }
}
