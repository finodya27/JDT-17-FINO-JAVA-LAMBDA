package com.indivaragroup.lambda.exam.task.logic;

import com.indivaragroup.lambda.exam.task.dto.Product;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Scenario {
    static void main(String[] args) {
        Product segitiga = new Product("Celana dalam segitiga", "sempak", "Segitiga", "Tipis", "M", 250000, true);
        Product belalai = new Product("Celana dalam belalai", "sempak", "Belalai","Tebal", "M", 600000, false);
        Product swimwear = new Product("Pakaian Renang Tertutup", "Swimwear", "Tertutup","Tipis", "M", 90000, true);
        Product bikini = new Product("Bikini", "Swimwear", "Terbuka", "Tebal", "M", 50000, false);

        List<Product> products = Arrays.asList(segitiga, belalai, swimwear, bikini);
        System.out.println("Skenario Bagus");

//        Step 1 Consumer
        Consumer<List<Product>> showProducts = list -> {
            System.out.println("Daftar Produk");
            for(int i = 0; i < list.size(); i++) {
                Product product = list.get(i);
                System.out.println((i + 1) + ". " + product.getName() + " | "+ product.getCategory() + " | " + product.getModel()+ " | " + product.getMaterial() + " | Rp" + product.getPrice());
            }
        };
        showProducts.accept(products);
        System.out.println("------------------");

//        Step 2 Predicate
        Predicate<Product> isSegitiga = product -> product.getModel().equalsIgnoreCase("Segitiga");
        System.out.println("Apakah ada model Segitiga?");
        boolean found = products.stream().anyMatch(isSegitiga);
        if(found) {
            System.out.println("Ada");
        } else {
            System.out.println("Tidak Ada");
        }
        System.out.println("------------------");

//        Step 3 BiPredicate
        BiPredicate<Product, String> checkSize = (product, size) -> product.getSize().equalsIgnoreCase(size);
        boolean available = products.stream().anyMatch(product -> checkSize.test(product, "M"));
        System.out.println("Apakah ada size M?");
        if (available) {
            System.out.println("Ada");
        } else {
            System.out.println("Tidak Ada");
        }
        System.out.println("------------------");

//        Step 4 Function
        Function<Product, Double> getPrice = product -> product.getPrice();
        System.out.println("Berapa harga untuk produk tersebut?");
        System.out.println(getPrice.apply(segitiga));
        System.out.println("------------------");

//        Step 5 BiFunction
        BiFunction<Product, Product, String> comparePrice = (p1, p2) -> {
                    if(p1.getPrice() > p2.getPrice()) {
                        return p1.getName() + " (Rp" + p1.getPrice() + ") sedangkan " + p2.getName() + " (Rp" + p2.getPrice() + ")";
                    }
                    return p2.getName() + " (Rp" + p2.getPrice() + ") sedangkan " + p1.getName() + " (Rp" + p1.getPrice() + ")";
                };
        System.out.println("Perbandingan harga dengan produk lainnya itu:");
        System.out.println(comparePrice.apply(segitiga, belalai));
        System.out.println("------------------");

//        Step 6 Predicate
        Predicate<Product> priceWillIncrease = product -> product.isTrending();
        System.out.println("Apakah harga " + segitiga.getName() + " kemungkinan naik?");
        boolean result = priceWillIncrease.test(segitiga);
        if(result) {
            System.out.println("Iya");
        } else {
            System.out.println("Tidak");
        }
        System.out.println("------------------");

//        Step 7 Supplier
        Supplier<Product> finalChoice = () -> belalai;
        Product chosenProduct = finalChoice.get();
        Consumer<Product> buyProduct = product -> {
            System.out.println("===== STRUK PEMBELIAN =====");
            System.out.println("Produk : " + product.getName());
            System.out.println("Model  : " + product.getModel());
            System.out.println("Ukuran : " + product.getSize());
            System.out.println("Material : " + product.getMaterial());
            System.out.println("Harga  : Rp" + product.getPrice());
            System.out.println("Trending : " + (product.isTrending() ? "Ya" : "Tidak"));
        };
        buyProduct.accept(chosenProduct);
        System.out.println("------------------");



        System.out.println("Skenario Rena");

//        Step 1 Function + Predicate
        Predicate<Product> swimwearOnly = product -> product.getCategory().equalsIgnoreCase("Swimwear");
        Predicate<Product> bahanTipis = product -> product.getMaterial().equalsIgnoreCase("Tipis");
        Function<List<Product>, List<Product>> filterProduct = list -> list.stream().filter(swimwearOnly).filter(bahanTipis).toList();
        List<Product> renaProduct = filterProduct.apply(products);
        System.out.println("Produk yang sesuai kriteria:");
        renaProduct.forEach(product -> System.out.println("Nama      : " + product.getName() + "\nKategori  : " + product.getCategory() + "\nModel     : " + product.getModel() + "\nMaterial  : " + product.getMaterial() + "\nHarga     : Rp" + product.getPrice()));
        System.out.println("------------------");

//        Step 2 BiConsumer
        BiConsumer<Product, String> recommendation = (product, reason) -> {
            System.out.println("REKOMENDASI TOKO");
            System.out.println("Produk : " + product.getName());
            System.out.println("Alasan : " + reason);
        };
        recommendation.accept(bikini, "Bahan nyaman dan cocok untuk berenang");
        System.out.println("------------------");

//        Step 3 Supplier + Consumer
        Supplier<Product> recommendedProduct = () -> bikini;
        Product selected = recommendedProduct.get();
        Consumer<Product> receiveProduct = product -> {
            System.out.println("Rena setuju dengan rekomendasi toko");
            System.out.println("Produk yang dipilih : " + product.getName());
        };
        receiveProduct.accept(selected);
        System.out.println("------------------");

//        Step 4 Function
        Function<Product, Double> productPrice = Product::getPrice;
        Consumer<String> showPrice = System.out::println;
        showPrice.accept("Harga " + selected.getName() + " adalah Rp" + productPrice.apply(selected));
        System.out.println("------------------");


    }
}
