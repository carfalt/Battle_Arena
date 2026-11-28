import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class MatchServer {
        public static final int PORT = 5055;

    public static void startServer() {
        Thread serverThread = new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                while (true) {
                    Socket clientSocket = serverSocket.accept();
                    new Thread(() -> handle(clientSocket)).start();
                }
            } catch (IOException e) {
                System.out.println("Server fel: " + e.getMessage());
            }
        });
        serverThread.setDaemon(true);
        serverThread.start();
    }

    private static void handle(Socket client) {
        try (client;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(client.getInputStream()))) {

            String matchData = in.readLine();
            if (matchData != null && !matchData.isBlank()) {
                HistoryManager.saveHistory(matchData);
            }
        } catch (IOException e) {
            System.err.println("Kunde inte ta emot eller spara matchresultat.");
        }
    }
}