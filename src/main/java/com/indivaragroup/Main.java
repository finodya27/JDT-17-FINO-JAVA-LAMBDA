package com.indivaragroup;

import com.indivaragroup.lambda.exam.interfacing.ExampleInterface;
import com.indivaragroup.lambda.exam.interfacing.ExampleParameterInterface;
import com.indivaragroup.lambda.exam.method.reference.printer.Printer;

import java.util.function.*;

public class Main<T> {
    public void jalankanConsumer(T data) {

        Consumer<T> printer = (input) -> System.out.println("Nilai yang dicetak: " + input);
        printer.accept(data);
    }
    static void main() {


        ExampleInterface exampleInterface = new  ExampleInterface() {
            @Override
            public void run() {
                System.out.println("hello, ini dari anonymous class");
            }
        };
        ExampleInterface exampleInterface1 = () -> System.out.println("Hello, ini dari lambda");

//        Menjalankan
        exampleInterface1.run();
        exampleInterface1.run();


        ExampleParameterInterface exampleParameterInterfaceUpperCase = (String exampleValue) -> exampleValue.toUpperCase();
        ExampleParameterInterface exampleParameterInterfaceLowerCase = (String exampleValue) -> exampleValue.toLowerCase();

        System.out.println(exampleParameterInterfaceLowerCase.runTransform("hello"));
        System.out.println(exampleParameterInterfaceUpperCase.runTransform("hello"));



//        Definisi Consumer(sudah ada di java)
        Consumer<String> printer = (String nama) -> System.out.println("halo" + nama);
        printer.accept("Budi");
        printer.accept("Siti");

//        Biconsumer
        BiConsumer<String, Integer> info = (name, age) ->
        System.out.println(name + " berumur " + age + " tahun");
        info.accept("Budi", 25);

//        Contoh: ubah string menjadi integer (panjang karakter)
        Function<String, Integer> getLength = (text)->  {
//          ini banyak logik kaya method

            return text.length();
        };

//        Mengubah nama menjadi huruf besar
        Function<String, String> toUpper = name -> name.toUpperCase();
        System.out.println(toUpper.apply("budi"));

//        Menggabungkan dua Function dengan andThen()
        Function<String, String> addGreeting = name -> "halo, " + name + "!";
        Function<String, String> greetUpper = toUpper.andThen(addGreeting);

//        Predicate
        Predicate<Integer> isEven = (num) -> num % 2 == 0;

        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));

//        Supplier
        Supplier<Integer> randomNum = () -> (int)(Math.random() * 100);

//        supplier untuk pesan selamat datang
        Supplier<String> greeting = () -> "Selamat datang di kelas java lambda!";
        System.out.println(greeting.get());
//        Output: Selamat datang di kelas java Lambda!

//        Supplier untuk timestamp saat ini
        Supplier<Long> currentTime = () -> System.currentTimeMillis();
        System.out.println("Waktu sekarang: " + currentTime.get());


//        Method Reference
//        membuat object
        Printer printerMethodReference = new Printer("INFO");
//        DENGAN LAMBDA
        Consumer<String> log1 = (msg) -> printerMethodReference.print(msg);
//        dengan method reference (object::methodName)
        Consumer<String> log2 = printerMethodReference::print;

        log1.accept("Aplikasi dimulai");
        log2.accept("Proses selesai");



    }


    public void loggingMonitoring(T error){
        Consumer<T> printer = (name) -> System.out.println("Halo, " + name + "!");
        printer.accept(error);
    }
}
