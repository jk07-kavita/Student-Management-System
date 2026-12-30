public class Student {

    private int id;
    private String name;
    private int age;
    private double marks;
  
    // constructor
    public Student (int id, String name, int age, double marks) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
    // getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
   
    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }
public void setName(String name) {
    this.name = name;
}
public void setAge(int age) {
    this.age = age;
}
public void setMarks(double marks) {
    this.marks = marks;
}

    // display method
    public void display() {
  
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: "+ calculateGrade());
    }

public String calculateGrade() {
    if (marks >= 90) {
        return "A+";
    } else if (marks >=80) {
        return "A";
    } else if (marks >=70) {
        return "B";
    } else if (marks >=60) {
        return "C";
    } else if (marks >=40) {
        return "D";
    } else {
        return "Fail";
    }
}
}