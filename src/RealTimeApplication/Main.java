package RealTimeApplication;
import java.util.*;

public class Main {
	
public static void main(String[] args) {
        
	SkipList leaderboard = new SkipList();
    Scanner scanner = new Scanner(System.in);

    System.out.println("\n=============================================");
    System.out.println("    SKIP LIST - GAMING LEADERBOARD SYSTEM");
    System.out.println("=============================================");

    while (true) {
        System.out.println("\nChoose an option:");
        System.out.println("1. Insert a player");
        System.out.println("2. Search for a player by score");
        System.out.println("3. Delete a player by score");
        System.out.println("4. Display the full leaderboard");
        System.out.println("5. Display the Skip List structure");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter player's name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter player's score: ");
                    int score = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    leaderboard.insert(score, name);
                    System.out.println("✓ Player '" + name + "' with score " + score + " inserted.");
                    break;

                case 2:
                    System.out.print("Enter the score to search for: ");
                    int searchScore = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    String foundPlayer = leaderboard.search(searchScore);
                    if (foundPlayer != null) {
                        System.out.println("✓ Found: Player '" + foundPlayer + "' has score " + searchScore);
                    } else {
                        System.out.println("✗ No player found with score " + searchScore);
                    }
                    break;

                case 3:
                    System.out.print("Enter the score of the player to delete: ");
                    int deleteScore = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    if (leaderboard.delete(deleteScore)) {
                        System.out.println("✓ Player with score " + deleteScore + " deleted successfully.");
                    } else {
                        System.out.println("✗ Could not find a player with score " + deleteScore + " to delete.");
                    }
                    break;

                case 4:
                    leaderboard.printAll();
                    break;

                case 5:
                    leaderboard.display();
                    break;

                case 6:
                    System.out.println("Exiting the leaderboard system. Goodbye! 👋");
                    scanner.close();
                    return; // or System.exit(0);

                default:
                    System.out.println("✗ Invalid choice. Please enter a number between 1 and 6.");
                    break;
            }
        } catch (InputMismatchException e) {
            System.out.println("✗ Invalid input. Please enter a valid number for your choice.");
            scanner.nextLine(); // Clear the invalid input from the scanner
        }
    }
}
}
