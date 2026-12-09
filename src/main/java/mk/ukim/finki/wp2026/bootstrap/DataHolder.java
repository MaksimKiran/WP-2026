package mk.ukim.finki.wp2026.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp2026.model.Category;
import mk.ukim.finki.wp2026.model.Manufacturer;
import mk.ukim.finki.wp2026.model.Product;
import mk.ukim.finki.wp2026.model.User;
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


    @PostConstruct
    public void init() {
        categories = new ArrayList<>();
        users = new ArrayList<>();
        products = new ArrayList<>();
        manufacturers = new ArrayList<>();

        categories.add(new Category("Movies", "Movies Category"));
        categories.add(new Category("Books", "Books Category"));

        users.add(new User("elena.atanasoska", "ea", "Elena", "Atanasoska"));
        users.add(new User("darko.sasanski", "ds", "Darko", "Sasanski"));
        users.add(new User("bojana.marojevikj", "bm", "Bojana", "Marojevikj"));

        manufacturers.add(new Manufacturer("Nike", "address1"));
        manufacturers.add(new Manufacturer("Amazon", "address2"));
        manufacturers.add(new Manufacturer("Mango", "address3"));

        products.add(new Product("Sneakers 1", 50.0, 100, ProductLevel.NORMAL, categories.getFirst(), manufacturers.getFirst()));
        products.add(new Product("Sneakers 2", 80.0, 40, ProductLevel.GOLD, categories.get(1), manufacturers.get(1)));

    }
}
