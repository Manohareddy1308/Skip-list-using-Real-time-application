package RTA;

public class Node {
	int score;
    String name;
    Node right, down;

    Node(int score, String name, Node right, Node down) {
        this.score = score;
        this.name = name;
        this.right = right;
        this.down = down;
    }
}
