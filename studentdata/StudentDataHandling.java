package studentdata;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class StudentDataHandling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Student> studentList = new LinkedList<>();

        System.out.println("Enter student data (type 'done' for name to finish):");

        while (true) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter student address: ");
            String address = scanner.nextLine();

            double gpa;
            while (true) {
                System.out.print("Enter student GPA: ");
                try {
                    gpa = Double.parseDouble(scanner.nextLine());
                    if (gpa >= 0.0 && gpa <= 4.0) { // Basic GPA validation
                        break;
                    } else {
                        System.out.println("Invalid GPA. Please enter a value between 0.0 and 4.0.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a numeric value for GPA.");
                }
            }

            studentList.add(new Student(name, address, gpa));
        }

        // Sort the linked list by student name
        Collections.sort(studentList);

        // Output to a text file
        String fileName = "SortedStudentData.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Student student : studentList) {
                writer.write(student.toString() + System.lineSeparator());
            }
            System.out.println("\nStudent data successfully written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}