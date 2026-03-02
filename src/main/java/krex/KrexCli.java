package krex;

import java.util.Scanner;

public class KrexCli {
    private final Krex krex;

    public KrexCli() {
        this.krex = new Krex();
    }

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