public class Kitchen implements OrderObserver {
    private final String kitchenName;

    public Kitchen(String kitchenName) {
        this.kitchenName = kitchenName;
    }

    @Override
    public void update(Order order) {
        System.out.println("[" + kitchenName + "] Received order update:");
        System.out.println("  Order ID: " + order.getOrderId());
        System.out.println("  Status: " + order.getStatus());

        if ("PENDING".equals(order.getStatus())) {
            prepareOrder(order);
        } else if ("READY".equals(order.getStatus())) {
            System.out.println("  Order completed and ready for pickup");
        }
    }

    private void prepareOrder(Order order) {
        System.out.println("  Items to prepare: " + order.getItems());
        System.out.println("  Starting food preparation...\n");
    }
}
