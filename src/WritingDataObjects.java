import model.Person;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WritingDataObjects {
    public static void main(String[] args) throws IOException {
        String fileName = "files/person-proxy.bin";
        File file = new File(fileName);

        Person person1 = new Person("Samarth", 24);
        Person person2 = new Person("Rahul", 23);

        try (OutputStream os = new FileOutputStream(file);
             ObjectOutputStream oos = new ObjectOutputStream(os);) {

            oos.writeObject(person1);
            oos.writeObject(person2);

        } catch (IOException e) {

        }

        System.out.println("person.bin: " + Files.size(Paths.get(fileName)));
    }
}
