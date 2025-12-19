package com.example.myrecipebox.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import com.example.myrecipebox.R;
import com.example.myrecipebox.models.Recipe;

public class RecipeDetailActivity extends AppCompatActivity {

    ImageView detailImage;
    TextView detailTitle, detailIngredients, detailInstructions;
    Button watchVideoBtn;
    Recipe recipe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        detailImage = findViewById(R.id.detailImage);
        detailTitle = findViewById(R.id.detailTitle);
        detailIngredients = findViewById(R.id.detailIngredients);
        detailInstructions = findViewById(R.id.detailInstructions);
        watchVideoBtn = findViewById(R.id.watchVideoBtn);

        recipe = (Recipe) getIntent().getSerializableExtra("recipe");

        if (recipe != null) {
            detailImage.setImageResource(recipe.imageRes);
            detailTitle.setText(recipe.title);
            detailIngredients.setText(recipe.ingredients);
            detailInstructions.setText(recipe.instructions);

            // Open VideoPlayerActivity
            watchVideoBtn.setOnClickListener(v -> {
                Intent intent = new Intent(RecipeDetailActivity.this, VideoPlayerActivity.class);
                intent.putExtra("videoName", recipe.videoName); // pass video file name
                startActivity(intent);
            });
        }
    }
}
