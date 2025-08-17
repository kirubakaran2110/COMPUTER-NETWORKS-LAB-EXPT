import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;

public class ARPServer {
    public static void main(String[] args) {
        // Step 1: ARP table (IP -> MAC)
        HashMap<String, String> arpTable = new HashMap<>();
        arpTable.put("192.168.1.1", "AA:BB:CC:DD:EE:01");
        arpTable.put("192.168.1.2", "AA:BB:CC:DD:EE:02");
        arpTable.put("192.168.1.3", "AA:BB:CC:DD:EE:03");

        try {
            DatagramSocket serverSocket = new DatagramSocket(6060);  // Use port 6060
            byte[] receiveBuffer = new byte[1024];

            System.out.println("ARP Server running on port 6060...");

            while (true) {
                // Receive IP address query from client
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                String ip = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received ARP request for IP: " + ip);

                // Step 2: Lookup MAC address
                String mac = arpTable.getOrDefault(ip, "MAC address not found");

                // Send MAC address back to client
                byte[] sendBuffer = mac.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuffer, sendBuffer.length,
                        receivePacket.getAddress(), receivePacket.getPort()
                );

                serverSocket.send(sendPacket);
                System.out.println("Replied with: " + mac);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
