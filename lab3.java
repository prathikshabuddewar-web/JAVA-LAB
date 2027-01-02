class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class memorydemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Prathiksha");
        Student s2 = new Student(102, "Pragathi");
        Student s3 = new Student(103, "");

        s1.display();
        s2.display();
        s3.display();
    }
}