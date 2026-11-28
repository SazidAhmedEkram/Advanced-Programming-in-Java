public class AverageMarksThread extends Thread {

    private Student student;

    public AverageMarksThread(Student student) {
        this.student = student;
    }

    @Override
    public void run() {
        int[] marks = student.getMarks();
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        double average = (double) total / marks.length;

        String grade;
        double gradePoint;

        if (average >= 90) {
            grade = "A+";
            gradePoint = 4.00;
        } else if (average >= 85) {
            grade = "A";
            gradePoint = 3.75;
        } else if (average >= 80) {
            grade = "B+";
            gradePoint = 3.50;
        } else if (average >= 75) {
            grade = "B";
            gradePoint = 3.25;
        } else if (average >= 70) {
            grade = "C+";
            gradePoint = 3.00;
        } else if (average >= 65) {
            grade = "C";
            gradePoint = 2.75;
        } else if (average >= 60) {
            grade = "D+";
            gradePoint = 2.50;
        } else if (average >= 50) {
            grade = "D";
            gradePoint = 2.25;
        } else {
            grade = "F";
            gradePoint = 0.00;
        }
        System.out.printf(
                "Average Marks for %s: %.2f%n",
                student.getName(), average
        );
        System.out.println(
                "Letter Grade for " + student.getName() + ": " + grade
        );

        System.out.printf(
                "Grade point for %s: %.2f%n",
                student.getName(), gradePoint
        );
    }
}