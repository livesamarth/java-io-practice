import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Writers {
    public static void main(String[] args) {
        //Way:1
//        File file = new File("files/new.txt");
//        try (Writer writer = new FileWriter(file, true)) {
//            PrintWriter pw = new PrintWriter(writer);
//            pw.println("hello world");
//        } catch (IOException e) {
//
//        }

        //Way:2
//        Path path = Paths.get("files/new.txt");
//        try(BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.ISO_8859_1, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
//            writer.write("Hello World from bufferedWriter!");
//        } catch (IOException e) {
//
//        }

        //Improved:way2
        Path path = Paths.get("files/new.txt");
        try(BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.ISO_8859_1, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            PrintWriter pw = new PrintWriter(writer);
            pw.println("Hello World!");
            pw.printf("%d %o 0x%04x\n", 12, 8, 248);
        } catch (IOException e) {

        }
    }
}
