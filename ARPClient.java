import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ARPClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");
            int serverPort = 6060;

            while (true) {
                System.out.print("Enter IP address to resolve (or type 'exit'): ");
                String ip = scanner.nextLine();

                if (ip.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting ARP Client.");
                    break;
                }

                // Send IP address to server
                byte[] sendBuffer = ip.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, serverPort);
                clientSocket.send(sendPacket);

                // Receive MAC address from server
                byte[] receiveBuffer = new byte[1024];
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                clientSocket.receive(receivePacket);

                String mac = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("MAC address for " + ip + ": " + mac);
            }

            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        scanner.close();
    }
}
