package module2;

public class Student {
    public void read(){
        System.out.println("Student is reading!");
    }

    public void write(){
        System.out.println("Student is writting!");
    }

    public static void main(String[] args) {

        int sid;
        String sname;
        String std;

        Student s1 = new Student();// Student() -> constructor
        s1.read();
        s1.write();
        Student s2 = new Student();
        s2.write();
    }
}
