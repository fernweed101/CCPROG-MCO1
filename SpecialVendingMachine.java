import java.util.List;

/**
 * A Special Vending Machine capable of both standard sales and assembled product creation.
 * Demonstrates Inheritance and Method Overloading/Overriding.
 */
public class SpecialVendingMachine extends RegularVendo {

    /**
     * Constructor for SpecialVendingMachine.
     *
     * Delegates base slot generation and initialization to the parent RegularVendo class.
     *
     * @param slots The total amount of physical slots to initialize
     * @param slotCapacity The maximum capacity per slot
     */

    public SpecialVendingMachine(int slots, int slotCapacity) {
        super(slots, slotCapacity);
    }

    /**
     * Dispenses a single item, overriding the parent logic to apply ingredient rules.
     *
     * Prevents single-item purchase if the specific item is flagged as non-standalone (ingredient only).
     *
     * @param index The array index of the slot to dispense from
     * @return True if dispensation was successful, false if it was blocked or failed
     */
    
    @Override
    public boolean dispenseItem(int index) {
        ItemSlot slot = getItemSlots()[index];
        
        // Enforce standalone check
        if (slot.getItem() != null && !slot.getItem().isStandalone()) {
            System.out.println("Error: " + slot.getItem().getName() + " cannot be sold individually!");
            return false;
        }

        // Delegate standard dispensing logic to parent RegularVendo class
        return super.dispenseItem(index);
    }

    /**
     * Assembles and dispenses a CustomizableProduct.
     *
     * Validates stock, removes physical ingredient instances from slots, and commits the cash transaction.
     * 
     * @param product The requested custom product with ingredients pre-populated
     * @return List of preparation step string messages if successful, or null if the transaction fails
     */

    public List<String> prepareCustomProduct(CustomizableProduct product) {
        if (product == null || product.getIngredients().isEmpty()) {
            System.out.println("No ingredients selected.");
            return null;
        }

        int totalCost = product.getPrice();

        // 1. Check customer inserted funds
        if (getTotalCustomerCash() < totalCost) {
            System.out.println("Insufficient funds for custom order.");
            return null;
        }

        // 2. Verify stock availability for EVERY requested ingredient instance
        for (Item ingredient : product.getIngredients()) {
            int slotIndex = findSlotIndexByItem(ingredient);
            if (slotIndex == -1 || getItemSlots()[slotIndex].getNumItems() <= 0) {
                System.out.println("Out of stock for ingredient: " + ingredient.getName());
                return null;
            }
        }

        // 3. Real-World Simulation: "Destroy"/consume 1 physical instance from each slot
        for (Item ingredient : product.getIngredients()) {
            int slotIndex = findSlotIndexByItem(ingredient);
            getItemSlots()[slotIndex].dispense(); // Removes instance from inventory list
        }

        // 4. Update machine cash state
        setTotalCash(getTotalCash() + totalCost);

        // Return step-by-step animation strings for GUI display
        return product.getPreparationSteps();
    }

    /**
     * Helper method to locate slot index holding a given item template.
     *
     * Scans the machine's arrays to find where a specific ingredient is stored.
     *
     * @param item The target Item to search for
     * @return The integer slot index where the item is found, or -1 if missing
     */
    
    private int findSlotIndexByItem(Item item) {
        ItemSlot[] slots = getItemSlots();
        for (int i = 0; i < slots.length; i++) {
            if (slots[i].getItem() != null && slots[i].getItem().getName().equalsIgnoreCase(item.getName())) {
                return i;
            }
        }
        return -1;
    }
}