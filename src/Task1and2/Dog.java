package Task1and2;

public class Dog {
    public String brend;
    int age;
    boolean IsTrained;

    @Override
    public String toString() {
        return "Task1and2.Dog{" +
                "brend='" + brend + '\'' +
                ", age=" + age +
                ", IsTrained=" + IsTrained +
                '}';
    }

    public Dog(String brend, int age, boolean isTrained) {
        this.brend = brend;
        this.age = age;
        this.IsTrained = isTrained;
    }


}
