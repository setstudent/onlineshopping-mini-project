package controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddMemberError extends JFrame {

    public AddMemberError() {
        setTitle("註冊失敗");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblMessage = new JLabel("註冊失敗，帳號或信箱可能重複！", SwingConstants.CENTER);
        lblMessage.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        lblMessage.setForeground(Color.RED);
        add(lblMessage, BorderLayout.CENTER);

        JButton btnRetry = new JButton("重新註冊");
        btnRetry.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        btnRetry.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new AddMember().setVisible(true);
            }
        });
        add(btnRetry, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AddMemberError().setVisible(true);
        });
    }
}