/**
 * Handles all administrative and maintenance tasks for the vending machine.
 */
public class Maintenance{
    /**
     * Restocks a specific item into the vending machine.
     *
     * Calls the machine's internal method to physically add item instances to an appropriate slot.
     *
     * @param vendo The target RegularVendo or SpecialVendingMachine instance
     * @param item The Item template to stock
     * @param quantity The amount of items to insert
     */

    public void stockItem(RegularVendo vendo, Item item, int quantity){
        vendo.addItemStock(item, quantity);
    }

    /**
     * Updates the price of an existing item template.
     *
     * Rejects updates if the provided price is a negative value.
     *
     * @param item The Item template to modify
     * @param price The new price to apply
     */

    public void setItemPrice(Item item, int price){
        if(price > 0){
            item.setPrice(price);
        }else{
            System.out.println("Price cannot be a negative value");
        }
    }

    /**
     * Collects all accumulated earnings from the machine's vault.
     *
     * Resets the machine's total tracked cash back to zero.
     *
     * @param vendo The target vending machine to collect from
     */

    public void collectPayment(RegularVendo vendo){
        //totalCash += vendo.getTotalCash();
        System.out.println("Total of P" + vendo.getTotalCash() + " was Collected");
        vendo.setTotalCash(0);
    }

    /**
     * Prints a comprehensive sales summary of the vending machine.
     *
     * Compares initial stock to current stock to calculate items sold per slot.
     *
     * @param vendo The target vending machine to audit
     */

    public void printSummary(RegularVendo vendo){
        System.out.println("=====================================================================================================");
        System.out.println("Summary of Transactions");
        System.out.println("Item: Initial, Current, Sold");
        int itemsSold = 0;

        for(ItemSlot slot : vendo.getItemSlots()){
            int numSold = slot.getInitialNum() - slot.getNumItems();
            itemsSold += numSold;
            if(slot.getItem() != null){
                System.out.println(slot.getItem().getName() + ": " + slot.getInitialNum() + ", " +  slot.getNumItems() + ", " +  numSold);
            }
        }

        System.out.println("Total Items Sold: " + itemsSold);
    }

    /**
     * Replenishes a specific currency denomination in the machine's vault.
     *
     * Rejects invalid denominations that are not recognized by the system.
     *
     * @param vendo The target vending machine to reload
     * @param value The face value of the denomination (e.g., 20, 50, 100)
     * @param quantity The number of coins/bills to add
     */

    public void replenishDenomination(RegularVendo vendo, int value, int quantity){
        if(quantity > 0){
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
                    for(int i = 0; i < quantity; i++){
                        vendo.addDenomination(value);
                    }
                    System.out.println("Added "+ quantity +" Php" + value + " to vendo denominations");
                    break;    
                default:
                    System.out.println("This vending machine does not use Php" + value);
                    break;
            }
        }else{
            System.out.println("Invalid Input");
        }
    }
}