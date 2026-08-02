import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/**
 * Represents the standard vending machine.
 * 
 * Manages item slots, cash vaults, user payments, and single-item transactions.
 */

public class RegularVendo {
    private ItemSlot[] slots;
    private int totalCash;
    private int totalCustomerCash;
    private ArrayList<Integer> cash; 
    private ArrayList<Integer> customerDenominations; 

    /**
     * Constructor for RegularVendo.
     *
     * Initializes the machine's arrays and creates a specific number of item slots 
     * based on user input, defaulting to a minimum of 8.
     *
     * @param slots The total amount of physical slots to initialize
     * @param slotCapacity The maximum capacity per slot
     */

    public RegularVendo(int slots, int slotCapacity) {
        this.totalCash = 0;
        this.cash = new ArrayList<>();
        this.customerDenominations = new ArrayList<>();

        //Creates the slots of the vending machine
        if(slots < 8){
            this.slots = new ItemSlot[8];
            for (int i = 0; i < 8; i++) {
                this.slots[i] = new ItemSlot(i + 1, slotCapacity);
            }
        }else{
            this.slots = new ItemSlot[slots];
            for (int i = 0; i < slots; i++) {
            this.slots[i] = new ItemSlot(i + 1, slotCapacity);
            }
        }

        System.out.println("Vendo Created with " + this.slots.length + " slots and " + this.slots[0].getSlotCapacity() + " slot capacity");
    }

    /**
     * Retrieves a copy of the machine's slot array.
     *
     * Uses Arrays.copyOf to prevent external mutation of the internal array.
     *
     * @return An array containing all initialized ItemSlots
     */

    public ItemSlot[] getItemSlots() { 
        return Arrays.copyOf(slots, slots.length);
    }
    /**
     * Retrieves the total earnings currently stored in the machine.
     *
     * @return The integer value of total completed sales cash
     */

    public int getTotalCash() { 
        return this.totalCash; 
    }


    /**
     * Retrieves the total cash currently inserted by an active customer.
     *
     * @return The integer value of funds available for the current transaction
     */

    public int getTotalCustomerCash() { 
        return this.totalCustomerCash; 
    }

    /**
     * Modifies the internal vault total of the machine.
     *
     * Only applies the new total if the value is non-negative.
     *
     * @param total The new cash total to assign to the machine
     */

    public void setTotalCash(int total) { 
        if(total >= 0){
            this.totalCash = total;
        } 
    }
    /**
     * Validates and accepts a payment denomination from a customer.
     *
     * Adds valid PHP denominations to the temporary customer cash tracker.
     *
     * @param value The denomination amount inserted
     * @return True if the payment is a valid denomination, false otherwise
     */

    //Returns true if payment value is valid
    public boolean recievePayment(int value) {
        switch (value) {
            case 1: 
            case 5: 
            case 10: 
            case 20: 
            case 50: 
            case 100: 
            case 200: 
            case 500: 
            case 1000:
                this.customerDenominations.add(value);
                this.totalCustomerCash += value;
                return true;  
            default:
                return false;
        }
    }

    /**
     * Calculates and produces change for a transaction.
     *
     * Uses a greedy algorithm to sort available machine cash and return the exact change.
     * If exact change cannot be made, returns null.
     *
     * @param totalChange The amount of change required
     * @return An ArrayList of integers representing the dispensed denominations, or null if it fails
     */

    //Returns an arraylist of denominations for change
    public ArrayList<Integer> produceChange(int totalChange) {
        ArrayList<Integer> change = new ArrayList<>();
        
        ArrayList<Integer> tempCash = new ArrayList<>(this.cash);
        Collections.sort(tempCash, Collections.reverseOrder()); //Sorts the tempCash

        int remainingChange = totalChange;
        
        for (int i = 0; i < tempCash.size(); i++) {
            int denomination = tempCash.get(i);
            if (denomination <= remainingChange) {
                change.add(denomination);
                remainingChange -= denomination;
                tempCash.remove(i);
                i--; // Adjust index due to removal
            }
        }

        
        if (remainingChange == 0) {
            this.cash = tempCash; // Commit vault changes since change calculation succeeded
            this.customerDenominations.clear();
            this.totalCustomerCash = 0;
            return change;
        }else{
            change = null;
        }

        return change; // Could not make exact change
    }

    /**
     * Locates the internal array index for a given slot ID.
     *
     * Ensures the chosen slot is valid, has an item, and is currently in stock.
     *
     * @param slotIndex The user-facing slot ID
     * @return The internal array index, or -1 if invalid or empty
     */

    //returns the index of the slot with wanted item
    public int chooseItem(int slotIndex) {
        int retVal = -1;

        for (int i = 0; i < slots.length; i++) {
            if (slots[i].getSlot() == slotIndex && slots[i].getItem() != null && slots[i].getNumItems() > 0) {
                retVal = i;
            }
        }

        //System.out.println("RETVAL FOR CHOOSE ITEM IS: " + retVal);
        return retVal; //Returns index of itemSlot and checks if its empty, -1 if empty or not found
    }

    /**
     * Dispenses a standard item from a designated slot index.
     *
     * Checks funds, verifies change availability, commits cash, and destroys the physical instance.
     *
     * @param index The array index of the slot to dispense from
     * @return True if dispensation and payment were fully successful, false otherwise
     */

