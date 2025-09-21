package Task1and2;

public class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Task1and2.Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
