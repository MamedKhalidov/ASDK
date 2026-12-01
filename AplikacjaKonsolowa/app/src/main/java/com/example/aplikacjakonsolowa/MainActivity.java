package com.example.aplikacjakonsolowa;

import java.util.Scanner;

public class MainActivity{
    static int[] liczby = new int[10];

    public static void sortuj() {
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9 - 1; j++) {

                if (liczby[j] < liczby[j + 1]) {
                    int pomoc = liczby[j];
                    liczby[j] = liczby[j + 1];
                    liczby[j + 1] = pomoc;
                }
            }
        }
    }
    public static void wyswietl(){
        for(int i = 0; i < 10; i++){
            System.out.println(liczby[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj 10 liczb calkowitych: ");

        for (int i = 0; i < 10; i++){
            System.out.println("Podaj liczbe: " + (i + 1) + ": ");
            liczby[i] = scanner.nextInt();
        }
        sortuj();

        System.out.println("Liczby posortowane malejaco");

        scanner.close();
    }

}
