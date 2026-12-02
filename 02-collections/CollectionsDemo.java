import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

/**
 * Demonstrates core Java Collections Framework classes:
 * ArrayList, LinkedList, Stack, Queue, HashSet, and HashMap.
 */
public class CollectionsDemo {

    public static void main(String[] args) {
        demonstrateArrayList();
        demonstrateLinkedList();
        demonstrateStack();
        demonstrateQueue();
        demonstrateHashSet();
        demonstrateHashMap();
    }

    private static void demonstrateArrayList() {
        System.out.println("=== 1. ArrayList (Dynamic Resizable List) ===");
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("JavaScript");
        languages.add(1, "Kotlin"); // insert at index 1

        System.out.println("After adding : " + languages);
        System.out.println("Element at 2 : " + languages.get(2));

        languages.remove("Python");
        languages.remove(0);
        System.out.println("After removal: " + languages);
    }

    private static void demonstrateLinkedList() {
        System.out.println("\n=== 2. LinkedList (Doubly-Linked List) ===");
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Design API");
        tasks.addFirst("Setup Project");
        tasks.addLast("Write Tests");
        tasks.add("Deploy App");

        System.out.println("After adding : " + tasks);
        System.out.println("First task   : " + tasks.getFirst());
        System.out.println("Last task    : " + tasks.getLast());

        tasks.removeFirst();
        tasks.remove("Deploy App");
        System.out.println("After removal: " + tasks);
    }

    private static void demonstrateStack() {
        System.out.println("\n=== 3. Stack (LIFO - Last In, First Out) ===");
        Stack<Integer> history = new Stack<>();
        history.push(101);
        history.push(102);
        history.push(103);

        System.out.println("Stack items  : " + history);
        System.out.println("Top (peek)   : " + history.peek());

        int popped = history.pop();
        System.out.println("Popped item  : " + popped);
        System.out.println("After pop    : " + history);
    }

    private static void demonstrateQueue() {
        System.out.println("\n=== 4. Queue (FIFO - First In, First Out) ===");
        Queue<String> printQueue = new LinkedList<>();
        printQueue.offer("Document_A.pdf");
        printQueue.offer("Invoice_B.pdf");
        printQueue.offer("Report_C.pdf");

        System.out.println("Queue items  : " + printQueue);
        System.out.println("Head (peek)  : " + printQueue.peek());

        String served = printQueue.poll();
        System.out.println("Processed    : " + served);
        System.out.println("After poll   : " + printQueue);
    }

    private static void demonstrateHashSet() {
        System.out.println("\n=== 5. HashSet (Unique Values Only) ===");
        Set<String> tags = new HashSet<>();
        System.out.println("Add 'java'   : " + tags.add("java"));
        System.out.println("Add 'spring' : " + tags.add("spring"));
        System.out.println("Add 'rest'   : " + tags.add("rest"));
        System.out.println("Add 'java' again (duplicate): " + tags.add("java"));

        System.out.println("Unique tags  : " + tags);
        System.out.println("Contains 'spring'? " + tags.contains("spring"));

        tags.remove("rest");
        System.out.println("After removal: " + tags);
    }

    private static void demonstrateHashMap() {
        System.out.println("\n=== 6. HashMap (Key -> Value Mapping & Lookup) ===");
        Map<Integer, String> studentDirectory = new HashMap<>();
        studentDirectory.put(1001, "Bhushan");
        studentDirectory.put(1002, "Ananya");
        studentDirectory.put(1003, "Rohan");
        studentDirectory.put(1002, "Ananya Sharma"); // updates existing key

        System.out.println("All entries  : " + studentDirectory);
        System.out.println("Lookup 1001  : " + studentDirectory.get(1001));
        System.out.println("Lookup 9999  : " + studentDirectory.getOrDefault(9999, "Not Found"));

        studentDirectory.remove(1003);
        System.out.println("After removing 1003:");
        for (Map.Entry<Integer, String> entry : studentDirectory.entrySet()) {
            System.out.println("  ID " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
