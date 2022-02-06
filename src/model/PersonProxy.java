package model;

import java.io.ObjectStreamException;
import java.io.Serializable;

public class PersonProxy implements Serializable {
    private String name;

    private Object readResolve() throws ObjectStreamException {
        String[] strings = this.name.split("::");
        Person person = new Person(strings[0], Integer.parseInt(strings[1]));
        return person;
    }

    public PersonProxy(String name) {
        this.name = name;
    }

    public PersonProxy() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "PersonProxy{" +
                "name='" + name + '\'' +
                '}';
    }
}
