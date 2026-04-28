package RTA;
import java.util.*;

public class Main {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SkipList leaderboard = new SkipList();

        System.out.println("===== GAMING LEADERBOARD USING SKIP LIST =====");

        while (true) {
            System.out.println("\n1. Insert Player");
            System.out.println("2. Search Player");
            System.out.println("3. Delete Player");
            System.out.println("4. Display Leaderboard");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter player name: ");
                    String name = sc.next();
                    System.out.print("Enter score: ");
                    int score = sc.nextInt();
                    leaderboard.insert(score, name);
                    break;

                case 2:
                    System.out.print("Enter score to search: ");
                    leaderboard.search(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter score to delete: ");
                    leaderboard.delete(sc.nextInt());
                    break;

                case 4:
                    leaderboard.display();
                    break;

                case 5:
                    System.out.println("Exiting program. Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
