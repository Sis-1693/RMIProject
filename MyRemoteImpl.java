import java.rmi.*;
import java.rmi.server.*;

public class MyRemoteImpl extends UnicastRemoteObject implements MyRemote {

    public MyRemoteImpl() throws RemoteException {
        super();
    }

    public int add(int a, int b) throws RemoteException {

        return a + b;

    }
}