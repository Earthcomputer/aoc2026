import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Util {
    private Util() {
    }

    public static List<String> readInput() {
        try {
            return Files.readAllLines(Path.of("input.txt"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static List<Integer> readInputInts() {
        List<String> input = readInput();
        List<Integer> result = new ArrayList<>();
        for (String s : input) {
            result.add(Integer.parseInt(s));
        }
        return result;
    }
}
