package tn.esprit.interfaces;

import tn.esprit.entities.Product;

import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public interface Management {
    void displayProducts(List<Product> prds, Consumer<Product> con);
    void displayProductsByFilter(List<Product> prds, Predicate<Product> pre, Consumer<Product> con);
    String returnProductsNames(List<Product> prds, Function<Product, String> fun);
    Product createProduct(Supplier<Product> sup);
    List<Product> sortProductsById(List<Product> prds, Comparator<Product> com);
    Stream<Product> convertToStream(List<Product> prds);
}
