/**
 * Represents a standard item or ingredient in the vending machine.
 * 
 * Stores all physical and transactional details about a product.
 */

public class Item {
    private String name;
    private int price;
    private double calories;
    
    
    private boolean isStandalone; 
    private String prepMessage;   

    /**
     * Constructor for regular items that are always standalone.
     *
     * Initializes a standard MCO1 item that requires no special preparation.
     *
     * @param name The name of the item
     * @param calories The caloric value of the item
     * @param price The cost of the item in Php
     */

    public Item(String name, double calories, int price) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.isStandalone = true; 
        this.prepMessage = "Dispensing " + name + "...";
    }

    /**
     * Constructor for special items and customizable ingredients.
     *
     * Initializes an item that can potentially be locked from individual sale 
     * and has a custom preparation message.
     *
     * @param name The name of the item
     * @param calories The caloric value of the item
     * @param price The cost of the item in Php
     * @param isStandalone True if it can be bought by itself, false if it is only an ingredient
     * @param prepMessage The text displayed when this item is being prepared
     */

    public Item(String name, double calories, int price, boolean isStandalone, String prepMessage) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.isStandalone = isStandalone;
        this.prepMessage = prepMessage;
    }

    /**
     * Retrieves the name of the item.
     *
     * @return The string name of the item
     */

    public String getName() {
        return this.name;
    }

    /**
     * Retrieves the total calories of the item.
     *
     * @return The double representation of the item's calories
     */     

    public double getCalories() {
        return this.calories;
    }

    /**
     * Retrieves the price of the item.
     *
     * @return The integer cost of the item
     */

    public int getPrice() {
        return this.price;
    }

    /**
     * Checks if the item can be sold individually.
     *
     * @return True if it is a standalone product, false if it is strictly an ingredient
     */
    
    public boolean isStandalone() {
        return this.isStandalone;
    }

    /**
     * Retrieves the preparation message for this item.
     *
     * @return The string message used for GUI display during assembly
     */
    
    public String getPrepMessage() {
        return this.prepMessage;
    }

    /**
     * Updates the price of the item.
     *
     * Only applies the new price if it is a non-negative value.
     *
     * @param price The new price to assign to the item
     */

    public void setPrice(int price) {
        if (price >= 0) {
            this.price = price;
        }
    }
}