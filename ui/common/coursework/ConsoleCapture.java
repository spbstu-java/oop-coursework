package coursework;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class ConsoleCapture {
    private ConsoleCapture() {}

    @FunctionalInterface
    public interface Action {
        void run() throws Exception;
    }

    public static synchronized String read(Action action) throws Exception {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream temporary = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(temporary);
            try {
                action.run();
            } finally {
                System.setOut(original);
            }
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }
}
