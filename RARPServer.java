import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;

public class RARPServer {
    public static void main(String[] args) {
        // MAC to IP mapping
        HashMap<String, String> rarpTable = new HashMap<>();
        rarpTable.put("AA:BB:CC:DD:EE:01", "192.168.1.1");
        rarpTable.put("AA:BB:CC:DD:EE:02", "192.168.1.2");
        rarpTable.put("AA:BB:CC:DD:EE:03", "192.168.1.3");

        try {
            DatagramSocket serverSocket = new DatagramSocket(6061);  // Different port from ARP
            byte[] receiveBuffer = new byte[1024];

            System.out.println("RARP Server is running on port 6061...");

            while (true) {
                // Receive MAC address
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                String mac = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received RARP request for MAC: " + mac);

                // Lookup IP
                String ip = rarpTable.getOrDefault(mac, "IP address not found");

                // Send IP to client
                byte[] sendBuffer = ip.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuffer, sendBuffer.length,
                        receivePacket.getAddress(), receivePacket.getPort()
                );

                serverSocket.send(sendPacket);
                System.out.println("Replied with: " + ip);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
