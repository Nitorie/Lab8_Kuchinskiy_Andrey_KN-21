package org.example;

public class Task4 {
    public static void main(String[] args) {
        String input = "test-ggg_sadasd";
        String output = "";

        boolean upper = false;

        for (char c : input.toCharArray()) {
            if (c == '-' || c == '_') {
                upper = true;
            } else {
                if (upper) {
                    output += Character.toUpperCase(c);
                    upper = false;
                } else {
                    output += c;
                }
            }
        }

        System.out.println("camel case : " + output);
    }
}
