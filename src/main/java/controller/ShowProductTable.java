package controller;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;
import service.CartService;
import service.impl.CartServiceImpl;

import java.awt.*;
import java.util.List;

public class ShowProductTable extends JFrame {

    private JTable table;
    private JComboBox<String> categoryCombo;
    private ProductService productService = new ProductServiceImpl();
    private CartService cartService = new CartServiceImpl();
    private int memberId; // 登入會員 ID

    public ShowProductTable(int memberId) {
        this.memberId = memberId;

        setTitle("商品分類清單");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 標題
        JLabel lblTitle = new JLabel("商品清單 (選擇分類或加入購物車)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        // 上方分類選單
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel lblCategory = new JLabel("選擇分類：");
        lblCategory.setFont(new Font("微軟正黑體", Font.PLAIN, 14));

        categoryCombo = new JComboBox<>(new String[]{
            "全部商品", "3C類", "服飾", "零食", "民生用品", "化妝品", "寵物", "保健"
        });

        JButton btnFilter = new JButton("查詢");
        JButton btnReset = new JButton("重新整理");
        JButton btnAddToCart = new JButton("加入購物車");
        JButton btnViewCart = new JButton("查看購物車");

        topPanel.add(lblCategory);
        topPanel.add(categoryCombo);
        topPanel.add(btnFilter);
        topPanel.add(btnReset);
        topPanel.add(btnAddToCart);
        topPanel.add(btnViewCart);
        add(topPanel, BorderLayout.BEFORE_FIRST_LINE);

        // 建立表格
        String[] columns = {"商品編號", "商品名稱", "價格", "庫存", "分類代號"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // 載入全部商品
        loadProducts(model, null);

        // 查詢分類
        btnFilter.addActionListener(e -> {
            String selected = (String) categoryCombo.getSelectedItem();
            String categoryId = mapCategoryToId(selected);
            loadProducts(model, categoryId);
        });

        // 重新整理
        btnReset.addActionListener(e -> {
            categoryCombo.setSelectedIndex(0);
            loadProducts(model, null);
        });

        // ✅ 加入購物車
        btnAddToCart.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "請先選取要加入購物車的商品！");
                return;
            }

            int productId = Integer.parseInt(model.getValueAt(row, 0).toString());
            String productName = model.getValueAt(row, 1).toString();
            String qtyStr = JOptionPane.showInputDialog(this, "請輸入數量：", "1");

            if (qtyStr == null || qtyStr.isEmpty()) return;
            int quantity = Integer.parseInt(qtyStr);

            boolean success = cartService.addToCart(memberId, productId, quantity);
            if (success) {
                JOptionPane.showMessageDialog(this, productName + " 已加入購物車！");
            } else {
                JOptionPane.showMessageDialog(this, "加入購物車失敗，請稍後再試。");
            }
        });

        // ✅ 查看購物車
        btnViewCart.addActionListener(e -> {
            new CartFrame(memberId).setVisible(true);
        });
    }

    // 載入商品
    private void loadProducts(DefaultTableModel model, String categoryId) {
        model.setRowCount(0);
        List<Product> list = productService.getAllProducts();

        for (Product p : list) {
            if (categoryId == null || p.getCategoryId().equals(categoryId)) {
                Object[] row = {
                    p.getProductId(),
                    p.getName(),
                    p.getPrice(),
                    p.getStock(),
                    p.getCategoryId()
                };
                model.addRow(row);
            }
        }
    }

    private String mapCategoryToId(String name) {
        switch (name) {
            case "3C類": return "C01";
            case "服飾": return "C02";
            case "零食": return "C03";
            case "民生用品": return "C04";
            case "化妝品": return "C05";
            case "寵物": return "C06";
            case "保健": return "C07";
            default: return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ShowProductTable(1).setVisible(true); // 測試用會員ID=1
        });
    }
}