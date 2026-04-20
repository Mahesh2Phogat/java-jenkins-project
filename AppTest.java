package com.example;

public class AppTest {
    public static void main(String[] args) {
        if (App.add(2, 3) == 5) {
            System.out.println("Test PASSED");
        } else {
            System.out.println("Test FAILED");
            System.exit(1);
        }
    }
}