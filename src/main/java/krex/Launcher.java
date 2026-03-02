package krex;

public class Launcher {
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