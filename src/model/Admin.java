/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class Admin {
    private String username;
    private String password;
    
    public Admin(String username, String password){ // constructor to initialize admin object
        this.username = username;
        this.password = password; 
    }
    // getter method to access username
    public String getUsername(){
        return username;
    }
    // getter method to access password
    public String getPassword(){
        return password;
    }
}
