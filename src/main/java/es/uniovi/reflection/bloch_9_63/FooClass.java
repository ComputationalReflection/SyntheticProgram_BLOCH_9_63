package es.uniovi.reflection.bloch_9_63;

import java.util.List;

public class FooClass {
    private String name;
    private int age;

    public FooClass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }

    public String getString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }

    public List<Integer> getIntegerList() {
        return List.of(2, 5);
    }
}
