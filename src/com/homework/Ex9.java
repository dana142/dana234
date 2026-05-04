package com.homework;
import java.util.Scanner;

public class Ex9 {
    public static void main(String[] ergs) {
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();

        int len = password.length();
        if (len < 6)
            System.out.println("Weak password");
        else if (len <= 12)
            System.out.println("Moderate password");
        else
            System.out.println("Strong password");
    }
}
