import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;

public class DNSServer {
    public static void main(String[] args) {
        HashMap<String, String> dnsTable = new HashMap<>();
        dnsTable.put("google.com", "142.250.182.238");
        dnsTable.put("openai.com", "104.18.12.123");
        dnsTable.put("example.com", "93.184.216.34");

        try {
            DatagramSocket serverSocket = new DatagramSocket(5354);
            byte[] receiveBuffer = new byte[1024];

            System.out.println("DNS Server is running...");

            while (true) {
                // Receive domain name
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                String domain = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received query for: " + domain);

                // Lookup IP address
                String ip = dnsTable.getOrDefault(domain, "Domain not found");

                // Send IP address back
                byte[] sendBuffer = ip.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuffer, sendBuffer.length,
                        receivePacket.getAddress(), receivePacket.getPort());

                serverSocket.send(sendPacket);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}