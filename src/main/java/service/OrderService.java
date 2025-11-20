package service;

import java.util.List;
import model.Cart;
import model.Order;
import model.OrderDetail;

public interface OrderService {
    boolean createOrder(int memberId, List<Cart> cartList, double totalAmount);
    List<Order> getOrdersByMember(int memberId);
    List<OrderDetail> getOrderDetailsByOrderId(int orderId);
}
