
package com.bookshop.controller;

import com.bookshop.model.Cart;
import com.bookshop.model.User;
import com.bookshop.model.Book;
import com.bookshop.service.CartService;
import com.bookshop.service.UserService;
import com.bookshop.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @Autowired
    private BookService bookService;

    @GetMapping("/{userId}")
    public List<Cart> getCart(@PathVariable int userId) {
        return cartService.getCartByUser(userId);
    }

    @PostMapping("/add")
    public Cart addToCart(@RequestParam int userId,
                          @RequestParam int bookId,
                          @RequestParam int quantity) {
        User user = userService.getUserById(userId);
        Book book = bookService.getBookById(bookId);
        return cartService.addToCart(user, book, quantity);
    }

    @DeleteMapping("/{cartId}")
    public void removeFromCart(@PathVariable int cartId) {
        cartService.removeFromCart(cartId);
    }
}