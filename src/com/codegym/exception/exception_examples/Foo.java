package com.codegym.exception.exception_examples;

public class Foo {
    
    public static void main(String[] args) {
        try {
            return;
        } finally {
            System.out.println("Finally");
        }
    }
}
