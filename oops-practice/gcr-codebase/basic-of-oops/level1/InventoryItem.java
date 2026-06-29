public class InventoryItem {
    int itemCode;
    String itemName;
    double price;

    public InventoryItem(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    public void displayItemDetails() {
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
    }

    public double calculateTotalCost(int quantity) {
        return price * quantity;
    }

    public static void main(String[] args) {
        InventoryItem item = new InventoryItem(2001, "Notebook", 45.5);
        item.displayItemDetails();
        System.out.println("Total Cost for 4: " + item.calculateTotalCost(4));
    }
}