/*
8. Convert days to years, weeks, and days

Write a C program to convert specified days into years, weeks and days.
Note: Ignore leap year.

Test Data :
Number of days : 1329
Expected Output :
Years: 3
Weeks: 33
Days: 3
*/

import java.util.Scanner;

public class Exercise8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Number of days : ");
        int days = scanner.nextInt();
        int years = days / 365;
        days = days % 365;
        int weeks = days / 7;
        days = days % 7;
        System.out.printf("Years: %d\n", years);
        System.out.printf("Weeks: %d\n", weeks);
        System.out.printf("Days: %d\n", days);
    }
}