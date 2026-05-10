import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Add Student
    public static void addStudent(StudentT3 student) {

        String query =
                "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Student Added Successfully!");
            }

        } catch (Exception e) {

            System.out.println("Failed to Add Student");

            e.printStackTrace();
        }
    }

    // View All Students
    public static List<StudentT3> getAllStudents() {

        List<StudentT3> students =
                new ArrayList<>();

        String query = "SELECT * FROM students";

        try (
                Connection con = DBConnection.getConnection();

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(query)
        ) {

            while (rs.next()) {

                StudentT3 student =
                        new StudentT3(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getInt("age")
                        );

                students.add(student);
            }

        } catch (Exception e) {

            System.out.println("Failed to Fetch Students");

            e.printStackTrace();
        }

        return students;
    }

    // Search Student By ID
    public static StudentT3 getStudentById(int id) {

        String query =
                "SELECT * FROM students WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new StudentT3(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age")
                );
            }

        } catch (Exception e) {

            System.out.println("Search Failed");

            e.printStackTrace();
        }

        return null;
    }

    // Update Student
    public static void updateStudent(
            int id,
            String newName,
            int newAge
    ) {

        String query =
                "UPDATE students SET name = ?, age = ? WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setString(1, newName);
            ps.setInt(2, newAge);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Student Updated Successfully!");

            } else {

                System.out.println("Student Not Found");
            }

        } catch (Exception e) {

            System.out.println("Update Failed");

            e.printStackTrace();
        }
    }

    // Delete Student
    public static void deleteStudent(int id) {

        String query =
                "DELETE FROM students WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Student Deleted Successfully!");

            } else {

                System.out.println("Student Not Found");
            }

        } catch (Exception e) {

            System.out.println("Delete Failed");

            e.printStackTrace();
        }
    }
}