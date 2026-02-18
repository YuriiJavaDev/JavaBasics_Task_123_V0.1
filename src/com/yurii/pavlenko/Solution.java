package com.yurii.pavlenko;

/**
 * JavaBasics_Task_123_V0.1
 * Demonstrates escaping of backslashes in file paths.
 */
public class Solution {
    public static void main(String[] args) {
        // We use double backslashes because '\' is a special escape character in Java strings.
        String javaPath = "C:\\Program Files\\Java";

        System.out.println("javaPath - " + javaPath);
    }
}