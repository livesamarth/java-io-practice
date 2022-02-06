import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class Readers {
    public static void main(String[] args) throws IOException {

        //Basic
        File file = new File("files/test.txt");
        try (Reader reader = new FileReader(file);) {
            char[] charArrray = new char[100];
            int num = reader.read(charArrray);
            while(num != -1) {
                System.out.println(charArrray);
                num = reader.read(charArrray);
            }
        }

        // Way:1
//        File file = new File("files/test.txt");
//        try (Reader reader = new FileReader(file);) {
//            BufferedReader br = new BufferedReader(reader);
//            String line = br.readLine();
//            while (line != null) {
//                System.out.println(line);
//                line = br.readLine();
//            }
//        } catch (IOException e) {
//
//        }

        //Way:2
//        Path path = Paths.get("files/test.txt");
//        try (BufferedReader reader = Files.newBufferedReader(path)) {
//            String line = reader.readLine();
//            while (line != null) {
//                System.out.println(line);
//                line = reader.readLine();
//            }
//        } catch (IOException e) {
//
//        }

        //Improved:way2
//        Path path = Paths.get("files/test.txt");
//        try (Stream<String> lines = Files.newBufferedReader(path, StandardCharsets.ISO_8859_1).lines()) {
//            lines.forEach(System.out::println);
//        } catch (IOException e) {
//
//        }
    }
}
