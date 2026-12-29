import java.rmi.*;

public class RMIServer {

    public static void main(String[] args) {

        try {

            MyRemote obj = new MyRemoteImpl();

            Naming.rebind("rmi://localhost:1099/MyService", obj);

            System.out.println("RMI Server Started...");

        }
        catch (Exception e) {

            e.printStackTrace();

        }
    }
}