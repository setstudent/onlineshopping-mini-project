package service.impl;

import dao.CartDao;
import dao.impl.CartDaoImpl;
import model.Cart;
import service.CartService;
import java.util.List;

public class CartServiceImpl implements CartService {

    private final CartDao cartDao = new CartDaoImpl();

    @Override
    public boolean addToCart(int memberId, int productId, int quantity) {
        return cartDao.insertCartItem(memberId, productId, quantity);
    }

    @Override
    public List<Cart> getCartByMember(int memberId) {
        return cartDao.getCartByMember(memberId);
    }

    @Override
    public void deleteCartItem(int memberId, String productName) {
        cartDao.deleteCartItem(memberId, productName);
    }

    @Override
    public void clearCart(int memberId) {
        cartDao.clearCart(memberId);
    }
}
