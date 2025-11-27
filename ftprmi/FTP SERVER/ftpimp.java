
import java.rmi.*;
import java.rmi.server.*;
import java.io.*;

public class ftpimp extends UnicastRemoteObject implements ftp {
    public ftpimp() throws RemoteException {
        super();
    }

    public String download(String filename) throws IOException, RemoteException {
        File f = new File(filename);
        return f.getAbsolutePath();
    }

    public void upload(String filename, byte[] b) throws IOException, RemoteException {
        File f = new File(filename);
        FileOutputStream fos = new FileOutputStream(f);
        fos.write(b);
        fos.close();
    }
}


		