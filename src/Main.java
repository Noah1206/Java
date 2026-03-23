import java.lang.classfile.attribute.PermittedSubclassesAttribute;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Person student = new Person("Kim Noah", 20);

    System.out.println("이름 : " + student.getName());
    System.out.println("나이 : " + student.getAge());

    student.setName("ChoHyenWoong");
    student.setAge(19);

    System.out.println("이름 : " + student.getName());
    System.out.println("나이 : " + student.getAge());

    student.setName("Kim", "cho");
    System.out.println("이름 : " + student.getName());

    Person ault = Person.createAdult();

    System.out.println("이름 : " + ault.getName());
    System.out.println("나이 : " + ault.getAge());
  }
}