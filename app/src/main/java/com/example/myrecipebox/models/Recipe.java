package com.example.myrecipebox.models;

import java.io.Serializable;

public class Recipe implements Serializable {
    public int id;
    public String title;
    public String ingredients;
    public String instructions;
    public String videoName;
    public int isSaved;
    public int imageRes;

    public Recipe() {}

    public Recipe(int id, String title, String ingredients, String instructions,
                  String videoName, int isSaved, int imageRes) {
        this.id = id;
        this.title = title;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.videoName = videoName;
        this.isSaved = isSaved;
        this.imageRes = imageRes;
    }

    @Override
    public String toString() {
        return title;
    }
}
