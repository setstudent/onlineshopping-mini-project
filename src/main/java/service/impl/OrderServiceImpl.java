package service.impl;

import dao.OrderDao;
import dao.impl.OrderDaoImpl;
import model.Cart;
import model.Order;
import model.OrderDetail;
import service.OrderService;

import java.util.List;

public class OrderServiceImpl implements OrderService {

    private final OrderDao orderDao = new OrderDaoImpl();

    @Override
    public boolean createOrder(int memberId, List<Cart> cartList, double totalAmount) {
        return orderDao.insertOrder(memberId, cartList, totalAmount);
    }

    @Override
    public List<Order> getOrdersByMember(int memberId) {
        return orderDao.getOrdersByMember(memberId);
    }

    @Override
    public List<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        return orderDao.getOrderDetailsByOrderId(orderId);
    }
}
