class Student {
    private String name;
    private int rollno;
    private int marks;

    public Student(String name, int rollno, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
    }

    public Student() {}

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }

    void setRollno(int rollno) {
        this.rollno = rollno;
    }

    int getRollno() {
        return this.rollno;
    }

    void setMarks(int marks) {
        this.marks = marks;
    }

    int getMarks() {
        return this.marks;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rohit", 1, 70);
        s1.setName("Preet");
        s1.setRollno(2);
        s1.setMarks(100);
        System.out.println(s1.getName());
        System.out.println(s1.getRollno());
        System.out.println(s1.getMarks());

        System.out.println(s2.getName());
        System.out.println(s2.getRollno());
        System.out.println(s2.getMarks());
    }
}
