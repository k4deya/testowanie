package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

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
    public static int sumaWPliku() {
        File file = new File("txt.txt");
        int suma = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String linia = scanner.nextLine();

                for (char c : linia.toCharArray()) {
                    if (Character.isDigit(c)) {
                        suma += Character.getNumericValue(c);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Coś nie tak z plikiem");
        }
        return suma;
    }
}