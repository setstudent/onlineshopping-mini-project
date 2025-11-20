package controller;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Cart;
import service.CartService;
import service.impl.CartServiceImpl;
import java.awt.*;
import java.util.List;

public class CartFrame extends JFrame {

    private JTable table;
    private CartService cartService = new CartServiceImpl();
    private int memberId; // 登入會員ID

    public CartFrame(int memberId) {
        this.memberId = memberId;

        setTitle("購物車");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("我的購物車", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 20));
        add(lblTitle, BorderLayout.NORTH);

        String[] cols = {"商品名稱", "單價", "數量", "小計"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        loadCart(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnClear = new JButton("清空購物車");
        btnClear.addActionListener(e -> {
            cartService.clearCart(memberId);
            loadCart(model);
        });

        JPanel bottom = new JPanel();
        bottom.add(btnClear);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadCart(DefaultTableModel model) {
        model.setRowCount(0);
        List<Cart> list = cartService.getCartByMember(memberId);
        double total = 0;
        for (Cart c : list) {
            double subtotal = c.getPrice() * c.getQuantity();
            total += subtotal;
            model.addRow(new Object[]{c.getProductName(), c.getPrice(), c.getQuantity(), subtotal});
        }
        model.addRow(new Object[]{"", "", "總金額：", total});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CartFrame(1).setVisible(true)); // 測試用會員ID=1
    }
}