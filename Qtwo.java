package Assign_1;
import java.util.*;

public class Qtwo {
//  Write a program to input start year and end year from the user
// -	Print all leap years between them but only if the sum of digits of 
//      the year is divisible by 4.

    public static void leapPrinter(int y1, int y2){
        if(y1 > y2){
            int temp = y1;
            y1 = y2;
            y2 = temp;
        }
        System.out.println("\nLeap year with sum of digits divisble by 4 between years "+y1+" & " +y2+" are:");
        for (int y = y1; y <= y2; y++) {
            if(leapYear(y)){
                if(sumDigits(y)%4 == 0){
                    System.out.println(y);
                }
            }
        }
    }
    public static boolean leapYear(int year){
        if(year%4==0){
            if(year%100==0 && year%400 !=0){
                return false;
            }
            return true;
        }
        return false;
    }
    public static int sumDigits(int year){
        int sum = 0;
        while(year > 0){
            int digit = year%10;
            sum += digit;
            year /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("\nEnter Start Year: ");
        int yearStart = s.nextInt();
        System.out.print("Enter End Year: ");
        int yearEnd = s.nextInt();
        leapPrinter(yearStart, yearEnd);
    }
}
