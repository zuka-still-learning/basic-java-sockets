import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class GetQuote {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("djxmmx.net", 17);
        BufferedReader inFromServer = new BufferedReader(new InputStreamReader((socket.getInputStream())));

        System.out.println(inFromServer.readLine());

        socket.close();
    }
}