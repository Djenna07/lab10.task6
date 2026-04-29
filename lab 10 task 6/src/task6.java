import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;

public class task6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Get input from user
        System.out.print("Enter the first three digits of the bank account: ");
        String searchDigits = scanner.nextLine().trim();

        // Validate input
        if (searchDigits.length() != 3 || !searchDigits.matches("\\d{3}")) {
            System.out.println("Error: Please enter exactly three digits.");
            scanner.close();
            return;
        }

        String urlString = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";

        // 2. Read data using Java IO
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new URL(urlString).openStream()))) {

            String line;
            boolean found = false;

            // 3. Read file line by line
            while ((line = reader.readLine()) != null) {

                String[] columns = line.split("\\t+");

                if (columns.length >= 2) {
                    String bankCode = columns[0].trim();
                    String bankName = columns[1].trim();

                    // 4. Check if it matches input
                    if (bankCode.startsWith(searchDigits)) {
                        System.out.println("\n--- Match Found ---");
                        System.out.println("Abbreviated Bank Number: " + bankCode);
                        System.out.println("Name of the Bank: " + bankName);
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                System.out.println("No bank found matching those digits.");
            }

        } catch (Exception e) {
            System.out.println("Error while reading data: " + e.getMessage());
        }

        scanner.close();
    }
}
