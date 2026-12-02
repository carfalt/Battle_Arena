import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private static final Path HISTORY_FILE = Path.of("history.txt");

    public static synchronized void saveHistory(String resultLine){
        try {
            Files.writeString(
                    HISTORY_FILE,
                    resultLine + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch (IOException e) {
            throw new RuntimeException("Kunde inte spara historiken.", e);
        }
    }

    public static List<String> readHistory() {
        try {
            if(!Files.exists(HISTORY_FILE)){
                return new ArrayList<>();
            }

            return Files.readAllLines(HISTORY_FILE);

        } catch (IOException e) {
            throw new RuntimeException("Kunde inte läsa historiken.", e);

        }
    }
}
