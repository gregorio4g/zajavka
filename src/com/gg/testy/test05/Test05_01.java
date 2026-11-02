package com.gg.testy.test05;

import static com.gg.testy.test05.TakNie.TAK;

public class Test05_01 {
    static void main() {
        byte a = 15;
        short b = 25;
        int c = 128;
        long d = 256L;
        char e = 'e';
        float f = 12.9f;
        double g = 13.9;
        TakNie h = TAK;
        String i = "hello";

        switch(a) {
            case 12:
                System.out.println("a) byte");
                break;
            default:
                System.out.println("a) byte default");
        }

        switch(b) {
            case 12:
                System.out.println("b) short");
                break;
            default:
                System.out.println("b) short default");
        }

        switch(c) {
            case 12:
                System.out.println("c) int");
                break;
            default:
                System.out.println("c) int default");
        }

//        switch(d) {
//            case 12L:
//                System.out.println("d) double");
//                break;
//            default:
//                System.out.println("d) double default");
//        }
//
        switch(e) {
            case 'e':
                System.out.println("e) char");
                break;
            default:
                System.out.println("e) char default");
        }

//        switch(f) {
//            case 12.9f:
//                System.out.println("f) float");
//                break;
//            default:
//                System.out.println("f) float default");
//        }
//
//        switch(g) {
//            case 13.9:
//                System.out.println("g) double");
//                break;
//            default:
//                System.out.println("g) double default");
//        }
//
        switch(h) {
            case TAK:
                System.out.println("h) enum");
                break;
            default:
                System.out.println("h) enum default");
        }

        switch (i) {
            case "allo":
                System.out.println("i) String allo");
                break;
            case "hello":
                System.out.println("i) String hello");
        }
    }

}

