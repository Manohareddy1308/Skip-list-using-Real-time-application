package RealTimeApplication;
import java.util.*;

public class SkipList {
	
	private static final int MAX_LEVEL = 4; // Maximum height
    private Node head;
    private int level;
    private Random random;

    public SkipList() {
        this.level = 0;
        this.head = new Node(Integer.MIN_VALUE, "HEAD", MAX_LEVEL);
        this.random = new Random();
    }

    // Generate random level (coin flip logic)
    private int randomLevel() {
        int lvl = 0;
        while (random.nextDouble() < 0.5 && lvl < MAX_LEVEL) {
            lvl++;
        }
        return lvl;
    }

    // SEARCH Operation - O(log n)
    public String search(int score) {
        Node current = head;

        // Start from top level, move right then down
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null &&
                   current.forward[i].score < score) {
                current = current.forward[i];
            }
        }

        current = current.forward[0];

        if (current != null && current.score == score) {
            return current.player;
        }
        return null;
    }

    // INSERT Operation - O(log n)
    public void insert(int score, String player) {
        Node[] update = new Node[MAX_LEVEL + 1];
        Node current = head;

        // Find position to insert
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null &&
                   current.forward[i].score < score) {
                current = current.forward[i];
            }
            update[i] = current;
        }

        // Generate random level
        int newLevel = randomLevel();

        if (newLevel > level) {
            for (int i = level + 1; i <= newLevel; i++) {
                update[i] = head;
            }
            level = newLevel;
        }

        // Create and insert new node
        Node newNode = new Node(score, player, newLevel);
        for (int i = 0; i <= newLevel; i++) {
            newNode.forward[i] = update[i].forward[i];
            update[i].forward[i] = newNode;
        }
    }

    // DELETE Operation - O(log n)
    public boolean delete(int score) {
        Node[] update = new Node[MAX_LEVEL + 1];
        Node current = head;

        // Find node to delete
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null &&
                   current.forward[i].score < score) {
                current = current.forward[i];
            }
            update[i] = current;
        }

        current = current.forward[0];

        if (current != null && current.score == score) {
            // Remove from all levels
            for (int i = 0; i <= level; i++) {
                if (update[i].forward[i] != current) break;
                update[i].forward[i] = current.forward[i];
            }

            // Update list level
            while (level > 0 && head.forward[level] == null) {
                level--;
            }
            return true;
        }
        return false;
    }

    // Display skip list structure
    public void display() {
        System.out.println("\n===== Skip List Structure =====");
        for (int i = level; i >= 0; i--) {
            System.out.print("Level " + i + ": HEAD");
            Node node = head.forward[i];
            while (node != null) {
                System.out.print(" -> " + node.score);
                node = node.forward[i];
            }
            System.out.println(" -> NULL");
        }
        System.out.println("===============================");
    }

    // Get all elements in sorted order
    public void printAll() {
        Node current = head.forward[0];
        System.out.println("\n===== Leaderboard (Sorted by Score) =====");
        int rank = 1;
        if (current == null) {
            System.out.println("The leaderboard is empty.");
        } else {
            while (current != null) {
                System.out.printf("#%d - %s: %d points\n",
                        rank++, current.player, current.score);
                current = current.forward[0];
            }
        }
        System.out.println("=========================================");
    }
}
