package Lab14_RMI;
import java.rmi.*;
public interface Calc extends Remote{
    int sum(int a,int b)throws RemoteException;
    int diff(int a,int b)throws RemoteException;
}
