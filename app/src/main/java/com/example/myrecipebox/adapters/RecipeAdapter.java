package com.example.myrecipebox.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.myrecipebox.R;
import com.example.myrecipebox.models.Recipe;

import java.util.ArrayList;

public class RecipeAdapter extends BaseAdapter {

    Context context;
    ArrayList<Recipe> recipes;

    public RecipeAdapter(Context context, ArrayList<Recipe> recipes) {
        this.context = context;
        this.recipes = recipes;
    }

    @Override
    public int getCount() {
        return recipes.size();
    }

    @Override
    public Object getItem(int position) {
        return recipes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = LayoutInflater.from(context).inflate(R.layout.item_recipe, parent, false);

        Recipe recipe = recipes.get(position);

        ImageView image = convertView.findViewById(R.id.recipeImage);
        TextView title = convertView.findViewById(R.id.recipeTitle);
        TextView desc = convertView.findViewById(R.id.recipeShortDesc);

        image.setImageResource(recipe.imageRes);
        title.setText(recipe.title);
        desc.setText(recipe.ingredients);

        return convertView;
    }
}
