import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private static final String FILE_NAME = "history.txt";

    public static void saveHistory(String resultLine){
        try (BufferedWriter bw = new BufferedWriter
                (new FileWriter(FILE_NAME,true))){
            bw.write(resultLine);
            bw.newLine();
        }
        catch (IOException e) {
            throw new RuntimeException("Kunde inte spara historiken.", e);
        }
    }

    public static List<String> readHistory() {
        List<String> history = new ArrayList<>();
        File file = new File(FILE_NAME);

        // Returnera en tom lista om filen inte finns ännu
        if (!file.exists()) {
            return history;
        }
        try (BufferedReader in = new BufferedReader(
                new FileReader(file))) {

            String line;
            while ((line = in.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            throw new RuntimeException("Kunde inte läsa historiken.", e);
        }
        return history;
    }
}
