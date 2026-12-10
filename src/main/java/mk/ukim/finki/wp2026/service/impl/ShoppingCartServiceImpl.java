package mk.ukim.finki.wp2026.service.impl;

import mk.ukim.finki.wp2026.model.Product;
import mk.ukim.finki.wp2026.model.ShoppingCart;
import mk.ukim.finki.wp2026.model.User;
import mk.ukim.finki.wp2026.model.enums.ShoppingCartStatus;
import mk.ukim.finki.wp2026.model.exceptions.ProductAlreadyInShoppingCartException;
import mk.ukim.finki.wp2026.model.exceptions.ShoppingCartNotFoundException;
import mk.ukim.finki.wp2026.model.exceptions.UserNotFoundException;
import mk.ukim.finki.wp2026.repository.ShoppingCartRepository;
import mk.ukim.finki.wp2026.repository.UserRepository;
import mk.ukim.finki.wp2026.service.PriceCalculator;
import mk.ukim.finki.wp2026.service.ProductService;
import mk.ukim.finki.wp2026.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final UserRepository userRepository;
    private final ProductService productService;
    private final PriceCalculator priceCalculator;

    public ShoppingCartServiceImpl(ShoppingCartRepository shoppingCartRepository, UserRepository userRepository,ProductService productService, @Qualifier("levelDiscountPriceCalculator") PriceCalculator priceCalculator) {
            this.shoppingCartRepository = shoppingCartRepository;
            this.userRepository = userRepository;
            this.productService = productService;
            this.priceCalculator = priceCalculator;
        }

    @Override
    public ShoppingCart getActiveShoppingCart(String username) {
        return shoppingCartRepository
                .findByUsernameAndStatus(username, ShoppingCartStatus.CREATED)
                .orElseGet(() -> {
                    User user = this.userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException(username));
                    return this.shoppingCartRepository.save(new ShoppingCart(user));
                });
    }

    @Override
    public List<Product> listAllProductsInShoppingCart(Long cartId) {
        ShoppingCart cart = shoppingCartRepository.findById(cartId).orElseThrow(() -> new ShoppingCartNotFoundException(cartId));
        return cart.getProducts();
    }

    @Override
    public ShoppingCart addProductToShoppingCart(String username, Long productId) {
        Product product = productService.findById(productId);
        ShoppingCart shoppingCart = getActiveShoppingCart(username);

        if (shoppingCart.getProducts().stream().anyMatch(p -> p.getId().equals(productId))) {
            throw new ProductAlreadyInShoppingCartException(productId, username);
        }

        shoppingCart.getProducts().add(product);
        return this.shoppingCartRepository.save(shoppingCart);
    }

    @Override
    public Double getTotalPrice(Long cartId) {
        return priceCalculator.calculateTotal(listAllProductsInShoppingCart(cartId));
    }
}
