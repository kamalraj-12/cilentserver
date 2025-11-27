
import java.rmi.*;
import java.io.*;

public class client {
    public static void main(String args[]) {
        try {
            String fname;
            int x;

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            ftp f1 = (ftp) Naming.lookup("rmi://localhost:4321/ftp");

            do {
                System.out.println("\t\t MAIN MENU");
                System.out.println("1. Download file");
                System.out.println("2. Upload file");
                System.out.println("3. Exit");
                System.out.println("=======");
                System.out.print("Enter choice: ");

                x = Integer.parseInt(br.readLine());

                switch (x) {
                    case 1:
                        System.out.println("Enter file name to download:");
                        fname = br.readLine();
                        System.out.println(f1.download(fname));
                        break;

                    case 2:
                        System.out.println("Enter the file name to upload:");
                        fname = br.readLine();
                        File f = new File(fname);
                        if (!f.exists()) {
                            System.out.println("File not found locally.");
                            break;
                        }
                        byte[] b = new byte[(int) f.length()];
                        FileInputStream fin = new FileInputStream(f);
                        int readBytes = fin.read(b);
                        fin.close();
                        if (readBytes > 0) {
                            f1.upload(fname, b);
                            System.out.println("File uploaded successfully.");
                        } else {
                            System.out.println("Failed to read file.");
                        }
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (x != 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

  