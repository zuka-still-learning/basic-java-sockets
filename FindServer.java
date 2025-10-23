import java.net.InetAddress;
import java.net.UnknownHostException;

public class FindServer {
    public static void main(String[] args) {
        try {
            InetAddress addresses [] = InetAddress.getAllByName("www.google.com");
            for (InetAddress address : addresses) {
                System.out.println(address);
            }
            

        } catch (UnknownHostException e) {
            System.out.println("Cannot find google");
        }

    }
}
