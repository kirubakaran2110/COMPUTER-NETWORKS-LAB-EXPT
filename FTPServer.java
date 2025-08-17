import java.io.*;
import java.net.*;

public class FTPServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("FTP Server started. Waiting for client...");

            try (Socket socket = serverSocket.accept()) {
                System.out.println("Client connected.");

                // File to send
                File file = new File("sample.txt"); // Ensure this file exists
                if (!file.exists()) {
                    System.out.println("Error: sample.txt not found.");
                    return;
                }

                try (
                    FileInputStream fis = new FileInputStream(file);
                    BufferedInputStream bis = new BufferedInputStream(fis);
                    DataOutputStream dos = new DataOutputStream(socket.getOutputStream())
                ) {
                    // Send file size
                    dos.writeLong(file.length());

                    // Send file content
                    byte[] buffer = new byte[4096];
                    int read;
                    while ((read = bis.read(buffer)) > 0) {
                        dos.write(buffer, 0, read);
                    }

                    System.out.println("File sent successfully.");
                }
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}

