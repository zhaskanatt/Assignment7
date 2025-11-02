import java.util.ArrayList;
import java.util.List;

public class Order implements OrderSubject {
    private final String orderId;
    private String status;
    private final List<String> items;
    private final List<OrderObserver> observers;

    public Order(String orderId) {
        this.orderId = orderId;
        this.status = "PENDING";
        this.items = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public void addItem(String item) {
        items.add(item);
    }

    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }

    public String getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public List<String> getItems() {
        return new ArrayList<>(items);
    }

    @Override
    public void attach(OrderObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }
}
