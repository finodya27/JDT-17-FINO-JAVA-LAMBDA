package com.indivaragroup.lambda.exam.method.reference.lazy;

public class NotLazyExample {
//    Method ini menerima string biasa
    static void log(boolean debug, String message) {
        if (debug) {
            System.out.println("DEBUG: " + message);
        }
    }

    static String heavyOperation() {
        System.out.println("(operasi berat dijalankan ....)");
        return "hasil operasi berat";
    }

    public static void getNormalNotLazyMethod(String[] args) {
        boolean debugMode = false;

//        MASALAH: heavyoperation() SELALU dijalankan,
//        meskipun debugMode = false dan hasilnya tidak dipakai!
        log(debugMode, heavyOperation());
//        output: (operasi berat dijalankan...)
//        padahal debug = flase, jadi tidak perlu!1
    }
}
