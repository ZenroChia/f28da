package hashcode;

import java.util.Objects;

public class Person {
    private String name;
    private int age;
    private String birthplace;

    public Person(String name, int age, String birthplace) {
        this.name = name;
        this.age = age;
        this.birthplace = birthplace;
    }
    
    @Override
    public int hashCode() {
        // TODO: Implement
    }
    

    private int h() {
        return Objects.hash(name, age, birthplace);
    }


    public static void main(String[] args) {
        // Test the modified hashCode methods
        Person p1 = new Person("Alice", 22, "Edinburgh");
        Person p2 = new Person("Alice", 22, "London");
        Person p3 = new Person("Bob", 25, "Newcastle");
        Person p4 = new Person("Alice", 22, "Edinburgh");

        System.out.println("p1.hashCode() = " + p1.hashCode());
        System.out.println("p2.hashCode() = " + p2.hashCode());
        System.out.println("p3.hashCode() = " + p3.hashCode());
        System.out.println("p4.hashCode() = " + p4.hashCode());

        // System.out.println("p1.hashCode() = " + p1.h());

    }
}

