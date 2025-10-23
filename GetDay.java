import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class GetDay {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("time.nist.gov", 13);
        StringBuilder time = new StringBuilder();

        InputStreamReader inFromServer = new InputStreamReader(socket.getInputStream(), "ASCII");

        int c = inFromServer.read();

        while(c != -1) {
            time.append((char) c);
            c = inFromServer.read();
        }

        System.out.println(time);

        socket.close();
    }
}
