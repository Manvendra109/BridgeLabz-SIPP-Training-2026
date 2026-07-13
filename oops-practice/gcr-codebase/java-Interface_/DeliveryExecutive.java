interface FoodDelivery {
    void deliverFood(String customerName);

    default void trackOrder() {
        System.out.println("Food order tracking is active.");
    }

    static String generateDeliveryCode() {
        return "FD-2026-001";
    }
}

interface GroceryDelivery {
    void deliverGroceries(String customerName);

    default void trackOrder() {
        System.out.println("Grocery order tracking is active.");
    }
}

public class DeliveryExecutive implements FoodDelivery, GroceryDelivery {

    @Override
    public void deliverFood(String customerName) {
        System.out.println("Delivering food to " + customerName + ".");
    }

    @Override
    public void deliverGroceries(String customerName) {
        System.out.println("Delivering groceries to " + customerName + ".");
    }

    @Override
    public void trackOrder() {
        FoodDelivery.super.trackOrder();
        GroceryDelivery.super.trackOrder();
        System.out.println("DeliveryExecutive tracks both food and grocery orders.");
    }

    public static void main(String[] args) {
        String[] customerNames = {"Meera", "Arjun", "Kabir"};
        DeliveryExecutive deliveryExecutive = new DeliveryExecutive();

        System.out.println("Sample delivery code: " + FoodDelivery.generateDeliveryCode());
        deliveryExecutive.trackOrder();

        for (String customerName : customerNames) {
            deliveryExecutive.deliverFood(customerName);
            deliveryExecutive.deliverGroceries(customerName);
        }
    }
}