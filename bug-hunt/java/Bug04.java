import java.util.ArrayList;
import java.util.List;

// BUG HUNT 04.
// Expected: once an Order is created, its items can never change.
public class Bug04 {
    static class Order {
        private final List<String> items;

        Order(List<String> items) {
            this.items = items;
        }

        List<String> getItems() {
            return items;
        }
    }

    public static void main(String[] args) {
        List<String> cart = new ArrayList<>(List.of("book", "pen"));
        Order order = new Order(cart);
        cart.add("laptop");
        order.getItems().remove("book");
        System.out.println(order.getItems());
    }
}
