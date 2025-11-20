package view;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReceiptDialog extends JDialog {

    public ReceiptDialog(JFrame parent, int memberId, double total, double paid, double change) {
        super(parent, "交易收據", true);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("交易收據", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

        panel.add(new JLabel("會員編號："));
        panel.add(new JLabel(String.valueOf(memberId)));

        panel.add(new JLabel("交易時間："));
        panel.add(new JLabel(sdf.format(new Date())));

        panel.add(new JLabel("應付金額："));
        panel.add(new JLabel(String.format("%.2f 元", total)));

        panel.add(new JLabel("實付金額："));
        panel.add(new JLabel(String.format("%.2f 元", paid)));

        panel.add(new JLabel("找零："));
        panel.add(new JLabel(String.format("%.2f 元", change)));

        add(panel, BorderLayout.CENTER);

        JButton btnClose = new JButton("關閉");
        btnClose.setBackground(new Color(45, 85, 155));
        btnClose.setForeground(Color.WHITE);
        btnClose.addActionListener(e -> dispose());
        add(btnClose, BorderLayout.SOUTH);
    }
}

