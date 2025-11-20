package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QuantityDialog extends JDialog {

    private int quantity = 1;
    private boolean confirmed = false;

    private JLabel lblQuantity;

    public QuantityDialog(JFrame parent) {
        super(parent, "選擇商品數量", true);
        setSize(300, 180);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("請選擇商品數量", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 16));
        add(lblTitle, BorderLayout.NORTH);

        JPanel panelCenter = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        JButton btnMinus = new JButton("-");
        lblQuantity = new JLabel(String.valueOf(quantity), SwingConstants.CENTER);
        lblQuantity.setFont(new Font("微軟正黑體", Font.BOLD, 18));
        lblQuantity.setPreferredSize(new Dimension(40, 30));
        JButton btnPlus = new JButton("+");

        panelCenter.add(btnMinus);
        panelCenter.add(lblQuantity);
        panelCenter.add(btnPlus);
        add(panelCenter, BorderLayout.CENTER);

        JPanel panelBottom = new JPanel();
        JButton btnConfirm = new JButton("確認");
        JButton btnCancel = new JButton("取消");
        panelBottom.add(btnConfirm);
        panelBottom.add(btnCancel);
        add(panelBottom, BorderLayout.SOUTH);

        btnMinus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (quantity > 1) {
                    quantity--;
                    lblQuantity.setText(String.valueOf(quantity));
                }
            }
        });

        btnPlus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quantity++;
                lblQuantity.setText(String.valueOf(quantity));
            }
        });

        btnConfirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = true;
                dispose();
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = false;
                dispose();
            }
        });
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
