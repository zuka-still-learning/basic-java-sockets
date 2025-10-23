import java.io.IOException;
import java.net.InetAddress;

public class NetworkReachbility {
    public static void main(String[] args) {
        
        String [] hosts = {
            "www.google.com",
            "www.github.com",
            "localhost",
            "192.168.1.1"
        };

        for (String host : hosts) {
            try {
                InetAddress address = InetAddress.getByName(host);

                boolean reachable = address.isReachable(3000);

                System.out.println(host + " is " + (reachable ? "reachable" : "unreachable"));
            } catch (IOException exception) {
                System.out.println("error: " + exception.getMessage());
            }
        }
    }
}
