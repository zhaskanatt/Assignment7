public class CustomerNotification implements OrderObserver {
    private final String customerName;
    private final String phoneNumber;

    public CustomerNotification(String customerName, String phoneNumber) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(Order order) {
        System.out.println("[Customer Notification] Sending SMS to " + phoneNumber);
        System.out.println("  Dear " + customerName + ",");
        System.out.println("  Your order " + order.getOrderId() + " is now: " + order.getStatus());

        if ("READY".equals(order.getStatus())) {
            System.out.println("  Your order is ready for pickup!");
        } else if ("DELIVERED".equals(order.getStatus())) {
            System.out.println("  Enjoy your meal!\n");
        } else {
            System.out.println();
        }
    }
}
