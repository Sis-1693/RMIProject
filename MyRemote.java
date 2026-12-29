import java.rmi.*;

public interface MyRemote extends Remote {

    int add(int a, int b) throws RemoteException;

}
