package tn.esprit.main;

import tn.esprit.entities.Product;
import tn.esprit.services.ProductManagement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        ProductManagement pm = new ProductManagement();

        List<Product> prdLst = new ArrayList<>();
        prdLst.add(pm.createProduct(() -> new Product(3, "Laptop", 2400.0)));
        prdLst.add(pm.createProduct(() -> new Product(1, "Mouse", 45.5)));
        prdLst.add(pm.createProduct(() -> new Product(4, "Keyboard", 120.0)));
        prdLst.add(pm.createProduct(() -> new Product(2, "Monitor", 850.0)));

        System.out.println("All products");
        pm.displayProducts(prdLst, prd -> System.out.println(prd));

        System.out.println("\nPrice > 100");
        pm.displayProductsByFilter(prdLst, prd -> prd.getPrix() > 100, System.out::println);

        System.out.println("\nProduct names");
        String names = pm.returnProductsNames(prdLst, Product::getNom);
        System.out.println(names);

        System.out.println("\nSort by id");
        List<Product> sorted = pm.sortProductsById(prdLst, Comparator.comparingInt(Product::getId));
        pm.displayProducts(sorted, System.out::println);

        System.out.println("\nPrice <= 900");
        Stream<Product> st = pm.convertToStream(prdLst);
        st.filter(prd -> prd.getPrix() <= 900).forEach(System.out::println);
    }
}
