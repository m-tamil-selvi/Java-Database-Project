import java.util.List;
import java.util.Scanner;

public class StudentAppT3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Management System =====");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    StudentT3 student =
                            new StudentT3(id, name, age);

                    StudentDAO.addStudent(student);

                    break;

                case 2:

                    List<StudentT3> students =
                            StudentDAO.getAllStudents();

                    if (students.isEmpty()) {

                        System.out.println("No Students Found");

                    } else {

                        for (StudentT3 s : students) {

                            System.out.println(s);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");

                    int searchId = sc.nextInt();

                    StudentT3 foundStudent =
                            StudentDAO.getStudentById(searchId);

                    if (foundStudent != null) {

                        System.out.println(foundStudent);

                    } else {

                        System.out.println("Student Not Found");
                    }

                    break;

                case 4:

                    System.out.print("Enter ID to Update: ");

                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");

                    String newName = sc.nextLine();

                    System.out.print("Enter New Age: ");

                    int newAge = sc.nextInt();

                    StudentDAO.updateStudent(
                            updateId,
                            newName,
                            newAge
                    );

                    break;

                case 5:

                    System.out.print("Enter ID to Delete: ");

                    int deleteId = sc.nextInt();

                    StudentDAO.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Exiting Program...");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}