import java.util.Scanner;

class Student {
    private String name;

    public void setname(String name) {
        if (name.length() >= 3) {
            this.name = name;
        } else {
            System.out.println("the size of name too short");
        }
    }

    public String getname() {
        return name;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your name:");
        String name = sc.next();

        s.setname(name);
        System.out.println(s.getname());
    }
}
