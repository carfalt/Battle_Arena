import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class MatchClient {
    public static void sendMatchResult(String result) {
        try (Socket socket = new Socket("localhost", MatchServer.PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            out.println(result);

        } catch (IOException e) {
            System.out.println("Kunde inte ansluta till servern: " + e.getMessage());
        }
    }
}