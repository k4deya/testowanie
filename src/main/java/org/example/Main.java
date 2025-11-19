package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static int suma(int a, int b) {
        return a + b;
    }

    public static int liczba(String slowo) {
        char pierwszy = '0';
        char ostatni = '0';

        for (int i = 0; i < slowo.length(); i++) {
            if (Character.isDigit(slowo.charAt(i))) {
                pierwszy = slowo.charAt(i);
                break;
            }
        }

        for (int i = slowo.length() - 1; i >= 0; i--) {
            if (Character.isDigit(slowo.charAt(i))) {
                ostatni = slowo.charAt(i);
                break;
            }
        }

        return Integer.parseInt("" + pierwszy + ostatni);
    }

}