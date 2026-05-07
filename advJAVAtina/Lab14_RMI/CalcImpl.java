package Lab14_RMI;
import java.rmi.server.*;
import java.rmi.*;

public class CalcImpl extends UnicastRemoteObject implements Calc{
    CalcImpl() throws RemoteException {}

    public int sum(int a,int b){ return a+b; }
    public int diff(int a,int b){ return a-b; }
}
