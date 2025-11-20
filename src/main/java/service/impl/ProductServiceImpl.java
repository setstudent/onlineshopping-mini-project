package service.impl;

import java.util.List;
import model.Product;
import dao.ProductDao;
import dao.impl.ProductDaoImpl;
import service.ProductService;

public class ProductServiceImpl implements ProductService {

    private ProductDao productDao = new ProductDaoImpl();

    @Override
    public List<Product> getAllProducts() {
        return productDao.getAllProducts();
    }

    @Override
    public List<Product> getProductsByCategory(String categoryId) {
        return productDao.getProductsByCategory(categoryId); // ✅ 新增實作
    }
}