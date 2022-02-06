import model.Person;

import java.io.*;

public class ReadingDataObjects {
    public static void main(String[] args) {
        String fileName = "files/person-proxy.bin";

        File file = new File(fileName);
        try (InputStream is = new FileInputStream(file);
             ObjectInputStream iis = new ObjectInputStream(is);) {

            Person person1 = (Person) iis.readObject();
            Person person2 = (Person) iis.readObject();
            System.out.println(person1);
            System.out.println(person2);

        } catch (IOException | ClassNotFoundException e) {

        }
    }
}
