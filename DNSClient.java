import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class DNSClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");

            System.out.print("Enter domain name: ");
            String domain = scanner.nextLine();

            // Send domain name
            byte[] sendBuffer = domain.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(
                    sendBuffer, sendBuffer.length, serverAddress, 5354);
            clientSocket.send(sendPacket);

            // Receive IP address
            byte[] receiveBuffer = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            clientSocket.receive(receivePacket);

            String ip = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("IP Address: " + ip);

            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
