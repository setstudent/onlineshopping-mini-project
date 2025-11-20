package service;

import java.util.List;
import model.Cart;

public interface CartService {
    boolean addToCart(int memberId, int productId, int quantity);
    List<Cart> getCartByMember(int memberId);
    void deleteCartItem(int memberId, String productName);
    void clearCart(int memberId);
}
