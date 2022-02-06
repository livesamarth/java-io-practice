import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.IntStream;
import java.util.zip.GZIPOutputStream;

public class WritingBytes {
    public static void main(String[] args) throws IOException {
        File file1 = new File("files/ints.bin");
        try (OutputStream os = new FileOutputStream(file1)) {
            DataOutputStream dos = new DataOutputStream(os);
            IntStream.range(0, 1000).forEach(i -> {
                try {
                    dos.writeInt(i);
                } catch (IOException e) {

                }
            });
        } catch (IOException e) {

        }

        Path path1 = Paths.get("files/ints.bin");
        System.out.println(path1 + " size: " + Files.size(path1));

        File file2 = new File("files/ints.bin.gz");
        try (OutputStream os = new FileOutputStream(file2);
             GZIPOutputStream gzos = new GZIPOutputStream(os);
             DataOutputStream dos = new DataOutputStream(gzos);) {


            IntStream.range(0, 1000).forEach(i -> {
                try {
                    dos.writeInt(i);
                } catch (IOException e) {

                }
            });
        }

        Path path2 = Paths.get("files/ints.bin.gz");
        System.out.println(path2 + " size: " + Files.size(path2));
    }
}
