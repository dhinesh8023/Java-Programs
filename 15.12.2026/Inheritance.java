
class Inheritance {
    String name = "JD";
    int age = 19;
}

class Student extends Person {
    int rollno = 26;
    String skills = "Editing";

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Rollno: " + rollno);
        System.out.println("Skills: " + skills);
    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
