package org.example;

public class Task5 {

    public static void main(String[] args) {

        String input = "i hate sniggers and biggers";
        String bad1 = "sniggers";
        String bad2 = "biggers";

        String cens1 = "********";
        String cens2 = "*******";

        String result = "";

        int i = 0;
        while (i < input.length()) {

            if (i + bad1.length() <= input.length() &&
                    input.substring(i, i + bad1.length()).equals(bad1)) {

                result += cens1;
                i += bad1.length();

            } else if (i + bad2.length() <= input.length() &&
                    input.substring(i, i + bad2.length()).equals(bad2)) {

                result += cens2;
                i += bad2.length();

            } else {
                result += input.charAt(i);
                i++;
            }
        }

        System.out.println("Censored: " + result);
    }
}
