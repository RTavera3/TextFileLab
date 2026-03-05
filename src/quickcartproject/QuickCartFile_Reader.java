/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickcartproject;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
/**
 *
 * @author ryan.tavera
 */
public class QuickCartFile_Reader {
    
    // Reads each line from items.txt and stores them in a list
    public static ArrayList<String> readItemsFromFile() {
        ArrayList<String> items = new ArrayList<>();

        try {
            // BufferedReader lets us read the file line by line
            BufferedReader reader = new BufferedReader(new FileReader("/Users/ryan.tavera/NetBeansProjects/QuickCartProject/resources/items.txt"));
            String line;

            // Read until the end of the file
            while ((line = reader.readLine()) != null) {
                items.add(line);  // Add each item line to the list
            }

            reader.close(); // Always close files after reading
        } catch (IOException e) {
            System.out.println("Error reading items.txt");
        }

        return items;
        
        
        
        
    }

    // Writes a receipt message to receipt.txt
    public static void writeReceiptToFile(String receipt) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("receipt.txt"));

            writer.write(receipt);  // Write the entire receipt
            writer.close();         // Save and close the file

            System.out.println("Receipt successfully written to receipt.txt");
            
        } catch (IOException e) {
            System.out.println("Error writing receipt.txt");
        }
    }

    // Extracts the price from a line like "Milk,80"
    public static double parsePrice(String line) {
        String[] parts = line.split(",");    // Split item and price
        return Double.parseDouble(parts[1]); // Convert price to double
    }

    public static void main(String[] args) {

        // Load item lines from items.txt
        ArrayList<String> items = readItemsFromFile();
        double subtotal = 0;
        double discount = 0;
        double finalTotal;
        
        

        System.out.println("Checkout Summary:");
        
        StringBuilder receipt = new StringBuilder();

        receipt.append("QuickCart Receipt\n");
        receipt.append("-------------------\n");
        receipt.append("Items Purchased:\n");

        // Process each item and add up the prices
        for (String item : items) {
            
            String[] parts = item.split(",");
            
            String itemName = parts[0];
            double price = Double.parseDouble(parts[1]);
            System.out.println(itemName + " - " + price);        // Display the item line
            receipt.append(itemName + " - " + String.format("%.2f", price) + "\n"); // add to receipt
            subtotal += price;                  // Update total
        }
        
        

        System.out.println("Total: " + subtotal);
        
        
        if (subtotal >= 1000) {
            discount = subtotal * 0.10;
            System.out.println("Discount Applied: " + discount);
            System.out.println("Discount applied successfully! | New Total: " + (subtotal - discount));
        } else if (subtotal >= 500) {
            discount = subtotal * 0.05;
            System.out.println("Discount Applied: " + discount);
            System.out.println("Discount applied successfully! | New Total: " + (subtotal - discount));
        } 
        else if (subtotal < 500){
            System.out.println("No discount applied this time");       
        
        }
        
        finalTotal = subtotal - discount;
        
        // Add totals to receipt
        receipt.append("---------------------------\n");
        receipt.append("Subtotal: " + String.format("%.2f", subtotal) + "\n");
        receipt.append("---------------------------\n");
        receipt.append("Discount Applied: " + String.format("%.2f", discount) + "\n");
        receipt.append("---------------------------\n");
        receipt.append("Total After Discount: " + String.format("%.2f", finalTotal) + "\n");
        // Save receipt
        writeReceiptToFile(receipt.toString());
    }
    
}