    //Returns true if dispense succesful
    public boolean dispenseItem(int index) {
        Item item = slots[index].getItem();
        boolean status = false;

        // Check for insufficient funds
        if (this.totalCustomerCash < item.getPrice()) {
            System.out.println("Insufficient funds for " + item.getName());
        }else{
            int changeNeeded = this.totalCustomerCash - item.getPrice();

            //Checks if vendo has enough chagne for transaction
            if (this.totalCash >= changeNeeded && changeNeeded >= 0) {
                
                System.out.println(item.getName() + " has been dispensed!");
                slots[index].dispense();

                // Move the customer's cash permanently into the machine's bank
                this.cash.addAll(this.customerDenominations);
                this.totalCash += item.getPrice();

                status = true;
            }else{
                
                System.out.println("Machine cannot provide exact change for this transaction.");
            }
        }
        return status;
    }

    /**
     * Cancels an active purchase and refunds the user's exact inserted cash.
     *
     * Clears the temporary customer vault.
     *
     * @return An ArrayList of the original denominations inserted by the user
     */

    //Cancels purchase and returns all of customer's cash
    public ArrayList<Integer> cancelPurchase() {
        ArrayList<Integer> refund = new ArrayList<>(this.customerDenominations);
        System.out.println("Transaction failed/cancelled. Returning your original denominations: " + refund);
        this.customerDenominations.clear();
        this.totalCustomerCash = 0;

        return refund;
    }


    /**
     * Manually adds a single denomination to the machine's internal vault.
     *
     * @param value The value of the bill or coin to add
     */

    //For replenishing denomination
    public void addDenomination(int value) {
        this.cash.add(value);
        this.totalCash += value;
    }

    /**
     * Adds stock to a specific item slot within the machine.
     *
     * Finds an existing slot with this item, or locates the first available empty slot.
     *
     * @param item The Item template to stock
     * @param quantity The amount of physical instances to add
     */

    //For stocking of items
    public void addItemStock(Item item, int quantity) {
        int index = -1;
        for (int i = 0; i < slots.length; i++) {
            if (slots[i].getItem() != null && item.equals(slots[i].getItem())) {
                index = i;
            }
        }

        if (index == -1) {
            for (int i = slots.length - 1; i >= 0; i--) {
                if (slots[i].getItem() == null) {
                    index = i;
                }
            }
        }

        if (index != -1) {
            slots[index].addItem(item, quantity);
            System.out.println(item.getName() + " has been restocked");
        } else {
            System.out.println("There are currently no empty slots in the vending machine");
        }
    }

    /**
     * Displays a text-based visual representation of the machine's inventory.
     *
     * Renders an ASCII grid representing the physical glass window and slots.
     */

    //For Display
    public void display() {
        System.out.println("\n=====================================================================================================");
        System.out.println("                                    VENDING MACHINE GLASS WINDOW                                     ");
        System.out.println("=====================================================================================================");

        int columns = 4;
        int totalRows = (int) Math.ceil((double) slots.length / columns);

        // Standardized inner width for each cell (23 characters per slot block)
        String horizontalDivider = "+-----------------------+-----------------------+-----------------------+-----------------------+";

        for (int row = 0; row < totalRows; row++) {
            // Print the top border of the shelf row
            System.out.println(horizontalDivider);

            StringBuilder nameLine   = new StringBuilder("|");
            StringBuilder priceLine  = new StringBuilder("|");
            StringBuilder calLine    = new StringBuilder("|");
            StringBuilder stockLine  = new StringBuilder("|");

            for (int col = 0; col < columns; col++) {
                int index = (row * columns) + col;

                if (index < slots.length) {
                    ItemSlot slot = slots[index];
                    // Using String.valueOf because your getSlot() currently returns an int
                    String slotId = String.valueOf(slot.getSlot()); 
                    
                    // Check if slot has an assigned item template
                    if (slot.getItem() != null) {
                        Item item = slot.getItem();
                        
                        if (slot.getNumItems() > 0) {
                            nameLine.append(String.format(" [%-2s] %-16s |", slotId, truncate(item.getName(), 16)));
                            priceLine.append(String.format(" Price: Php %-10d |", item.getPrice())); // Price is int
                            calLine.append(String.format(" Calories: %-11.0f |", item.getCalories()));
                            stockLine.append(String.format(" Stock: %-14d |", slot.getNumItems()));
                        } else {
                            nameLine.append(String.format(" [%-2s] %-16s |", slotId, truncate(item.getName(), 16)));
                            priceLine.append("                       |");
                            calLine.append("  --- OUT OF STOCK --- |");
                            stockLine.append(" Stock: 0              |");
                        }
                    } else {
                        // Slot exists but no item has been assigned to it yet by Maintenance
                        nameLine.append(String.format(" [%-2s] %-16s |", slotId, "EMPTY SLOT"));
                        priceLine.append("                       |");
                        calLine.append("     --- VACANT ---    |");
                        stockLine.append(" Stock: 0              |");
                    }
                } else {
                    // Blank panel for any odd slots exceeding array length to maintain grid shape
                    nameLine.append("                       |");
                    priceLine.append("                       |");
                    calLine.append("                       |");
                    stockLine.append("                       |");
                }
            }

            // Print the constructed row details
            System.out.println(nameLine);
            System.out.println(priceLine);
            System.out.println(calLine);
            System.out.println(stockLine);
        }
        // Print the final bottom border of the machine frame
        System.out.println(horizontalDivider);
        System.out.println("=====================================================================================================");
    }

    /**
     * Helper method to format long item strings.
     *
     * Ensures long item names don't break the ASCII layout spacing by slicing them.
     *
     * @param text The original string text
     * @param length The maximum allowed string length
     * @return The truncated string
     */
    
    private String truncate(String text, int length) {
        if (text != null && text.length() > length) {
            return text.substring(0, length - 2) + "..";
        }
        return text;
    }
}


