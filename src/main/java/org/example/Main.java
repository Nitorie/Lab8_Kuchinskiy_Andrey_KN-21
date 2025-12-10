package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.println("Введіть рядок (на англійській) :");
                String input = sc.nextLine();

                // Приберемо пробіли і робимо всі літери малими
                String cleaned = input.replace(" ", "").toLowerCase();

                String reversed = "";
                for (int i = cleaned.length() - 1; i >= 0; i--) {
                    reversed += cleaned.charAt(i);
                }

                if (cleaned.equals(reversed)) {
                    System.out.println("Рядок є паліндромом");
                } else {
                    System.out.println("Рядок НЕ є паліндромом");
                }
            }
        }