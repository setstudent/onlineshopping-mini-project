package controller;

import java.util.List;
import model.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;

public class ProductController {
    private ProductService productService = new ProductServiceImpl();

    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    public List<Product> getProductsByCategory(String categoryId) {
        return productService.getProductsByCategory(categoryId);
    }
}