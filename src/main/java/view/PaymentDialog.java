package view;

import controller.CartController;
import controller.OrderController;
import model.Cart;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PaymentDialog extends JDialog {

    private final int memberId;
    private final List<Cart> cartList;
    private final double totalAmount;

    private JTextField txtPay;
    private JLabel lblChange;

    private final OrderController orderController = new OrderController();
    private final CartController cartController = new CartController();

    public PaymentDialog(JFrame parent, int memberId, List<Cart> cartList, double totalAmount) {
        super(parent, "付款結帳", true);
        this.memberId = memberId;
        this.cartList = cartList;
        this.totalAmount = totalAmount;

        setSize(360, 220);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("結帳付款", SwingConstants.CENTER);
        title.setFont(new Font("微軟正黑體", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(3, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        center.add(new JLabel("應付金額："));
        center.add(new JLabel(String.format("%.2f 元", totalAmount)));
        center.add(new JLabel("實付金額："));
        txtPay = new JTextField();
        center.add(txtPay);
        center.add(new JLabel("找零："));
        lblChange = new JLabel("0 元");
        center.add(lblChange);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton btnOk = new JButton("確認付款");
        JButton btnCancel = new JButton("取消");
        bottom.add(btnOk);
        bottom.add(btnCancel);
        add(bottom, BorderLayout.SOUTH);

        btnOk.addActionListener(e -> doPay());
        btnCancel.addActionListener(e -> dispose());
    }

    private void doPay() {
        try {
            double paid = Double.parseDouble(txtPay.getText().trim());
            if (paid < totalAmount) {
                JOptionPane.showMessageDialog(this, "金額不足！", "錯誤", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double change = paid - totalAmount;
            lblChange.setText(String.format("%.2f 元", change));

            boolean ok = orderController.createOrder(memberId, cartList, totalAmount);
            if (ok) {
                cartController.clearCart(memberId);
                JOptionPane.showMessageDialog(this, "付款完成，找零 " + String.format("%.2f", change) + " 元！");
                dispose();

                if (getParent() instanceof ShoppingMain) {
                    ShoppingMain sm = (ShoppingMain) getParent();
                    sm.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(this, "結帳失敗，請稍後再試。", "錯誤", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "請輸入正確的金額數字！", "格式錯誤", JOptionPane.WARNING_MESSAGE);
        }
    }
}


