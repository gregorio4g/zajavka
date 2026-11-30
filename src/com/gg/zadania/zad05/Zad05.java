package com.gg.zadania.zad05;

public class Zad05 {
    static void main() {
        System.out.print("\nZadanie 05 01\n");
        int num5_1 = 6;
        if (num5_1 < 1) num5_1 = 1;
        if (num5_1 > 20) num5_1 = 20;
        System.out.printf("%d! = %d%n", num5_1, silnia(num5_1));

    }

    static long silnia(int i) {
        long result = 1;
        for (int j = 2; j <= i; j++) {
            result *= j;
        }
        return result;
    }
}
