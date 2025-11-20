package view;

import controller.OrderController;
import model.OrderDetail;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.print.*;
import java.util.List;

public class OrderPanel extends JPanel {
    private final OrderController orderController = new OrderController();
    private final int memberId;
    private DefaultTableModel model;

    public OrderPanel(int memberId) {
        this.memberId = memberId;
        setLayout(new BorderLayout());

        JLabel lbl = new JLabel("訂單紀錄", SwingConstants.CENTER);
        lbl.setFont(new Font("微軟正黑體", Font.BOLD, 18));
        add(lbl, BorderLayout.NORTH);

        String[] cols = {"訂單編號", "建立時間", "總金額"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRefresh = new JButton("重新整理");
        JButton btnDetail = new JButton("查看明細");
        JButton btnPrint = new JButton("列印明細"); 
        bottom.add(btnRefresh);
        bottom.add(btnDetail);
        bottom.add(btnPrint);
        add(bottom, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> refresh());

        btnDetail.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "請先選擇一筆訂單！");
                return;
            }
            int orderId = (int) model.getValueAt(row, 0);
            showDetails(orderId);
        });

        btnPrint.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "請先選擇一筆訂單！");
                return;
            }
            int orderId = (int) model.getValueAt(row, 0);
            printOrderDetail(orderId);
        });

        refresh();
    }

    public void refresh() {
        orderController.loadOrders(model, memberId);
    }

    private void showDetails(int orderId) {
        List<OrderDetail> details = orderController.getOrderDetails(orderId);
        StringBuilder sb = new StringBuilder();
        for (OrderDetail d : details) {
            sb.append(d.getProductName())
              .append(" x ")
              .append(d.getQuantity())
              .append("  單價：")
              .append(String.format("%.2f", d.getPrice()))
              .append("  小計：")
              .append(String.format("%.2f", d.getSubtotal()))
              .append("\n");
        }
        if (sb.length() == 0) sb.append("無明細");

        JTextArea ta = new JTextArea(sb.toString());
        ta.setEditable(false);
        ta.setFont(new Font("微軟正黑體", Font.PLAIN, 13));
        JOptionPane.showMessageDialog(this, new JScrollPane(ta),
                "訂單明細：" + orderId, JOptionPane.PLAIN_MESSAGE);
    }

    private void printOrderDetail(int orderId) {
        List<OrderDetail> details = orderController.getOrderDetails(orderId);
        if (details.isEmpty()) {
            JOptionPane.showMessageDialog(this, "此訂單無明細可列印！");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== 訂單明細 ===\n");
        sb.append("訂單編號：").append(orderId).append("\n");
        sb.append("--------------------------\n");
        double total = 0;
        for (OrderDetail d : details) {
            sb.append(String.format("%s x%d  單價：%.2f  小計：%.2f\n",
                    d.getProductName(), d.getQuantity(), d.getPrice(), d.getSubtotal()));
            total += d.getSubtotal();
        }
        sb.append("--------------------------\n");
        sb.append(String.format("總金額：%.2f 元\n", total));
        sb.append("==========================\n");

        JTextArea printArea = new JTextArea(sb.toString());
        printArea.setFont(new Font("微軟正黑體", Font.PLAIN, 12));

        try {
            boolean ok = printArea.print(null, null, true, null, null, true);
            if (ok) {
                JOptionPane.showMessageDialog(this, "列印完成！");
            } else {
                JOptionPane.showMessageDialog(this, "列印已取消！");
            }
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "列印錯誤：" + e.getMessage(),
                    "錯誤", JOptionPane.ERROR_MESSAGE);
        }
    }
}


