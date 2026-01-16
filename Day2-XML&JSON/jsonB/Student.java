package jsonB;

public class Student {
    public String name;
    public int age;
    public boolean active;

    public Student() { }

    public Student(String name, int age, boolean active) {
        this.name = name;
        this.age = age;
        this.active = active;
    }

    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", active=" + active + "]";
    }
}
