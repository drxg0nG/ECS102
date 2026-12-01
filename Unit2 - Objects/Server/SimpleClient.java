import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class SimpleClient {
    private Socket socket;
    private PrintWriter out;
    private Scanner in;

    public SimpleClient(String ip, int port) throws Exception {
        socket = new Socket(ip, port);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new Scanner(socket.getInputStream());
    }

    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }

    public String receiveMessage() {
        return in.nextLine();
    }

    public void close() throws Exception {
        socket.close();
        out.close();
        in.close();
    }

    public static void main(String[] args) throws Exception {
        try {
            SimpleClient simpleClient = new SimpleClient("127.0.0.1", 9090);
            Scanner input = new Scanner(System.in);
            System.out.println("Enter message: ");
            while (true) {
                String message = input.nextLine();
                simpleClient.sendMessage(message);
                String server = simpleClient.receiveMessage();
                System.out.println("Server: " + server);
                if (server.equals("stop")) {
                    break;
                }
            }
            simpleClient.close();
            input.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
