public class Item {
    private String name;
    private int price;
    private double calories;
    
    // --- MCO2 NEW ATTRIBUTES ---
    private boolean isStandalone; 
    private String prepMessage;   

    /**
     * MCO1 Constructor - For regular items that are always standalone and need no prep.
     */
    public Item(String name, double calories, int price) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.isStandalone = true; 
        this.prepMessage = "Dispensing " + name + "...";
    }

    /**
     * MCO2 Constructor - For special items and ingredients.
     * 
     * @param name The name of the item.
     * @param calories The caloric value.
     * @param price The cost of the item.
     * @param isStandalone True if it can be bought by itself, false if it is only an ingredient.
     * @param prepMessage The text displayed when this item is being prepared.
     */
    public Item(String name, double calories, int price, boolean isStandalone, String prepMessage) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.isStandalone = isStandalone;
        this.prepMessage = prepMessage;
    }
  
    public String getName() {
        return this.name;
    }

    public double getCalories() {
        return this.calories;
    }

    public int getPrice() {
        return this.price;
    }
    
    public boolean isStandalone() {
        return this.isStandalone;
    }
    
    public String getPrepMessage() {
        return this.prepMessage;
    }

    public void setPrice(int price) {
        if (price >= 0) {
            this.price = price;
        }
    }
}