import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        File newFile = new File("files/new.txt");
        System.out.println(newFile.getName());
        if(!newFile.exists())
            newFile.createNewFile();
    }
}
