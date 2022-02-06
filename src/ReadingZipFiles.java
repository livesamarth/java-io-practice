import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ReadingZipFiles {
    public static void main(String[] args) {
        File file = new File("files/archive.zip");

        try (InputStream is = new FileInputStream(file);
             ZipInputStream zis = new ZipInputStream(is);
             DataInputStream dis = new DataInputStream(zis);) {

            ZipEntry entry = zis.getNextEntry();
            while(entry != null) {

                if(entry.isDirectory()) {
                    System.out.println("Reading directory: " + entry);
                } else {
                    System.out.println("Reading file: " + entry);
                    if(entry.getName().endsWith(".bin")) {
                        List<Integer> list = new ArrayList<>();
                        try {
                            while(true) {
                                list.add(dis.readInt());
                            }
                        } catch (EOFException e) {}
                        System.out.println("Read ints: " + list.size());
                    } else if(entry.getName().endsWith(".txt")) {
                        String reading = dis.readUTF();
                        System.out.println("Read string: " + reading);
                    }
                }

                entry = zis.getNextEntry();
            }
        } catch (IOException e) {

        }
    }
}
