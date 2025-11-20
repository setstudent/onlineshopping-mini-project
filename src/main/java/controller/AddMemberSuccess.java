package controller;

import javax.swing.*;
import java.awt.*;

public class AddMemberSuccess extends JFrame {

    public AddMemberSuccess(String username) {
        setTitle("註冊成功");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblMessage = new JLabel("帳號 " + username + " 註冊成功！", SwingConstants.CENTER);
        lblMessage.setFont(new Font("微軟正黑體", Font.BOLD, 16));
        lblMessage.setForeground(new Color(0, 128, 0));
        add(lblMessage, BorderLayout.CENTER);

        JButton btnLogin = new JButton("返回登入畫面");
        btnLogin.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        btnLogin.setBackground(new Color(45, 85, 155));
        btnLogin.setForeground(Color.WHITE);
        add(btnLogin, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        setVisible(true);
    }
}