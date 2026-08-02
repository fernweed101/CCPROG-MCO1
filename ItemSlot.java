import java.util.ArrayList;

/**
 * Represents a physical slot in the vending machine.
 * 
 * Manages an inventory of identical Item instances and tracks capacity.
 */

public class ItemSlot {
    private int slotId;
    private Item item;
    private ArrayList<Item> items;
    private int initalNum;
    private int slotCapacity;
    private boolean initial;


    /**
     * Initializes an empty item slot with a defined capacity.
     *
     * Sets the default capacity to at least 10 if a lower value is provided.
     *
     * @param slotId The physical index or ID of this slot
     * @param slotCapacity The maximum number of items this slot can hold
     */

    public ItemSlot(int slotId, int slotCapacity) {
        initial = true;
        this.item = null;
        this.slotId = slotId;
        this.initalNum = 0;
        this.items = new ArrayList<Item>();
        if (slotCapacity < 10) {
            this.slotCapacity = 10;
        }else{
            this.slotCapacity = slotCapacity;
        }
    }

    /**
     * Retrieves the ID of this slot.
     *
     * @return The integer ID representing the slot's location
     */

    public int getSlot() {
        return this.slotId;
    }

    /**
     * Retrieves the template item assigned to this slot.
     *
     * @return The Item object that this slot is configured to hold
     */

    public Item getItem() {
        return this.item;
    }

    /**
     * Retrieves the current physical stock in the slot.
     *
     * @return The integer count of remaining item instances
     */

    public int getNumItems() {
        return this.items.size();
    }

    /**
     * Retrieves the initial starting inventory of this slot.
     *
     * @return The integer count of items at the start of the simulation
     */

    public int getInitialNum() {
        return this.initalNum;
    }

    /**
     * Retrieves the maximum capacity of this slot.
     *
     * @return The integer capacity limit
     */

    public int getSlotCapacity() { 
        return this.slotCapacity;
    }

    /**
     * Sets the template item for this slot.
     *
     * @param item The Item template to assign
     */

    public void setItem(Item item){
        this.item = item;
    }

    /**
     * Restocks the slot with physical item instances.
     *
     * Adds exact duplicates of the provided item up to the slot's capacity limit.
     *
     * @param newItem The Item template being stocked
     * @param quantity The requested number of items to add
     * @return True if the exact requested quantity was added, false if it hit capacity or failed
     */

    public boolean addItem(Item newItem, int quantity) {
        if (initial) {
            this.item = newItem;
            initial = false;
            this.initalNum = Math.min(quantity, slotCapacity);
        }

        if (quantity <= 0) {
            return false;
        }

        int spaceLeft = this.slotCapacity - this.items.size();
        int toAdd = Math.min(quantity, spaceLeft);

        for (int i = 0; i < toAdd; i++) {
            this.items.add(newItem);
        }

        return toAdd == quantity;
    }

    /**
     * Physically removes and returns an item from the slot.
     *
     * Simulates object destruction by popping an instance from the internal array list.
     *
     * @return The dispensed Item instance, or null if empty
     */
    
    public Item dispense() {
        if (!this.items.isEmpty()) {
            return this.items.remove(0);
        }
        return null;
    }
}