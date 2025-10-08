package com.pluralsight;

import java.util.Scanner;
import java.util.concurrent.ExecutionException;

public class Main {
 public static void main(String []  args) {
     Scanner scanner = new Scanner(System.in);
     String[] quotes = new String[10];
     quotes[0] = "Dream big and dare to fail.";
     quotes[1] = "Every day is a second chance.";
     quotes[2] = "Believe in yourself.";
     quotes[3] = "Stay positive, work hard, make it happen.";
     quotes[4] = "Do what you love.";
     quotes[5] = "Never give up on your dreams.";
     quotes[6] = "Be the change you wish to see.";
     quotes[7] = "Life is short, make it sweet.";
     quotes[8] = "Think positive, be positive.";
     quotes[9] = "You are stronger than you think.";





     while(true) {

         try {
             System.out.print("Pick a number 1 thru 10: ");
             int number = Integer.parseInt(scanner.nextLine());

             System.out.println(quotes[number - 1]);


         } catch (Exception ex) {
             System.out.println("Number not found!");
             System.out.println("Do you want to pick another number? (y/n): ");
             String answer = scanner.nextLine();
             if (answer.equalsIgnoreCase("n")) {
                 System.out.println("Goodbye!");
                 break;
             }

         }

     } } }

