package skipLists;
import java.util.*;

public class Main {
	
	public static void main(String[] args) {
		  skipLists list = new skipLists();
	        Scanner sc = new Scanner(System.in);
	        int choice, value;

	        System.out.println("===== Skip List Implementation =====");

	        do {
	            System.out.println("\n1. Insert");
	            System.out.println("2. Search");
	            System.out.println("3. Delete");
	            System.out.println("4. Display");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter value to insert: ");
	                    value = sc.nextInt();
	                    list.insert(value);
	                    break;
	                case 2:
	                    System.out.print("Enter value to search: ");
	                    value = sc.nextInt();
	                    System.out.println(list.search(value) ? "✅ Found!" : "❌ Not Found!");
	                    break;
	                case 3:
	                    System.out.print("Enter value to delete: ");
	                    value = sc.nextInt();
	                    list.delete(value);
	                    break;
	                case 4:
	                    list.display();
	                    break;
	                case 5:
	                    System.out.println("👋 Exiting...");
	                    break;
	                default:
	                    System.out.println("Invalid choice. Try again!");
	            }
	        } while (choice != 5);
	        sc.close();
	    }
}
