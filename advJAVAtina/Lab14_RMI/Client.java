package Lab14_RMI;
import java.rmi.*;

public class Client{
    public static void main(String[] args)throws Exception{
        Calc c=(Calc)Naming.lookup("rmi://localhost/abc");
        System.out.println(c.sum(5,3));
        System.out.println(c.diff(5,3));
    }
}