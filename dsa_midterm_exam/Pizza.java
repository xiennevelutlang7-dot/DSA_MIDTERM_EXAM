/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */               
 public class Pizza {
      public String flavor;
    public String size;
    public double price;
    
    public Pizza(String flavor, String size, double price){
        this.flavor = flavor;
        this.size = size;
        this.price = price;
    }
    
    public Pizza(){
        
    }
       
    @Override
    public String toString(){
        String info = String.format(
                "FLAVOR: %-15s SIZE: %-15s \t PRICE: %.2f",
                    flavor, size, price
        );
        return info;
    
    }
 }
    
    
    
    
    

