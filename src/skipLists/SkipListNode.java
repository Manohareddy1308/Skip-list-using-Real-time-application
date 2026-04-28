package skipLists;

public class SkipListNode {
	
	int value;
    SkipListNode[] next;

    SkipListNode(int value, int level) {
        this.value = value;
        next = new SkipListNode[level + 1];
    }
}