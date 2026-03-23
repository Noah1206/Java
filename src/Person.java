import java.util.Scanner;


class Person {
    private String name;
    private int age;

    public Person() {
        this.name = "No name yet";
        this.age = 0;
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void setName(String first, String last) {
        this.name = first + " " + last;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static Person createToddler() {
        return new Person("A toddler", 2);
    }
    public static Person createPreschooler() {
        return new Person("A preschooler", 5);
    }
    public static Person createAdolescent() {
        return new Person("An adolescent", 9);
    }
    public static Person createTeenager() {
        return new Person("A teenager", 15);
    }
    public static Person createAdult() {
        return new Person("An adult", 21);
    }
}