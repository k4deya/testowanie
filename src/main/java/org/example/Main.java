package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static int suma(int a, int b) {
        return a + b;
    }

    public static int liczba(String slowo) {
        char pierwszy;
        char ostatni;
        char[] charArray = slowo.toCharArray();
        for (int i = 0; i < slowo.length(); i++) {
            if (charArray[i] == '0' || charArray[i] == '1' || charArray[i] == '2' || charArray[i] == '3' || charArray[i] == '4' || charArray[i] == '5' || charArray[i] == '6' || charArray[i] == '7' || charArray[i] == '8' || charArray[i] == '9') {
                pierwszy = charArray[i];
            }
            break;
        }
        for (int i = slowo.length(); i >= 0; i--) {
            if (charArray[i] == '0' || charArray[i] == '1' || charArray[i] == '2' || charArray[i] == '3' || charArray[i] == '4' || charArray[i] == '5' || charArray[i] == '6' || charArray[i] == '7' || charArray[i] == '8' || charArray[i] == '9') {
                ostatni = charArray[i];
            }
            break;
        }
        return 
    }
}