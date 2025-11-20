package controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Member;
import service.MemberService;
import service.impl.MemberServiceImpl;

public class AddMember extends JFrame {
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private MemberService memberService = new MemberServiceImpl();

    public AddMember() {
        setTitle("會員註冊");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("會員註冊", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 20));
        lblTitle.setBounds(130, 10, 150, 40);
        add(lblTitle);

        JLabel lblUsername = new JLabel("帳號：");
        lblUsername.setBounds(70, 70, 80, 25);
        add(lblUsername);

        usernameField = new JTextField();
        usernameField.setBounds(150, 70, 160, 25);
        add(usernameField);

        JLabel lblEmail = new JLabel("信箱：");
        lblEmail.setBounds(70, 110, 80, 25);
        add(lblEmail);

        emailField = new JTextField();
        emailField.setBounds(150, 110, 160, 25);
        add(emailField);

        JLabel lblPassword = new JLabel("密碼：");
        lblPassword.setBounds(70, 150, 80, 25);
        add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 150, 160, 25);
        add(passwordField);

        JButton btnRegister = new JButton("註冊");
        btnRegister.setBounds(90, 200, 90, 30);
        add(btnRegister);

        JButton btnClear = new JButton("清除");
        btnClear.setBounds(210, 200, 90, 30);
        add(btnClear);

        // 註冊按鈕事件
        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText().trim();
                String email = emailField.getText().trim();
                String password = new String(passwordField.getPassword()).trim();

                if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "請完整輸入所有欄位！");
                    return;
                }

                Member member = new Member();
                member.setUsername(username);
                member.setEmail(email);
                member.setPassword(password);

                boolean success = memberService.register(member);

                dispose(); // 關閉目前畫面
                if (success) {
                    new AddMemberSuccess(username).setVisible(true);
                } else {
                    new AddMemberError().setVisible(true);
                }
            }
        });

        // 清除按鈕事件
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                usernameField.setText("");
                emailField.setText("");
                passwordField.setText("");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AddMember().setVisible(true);
        });
    }
}