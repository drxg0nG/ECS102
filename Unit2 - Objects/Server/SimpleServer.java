import java.io.*;
import java.net.*;
import java.util.*;

public class SimpleServer {
    private ServerSocket serverSocket;
    private Socket socket;
    private PrintWriter out;
    private Scanner in;

    public SimpleServer(int port) throws Exception {
        serverSocket = new ServerSocket(port);
        // socket = serverSocket.accept();

    }

    public void acceptClient() throws Exception {
        socket = serverSocket.accept();
        in = new Scanner(socket.getInputStream());
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    public String receiveMessage() {
        return in.nextLine();
    }

    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }

    public void close() throws Exception {
        in.close();
        out.close();
        socket.close();
        serverSocket.close();
    }

    public static void main(String[] args) throws Exception {
        try {
            SimpleServer server = new SimpleServer(9090);
            server.acceptClient();
            Scanner input = new Scanner(System.in);
            while (true) {
                String message = input.nextLine();
                server.sendMessage(message);
                String response = server.receiveMessage();
                System.out.println("Client: "+response);
                if (message.equals("stop")) {
                    break;
                }
            }
            server.close();
            input.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
