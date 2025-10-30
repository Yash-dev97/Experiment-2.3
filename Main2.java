import java.util.*;
import java.util.stream.*;

class Product {
    String name;
        double price;
            
                Product(String name, double price) {
                        this.name = name;
                                this.price = price;
                                    }
                                        
                                            @Override
                                                public String toString() {
                                                        return name + " ($" + price + ")";
                                                            }
                                                            }

                                                            public class Main2 {
                                                                public static void main(String[] args) {
                                                                        List<Product> products = Arrays.asList(
                                                                                    new Product("Laptop", 1200),
                                                                                                new Product("Phone", 800),
                                                                                                            new Product("Tablet", 600),
                                                                                                                        new Product("Monitor", 300)
                                                                                                                                );

                                                                                                                                        // Filter products above $500 and sort by price ascending
                                                                                                                                                List<Product> result = products.stream()
                                                                                                                                                            .filter(p -> p.price > 500)
                                                                                                                                                                        .sorted(Comparator.comparingDouble(p -> p.price))
                                                                                                                                                                                    .collect(Collectors.toList());

                                                                                                                                                                                            System.out.println("Filtered & Sorted Products:");
                                                                                                                                                                                                    result.forEach(System.out::println);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        }
