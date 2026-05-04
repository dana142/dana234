package com.homework;
import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        if ( age < 12) {
            System.out.println("Ticket: $5");
        }
        else if (age <= 60){
            System.out.println("Ticket: $10");
        }
        else{
            System.out.println("Ticket: $7");
        }
    }
}
