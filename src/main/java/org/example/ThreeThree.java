package org.example;

import java.util.Scanner;

public class ThreeThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int counter=0;
        int index = 0;

        System.out.println("Provide the string to be verified: ");
        String toBeVerified = scanner.nextLine().toLowerCase().replace(" ","");

        System.out.println("Now, provide the character to be checked in: ");
        String character = scanner.next().toLowerCase();

        if (toBeVerified.isEmpty())
            throw new RuntimeException("Expected character does not exist in the string");
        else {
            if (character.length() != 1) {
                System.out.println("Please enter exactly one character.");
                return;
            }
            do {
                if (toBeVerified.charAt(index) == character.charAt(0))
                    counter++;

                index++;

            } while (index < toBeVerified.length());

            System.out.println(character + " appears " + counter + " time(s) in " + toBeVerified + " string");
        }
    }
}