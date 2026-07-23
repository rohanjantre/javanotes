class Student {
    String name;
    String email;
    static String college = "Shree ramchandra college of enginnering";

    Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    void display() {
        System.out.println("name:" + name);
        System.out.println("email:" + email);
    }

    // static
    static void collegename() {
        System.out.println("college:" + college);
    }
}

public class StaticNonstatic {

    public static void main(String[] args) {
        Student s1 = new Student(
                "rohan",
                "rohanjantre@gmail.com");
        Student s2 = new Student(
                "rahul",
                "rahul@gmai.com");

        s1.display();
        s2.display();

        Student.collegename();

    }
}