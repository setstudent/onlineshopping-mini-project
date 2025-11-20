package controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginError extends JFrame {

    public LoginError() {
        setTitle("登入失敗");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblMessage = new JLabel("帳號或密碼錯誤，請重新登入！", SwingConstants.CENTER);
        lblMessage.setFont(new Font("微軟正黑體", Font.PLAIN, 16));
        lblMessage.setForeground(Color.RED);
        add(lblMessage, BorderLayout.CENTER);

        JButton btnRetry = new JButton("重新登入");
        btnRetry.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        btnRetry.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Login().setVisible(true); // 重新開啟登入畫面
            }
        });
        add(btnRetry, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginError().setVisible(true);
        });
    }
}