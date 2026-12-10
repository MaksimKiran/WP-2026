package mk.ukim.finki.wp2026.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp2026.model.*;
import mk.ukim.finki.wp2026.model.enums.ProductLevel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Category> categories = null;
    public static List<User> users = null;
    public static List<Product> products = null;
    public static List<Manufacturer> manufacturers = null;
    public static List<ShoppingCart> shoppingCarts = null;


    @PostConstruct
    public void init() {
        categories = new ArrayList<>();
        users = new ArrayList<>();
        products = new ArrayList<>();
        manufacturers = new ArrayList<>();
        shoppingCarts = new ArrayList<>();

        categories.add(new Category("Clothes", "Clothes Category"));
        categories.add(new Category("Books", "Books Category"));

        users.add(new User("elena.atanasoska", "ea", "Elena", "Atanasoska"));
        users.add(new User("darko.sasanski", "ds", "Darko", "Sasanski"));
        users.add(new User("bojana.marojevikj", "bm", "Bojana", "Marojevikj"));

        manufacturers.add(new Manufacturer("Nike", "address1"));
        manufacturers.add(new Manufacturer("Amazon", "address2"));
        manufacturers.add(new Manufacturer("Mango", "address3"));

        products.add(new Product("Sneakers 1", 50.0, 100, ProductLevel.NORMAL, categories.getFirst(), manufacturers.getFirst()));
        products.add(new Product("Sneakers 2", 80.0, 40, ProductLevel.GOLD, categories.getFirst(), manufacturers.get(1)));
        products.add(new Product("Sneakers 3", 2500.00, 10, ProductLevel.DISCOUNT, categories.getFirst(), manufacturers.getFirst()));
    }
}
