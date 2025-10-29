package com.codegym.exception.exception_examples;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileException {

    public static void main(String[] args) {
        // String filePath = "db-config.properties";
        String filePath = "F:\\codegym\\module-02-advanced-programming-with-java\\sources"
                + "\\lesson-15-exception-handling\\src\\com\\codegym\\exception\\"
                + "exception_examples\\db-config.properties";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int count = 1;
            while ((line = br.readLine()) != null) {
                System.out.println("Line " + count + ": " + line);
                count++;
            }
        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
        }
    }
}
