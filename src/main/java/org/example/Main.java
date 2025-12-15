package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static int suma(int a, int b) {
        return a + b;
    }

    private static final Map<String, Integer> SLOWA = Map.of(
            "one", 1, "two", 2, "three", 3,
            "four", 4, "five", 5, "six", 6,
            "seven", 7, "eight", 8, "nine", 9
    );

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
    public static int sumaWPliku() {
        File file = new File("txt.txt");
        int suma = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String linia = scanner.nextLine();

                suma += liczba(linia);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Coś nie tak z plikiem");
        }
        return suma;
    }
}