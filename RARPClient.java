import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class RARPClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");
            int serverPort = 6061;

            while (true) {
                System.out.print("Enter MAC address to resolve (or 'exit'): ");
                String mac = scanner.nextLine();

                if (mac.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting RARP Client.");
                    break;
                }

                // Send MAC address to server
                byte[] sendBuffer = mac.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, serverPort);
                clientSocket.send(sendPacket);

                // Receive IP address from server
                byte[] receiveBuffer = new byte[1024];
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                clientSocket.receive(receivePacket);

                String ip = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("IP address for " + mac + ": " + ip);
            }

            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        scanner.close();
    }
}
