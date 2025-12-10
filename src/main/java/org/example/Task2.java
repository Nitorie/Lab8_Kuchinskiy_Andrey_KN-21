package org.example;
import java.util.Scanner;
public class Task2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Введіть рядок (на англійській) :");
            String input = sc.nextLine();

            String reversed = "";
            for (int i = input.length() - 1; i >= 0; i--) {
                reversed += input.charAt(i);
            }

            System.out.println("Перевернутий рядок: " + reversed);
        }
    }

