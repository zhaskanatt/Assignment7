public class RestaurantSystem {
    public static void main(String[] args) {
        Order order = new Order("ORD-001");
        order.addItem("Margherita Pizza");
        order.addItem("Caesar Salad");
        order.addItem("Lemonade");

        Kitchen kitchen = new Kitchen("Main Kitchen");
        Waiter waiter = new Waiter("Asa");
        CustomerNotification customer = new CustomerNotification("Dias Kim", "+77719851798");

        order.attach(kitchen);
        order.attach(waiter);
        order.attach(customer);

        System.out.println("Order Placed\n");
        order.setStatus("PENDING");

        System.out.println("\nOrder Prepared\n");
        order.setStatus("READY");

        System.out.println("\nOrder Delivered\n");
        order.setStatus("DELIVERED");

        System.out.println("\nUnsubscribing Customer");
        order.detach(customer);

        System.out.println("\nOrder Completed\n");
        order.setStatus("COMPLETED");
    }
}
