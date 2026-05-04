package com.homework;
import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = scanner.nextInt();
        if (num % 2 ==0) {
            System.out.println("Even" );
        }
        else{
            System.out.println("Odd");
        }
    }

}
