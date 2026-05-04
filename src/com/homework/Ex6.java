package com.homework;
import java.util.Scanner;

public class Ex6 {
    public static void main(String[] ergs){
        Scanner scanner = new Scanner(System.in);
        int year = scanner.nextInt();
        if ((year % 4 ==0 && year % 100 !=0) || (year % 400 ==0))
            System.out.println("Leap Year");
        else
            System.out.println("Not a Leap Year");
    }
}
