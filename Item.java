    public class Item {
        private String name; // Name of the item
        private int price; // Price of the item in pence
    public Item(String newName, int newPrice) {
        this.name = newName;
    this.price = newPrice;
    }
    public String getName() {
        return name;
    }
    public void setName(String newName) {
        this.name = newName;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int newPrice) {
        this.price = newPrice;
    }
    // Get price as a formatted string
    public String getPriceString() {
        return convertPenceToString(this.price);
    }
    public String toString() {
        return name + " at " + getPriceString();
    }
    public String convertPenceToString(int amount) {
    if (amount < 100) {
        return amount + "p";
    } else {
        double pounds = (double) amount / 100;
    return String.format("£%.2f", pounds);
            }
        }
    }
