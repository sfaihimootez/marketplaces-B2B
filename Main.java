import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Comparator;
import java.util.Random;

public class Main {

    // Classe Product
    static class Product {
        private int id;
        private String nom;
        private double prix;

        // Constructeurs
        public Product() {}

        public Product(int id, String nom, double prix) {
            this.id = id;
            this.nom = nom;
            this.prix = prix;
        }

        // Getters et Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }

        public double getPrix() { return prix; }
        public void setPrix(double prix) { this.prix = prix; }

        @Override
        public String toString() {
            return "Product{id=" + id + ", nom='" + nom + "', prix=" + prix + "}";
        }
    }

    // Interface Management
    interface Management {
        void displayProducts(List<Product> products, Consumer<Product> con);
        void displayProductsByFilter(List<Product> products, Predicate<Product> pre, Consumer<Product> con);
        String returnProductsNames(List<Product> products, Function<Product, String> fun);
        Product createProduct(Supplier<Product> sup);
        void sortProductsById(List<Product> products, Comparator<Product> com);
    }

    // Classe ProductManagement
    static class ProductManagement implements Management {

        @Override
        public void displayProducts(List<Product> products, Consumer<Product> con) {
            for (Product p : products) {
                con.accept(p);
            }
        }

        @Override
        public void displayProductsByFilter(List<Product> products, Predicate<Product> pre, Consumer<Product> con) {
            for (Product p : products) {
                if (pre.test(p)) {
                    con.accept(p);
                }
            }
        }

        @Override
        public String returnProductsNames(List<Product> products, Function<Product, String> fun) {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < products.size(); i++) {
                result.append(fun.apply(products.get(i)));
                if (i < products.size() - 1) {
                    result.append(", ");
                }
            }
            return result.toString();
        }

        @Override
        public Product createProduct(Supplier<Product> sup) {
            return sup.get();
        }

        @Override
        public void sortProductsById(List<Product> products, Comparator<Product> com) {
            // Tri par bulles (comme dans le code C)
            for (int i = 0; i < products.size() - 1; i++) {
                for (int j = 0; j < products.size() - i - 1; j++) {
                    if (com.compare(products.get(j), products.get(j + 1)) > 0) {
                        Product temp = products.get(j);
                        products.set(j, products.get(j + 1));
                        products.set(j + 1, temp);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        // Initialisation
        Management mgmt = new ProductManagement();
        List<Product> produits = new ArrayList<>();

        // Création des produits
        produits.add(new Product(3, "Ordinateur", 1200.99));
        produits.add(new Product(1, "Telephone", 899.50));
        produits.add(new Product(2, "Tablette", 450.75));
        produits.add(new Product(5, "Imprimante", 350.00));
        produits.add(new Product(4, "Souris", 49.99));

        System.out.println("=== GESTION DES PRODUITS ===\n");

        // 1. Affichage de tous les produits
        System.out.println("1. Tous les produits:");
        Consumer<Product> printProduct = p ->
                System.out.println("- " + p.getNom() + " (ID: " + p.getId() + ", Prix: " + p.getPrix() + "€)");
        mgmt.displayProducts(produits, printProduct);

        // 2. Affichage filtré (prix > 500€)
        System.out.println("\n2. Produits de plus de 500€:");
        Predicate<Product> filterByPrice = p -> p.getPrix() > 500.0;
        Consumer<Product> printProductDetails = p ->
                System.out.println("Détails: " + p.getNom() + " - " + p.getPrix() + "€");
        mgmt.displayProductsByFilter(produits, filterByPrice, printProductDetails);

        // 3. Concaténation des noms
        System.out.println("\n3. Noms des produits:");
        Function<Product, String> getNameOnly = p -> p.getNom();
        String noms = mgmt.returnProductsNames(produits, getNameOnly);
        System.out.println(noms);

        // 4. Noms en majuscules
        System.out.println("\n4. Noms en majuscules:");
        Function<Product, String> toUpperCaseName = p -> p.getNom().toUpperCase();
        noms = mgmt.returnProductsNames(produits, toUpperCaseName);
        System.out.println(noms);

        // 5. Création d'un nouveau produit
        System.out.println("\n5. Création d'un produit:");
        Random rand = new Random();
        Supplier<Product> createRandomProduct = () -> {
            int newId = 100 + rand.nextInt(900);
            double price = 100.0 + rand.nextDouble() * 1000;
            return new Product(newId, "Produit_" + newId, price);
        };

        Product nouveau = mgmt.createProduct(createRandomProduct);
        System.out.print("Nouveau produit créé: ");
        printProduct.accept(nouveau);

        // Ajout du nouveau produit à la liste
        produits.set(0, nouveau);

        // 6. Tri par ID
        System.out.println("\n6. Tri des produits par ID:");
        System.out.println("Avant le tri:");
        mgmt.displayProducts(produits, printProduct);

        Comparator<Product> compareById = (p1, p2) -> Integer.compare(p1.getId(), p2.getId());
        mgmt.sortProductsById(produits, compareById);

        System.out.println("\nAprès le tri par ID:");
        mgmt.displayProducts(produits, printProduct);

        // 7. Tri par prix
        System.out.println("\n7. Tri par prix:");
        // Création d'une copie pour le tri par prix
        List<Product> produitsCopie = new ArrayList<>(produits);

        // Tri par prix avec Comparator
        Comparator<Product> compareByPrice = (p1, p2) -> Double.compare(p1.getPrix(), p2.getPrix());
        for (int i = 0; i < produitsCopie.size() - 1; i++) {
            for (int j = 0; j < produitsCopie.size() - i - 1; j++) {
                if (compareByPrice.compare(produitsCopie.get(j), produitsCopie.get(j + 1)) > 0) {
                    Product temp = produitsCopie.get(j);
                    produitsCopie.set(j, produitsCopie.get(j + 1));
                    produitsCopie.set(j + 1, temp);
                }
            }
        }

        mgmt.displayProducts(produitsCopie, printProduct);

        // 8. Filtre produits moins chers
        System.out.println("\n8. Produits moins de 1000€:");
        Predicate<Product> filterByCheap = p -> p.getPrix() < 1000.0;
        mgmt.displayProductsByFilter(produits, filterByCheap, printProductDetails);

        System.out.println("\n=== FIN DU PROGRAMME ===");
    }
}
