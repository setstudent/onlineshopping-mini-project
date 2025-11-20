package view;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import controller.Login;

public class ShoppingMain extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JLabel lblClock;
    private int memberId;
    private String username;

    private ProductPanel productPanel;
    private CartPanel cartPanel;
    private OrderPanel orderPanel;

    public ShoppingMain(int memberId, String username) {
        this.memberId = memberId;
        this.username = username;

        setTitle("線上購物平台");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createNavBar(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createNavBar() {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        nav.setBackground(new Color(45, 85, 155));

        JLabel lblLogo = new JLabel("Online Shopping");
        lblLogo.setFont(new Font("微軟正黑體", Font.BOLD, 20));
        lblLogo.setForeground(Color.WHITE);

        JButton btnProducts = createButton("商品列表");
        JButton btnCart = createButton("購物車");
        JButton btnOrders = createButton("訂單紀錄");
        JButton btnLogout = createButton("登出");

        JLabel lblUser = new JLabel(username + " 您好");
        lblUser.setFont(new Font("微軟正黑體", Font.BOLD, 14));
        lblUser.setForeground(Color.WHITE);

        lblClock = new JLabel();
        lblClock.setFont(new Font("微軟正黑體", Font.BOLD, 14));
        lblClock.setForeground(Color.WHITE);
        startClock();

        nav.add(lblLogo);
        nav.add(btnProducts);
        nav.add(btnCart);
        nav.add(btnOrders);
        nav.add(btnLogout);
        nav.add(lblUser);
        nav.add(lblClock);

        btnProducts.addActionListener(e -> cardLayout.show(mainPanel, "product"));
        btnCart.addActionListener(e -> {
            cartPanel.refresh(memberId); 
            cardLayout.show(mainPanel, "cart");
        });
        btnOrders.addActionListener(e -> {
            orderPanel.refresh();
            cardLayout.show(mainPanel, "orders");
        });
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "確定要登出嗎？", "登出確認", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new Login().setVisible(true);
            }
        });

        return nav;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(45, 85, 155));
        btn.setFont(new Font("微軟正黑體", Font.BOLD, 14));
        return btn;
    }

    private JPanel createMainPanel() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        productPanel = new ProductPanel(memberId);
        cartPanel = new CartPanel(memberId);
        orderPanel = new OrderPanel(memberId);

        mainPanel.add(productPanel, "product");
        mainPanel.add(cartPanel, "cart");
        mainPanel.add(orderPanel, "orders");

        return mainPanel;
    }

    private void startClock() {
        Timer timer = new Timer(1000, e ->
                lblClock.setText(new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(new Date()))
        );
        timer.start();
    }
    public void refreshCartPanel() {
        if (cartPanel != null) {
            cartPanel.refresh(memberId);
        }
    }
}


