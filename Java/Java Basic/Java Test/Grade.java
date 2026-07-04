//WAP to print letter grade of a student by using range of avg marks as per your choice.

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        int n = 5;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks of " + n + " subjects of a Student :");
        double total = 0;
        for (int i = 0; i < n; i++) {
            int marks = sc.nextInt();
            total = total + marks;
        }
        double average = total / n;
        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80 && average < 90) {
            grade = 'B';
        } else if (average >= 70 && average < 80) {
            grade = 'C';
        } else if (average >= 60 && average < 70) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("The student's grade is : " + grade);
        sc.close();
    }
}
