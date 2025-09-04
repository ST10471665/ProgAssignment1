package programmingassignment1;

import java.util.ArrayList;
import java.util.Scanner;

    /*
        References:
        - Smith, J. (2024) W3Schools https://www.w3schools.com/. (Accessed: 29 August 2025)
        - OpenAI. (2025) Chatgpt response to how to do if, else and catch in netbeans java. 
        Available at:https://chatgpt.com/c/68b7f997-38f0-8324-8995-ca3af0dbf82f
        (Accessed: 3 September 2025).
        - Dev.java: The Destination for Java Developers (2025) Learn Java Available at:https://dev.java/learn/
        (Accessed: 30 August 2025)
    */

    /**
        * The Series class manages a collection of TV series objects. It provides
        * a user-friendly interface for common tasks like adding, searching,
        * updating, deleting, and reporting on TV series data. This class
        * handles user input validation and provides feedback messages.
    */
    
    public class Series {
        // A list to store all the TV series objects.
        ArrayList<ProgrammingAssignment1> seriesList = new ArrayList<>();
        // A scanner to read input from the user.
        private Scanner sc = new Scanner(System.in);

    /**
        * This method handles the input and validation for the age restriction.
        * It repeatedly prompts the user until a valid number between 2 and 18 is entered.
        * @return The validated age as an integer.
    */

        private int validateAgeInput() {
            int age;
            while (true) {
                System.out.print("Enter Age Restriction (2-18): ");
            try {
                age = Integer.parseInt(sc.nextLine());
        // Checks if the age is valid using a separate method.
            if (isValidAge(age)) {
           return age;
            } else {
                System.out.println("❌ Invalid age, must be between 2 and 18.");
        }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Numbers only.");
        }
    }
}

    /**
        * A simple helper method to check if an age is within the required range.
        * @param age The age to be validated.
        * @return true if the age is between 2 and 18 (inclusive), false otherwise.
    */

        public boolean isValidAge(int age) {
            return age >= 2 && age <= 18;
}

    // 1. Capture a new series
    /**
        * Prompts the user for all the details of a new series (ID, name, age restriction,
        * and number of episodes) and adds it to the list.
    */
        public void captureSeries() {
            System.out.print("Enter Series ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Series Name: ");
            String name = sc.nextLine();

        int age = validateAgeInput();

            System.out.print("Enter Number of Episodes: ");
        int episodes = Integer.parseInt(sc.nextLine());

    // Creates a new series object and adds it to the seriesList.
        seriesList.add(new ProgrammingAssignment1(id, name, age, episodes));
        System.out.println("✅ Series successfully saved.");
}

    // 2. Search for a series
    /**
        * Searches for a series by its unique ID.
        * @param id The ID to search for.
        * @return The found Series object or null if it's not in the list.
    */

        public ProgrammingAssignment1 searchSeries(String id) {
            for (ProgrammingAssignment1 s : seriesList) {
            if (s.seriesId.equals(id)) return s;
    }
            return null;
    }

    // 3. Update an existing series
    /**
        * Prompts the user for a series ID to find and then allows them to update its
        * name, age restriction, and number of episodes.
    */
    
        public void updateSeries() {
            System.out.print("Enter Series ID to update: ");
            String id = sc.nextLine();
                ProgrammingAssignment1 s = searchSeries(id);
            if (s == null) {
                System.out.println("❌ Series not found.");
          return;
    }

            System.out.print("Enter New Name: ");
            s.seriesName = sc.nextLine();

            s.seriesAge = validateAgeInput();

            System.out.print("Enter New Number of Episodes: ");
            s.seriesNumberOfEpisodes = Integer.parseInt(sc.nextLine());

            System.out.println("✅ Series successfully updated.");
    }

    // 4. Delete a series
    /**
        * Finds a series by ID and prompts the user for confirmation before removing it
        * from the list.
    */
    
        public void deleteSeries() {
            System.out.print("Enter Series ID to delete: ");
            String id = sc.nextLine();
            ProgrammingAssignment1 s = searchSeries(id);
                if (s == null) {
                    System.out.println("❌ Series not found.");
                return;
    }
            System.out.print("Are you sure you want to delete this series? (Y/N): ");
            String confirm = sc.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    seriesList.remove(s);
                    System.out.println("✅ Series deleted.");
                } else {
                    System.out.println("❌ Deletion cancelled.");
        }
    }

    // 5. Generate a report
    /**
        * Prints a formatted report of all the series currently stored in the list.
    */
        
        public void seriesReport() {
            System.out.println("📺 TV Series Report");
                if (seriesList.isEmpty()) {
            System.out.println("No series found.");
                } else {
            for (ProgrammingAssignment1 s : seriesList) {
            System.out.println("------------------------");
            System.out.println(s);
        }
    }
}

    // 6. Exit the application
    /**
        * Gracefully terminates the application.
    */

        public void exitSeriesApplication() {
            System.out.println("Exiting application... Goodbye!");
            System.exit(0);
    }
}