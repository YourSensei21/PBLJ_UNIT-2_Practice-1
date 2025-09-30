import java.io.*;

class Student implements Serializable {
    int studentID;
    String name;
    String grade;

    Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }
}

public class partB {
    public static void main(String[] args) {
        String filename = "student.ser";
        Student s1 = new Student(101, "Alice", "A");

        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename));
            out.writeObject(s1);
            out.close();
            System.out.println("Serialization complete");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename));
            Student s2 = (Student) in.readObject();
            in.close();
            System.out.println("Deserialization complete");
            System.out.println("ID: " + s2.studentID);
            System.out.println("Name: " + s2.name);
            System.out.println("Grade: " + s2.grade);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
