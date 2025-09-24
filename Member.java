    import java.util.ArrayList;
    import java.util.Iterator;
        public class Member {
            private String name; // Member's name
            private String id; // Member's unique ID
            private String pinNumber; // Member's PIN
            private Store store; // Store the member has entered
            private int money; // Amount of money the member has in pence
            private ArrayList<Item> basket; // Member's shopping basket
    // Constructor
    public Member(String newName, String newID, String newPinNumber) {
        this.name = newName;
        this.id = newID;
        this.pinNumber = newPinNumber;
        this.money = 500; // Default money in wallet
        this.store = null;
        this.basket = new ArrayList<>();
    }
    // Accessor and mutator methods
    public String getName() {
        return name;
    }
    public void setName(String newName) {
        this.name = newName;
    }
    public String getID() {
        return id;
    }
    public void setID(String newID) {
        this.id = newID;
    }
    public String getPinNumber() {
        return pinNumber;
    }
    public void setPinNumber(String newPinNumber) {
        this.pinNumber = newPinNumber;
    }
    public Store getStore() {
        return store;
    }
    public void setStore(Store newStore) {
        this.store = newStore;
    }
    public int getMoney() {
        return money;
    }
    public void setMoney(int newMoney) {
        this.money = newMoney;
    }
    public ArrayList<Item> getBasket() {
        return basket;
    }
    public void setBasket(ArrayList<Item> newBasket) {
        this.basket = newBasket;
    }
    // Add an item to the basket
    public void selectItem(Item newItem) {
        System.out.println(name + " has selected " + newItem);
        basket.add(newItem);
    }
    // Display basket contents
    public void showBasket() {
        System.out.println("Your basket contains " + basket.size() + " items:");
        for (Item item : basket) {
        System.out.println(item);
    }
    }
    // Calculate total cost of basket
    public int calculateCostOfBasket() {



    int totalCost = 0;
        for (Item item : basket) {
        totalCost += item.getPrice();
    }
    return totalCost;
    }
    // Remove an item by its position
    public void putItemBack(int itemIndex) {
        if (itemIndex >= 0 && itemIndex < basket.size()) {
        System.out.println("Removing " + basket.get(itemIndex) + " from basket.");
        basket.remove(itemIndex);
    } else {
        System.out.println("Error: Invalid item position.");
    }
}
    // Remove an item by its name
    public void putItemBack(String itemName) {
        Iterator<Item> iterator = basket.iterator();
        while (iterator.hasNext()) {
        Item item = iterator.next();
        if (item.getName().equalsIgnoreCase(itemName)) {
        System.out.println("Removing " + item + " from basket.");
        iterator.remove();
    return;
    }
    }
    System.out.println("Error: Item '" + itemName + "' not found in basket.");
}
    // Remove all items above a certain price
        public void putExpensiveItemsBack(int priceLimit) {
        basket.removeIf(item -> item.getPrice() >= priceLimit);
        System.out.println("Removed all items priced at or above " + priceLimit + "p from basket.");
    }
    // Checkout process
    public void goToCheckout(int payment) {
    if (basket.isEmpty()) {
        System.out.println("Error: No items in basket to checkout.");
    } else if (store == null) {
        System.out.println("Error: You are not in a store!");
    } else {
    store.checkout(payment, this);
        }
    }
    // Override toString() to display member's details
    @Override
        public String toString() {
            return name + " with ID " + id;
        }
    }