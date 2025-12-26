/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class Product {
    private String productId;
    private String name;
    private String category;
    private double height;
    private double price;
    private int stock;
    // constructor to initiazlize product details
    public Product(String productId, String name, String category, double height, double price, int stock){
        //assigning constructor parameters to class variables
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.height = height;
        this.price = price;
        this.stock = stock;
    }
    // getter method to get product Id
    public String getProductId() {
        return productId;
    }
    // Setter method to update product ID
    public void setProductId(String productId) {
        this.productId = productId;
    }
    // Getter method to get product name
    public String getName() {
        return name;
    }
    // Setter method to update product name
    public void setName(String name) {
        this.name = name;
    }
    // Getter method to get product category
    public String getCategory() {
        return category;
    }
    // Setter method to update product category
    public void setCategory(String category) {
        this.category = category;
    }
    // Getter method to get product height
    public double getHeight() {
        return height;
    }
    // Setter method to update product height
    public void setHeight(double height) {
        this.height = height;
    }
    // Getter method to get product price
    public double getPrice() {
        return price;
    }
    // Setter method to update product price
    public void setPrice(double price) {
        this.price = price;
    }
    // Getter method to get available stock quantity
    public int getStock() {
        return stock;
    }
    // Setter method to update stock quantity
    public void setStock(int stock) {
        this.stock = stock;
    }
}