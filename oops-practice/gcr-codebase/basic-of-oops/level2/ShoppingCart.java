public class ShoppingCart {
    String itemName;
    double price;
    int quantity;

    public ShoppingCart(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public void addItem(int count) {
        if (count > 0) {
            quantity += count;
        }
    }

    public void removeItem(int count) {
        if (count > 0 && count <= quantity) {
            quantity -= count;
        }
    }

    public double displayTotalCost() {
        return price * quantity;
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart("Book", 120, 2);
        cart.addItem(1);
        cart.removeItem(1);
        System.out.println("Item Name: " + cart.itemName);
        System.out.println("Quantity: " + cart.quantity);
        System.out.println("Total Cost: " + cart.displayTotalCost());
    }
}