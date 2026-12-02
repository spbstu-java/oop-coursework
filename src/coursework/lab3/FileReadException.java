package coursework.lab3;

public final class FileReadException extends Exception {
    private static final long serialVersionUID = 1L;

    FileReadException(String message, Throwable cause) {
        super(message, cause);
    }
}
