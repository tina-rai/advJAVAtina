package Lab14_RMI;
import java.rmi.*;
import java.rmi.registry.*;

public class Server{
    public static void main(String[] args)throws Exception{
        CalcImpl obj=new CalcImpl();
        Naming.rebind("rmi://localhost/abc",obj);
        System.out.println("Server ready");
    }
}