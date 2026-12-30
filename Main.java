import java.util.Scanner;

public class Main {

    public static void main(String[]args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        int choice;
        do {

System.our.println("\n===============");
        System.out.println(" Student Management Syatem");

System.out.println("================");
        System.out.println("1. Add Student");
        System.out.println("2. Display Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("Enter your choice: ");

        choice = sc.nextInt();
        switch (choice) {
            case 1:

System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

System.out.print("Enter Name: ");
                String name = sc.nextLine();

System.out.print("Enter Age: ");
                int age = sc.nextInt();

System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                Student student = new Student(id,name,age,marks);

dao.addStudent(student);
                break;
             case 2:

dao.displayStudents();
                break;

             case 3:

System.out.print("Enter Student ID: ");
                 id = sc.nextInt();

dao.searchStudent(id);
                 break;
              case 4:
System.out.print("Enter Student ID: ");
                  id = sc.nextInt();
                  sc.nextLine();

System.out.print("Enter New Name: ");
                  name = sc.nextLine();

System.out.print("Enter New Age: ");
                  age = sc.nextInt();

System.out.print("Enter New Marks: ");
                  marks = sc.nextDouble();

                  dao.updateStudent(id,name,age,marks);
                  break;
              case 5:

System.out.print("Enter Student ID: ");
                  id = sc.nextInt();

dao.deleteStudent(id);
                  break;
              case 6:

System.out.println("Thank you for using the system!");
                  break;
              default:

System.out.println("Invalid Choice!");
            }
        } while (choice != 6);
        sc.close();
    }
}    