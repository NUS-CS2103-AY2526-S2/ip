package krex;

/**
 * Command-line interface for the Krex chatbot.
 * Reads user input from standard input and prints responses to standard output.
 * Used as a fallback when the JavaFX GUI is not available.
 */

import java.util.Scanner;

public class KrexCli {
    private final Krex krex;

    /**
     * Constructs a new KrexCli with a default Krex instance.
     */
    public KrexCli() {
        this.krex = new Krex();
    }

    /**
     * Starts the CLI read-eval-print loop.
     * Continuously reads user input, processes commands, and prints responses
     * until the user types "bye" or input is exhausted.
     */
    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Running in CLI mode. Type commands below (type 'bye' to exit).");

        while (true) {
            String input;
            try {
                input = sc.nextLine();
            } catch (Exception e) {
                break;
            }

            String response = krex.getResponse(input);
            System.out.println(response);

            if ("bye".equalsIgnoreCase(input.trim())) {
                break;
            }
        }
    }
}