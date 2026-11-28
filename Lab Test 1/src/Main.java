import java.util.Arrays;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        Student[] students = {
                new Student("101", "Rahim",
                        Department.CSE, new int[]{80, 75, 90}),

                new Student("102", "Karim",
                        Department.CSE, new int[]{60, 65, 70}),

                new Student("103", "Ayesha",
                        Department.EEE, new int[]{90, 95, 92}),

                new Student("104", "Nusrat",
                        Department.EEE, new int[]{50, 55, 60}),

                new Student("105", "Sakib",
                        Department.BBA, new int[]{75, 80, 85}),

                new Student("106", "Mim",
                        Department.BBA, new int[]{40, 45, 50})

        };


        System.out.println("Student Information");

        for (Student student : students) {
            System.out.println(
                    student.getID() + ", " +
                            student.getName() + ", " +
                            student.getDepartment() + ", " +
                            Arrays.toString(student.getMarks())
            );
        }

        System.out.println();

        for (Student student : students) {

            TotalMarksThread totalThread =
                    new TotalMarksThread(student);

            AverageMarksThread averageThread =
                    new AverageMarksThread(student);

            totalThread.start();
            totalThread.join();

            averageThread.start();
            averageThread.join();

            System.out.println();
        }

        // Count grades department-wise
        DepartmentGradeCountThread departmentThread =
                new DepartmentGradeCountThread(students);

        departmentThread.start();
        departmentThread.join();

        System.out.println("\nResult Processing Completed");
    }
}