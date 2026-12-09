package coursework;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class DataFiles {

    private DataFiles() {
    }

    public static Path dictionary() {
        return locate("dictionary.txt");
    }

    public static Path sampleText() {
        return locate("sample-text.txt");
    }

    private static Path locate(String name) {
        Path direct = Paths.get("data", name);
        if (Files.isRegularFile(direct)) {
            return direct.toAbsolutePath();
        }
        Path nested = Paths.get("oop-coursework", "data", name);
        if (Files.isRegularFile(nested)) {
            return nested.toAbsolutePath();
        }
        return direct.toAbsolutePath();
    }
}
