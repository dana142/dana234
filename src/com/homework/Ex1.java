package com.homework;
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int w1 = scanner.nextInt();
        int l1 = scanner.nextInt();
        int w2 = scanner.nextInt();
        int l2 = scanner.nextInt();
        int area1 = w1 * l1;
        int area2 = w2 * l2;
        if (area1 > area2)
            System.out.println("First rectangle");
        else if (area2 > area1)
            System.out.println("Second rectangle");
        else
            System.out.println("Equal");
    }
}

