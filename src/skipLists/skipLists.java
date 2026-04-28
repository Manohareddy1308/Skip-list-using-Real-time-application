package skipLists;
import java.util.*;

public class skipLists {
	
	private static final int MAX_LEVEL = 4;
    private final SkipListNode head = new SkipListNode(-1, MAX_LEVEL);
    private final Random random = new Random();

    private int randomLevel() {
        int level = 0;
        while (random.nextBoolean() && level < MAX_LEVEL)
            level++;
        return level;
    }

    
    // Insert operation
    // Time Complexity: O(log n)
    public void insert(int value) {
        SkipListNode[] update = new SkipListNode[MAX_LEVEL + 1];
        SkipListNode current = head;

        for (int i = MAX_LEVEL; i >= 0; i--) {
            while (current.next[i] != null && current.next[i].value < value)
                current = current.next[i];
            update[i] = current;
        }

        int level = randomLevel();
        SkipListNode newNode = new SkipListNode(value, level);

        for (int i = 0; i <= level; i++) {
            newNode.next[i] = update[i].next[i];
            update[i].next[i] = newNode;
        }

        System.out.println("✅ Inserted: " + value);
    }
    

    // Search operation
    // Time Complexity: O(log n)
    public boolean search(int value) {
        SkipListNode current = head;
        for (int i = MAX_LEVEL; i >= 0; i--) {
            while (current.next[i] != null && current.next[i].value < value)
                current = current.next[i];
        }
        current = current.next[0];
        return current != null && current.value == value;
    }

    
    // Delete operation
    // Time Complexity: O(log n)
    public void delete(int value) {
        SkipListNode[] update = new SkipListNode[MAX_LEVEL + 1];
        SkipListNode current = head;

        for (int i = MAX_LEVEL; i >= 0; i--) {
            while (current.next[i] != null && current.next[i].value < value)
                current = current.next[i];
            update[i] = current;
        }

        current = current.next[0];

        if (current != null && current.value == value) {
            for (int i = 0; i <= MAX_LEVEL; i++) {
                if (update[i].next[i] != current)
                    break;
                update[i].next[i] = current.next[i];
            }
            System.out.println("🗑️ Deleted: " + value);
        } else {
            System.out.println("⚠️ Value not found: " + value);
        }
    }

    // Display Skip List (for visual understanding)
    public void display() {
        System.out.println("\n📘 Current Skip List Levels:");
        for (int i = MAX_LEVEL; i >= 0; i--) {
            SkipListNode node = head.next[i];
            System.out.print("Level " + i + ": ");
            while (node != null) {
                System.out.print(node.value + " ");
                node = node.next[i];
            }
            System.out.println();
        }
        System.out.println();
    }
}