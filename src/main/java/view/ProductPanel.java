package view;

import controller.CartController;
import model.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductPanel extends JPanel {
    private final ProductService productService = new ProductServiceImpl();
    private final CartController cartController = new CartController();
    private JTable table;
    private DefaultTableModel model;

    public ProductPanel(int memberId) {
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("商品列表", SwingConstants.CENTER);
        lblTitle.setFont(new Font("微軟正黑體", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblCategory = new JLabel("選擇商品分類：");
        JComboBox<String> cbCategory = new JComboBox<>(new String[]{
                "全部商品", "3C類", "服飾", "零食", "民生用品", "化妝品", "寵物", "保健"
        });
        JButton btnSearch = new JButton("查詢");
        JButton btnReset = new JButton("重設");
        topPanel.add(lblCategory);
        topPanel.add(cbCategory);
        topPanel.add(btnSearch);
        topPanel.add(btnReset);
        add(topPanel, BorderLayout.BEFORE_FIRST_LINE);

        String[] cols = {"商品ID", "名稱", "價格", "庫存"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JButton btnAdd = new JButton("加入購物車");
        add(btnAdd, BorderLayout.SOUTH);

        loadProducts(null);

        btnSearch.addActionListener(e -> {
            String category = (String) cbCategory.getSelectedItem();
            if (category != null && !category.equals("全部商品")) {
                String categoryId = mapCategoryToId(category);
                loadProducts(categoryId);
            } else {
                loadProducts(null);
            }
        });

        btnReset.addActionListener(e -> {
            cbCategory.setSelectedIndex(0);
            loadProducts(null);
        });

        btnAdd.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "請先選擇商品！");
                return;
            }

            int productId = Integer.parseInt(model.getValueAt(row, 0).toString());
            String productName = model.getValueAt(row, 1).toString();

            QuantityDialog dialog = new QuantityDialog((JFrame) SwingUtilities.getWindowAncestor(this));
            dialog.setVisible(true);

            if (dialog.isConfirmed()) {
                int qty = dialog.getQuantity();
                boolean ok = cartController.addToCart(memberId, productId, qty);
                if (ok) {
                    JOptionPane.showMessageDialog(this,
                            productName + " 已加入購物車（數量：" + qty + "）！");

                    JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
                    if (parent instanceof ShoppingMain) {
                        ((ShoppingMain) parent).refreshCartPanel();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "加入購物車失敗！");
                }
            }
        });
    }

    private void loadProducts(String categoryId) {
        model.setRowCount(0);
        List<Product> list;
        if (categoryId == null) {
            list = productService.getAllProducts();
        } else {
            list = productService.getProductsByCategory(categoryId);
        }

        for (Product p : list) {
            model.addRow(new Object[]{
                    p.getProductId(),
                    p.getName(),
                    p.getPrice(),
                    p.getStock()
            });
        }
    }

    private String mapCategoryToId(String name) {
        if (name == null) return null;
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
}

