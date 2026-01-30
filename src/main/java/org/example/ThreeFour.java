package org.example;

import java.util.Scanner;

public class ThreeFour {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder reversed = new StringBuilder();

        System.out.println("Provide the string to be reversed: ");
        String toBeVerified = scanner.nextLine().toLowerCase().replace(" ","");

        if(toBeVerified.length() < 1) {
            System.out.println("Please enter a non-emtpy string");
            return;
        }

        for (int i= toBeVerified.length()-1; i>=0; i--)
            reversed.append(toBeVerified.charAt(i));

        System.out.println("This is the reversed string: "+reversed);
    }
}