package app;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class OutputCapture {

    public interface Action {
        void run() throws Exception;
    }

    private OutputCapture() {
    }

    public static String capture(Action action) {
        PrintStream oldOut = System.out;
        PrintStream oldErr = System.err;

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        try (PrintStream stream = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(stream);
            System.setErr(stream);

            try {
                action.run();
            } catch (Throwable throwable) {
                throwable.printStackTrace(stream);
            }

            System.out.flush();
            System.err.flush();

            return buffer.toString(StandardCharsets.UTF_8);
        } finally {
            System.setOut(oldOut);
            System.setErr(oldErr);
        }
    }
}