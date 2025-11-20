package controller;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.Cart;
import model.Order;
import model.OrderDetail;
import service.OrderService;
import service.impl.OrderServiceImpl;

public class OrderController {

    private final OrderService orderService = new OrderServiceImpl();

    public boolean createOrder(int memberId, List<Cart> cartList, double totalAmount) {
        return orderService.createOrder(memberId, cartList, totalAmount);
    }

    public void loadOrders(DefaultTableModel model, int memberId) {
        model.setRowCount(0);
        List<Order> orders = orderService.getOrdersByMember(memberId);
        for (Order o : orders) {
            model.addRow(new Object[]{o.getOrderId(), o.getOrderDate(), o.getTotalAmount()});
        }
    }

    public List<OrderDetail> getOrderDetails(int orderId) {
        return orderService.getOrderDetailsByOrderId(orderId);
    }
}
