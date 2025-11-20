package view;

import controller.CartController;
import model.Cart;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CartPanel extends JPanel {
    private final CartController cartController = new CartController();
    private JTable table;
    private DefaultTableModel model;
    private JLabel lblTotal;
    private double totalAmount = 0;

    public CartPanel(int memberId) {
        setLayout(new BorderLayout());
        initUI(memberId);
    }

    private void initUI(int memberId) {
        JLabel lbl = new JLabel("購物車", SwingConstants.CENTER);
        lbl.setFont(new Font("微軟正黑體", Font.BOLD, 18));
        add(lbl, BorderLayout.NORTH);

        String[] cols = {"商品名稱", "單價", "數量", "小計", "操作"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return c == 4; }
        };
        table = new JTable(model);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTotal = new JLabel("總金額：0 元");
        JButton btnClear = new JButton("清空");
        JButton btnCheckout = new JButton("結帳");

        bottom.add(lblTotal);
        bottom.add(btnClear);
        bottom.add(btnCheckout);
        add(bottom, BorderLayout.SOUTH);

        btnClear.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "確定要清空購物車？", "確認", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                cartController.clearCart(memberId);
                refresh(memberId);
            }
        });
        
        btnCheckout.addActionListener(e -> {
            List<Cart> carts = cartController.getCartByMember(memberId);
            if (carts.isEmpty()) {
                JOptionPane.showMessageDialog(this, "購物車是空的！");
                return;
            }
            double total = carts.stream().mapToDouble(c -> c.getPrice() * c.getQuantity()).sum();
            new PaymentDialog((JFrame) SwingUtilities.getWindowAncestor(this), memberId, carts, total).setVisible(true);
            refresh(memberId);
        });

        setDeleteColumn(memberId);

        refresh(memberId);
    }

    private void setDeleteColumn(int memberId) {
        table.getColumn("操作").setCellRenderer(new ButtonRenderer("刪除", null));
        table.getColumn("操作").setCellEditor(new ButtonEditor("刪除", null, e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                String name = model.getValueAt(row, 0).toString();
                int confirm = JOptionPane.showConfirmDialog(this, "確定刪除 " + name + "？", "確認", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    double subTotal = Double.parseDouble(model.getValueAt(row, 3).toString());
                    cartController.deleteCartItem(memberId, name);
                    model.removeRow(row);
                    updateTotalAfterDelete(subTotal);
                    if (model.getRowCount() == 0) {
                        lblTotal.setText("總金額：0 元");
                        totalAmount = 0;
                    }
                }
            }
        }));
    }

    public void refresh(int memberId) {
        model.setRowCount(0);
        List<Cart> carts = cartController.getCartByMember(memberId);

        totalAmount = 0;
        for (Cart c : carts) {
            double sub = c.getPrice() * c.getQuantity();
            totalAmount += sub;
            model.addRow(new Object[]{c.getProductName(), c.getPrice(), c.getQuantity(), sub, "刪除"});
        }
        lblTotal.setText(String.format("總金額：%.2f 元", totalAmount));

        if (table.getColumn("操作").getCellEditor() == null) {
            setDeleteColumn(memberId);
        }

        revalidate();
        repaint();
    }

    private void updateTotalAfterDelete(double deletedSubtotal) {
        totalAmount -= deletedSubtotal;
        if (totalAmount < 0) totalAmount = 0;
        lblTotal.setText(String.format("總金額：%.2f 元", totalAmount));
    }
}


