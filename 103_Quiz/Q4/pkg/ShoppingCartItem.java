package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
    private double itemCost;
    private int quantity;

    public ShoppingCartItem() {
        this.itemName = "Unknown";
        this.itemCost = 0.0;
        this.quantity = 0;
    }

    public ShoppingCartItem(String itemName, double itemCost, int quantity) {
        this.itemName = itemName;
        this.itemCost = itemCost;
        this.quantity = quantity;
    }

    public String getItemName() {
        return this.itemName;
    }

    public double getItemCost() {
        return this.itemCost;
    }

    public int getQuantity() {
        return this.quantity;
    }


    // Part 2 
    public void cartToString() {
        System.out.println("Item Name: " + this.itemName);
        System.out.println("Item Cost: $" + this.itemCost);
        System.out.println("Quantity: " + this.quantity);
    }

    // Part 3 
    public double getTotalCost() {
        return this.itemCost * this.quantity;
    }

    public double getTotalWithTax() {
        return this.getTotalCost() * 1.12; // 12% tax
    }

    // Part 4 
    public double quantityToCostCalculator(int desiredQuantity) {
        return this.itemCost * desiredQuantity;
    }

    // Part 5 
    public boolean compareItemCost(ShoppingCartItem otherItem) {
        return this.itemCost < otherItem.itemCost;
    }

  
}

