import java.io.*;
import java.util.Scanner;

class Employee {
    String name;
    int id;
    String designation;
    double salary;

    Employee(String name, int id, String designation, double salary) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + designation + " | " + salary;
    }
}

public class partC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = "employees.txt";

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();
                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                Employee emp = new Employee(name, id, designation, salary);
                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true));
                    writer.write(emp.toString());
                    writer.newLine();
                    writer.close();
                    System.out.println("Employee added successfully.");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (choice == 2) {
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(filename));
                    String line;
                    System.out.println("\nEmployee Records:");
                    while ((line = reader.readLine()) != null) {
                        System.out.println(line);
                    }
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
