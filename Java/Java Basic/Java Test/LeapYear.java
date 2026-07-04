//WAP to check if the given year is leap year or not, and if it's not a leap year then write a code for how to make it as a leap year

import java.util.Scanner;

public class LeapYear {

    public static void ConvertToLeapYear(int year) {
        while (true) {
            if (!(checkLeapYear(year))) {
                year = year + 1;
                if (checkLeapYear(year)) {
                    System.out.println("The year converts to a Leap year: " + year);
                    break;
                }
            }
        }
    }

    public static boolean checkLeapYear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year : ");
        int year = sc.nextInt();
        if (checkLeapYear(year)) {
            System.out.println("The Year is a Leap year");
        } else {
            System.out.println("The Year is not a Leap year");
            ConvertToLeapYear(year);
        }
        sc.close();
    }
}
