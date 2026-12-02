import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

/**
 * Second Collections Framework program demonstrating generic collections
 * with multiple data types: Double, Integer, Character, and custom Product objects.
 */
public class CollectionsTypedDemo {

    static class Product {
        private final String sku;
        private final String name;
        private final double price;

        Product(String sku, String name, double price) {
            this.sku = sku;
            this.name = name;
            this.price = price;
        }

        public String getSku() {
            return sku;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Product other)) return false;
            return Objects.equals(sku, other.sku);
        }

        @Override
        public int hashCode() {
            return Objects.hash(sku);
        }

        @Override
        public String toString() {
            return String.format("%s (%s, $%.2f)", name, sku, price);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Typed Collections with Wrapper & Custom Types ===");

        // ArrayList<Double>
        List<Double> temperatures = new ArrayList<>(List.of(22.5, 24.0, 19.8, 26.3));
        temperatures.add(21.4);
        temperatures.remove(Double.valueOf(19.8));
        System.out.println("ArrayList<Double>     : " + temperatures);

        // LinkedList<Integer>
        LinkedList<Integer> scores = new LinkedList<>();
        scores.add(85);
        scores.addFirst(92);
        scores.addLast(78);
        scores.removeLast();
        System.out.println("LinkedList<Integer>   : " + scores);

        // Stack<Character>
        Stack<Character> brackets = new Stack<>();
        brackets.push('{');
        brackets.push('[');
        brackets.push('(');
        System.out.println("Stack<Character> peek : " + brackets.peek());
        brackets.pop();
        System.out.println("Stack<Character> rest : " + brackets);

        // Queue<Product> using ArrayDeque
        Queue<Product> checkoutQueue = new ArrayDeque<>();
        Product laptop = new Product("SKU-101", "Laptop", 999.99);
        Product mouse = new Product("SKU-102", "Mouse", 25.50);
        Product keyboard = new Product("SKU-103", "Keyboard", 75.00);
        checkoutQueue.offer(laptop);
        checkoutQueue.offer(mouse);
        checkoutQueue.offer(keyboard);
        System.out.println("Queue<Product> next   : " + checkoutQueue.poll());
        System.out.println("Queue<Product> left   : " + checkoutQueue);

        // HashSet<Product> deduplicated by SKU
        Set<Product> catalog = new HashSet<>();
        catalog.add(laptop);
        catalog.add(mouse);
        catalog.add(new Product("SKU-101", "Laptop Duplicate", 999.99)); // ignored due to equals/hashCode
        System.out.println("HashSet<Product> size : " + catalog.size() + " -> " + catalog);

        // HashMap<String, Product> for SKU lookup
        Map<String, Product> inventoryBySku = new HashMap<>();
        inventoryBySku.put(laptop.getSku(), laptop);
        inventoryBySku.put(mouse.getSku(), mouse);
        inventoryBySku.put(keyboard.getSku(), keyboard);

        Product found = inventoryBySku.get("SKU-102");
        System.out.println("HashMap lookup SKU-102: " + found);
        inventoryBySku.remove("SKU-103");
        System.out.println("HashMap keys remaining: " + inventoryBySku.keySet());
    }
}
