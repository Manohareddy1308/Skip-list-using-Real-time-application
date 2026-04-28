package RealTimeApplication;

public class Node {
	
	int score;      // Player's score (key)
    String player;    // Player's name (value)
    Node[] forward;   // Forward pointers for each level

    public Node(int score, String player, int level) {
        this.score = score;
        this.player = player;
        this.forward = new Node[level + 1];
    }
}
