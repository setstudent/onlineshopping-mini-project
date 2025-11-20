package controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import model.Member;
import service.MemberService;
import service.impl.MemberServiceImpl;
import view.ShoppingMain;

public class Login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private MemberService memberService = new MemberServiceImpl();

    public Login() {
 
        setTitle("會員登入");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Online Shopping 登入", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 20));
        lblTitle.setBounds(50, 20, 320, 40);
        lblTitle.setForeground(new Color(45, 85, 155));
        add(lblTitle);

        JLabel lblUsername = new JLabel("帳號：");
        lblUsername.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        lblUsername.setBounds(70, 90, 80, 25);
        add(lblUsername);

        usernameField = new JTextField();
        usernameField.setBounds(140, 90, 200, 25);
        add(usernameField);

        JLabel lblPassword = new JLabel("密碼：");
        lblPassword.setFont(new Font("微軟正黑體", Font.PLAIN, 14));
        lblPassword.setBounds(70, 130, 80, 25);
        add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(140, 130, 200, 25);
        add(passwordField);

        JButton btnLogin = new JButton("登入");
        btnLogin.setBounds(70, 190, 100, 35);
        btnLogin.setFont(new Font("微軟正黑體", Font.BOLD, 14));
        btnLogin.setBackground(new Color(45, 85, 155));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        add(btnLogin);

        JButton btnClear = new JButton("清除");
        btnClear.setBounds(180, 190, 90, 35);
        btnClear.setFont(new Font("微軟正黑體", Font.BOLD, 14));
        btnClear.setBackground(new Color(200, 200, 200));
        btnClear.setFocusPainted(false);
        add(btnClear);

        JButton btnRegister = new JButton("註冊新帳號");
        btnRegister.setBounds(280, 190, 110, 35);
        btnRegister.setFont(new Font("微軟正黑體", Font.BOLD, 13));
        btnRegister.setBackground(new Color(220, 220, 220));
        btnRegister.setFocusPainted(false);
        add(btnRegister);

        btnLogin.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "請輸入帳號與密碼！");
                return;
            }

            Member member = memberService.login(username, password);

            if (member != null) {
                JOptionPane.showMessageDialog(null, "登入成功，歡迎 " + username + "！");
                dispose();
                new ShoppingMain(member.getId(), member.getUsername()).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "密碼錯誤，請重新輸入。");
            }
        });

        btnClear.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        btnRegister.addActionListener(e -> {
            dispose();
            new AddMember().setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}