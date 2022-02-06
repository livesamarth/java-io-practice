import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class ReadingBytes {
    public static void main(String[] args) {
        File file = new File("files/ints.bin");
        try (InputStream is = new FileInputStream(file);
             DataInputStream dis = new DataInputStream(is);) {
            List<Integer> list = new ArrayList<>();
            try {
                while(true) {
                    list.add(dis.readInt());
                }
            } catch (EOFException e) {

            }
            System.out.println(list.size());
        } catch (IOException e) {

        }

        File file2 = new File("files/ints.bin.gz");
        try (InputStream is = new FileInputStream(file2);
             GZIPInputStream gzis = new GZIPInputStream(is);
             DataInputStream dis = new DataInputStream(gzis);) {
            List<Integer> list = new ArrayList<>();
            try {
                while(true) {
                    list.add(dis.readInt());
                }
            } catch (EOFException e) {

            }
            System.out.println(list.size());
        } catch (IOException e) {

        }
    }
}
