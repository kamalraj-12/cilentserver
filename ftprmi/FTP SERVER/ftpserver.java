import java.rmi.*;
import java.rmi.*;

public class ftpserver {
    public static void main(String[] args) {
        try {
            ftpimp f = new ftpimp();
            Naming.rebind("rmi://localhost:4321/ftp", f);
            System.out.println("Waiting for client....");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
