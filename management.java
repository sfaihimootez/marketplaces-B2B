import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.*;
import java.util.stream.Stream;
import java.util.stream.Collectors;

public class Product management implements management {

    // Affiche tous les produits avec le Consumer fourni
    @Override
    public void displayProducts(List<Product> products, Consumer<Product> con) {
        for (Product product : products) {
            con.accept(product);
        }
    }

    // Affiche les produits filtrés avec le Predicate
    @Override
    public void displayProductsByFilter(List<Product> products, Predicate<Product> pre, Consumer<Product> con) {
        for (Product product : products) {
            if (pre.test(product)) {
                con.accept(product);
            }
        }
    }

    // Retourne une chaîne avec les noms des produits formatés par la Function
    @Override
    public String returnProductsNames(List<Product> products, Function<Product, String> fun) {
        StringBuilder result = new StringBuilder();
        for (Product product : products) {
            result.append(fun.apply(product));
            // Ajouter un séparateur sauf pour le dernier élément
            if (products.indexOf(product) < products.size() - 1) {
                result.append(", ");
            }
        }
        return result.toString();

        // Alternative avec Stream API:
        // return products.stream()
        //        .map(fun)
        //        .collect(Collectors.joining(", "));
    }

    // Crée un produit avec le Supplier fourni
    @Override
    public Product createProduct(Supplier<Product> sup) {
        return sup.get();
    }

    // Trie les produits par ID avec le Comparator fourni
    @Override
    public List<Product> sortProductsById(List<Product> products, Comparator<Product> com) {
        List<Product> sortedList = new ArrayList<>(products);
        sortedList.sort(com);
        return sortedList;
    }

    // Convertit la liste de produits en Stream
    @Override
    public Stream<Product> convertToStream(List<Product> products) {
        return products.stream();
    }
}
