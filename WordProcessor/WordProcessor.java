import java.util.ArrayList;
import java.util.Scanner;

public class WordProcessor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<>();
        System.out.println("=== Word Collector ===");

        // Step 1: Collect exactly 20 valid words
        while (words.size() < 20) {
            System.out.print("Enter word " + (words.size() + 1) + ": ");
            String word = input.nextLine().trim();

            // Validation: must be a single non-numeric word
            if (word.contains(" ")) {
                System.out.println("Error: Please enter only ONE word without spaces.");
                continue;
            }
            if (word.isEmpty()) {
                System.out.println("Error: Word cannot be empty.");
                continue;
            }
            if (word.matches(".*\\d.*")) {
                System.out.println("Error: Word cannot contain numbers.");
                continue;
            }

            // Valid input
            words.add(word);
        }

        // Step 2: Menu loop
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. How many words BEGIN with 'CA'");
            System.out.println("2. What word had the least characters?");
            System.out.println("3. How many words CONTAIN 'X' or 'Z'");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    int countCA = 0;
                    for (String w : words) {
                        if (w.toLowerCase().startsWith("ca")) {
                            countCA++;
                        }
                    }
                    System.out.println("→ Number of words beginning with 'CA': " + countCA);
                    break;

                case "2":
                    String shortest = words.get(0);
                    for (String w : words) {
                        if (w.length() < shortest.length()) {
                            shortest = w;
                        }
                    }
                    System.out.println("→ The shortest word is: " + shortest + " (" + shortest.length() + " characters)");
                    break;

                case "3":
                    int countXZ = 0;
                    for (String w : words) {
                        String lower = w.toLowerCase();
                        if (lower.contains("x") || lower.contains("z")) {
                            countXZ++;
                        }
                    }
                    System.out.println("→ Number of words containing 'X' or 'Z': " + countXZ);
                    break;

                case "4":
                    System.out.println("Exiting program... Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Error: Invalid option! Please choose between 1 and 4.");
                    break;
            }
        }
    }
}
