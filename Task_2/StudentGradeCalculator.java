package Task_2;

import java.util.*;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, Integer> marks = new HashMap<>();

        System.out.println("enter the marks of subject math");
        marks.put("math", input.nextInt());

        System.out.println("enter the marks of subject english");
        marks.put("english", input.nextInt());

        System.out.println("enter the marks of subject hindi");
        marks.put("hindi", input.nextInt());

        System.out.println("enter the marks of subject science");
        marks.put("science", input.nextInt());

        System.out.println("enter the marks of subject geography");
        marks.put("geography", input.nextInt());
        int length = marks.size();

        int totalMarks = 0;
        for (int mark : marks.values()) {
            totalMarks += mark;
        }

        double avgMarks = totalMarks / length;
        String grade = "";
        if (avgMarks >= 90) {
            grade = "A";
        } else if (avgMarks < 90 && avgMarks > 75) {
            grade = "B";
        } else if (avgMarks < 75 && avgMarks > 50) {
            grade = "C";
        } else if (avgMarks < 50 && avgMarks > 35) {
            grade = "D";

        } else {
            grade = "F";
        }
        System.out.println("Student's total marks are : " + totalMarks);
        System.out.println("Student's average marks are : " + avgMarks);
        System.out.println("Student's  marks percentage are : " + totalMarks / 600 * 100);
        System.out.println("Student's graede is :" + grade);

    }

}
