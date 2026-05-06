package org.cursova.Database;

import java.util.ArrayList;

public class Flower {

    private String id;
    private String name;
    private String description;
    private String price;
    private String category;
    private ArrayList<String> image;

    public Flower(String id, String name, String description, String price, String category, ArrayList<String> image) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.image = image;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage(int i) {

        if (image.isEmpty()) {
            return null;
        }

        return image.get(i);
        
    }

    public ArrayList<String> getImages() {

        if (image.isEmpty()) {
            return null;
        }

        return image;

    }

    public int getImageSize() {

        return image.size();

    }

    public void setImage(ArrayList<String> image) {
        this.image = image;
    }
}
