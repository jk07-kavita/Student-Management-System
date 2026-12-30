import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {

    public void addStudent(Student student) {

        String sql = "INSERT INTO students (id,name,age,marks,grade) VALUES (?,?,?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,student.getId());
            ps.setString(2,student.getName());
            ps.setInt(3,student.getAge());
            ps.setDouble(4,student.getMarks());
            ps.setString(5,student.calculateGrade());

            ps.executeUpdate();
            System.out.println("Student added to MySQL successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public void displayStudents() {

    String sql = "SELECT * FROM students";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        java.sql.ResultSet rs = ps.executeQuery()) {

        System.out.println("\n--- Student Records ---");

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("ID"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Marks: " + rs.getDouble("marks"));
            System.out.println("Grade: " + rs.getString("grade"));

System.out.println("---------------");
         }
    } catch (Exception e) {
        e.printStackTrace();
    }    
}

public void searchStudent(int studentId) {

    String sql = "SELECT * FROM students WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

       ps.setInt(1, studentId);
       try (java.sql.ResultSet rs = ps.executeQuery()) {

           if (rs.next()) {

System.out.println("Student found!");

               System.out.println("ID: " + rs.getInt("id"));
               System.out.println("Name: " + rs.getString("name"));
               System.out.println("Age: " + rs.getInt("age"));
System.out.println("Marks: " + rs.getDouble("marks"));
System.out.println("Grade: " + rs.getString("grade"));
               } else {

System.out.println("Student not found!");
               }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public void updateStudent(int id, String name, int age, double marks) {
    String sql = "UPDATE students SET name = ?, age = ?, marks = ?, grade = ? WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1,name);
        ps.setInt(2,age);
        ps.setDouble(3,marks);

        String grade;

        if (marks >= 90) grade = "A+";
        else if (marks >= 80) grade = "A";
        else if (marks >= 70) grade = "B";
        else if (marks >=60) grade = "C";
        else if (marks >=40) grade = "D";
        else grade = "Fail";
        ps.setString(4,grade);
        ps.setInt(5,id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student updated successfully!");
        else
            System.out.println("Student not found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public void deleteStudent(int id) {

    String sql = "DELETE FROM students where id = ?";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
       ps.setInt(1,id);

       int rows = ps.executeUpdate();
       if(rows > 0 ) {
           System.out.println("Student deleted successfully!");
       } else {
           System.out.println("Student not found!");
       }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
