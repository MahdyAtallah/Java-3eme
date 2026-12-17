package tn.esprit.services;

import tn.esprit.entities.Product;
import tn.esprit.interfaces.Management;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ProductManagement implements Management {
    @Override
    public void displayProducts(List<Product> prds, Consumer<Product> con) {
        for (Product prd : prds) {
            con.accept(prd);
        }
    }

    @Override
    public void displayProductsByFilter(List<Product> prds, Predicate<Product> pre, Consumer<Product> con) {
        for (Product prd : prds) {
            if (pre.test(prd)) {
                con.accept(prd);
            }
        }
    }

    @Override
    public String returnProductsNames(List<Product> prds, Function<Product, String> fun) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < prds.size(); i++) {
            sb.append(fun.apply(prds.get(i)));
            if (i < prds.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    @Override
    public Product createProduct(Supplier<Product> sup) {
        return sup.get();
    }

    @Override
    public List<Product> sortProductsById(List<Product> prds, Comparator<Product> com) {
        List<Product> sorted = new ArrayList<>(prds);
        sorted.sort(com);
        return sorted;
    }

    @Override
    public Stream<Product> convertToStream(List<Product> prds) {
        return prds.stream();
    }
}
