/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaarraysandcollectionsdemo;

import java.util.Arrays;
import java.util.ArrayList;

public class JavaArraysAndCollectionsDemo {
    
    // Enum for Q5
    enum Day { MONDAY, TUESDAY, WEDNESDAY }
    enum Level { LOW, MEDIUM, HIGH }
    
    public static void main(String[] args) {
        System.out.println("=== Q1: Two-Dimensional Array ===");
        question1();
        
        System.out.println("\n=== Q2: Arrays Utility Methods ===");
        question2();
        
        System.out.println("\n=== Q3: Comparing and Filling Arrays ===");
        question3();
        
        System.out.println("\n=== Q4: ArrayList Operations ===");
        question4();
        
        System.out.println("\n=== Q5: Enum Usage ===");
        question5();
    }
    
    // Q1: Two-Dimensional Array
    static void question1() {
        int[][] array2D = new int[3][4];
        System.out.println("Number of rows: " + array2D.length);
        System.out.println("Number of columns: " + array2D[0].length);
        
        System.out.println("Array elements (default values):");
        for (int i = 0; i < array2D.length; i++) {
            for (int j = 0; j < array2D[i].length; j++) {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    // Q2: Arrays Utility Methods
    static void question2() {
        int[] numbers = {10, 2, 45, 7, 30};
        Arrays.sort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));
        
        int[] searchArray = {5, 10, 20, 30, 40};
        int index = Arrays.binarySearch(searchArray, 30);
        System.out.println("Index of 30: " + index);
    }
    
    // Q3: Comparing and Filling Arrays
    static void question3() {
        int[] array1 = {1, 2, 3};
        int[] array2 = {1, 2, 3};
        boolean areEqual = Arrays.equals(array1, array2);
        System.out.println("Arrays are equal: " + areEqual);
        
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 7);
        System.out.println("Filled array: " + Arrays.toString(filledArray));
    }
    
    // Q4: ArrayList Operations
    static void question4() {
        ArrayList<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Diana");
        students.add("Eve");
        
        System.out.println("Student names:");
        for (String student : students) {
            System.out.println(student);
        }
        
        students.add(2, "Tom");
        students.remove(1);
        System.out.println("Updated list: " + students);
    }
    
    // Q5: Enum Usage
    static void question5() {
        System.out.println("Day constants with ordinal values:");
        for (Day day : Day.values()) {
            System.out.println(day + ": " + day.ordinal());
        }
        
        Level highLevel = Level.valueOf("HIGH");
        Level mediumLevel = Level.MEDIUM;
        int comparison = highLevel.compareTo(mediumLevel);
        System.out.println("HIGH compared to MEDIUM: " + comparison);
    }
}
