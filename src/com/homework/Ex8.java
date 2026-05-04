package com.homework;
import java.util.Scanner;


public class Ex8 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        boolean isStudent = scanner.nextBoolean();
        if (isStudent || age < 18)
            System.out.println("20% discount");
        else
            System.out.println("No discount");
    }

}
