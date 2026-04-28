package RTA;
import java.util.*;

public class SkipList {
	private Node head;
    private Random rand;

    public SkipList() {
        head = new Node(Integer.MIN_VALUE, "", null, null);
        rand = new Random();
    }

    // Random level generator (50% chance)
    private boolean coinFlip() {
        return rand.nextBoolean();
    }

    // Insert player
    public void insert(int score, String name) {
        Stack<Node> stack = new Stack<>();
        Node curr = head;

        while (curr != null) {
            while (curr.right != null && curr.right.score < score)
                curr = curr.right;
            stack.push(curr);
            curr = curr.down;
        }

        Node downNode = null;
        boolean insertUp = true;

        while (insertUp && !stack.isEmpty()) {
            Node prev = stack.pop();
            prev.right = new Node(score, name, prev.right, downNode);
            downNode = prev.right;
            insertUp = coinFlip();
        }

        // Create new top level if needed
        if (insertUp) {
            head = new Node(Integer.MIN_VALUE, "", new Node(score, name, null, downNode), head);
        }

        System.out.println("✓ Inserted " + name + " with score " + score);
    }

    // Search player by score
    public void search(int score) {
        Node curr = head;
        while (curr != null) {
            while (curr.right != null && curr.right.score < score)
                curr = curr.right;
            if (curr.right != null && curr.right.score == score) {
                System.out.println("✓ Found player: " + curr.right.name + " with score " + score);
                return;
            }
            curr = curr.down;
        }
        System.out.println("✗ Player with score " + score + " not found!");
    }

    // Delete player by score
    public void delete(int score) {
        Node curr = head;
        boolean found = false;

        while (curr != null) {
            while (curr.right != null && curr.right.score < score)
                curr = curr.right;
            if (curr.right != null && curr.right.score == score) {
                curr.right = curr.right.right;
                found = true;
            }
            curr = curr.down;
        }

        if (found)
            System.out.println("✓ Deleted player with score " + score);
        else
            System.out.println("✗ Player not found for deletion!");
    }

    // Display leaderboard
    public void display() {
        System.out.println("\n--- Current Leaderboard ---");
        Node curr = head;
        while (curr.down != null)
            curr = curr.down;

        curr = curr.right;
        int rank = 1;
        while (curr != null) {
            System.out.println(rank + ". " + curr.name + " - " + curr.score);
            curr = curr.right;
            rank++;
        }
        System.out.println("---------------------------\n");
    }

}
