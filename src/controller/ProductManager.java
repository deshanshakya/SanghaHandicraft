/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.ArrayList;
import model.Product;

/**
 *
 * @author user
 */
public class ProductManager {
    // creating a arraylist named productList to store all products in memory
    private ArrayList<Product> productList;
    public ProductManager(){ // it tuns when ProductManager object is created
        productList = new ArrayList<>(); //initializing the arraylist   
    }
    // method to add a new product to the list
    public boolean addProduct(Product product){
        //checking if product Id already exists to prevent duplicacy
        if(isDuplicateProduct(product.getProductId())){
            return false; // do not add duplicate product
        }
        //add product to the list
        productList.add(product);
        return true; // product added succesffully
    }
    //method to return all products
    public ArrayList<Product> getAllProducts(){
        return productList;//returns the entire product list
    }
    //method to update an existing product to the list
    public boolean updateProduct(Product updatedProduct){
        for(int i = 0;i < productList.size(); i++){ // looping through th product list
            // getting current product from the list
            Product currentProduct = productList.get(i);
            // checking if product Id matches or not
            if (currentProduct.getProductId().equals(updatedProduct.getProductId())) {
            // replace old product with updated product
            productList.set(i,updatedProduct);
            return true; // update sucessful
        }    
     }
        return false; // product not found
    }
    //method to delete a product using product Id to the list
    public boolean deleteProduct(String productId){
        //loop through the product list
        for(int i = 0;i < productList.size();i++){
            //check ig product Id matches
            if(productList.get(i).getProductId().equals(productId)){
                //remove the product from the list
                productList.remove(i);
                return true; //deleted succesfully
                
            }
        }
        return false; // product not found
    }
    //method to check if a product with the same Id already exists
    public boolean isDuplicateProduct(String productId){
        //loop through all products
        for(Product product : productList){
            //comparing product IDs
            if(product.getProductId().equals(productId)){
                return true; // duplicate found
            }
        }
        return false; // no duplicate
    }
}
    
