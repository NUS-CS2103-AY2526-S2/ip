package krex;

/**
 * Application entry point for the Krex chatbot.
 * Attempts to launch the JavaFX GUI; falls back to the CLI if the
 * graphical environment is unavailable.
 */
public class Launcher {

    /**
     * Starts the Krex application.
     * If the system is headless or JavaFX fails to start, the CLI mode is used instead.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        // If environment has no usable graphics (common on Linux/WSL/CI), skip JavaFX
        try {
            if (java.awt.GraphicsEnvironment.isHeadless()) {
                new KrexCli().run();
                return;
            }
        } catch (Throwable ignored) {
            // If AWT isn't available, still attempt JavaFX then fallback if it fails
        }

        try {
            javafx.application.Application.launch(Main.class, args);
        } catch (Throwable t) {
            System.out.println("GUI failed to start. Running in CLI mode instead.");
            new KrexCli().run();
        }
    }
}