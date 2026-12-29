import java.rmi.*;

public class RMIClient {

    public static void main(String[] args) {

        try {

            MyRemote obj = (MyRemote)
                    Naming.lookup("rmi://localhost:1099/MyService");

            int result = obj.add(50, 20);

            System.out.println("Addition = " + result);

        }
        catch (Exception e) {

            e.printStackTrace();

        }
    }
}