public class OrderManagement {
    static class Order {
        protected final String orderId;
        protected final String orderDate;

        Order(String orderId, String orderDate) {
            this.orderId = orderId;
            this.orderDate = orderDate;
        }

        public String getOrderStatus() {
            return "Placed";
        }

        public void displayOrderDetails() {
            System.out.println("Order ID: " + orderId);
            System.out.println("Order Date: " + orderDate);
            System.out.println("Status: " + getOrderStatus());
        }
    }

    static class ShippedOrder extends Order {
        protected final String trackingNumber;

        ShippedOrder(String orderId, String orderDate, String trackingNumber) {
            super(orderId, orderDate);
            this.trackingNumber = trackingNumber;
        }

        @Override
        public String getOrderStatus() {
            return "Shipped";
        }

        @Override
        public void displayOrderDetails() {
            super.displayOrderDetails();
            System.out.println("Tracking Number: " + trackingNumber);
        }
    }

    static class DeliveredOrder extends ShippedOrder {
        private final String deliveryDate;

        DeliveredOrder(String orderId, String orderDate, String trackingNumber, String deliveryDate) {
            super(orderId, orderDate, trackingNumber);
            this.deliveryDate = deliveryDate;
        }

        @Override
        public String getOrderStatus() {
            return "Delivered";
        }

        @Override
        public void displayOrderDetails() {
            super.displayOrderDetails();
            System.out.println("Delivery Date: " + deliveryDate);
        }
    }

    public static void main(String[] args) {
        Order placedOrder = new Order("ORD1001", "2026-07-10");
        ShippedOrder shippedOrder = new ShippedOrder("ORD1002", "2026-07-11", "TRK778899");
        DeliveredOrder deliveredOrder = new DeliveredOrder("ORD1003", "2026-07-12", "TRK889900", "2026-07-13");

        placedOrder.displayOrderDetails();
        System.out.println();
        shippedOrder.displayOrderDetails();
        System.out.println();
        deliveredOrder.displayOrderDetails();
    }
}