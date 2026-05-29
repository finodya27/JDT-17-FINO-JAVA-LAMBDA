package com.indivaragroup.lambda.exam.task.dto;

public class Product {
    private String name;
    private String category;
    private String model;
    private String material;
    private String size;
    private double price;
    private boolean trending;

    public Product(String name, String category, String model, String material, String size, double price, boolean trending){
        this.name = name;
        this.category = category;
        this.model = model;
        this.material = material;
        this.size = size;
        this.price = price;
        this.trending = trending;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getModel() {
        return model;
    }

    public String getMaterial() {
        return material;
    }

    public String getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public boolean isTrending() {
        return trending;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", model='" + model + '\'' +
                ", material='" + material + '\'' +
                ", size='" + size + '\'' +
                ", price=" + price +
                ", trending=" + trending +
                '}';
    }
}
