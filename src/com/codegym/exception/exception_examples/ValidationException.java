package com.codegym.exception.exception_examples;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidationException {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter your grade: ");
            double grade = scanner.nextDouble();

            if (age <= 0) {
                throw new IllegalArgumentException("Age must be larger than 0!");
            }

            if (grade < 0 || grade > 10) {
                throw new IllegalArgumentException("Grade must be >= 0 and <= 10");
            }

            System.out.println("Your age is: " + age);
            System.out.println("Your grade is: " + grade);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter age is valid number!");
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter grade is valid number!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
