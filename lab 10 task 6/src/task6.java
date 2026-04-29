import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class task6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get the first three digits from the user
        System.out.print("Enter the first three digits of the bank account: ");
        String searchDigits = scanner.nextLine().trim();

        if (searchDigits.length() != 3 || !searchDigits.matches("\\d+")) {
            System.out.println("Error: Please enter exactly three digits.");
            return;
        }

        String url = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";

        try {
            System.out.println("Fetching data from NBP...");

            // 2. Load the content from the URL
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<java.util.stream.Stream<String>> response = client.send(request,
                    HttpResponse.BodyHandlers.ofLines());

            boolean found = false;

            // 3. Process the file line by line
            // The file is typically Tab-separated (\t)
            for (String line : (Iterable<String>) response.body()::iterator) {
                String[] columns = line.split("\\t+");

                // We need at least the bank code (index 0) and bank name (index 1)
                if (columns.length >= 2) {
                    String bankCode = columns[0].trim();
                    String bankName = columns[1].trim();

                    // 4. Match the input digits against the start of the bank number
                    if (bankCode.startsWith(searchDigits)) {
                        System.out.println("\n--- Match Found ---");
                        System.out.println("Abbreviated Bank Number: " + bankCode);
                        System.out.println("Name of the Bank: " + bankName);
                        found = true;
                        break; // Stop after the first match
                    }
                }
            }

            if (!found) {
                System.out.println("No bank found matching those digits.");
            }

        } catch (Exception e) {
            System.err.println("An error occurred while fetching data: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}