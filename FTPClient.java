import java.io.*;
import java.net.*;

public class FTPClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            System.out.println("Connected to server.");

            try (
                DataInputStream dis = new DataInputStream(socket.getInputStream());
                FileOutputStream fos = new FileOutputStream("received.txt");
                BufferedOutputStream bos = new BufferedOutputStream(fos)
            ) {
                // Receive file size
                long fileSize = dis.readLong();
                byte[] buffer = new byte[4096];
                long totalRead = 0;
                int read;

                while (totalRead < fileSize &&
                       (read = dis.read(buffer, 0, (int)Math.min(buffer.length, fileSize - totalRead))) > 0) {
                    bos.write(buffer, 0, read);
                    totalRead += read;
                }

                System.out.println("File received successfully.");
            }
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
