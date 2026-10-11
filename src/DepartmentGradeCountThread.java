public class DepartmentGradeCountThread extends Thread {

    private Student[] students;

    private String[] grades = {
            "A+", "A", "B+", "B", "C+", "C", "D+", "D", "F"
    };

    public DepartmentGradeCountThread(Student[] students) {
        this.students = students;
    }

    private String getGrade(double average) {
        if (average >= 90) return "A+";
        else if (average >= 85) return "A";
        else if (average >= 80) return "B+";
        else if (average >= 75) return "B";
        else if (average >= 70) return "C+";
        else if (average >= 65) return "C";
        else if (average >= 60) return "D+";
        else if (average >= 50) return "D";
        else return "F";
    }

    private int getGradeIndex(String grade) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i].equals(grade)) {
                return i;
            }
        }
        return 8;
    }

    @Override
    public void run() {


        int[][] gradeCounts = new int[3][9];

        for (Student student : students) {
            int total = 0;

            for (int mark : student.getMarks()) {
                total += mark;
            }

            double average =
                    (double) total / student.getMarks().length;

            String grade = getGrade(average);

            int departmentIndex = -1;

            switch (student.getDepartment()) {
                case CSE:
                    departmentIndex = 0;
                    break;
                case EEE:
                    departmentIndex = 1;
                    break;
                case BBA:
                    departmentIndex = 2;
                    break;
            }

            if (departmentIndex != -1) {
                gradeCounts[departmentIndex][getGradeIndex(grade)]++;
            }
        }

        Department[] departments = {
                Department.CSE,
                Department.EEE,
                Department.BBA
        };

        System.out.println("\nDepartment-Wise Grade Count:");

        for (int i = 0; i < departments.length; i++) {
            System.out.print(departments[i] + ": ");

            for (int j = 0; j < grades.length; j++) {
                System.out.print(grades[j] + "="
                        + gradeCounts[i][j]);

                if (j < grades.length - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println();
        }
    }
}