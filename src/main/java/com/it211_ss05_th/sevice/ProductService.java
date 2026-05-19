package com.it211_ss05_th.sevice;

import com.it211_ss05_th.model.entity.Product;
import java.util.List;
import java.util.Map;

public interface ProductService {
    List<Product> getAllProduct();
    Product getProductById(Long id);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product product);
    Product patchProduct(Long id, Map<String,Object> updates);
    void deleteProduct(Long id);

}
