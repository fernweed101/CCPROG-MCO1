import java.util.List;

/**
 * MCO2 Backend Test Driver to verify SpecialVendingMachine logic,
 * ingredient restrictions, and custom product preparation.
 */
public class MCO2BackendTestDriver {

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("      MCO2 VENDING MACHINE MODEL TEST RUNNER     ");
        System.out.println("=================================================\n");

        // 1. Initialize Maintenance and Special Vending Machine
        Maintenance maint = new Maintenance();
        SpecialVendingMachine ramenMachine = new SpecialVendingMachine(8, 10);

        // 2. Define Items (Standalone vs Non-Standalone Ingredients)
        Item greenTea = new Item("Green Tea", 50.0, 35, true, "Dispensing Green Tea...");
        
        // Ingredients: raw broth and garlic oil CANNOT be sold individually
        Item tonkotsuBroth = new Item("Tonkotsu Broth", 180.0, 50, false, "Heating Tonkotsu Broth...");
        Item ramenNoodles  = new Item("Ramen Noodles",  220.0, 40, false, "Blanching Ramen Noodles...");
        Item chashuPork    = new Item("Chashu Pork",     150.0, 60, true,  "Topping with Chashu Pork...");
        Item garlicOil     = new Item("Garlic Oil",      90.0,  20, false, "Drizzling Black Garlic Oil...");

        // 3. Stock Machine
        maint.stockItem(ramenMachine, greenTea, 5);
        maint.stockItem(ramenMachine, tonkotsuBroth, 10);
        maint.stockItem(ramenMachine, ramenNoodles, 10);
        maint.stockItem(ramenMachine, chashuPork, 5);
        maint.stockItem(ramenMachine, garlicOil, 10);

        // Load machine bank vault with change
        maint.replenishDenomination(ramenMachine, 20, 10);
        maint.replenishDenomination(ramenMachine, 50, 10);

        // --- TEST CASE 1: Prevent Single Purchase of Non-Standalone Ingredients ---
        System.out.println("--- [TEST 1] Attempting to buy Non-Standalone Ingredient Directly ---");
        // Insert 100 Php
        ramenMachine.recievePayment(100); 
        
        // Slot index 1 holds Tonkotsu Broth (isStandalone = false)
        boolean dispenseResult = ramenMachine.dispenseItem(1); 
        if (!dispenseResult) {
            System.out.println("SUCCESS: Machine correctly blocked single purchase of non-standalone ingredient!\n");
        }
        ramenMachine.cancelPurchase(); // Refund customer

        // --- TEST CASE 2: Custom Product Assembly & Real-World Stock Simulation ---
        System.out.println("--- [TEST 2] Assembling a Custom Ramen Order ---");
        
        // Build the Custom Product
        CustomizableProduct customRamen = new CustomizableProduct("Special Tonkotsu Ramen");
        customRamen.addIngredient(ramenNoodles);
        customRamen.addIngredient(tonkotsuBroth);
        customRamen.addIngredient(chashuPork);
        customRamen.addIngredient(garlicOil);

        System.out.println("Item Assembled: " + customRamen.getName());
        System.out.println("Calculated Total Price: Php " + customRamen.getPrice());
        System.out.println("Calculated Total Calories: " + customRamen.getCalories() + " kcal");

        // Customer inserts money for custom product (Price: 40 + 50 + 60 + 20 = 170 Php)
        ramenMachine.recievePayment(200);

        // Record stock levels prior to assembly
        int initialNoodleStock = ramenMachine.getItemSlots()[2].getNumItems();

        // Prepare Custom Product
        List<String> prepSteps = ramenMachine.prepareCustomProduct(customRamen);

        if (prepSteps != null) {
            System.out.println("\n--- PREPARATION DISPLAY (To be rendered by GUI) ---");
            for (String step : prepSteps) {
                System.out.println("  > " + step);
            }
            System.out.println("--------------------------------------------------");

            // Calculate & return change
            int changeAmount = ramenMachine.getTotalCustomerCash() - customRamen.getPrice();
            List<Integer> returnedChange = ramenMachine.produceChange(changeAmount);
            System.out.println("Change Returned to Customer: " + returnedChange);

            // Verify real-world stock decrement
            int postNoodleStock = ramenMachine.getItemSlots()[2].getNumItems();
            System.out.println("Noodle Stock Before: " + initialNoodleStock + " | After Assembly: " + postNoodleStock);
            if (postNoodleStock == initialNoodleStock - 1) {
                System.out.println("SUCCESS: Real-world physical item instance was consumed/destroyed!\n");
            }
        }

        // --- TEST CASE 3: Transaction Summary ---
        System.out.println("--- [TEST 3] Printing Maintenance Summary ---");
        maint.printSummary(ramenMachine);
    }
}