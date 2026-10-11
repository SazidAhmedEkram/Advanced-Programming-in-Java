import java.util.Arrays;

public class Student {
    String ID;
    String name;
    Department department;
    int[] marks = new int[3];

    public Student(String ID, String name, Department department, int[] marks) {
        this.ID = ID;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "ID='" + ID + '\'' +
                ", name='" + name + '\'' +
                ", department=" + department +
                ", marks=" + Arrays.toString(marks) +
                '}';
    }
}
