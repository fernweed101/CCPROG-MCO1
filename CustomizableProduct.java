import java.util.ArrayList;
import java.util.List;

/**
 * Represents a composite item assembled from multiple ingredient Items.
 * Demonstrates Inheritance by extending Item.
 */
public class CustomizableProduct extends Item {
    private ArrayList<Item> ingredients;

    public CustomizableProduct(String name) {
        // Initializes base Item with 0 default price & calories (calculated dynamically below)
        super(name, 0.0, 0, true, "Assembling " + name + "...");
        this.ingredients = new ArrayList<>();
    }

    /**
     * Adds an ingredient instance to this custom order.
     */
    public void addIngredient(Item ingredient) {
        if (ingredient != null) {
            this.ingredients.add(ingredient);
        }
    }

    public ArrayList<Item> getIngredients() {
        return this.ingredients;
    }

    /**
     * OVERRIDE: Dynamically sums up calories of all chosen ingredients.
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
     * OVERRIDE: Dynamically calculates the total price based on selected ingredients.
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
     * Generates the step-by-step preparation sequence for your groupmate's GUI display.
     * @return List of prep messages to simulate machine assembly.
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