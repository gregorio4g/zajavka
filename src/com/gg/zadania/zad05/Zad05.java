package com.gg.zadania.zad05;

public class Zad05 {
    static void main(String[] args) {
        System.out.print("\nZadanie 05 01\n");
        int arg01 = getArgInt(args, 0, 1);
        /*int defaultVal01 = 1;
        if (args.length > 0) {
            String s0 = getArgString(args, 0, "1");
            try {
                arg01 = Integer.parseInt(s0);
            } catch (NumberFormatException e) {
                arg01 = defaultVal01;
                System.out.printf("Argument 0 to nie jest liczbą całkowitą: %s. -> Zmieniamy na %d\n", s0, arg01);
            }
        } else {
            arg01 = defaultVal01;
             System.out.printf("Nie ma argumentu 0. -> Zmieniamy na %d\n", arg01);
        }*/
        if (arg01 < 1) arg01 = 1;
        if (arg01 > 20) arg01 = 20;
        System.out.printf("%d! = %d%n", arg01, silnia(arg01));

        System.out.print("\nZadanie 05 02\n");
        String arg02 = getArgString(args, 1, "A");
        /*String defaultVal02 = "A";
        if (args.length > 1) {
            arg02 = args[1];
        } else {
            arg02 = defaultVal02;
            System.out.printf("Nie ma argumentu 0. -> Zmieniamy na %s\n", arg02);
        }*/
        System.out.printf("Słowo: %s " + (palindrom(arg02) ? "" : "nie ") + "jest palindromem.%n", arg02);

        System.out.print("\nZadanie 05 03\n");
        int arg03 = getArgInt(args, 2, 3);
        /*int defaultVal03 = 1;
        if (args.length > 2) {
            String s2 = args[2];
            try {
                arg03 = Integer.parseInt(s2);
            } catch (NumberFormatException e) {
                arg03 = defaultVal03;
                System.out.printf("Argument 0 to nie jest liczbą całkowitą: %s. -> Zmieniamy na %d\n", s2, arg03);
            }
        } else {
            arg03 = defaultVal03;
            System.out.printf("Nie ma argumentu 0. -> Zmieniamy na %d\n", arg03);
        }*/
        if (arg03 < 1) arg03 = 1;
        if (arg03 > 50) arg03 = 50;
        christmasTree(arg03);
    }

    static String getArgString(String[] args, int argumentNumber, String defaultValue) {
        if (args.length > argumentNumber) {
            return args[argumentNumber];
        } else {
            System.out.printf("Nie ma argumentu %d. -> Zmieniamy na %s\n", argumentNumber, defaultValue);
            return defaultValue;
        }
    }

    static int getArgInt(String[] args, int argumentNumber, int defaultValue) {
        int arg;
        String s = getArgString(args, argumentNumber, Integer.toString(defaultValue));
        try {
            arg = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            arg = defaultValue;
            System.out.printf("Argument 0 to nie jest liczbą całkowitą: %s. -> Zmieniamy na %d\n", s, arg);
        }
        return arg;
    }

    static long silnia(int i) {
        long result = 1;
        for (int j = 2; j <= i; j++) {
            result *= j;
        }
        return result;
    }

    static boolean palindrom(String input) {
        StringBuilder sb = new StringBuilder();
        for (int i = input.length()-1; i >= 0 ; i--) {
            sb.append(input.charAt(i));
        }
        return (input.equalsIgnoreCase(sb.toString()));
    }

    static void christmasTree(int num) {
        int start = (num % 2 == 0 ? 2 : 1);
        for (int i = start; i <= num; i += 2) {
            for (int j = 0; j < (num-i)/2; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}
