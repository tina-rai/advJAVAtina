import java.net.*;import java.io.*;
class Client{
    public static void main(String[] args)throws Exception{
        Socket s=new Socket("localhost",1234);
        DataInputStream in=new DataInputStream(s.getInputStream());
        DataOutputStream out=new DataOutputStream(s.getOutputStream());
        out.writeUTF("Hi, I'm Tina. Do you see this message?");
        System.out.println(in.readUTF());
    }
}