import java.util.ArrayList;
import java.util.List;

/**
 * Represents a composite item assembled from multiple ingredient Items.
 * Demonstrates Inheritance by extending Item.
 */
public class CustomizableProduct extends Item {
    private ArrayList<Item> ingredients;

    /**
     * Initializes a customized product with a dynamic name.
     *
     * Sets default price and calories to 0 since they are dynamically calculated later.
     *
     * @param name The final custom name of the finished dish/product
     */

    public CustomizableProduct(String name) {
        // Initializes base Item with 0 default price & calories (calculated dynamically below)
        super(name, 0.0, 0, true, "Assembling " + name + "...");
        this.ingredients = new ArrayList<>();
    }

    /**
     * Adds an ingredient instance to this custom order list.
     *
     * Appends an existing Item object into the composite structure.
     *
     * @param ingredient The specific item/ingredient to append
     */

    public void addIngredient(Item ingredient) {
        if (ingredient != null) {
            this.ingredients.add(ingredient);
        }
    }

    /**
     * Retrieves the internal list of collected ingredients.
     *
     * @return An ArrayList containing all added Item ingredients
     */

    public ArrayList<Item> getIngredients() {
        return this.ingredients;
    }

    /**
     * Dynamically calculates total calories.
     *
     * Overrides the base Item method to sum up the calories of all chosen ingredients.
     *
     * @return The double representation of total combined calories
     */

    @Override
    public double getCalories() {
        double totalCalories = 0;
        for (Item ing : ingredients) {
            totalCalories += ing.getCalories();
        }
        return totalCalories;
    }

    /**
     * Dynamically calculates total price.
     *
     * Overrides the base Item method to sum up the cost of all selected ingredients.
     *
     * @return The integer total cost in Php
     */

    @Override
    public int getPrice() {
        int totalPrice = 0;
        for (Item ing : ingredients) {
            totalPrice += ing.getPrice();
        }
        return totalPrice;
    }

    /**
     * Generates the step-by-step preparation sequence.
     *
     * Collects and organizes the preparation messages of all constituent ingredients for a GUI.
     *
     * @return A List of strings simulating the machine's assembly process
     */
    
    public List<String> getPreparationSteps() {
        List<String> steps = new ArrayList<>();
        for (Item ing : ingredients) {
            if (ing.getPrepMessage() != null && !ing.getPrepMessage().isEmpty()) {
                steps.add(ing.getPrepMessage());
            }
        }
        steps.add(getName() + " is Ready!");
        return steps;
    }
}