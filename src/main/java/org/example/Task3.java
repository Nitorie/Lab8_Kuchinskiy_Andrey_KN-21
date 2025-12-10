package org.example;

public class Task3 {
    public static void main(String[] args) {
        String input = "this is a simple test  sadsad adad";

        String smallest = "";
        String largest = "";

        String current = "";

        for (int i = 0; i < input.length(); i++) {

            char c = input.charAt(i);

            if (c != ' ') {
                current += c;
            } else {
                if (!current.equals("")) {

                    if (smallest.equals("") || current.length() < smallest.length()) {
                        smallest = current;
                    }

                    if (largest.equals("") || current.length() > largest.length()) {
                        largest = current;
                    }
                }

                current = "";
            }
        }

        // Проверяем последнее слово (если строка не заканчивается пробелом)
        if (!current.equals("")) {
            if (smallest.equals("") || current.length() < smallest.length()) {
                smallest = current;
            }

            if (largest.equals("") || current.length() > largest.length()) {
                largest = current;
            }
        }

        System.out.println("Найкоротше слово: " + smallest + " (" + smallest.length() + ")");
        System.out.println("Найдовше слово: " + largest + " (" + largest.length() + ")");
    }
}