public class Waiter implements OrderObserver {
    private final String waiterName;

    public Waiter(String waiterName) {
        this.waiterName = waiterName;
    }

    @Override
    public void update(Order order) {
        System.out.println("[Waiter: " + waiterName + "] Order notification:");
        System.out.println("  Order ID: " + order.getOrderId());
        System.out.println("  Status: " + order.getStatus());

        if ("READY".equals(order.getStatus())) {
            deliverOrder(order);
        } else if ("DELIVERED".equals(order.getStatus())) {
            System.out.println("  Order delivered to customer\n");
        }
    }

    private void deliverOrder(Order order) {
        System.out.println("  Picking up order for delivery...\n");
    }
}
