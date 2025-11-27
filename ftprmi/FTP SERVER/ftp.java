
import java.rmi.*;
import java.io.*;

public interface ftp extends Remote {
    public String download(String filename) throws IOException, RemoteException;
    public void upload(String filename, byte[] b) throws IOException, RemoteException;
}
