import java.net.*;
import java.io.*;
import java.util.Scanner;

class l9client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 1234);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        out.writeDouble(radius);
        out.flush(); // Send it immediately

        double area = in.readDouble();
        System.out.println("Area received from server: " + area);

        s.close();
    }
}