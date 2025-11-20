package service;

import java.util.List;
import model.Product;

public interface ProductService {
    List<Product> getAllProducts();            
    List<Product> getProductsByCategory(String categoryId); 
}