import java.net.*;
import java.io.*;

class l9server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(1234);
        System.out.println("Server waiting for radius...");
        Socket s = ss.accept();

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        // Error prevention: Read exact type sent by client
        double r = in.readDouble();
        System.out.println("Received radius: " + r);

        double area = Math.PI * r * r;
        
        out.writeDouble(area);
        out.flush(); // CRITICAL: Ensures data is actually sent
        
        s.close();
        ss.close();
    }
}