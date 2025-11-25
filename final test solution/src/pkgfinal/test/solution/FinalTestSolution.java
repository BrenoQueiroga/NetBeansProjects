/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkgfinal.test.solution;

/**
 *
 * @author breno
 */
public class FinalTestSolution {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // // read user input
        ArrayList<String> words = new ArrayList<>();  // // store the 20 valid words

        // =======================
        // STEP 1 – COLLECT 20 WORDS
        // =======================
        while (words.size() < 20) { // // loop until we have exactly 20 words
            System.out.print("Enter word " + (words.size() + 1) + ": ");
            String w = sc.nextLine().trim(); // // remove extra spaces

            if (w.contains(" ")) { // // reject input if it contains any spaces
                System.out.println("Error: Only ONE word allowed.");
                continue;
            }

            if (!w.matches("[a-zA-Z]+")) { // // reject numeric or symbol inputs
                System.out.println("Error: Only alphabetic characters allowed.");
                continue;
            }

            words.add(w); // // input is valid → add the word to the list
        }

        // =======================
        // STEP 2 – MENU LOOP
        // =======================
        while (true) {
            // // display menu each time
            System.out.println("\n==== MENU ====");
            System.out.println("1 – How many words BEGIN with 'CA'");
            System.out.println("2 – What word had the least characters?");
            System.out.println("3 – How many words CONTAIN 'X' or 'Z'?");
            System.out.println("4 – Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            // ===== OPTION 1 =====
            if (choice.equals("1")) {
                int count = 0;

                for (String w : words) {
                    // // compare first 2 letters ignoring case
                    if (w.length() >= 2 && w.substring(0, 2).equalsIgnoreCase("CA")) {
                        count++;
                    }
                }

                System.out.println("Words beginning with 'CA': " + count);
            }

            // ===== OPTION 2 =====
            else if (choice.equals("2")) {
                String shortest = words.get(0); // // start with the first word

                for (String w : words) {
                    if (w.length() < shortest.length()) { // // find smallest length
                        shortest = w;
                    }
                }

                System.out.println("Shortest word: " + shortest);
            }

            // ===== OPTION 3 =====
            else if (choice.equals("3")) {
                int count = 0;

                for (String w : words) {
                    // // check if word contains 'x' or 'z' in ANY case
                    if (w.toLowerCase().contains("x") || w.toLowerCase().contains("z")) {
                        count++;
                    }
                }

                System.out.println("Words containing X or Z: " + count);
            }

            // ===== OPTION 4 – EXIT =====
            else if (choice.equals("4")) {
                System.out.println("Exiting program. Goodbye!");
                break; // // end the loop → end program
            }

            // ===== INVALID OPTION =====
            else {
                System.out.println("Invalid option. Please choose 1–4.");
            }
        }

        sc.close(); // // good practice – close Scanner
    }
}
