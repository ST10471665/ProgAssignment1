
package programmingassignment1;

import java.util.Scanner;

public class MainMenu {
    
    public static void main(String[] args) {
        Series manager = new Series();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== TV Series Management =====");
            System.out.println("1. Capture New Series");
            System.out.println("2. Search Series");
            System.out.println("3. Update Series");
            System.out.println("4. Delete Series");
            System.out.println("5. View Series Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> manager.captureSeries();
                case 2 -> {
                    System.out.print("Enter Series ID to search: ");
                    String id = sc.nextLine();
                    ProgrammingAssignment1 result = manager.searchSeries(id);
                    if (result != null) System.out.println(result);
                    else System.out.println("❌ Series not found.");
                }
                case 3 -> manager.updateSeries();
                case 4 -> manager.deleteSeries();
                case 5 -> manager.seriesReport();
                case 6 -> manager.exitSeriesApplication();
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }
}

