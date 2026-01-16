package controller;

import java.util.ArrayList;
import model.Product;

public class ProductManager {
    private ArrayList<Product> productList;
    public static java.util.ArrayList<Object[]> globalPurchaseHistory = new java.util.ArrayList<>();
    
    // creatiing a queue
    private int SIZE = 5; 
    private Product[] items = new Product[SIZE];
    private int front = -1, rear = -1;

    public ProductManager() {
        productList = new ArrayList<>();
        initializeDefaultData();
    }
    public void updateProduct(Product updatedProduct) {
        for (int i = 0; i < productList.size(); i++) {
            // Finding the product in the ArrayList with the matching ID
            if (productList.get(i).getProductId().equals(updatedProduct.getProductId())) {
                // Replacing the old product with the new data
                productList.set(i, updatedProduct);
                return; // Stopping searching once found and updated
            }
        }
    }
    
    // main queue logic
    private boolean isFull() {
       return (rear + 1) % SIZE == front; 
    }
    private boolean isEmpty() { 
        return front == -1; 
    }

    private void enQueue(Product element) {
        // If the queue is full, removing the oldest item to make space
    if (isFull()) {
        deQueue();
    }
    
    rear = (rear + 1) % SIZE;
    items[rear] = element;
    
    // If it's the first element being added
    if (front == -1) {
        front = rear;
    }
    }

    private Product deQueue() {
        if (isEmpty()) return null;
    
    Product element = items[front];
    
    // If only one element is there then reseting the queue
    if (front == rear) {
        front = -1;
        rear = -1;
    } else {
        // Circular increment for front
        front = (front + 1) % SIZE;
    }
    return element;
    }
    // sorting by price
    public void sortByPrice(boolean ascending) {
        int n = productList.size();
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (ascending) {
                    if (productList.get(j).getPrice() < productList.get(min_idx).getPrice()) min_idx = j;
                } else {
                    if (productList.get(j).getPrice() > productList.get(min_idx).getPrice()) min_idx = j;
                }
            }
            Product temp = productList.get(min_idx);
            productList.set(min_idx, productList.get(i));
            productList.set(i, temp);
        }
    }
    // searching the product by entering productId, name, price and height
    public ArrayList<Product> searchByName(String query) {
        ArrayList<Product> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase().trim();

        for (Product p : productList) {
            // Converting numbers to Strings so we can search them
            String priceStr = String.valueOf(p.getPrice());
            String heightStr = String.valueOf(p.getHeight());

            // Check ID, Name, Category, Price, and Height of the product
            if (p.getProductId().toLowerCase().contains(lowerQuery) || 
                p.getName().toLowerCase().contains(lowerQuery) || 
                p.getCategory().toLowerCase().contains(lowerQuery) ||
                priceStr.contains(lowerQuery) ||
                heightStr.contains(lowerQuery)) {
                
                results.add(p);
            }
        }
        return results;
    }

    // CRUD operations adding the product
    public boolean addProduct(Product product) {
        if (isDuplicateProduct(product.getProductId())) return false;
        productList.add(product);
        enQueue(product);
        return true;
    }
    
    //checking duplicacy
    public boolean isDuplicateProduct(String productId) {
        for (Product p : productList) {
            if (p.getProductId().equals(productId)) return true;
        }
        return false;
    }

    private void initializeDefaultData() {
        addProduct(new Product("P001", "Amitabah Buddha", "Statue", 12.0, 5000, 10));
        addProduct(new Product("P002", "Green Tara", "Statue", 10.5, 4500, 5));
        addProduct(new Product("P003", "Aparmita", "Statue", 25.0, 2000, 15));
        addProduct(new Product("P004", "Dzambala", "Statue", 17.0, 300, 50));
        addProduct(new Product("P005", "Bajrasatva", "Statue", 19.0, 1200, 30));
    }
    
    public ArrayList<Product> getAllProducts() { return productList; }
    public Product[] getRecentlyAdded() { return items; }
}