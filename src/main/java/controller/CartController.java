package controller;

import model.Cart;
import service.CartService;
import service.impl.CartServiceImpl;
import java.util.List;

public class CartController {

    private final CartService cartService = new CartServiceImpl();

    public boolean addToCart(int memberId, int productId, int quantity) {
        System.out.println("新增購物車商品：member=" + memberId + ", product=" + productId + ", qty=" + quantity);
        return cartService.addToCart(memberId, productId, quantity);
    }

    public List<Cart> getCartByMember(int memberId) {
        return cartService.getCartByMember(memberId);
    }

    public void deleteCartItem(int memberId, String productName) {
        cartService.deleteCartItem(memberId, productName);
    }

    public void clearCart(int memberId) {
        cartService.clearCart(memberId);
    }
}
