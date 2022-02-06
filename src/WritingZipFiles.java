import java.io.*;
import java.util.stream.IntStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class WritingZipFiles {
    public static void main(String[] args) {
        File file = new File("files/archive.zip");

        try (OutputStream os = new FileOutputStream(file);
             ZipOutputStream zos = new ZipOutputStream(os);
             DataOutputStream dos = new DataOutputStream(zos);) {

            ZipEntry dirEntry = new ZipEntry("bin/");
            zos.putNextEntry(dirEntry);

            ZipEntry binFileEntry = new ZipEntry("bin/ints.bin");
            zos.putNextEntry(binFileEntry);

            IntStream.range(0, 1000).forEach(i -> {
                try {
                    dos.writeInt(i);
                } catch (IOException e) {

                }
            });

            ZipEntry otherDirEntry = new ZipEntry("text/");
            zos.putNextEntry(otherDirEntry);

            ZipEntry textFileEntry = new ZipEntry("text/file.txt");
            zos.putNextEntry(textFileEntry);

            dos.writeUTF("Hello World from zip!");

        } catch (IOException e) {

        }
    }
}
