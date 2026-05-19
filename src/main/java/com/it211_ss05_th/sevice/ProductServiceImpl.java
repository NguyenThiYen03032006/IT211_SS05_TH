package com.it211_ss05_th.sevice;

import com.it211_ss05_th.model.entity.Product;
import com.it211_ss05_th.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;


    @Override
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        Product exiting=getProductById(id);
        exiting.setName(product.getName());
        exiting.setPrice(product.getPrice());
        return productRepository.save(exiting);
    }

    @Override
    public Product patchProduct(Long id, Map<String, Object> updates) {
        Product existing=getProductById(id);
        if(updates.containsKey("name")){
            existing.setName((String) updates.get("name"));
        }
        if(updates.containsKey("price")){
            existing.setPrice(Double.parseDouble(updates.get("price").toString()));
        }
        return productRepository.save(existing);
    }

    @Override
    public void deleteProduct(Long id) {
        Product existing=getProductById(id);
        productRepository.delete(existing);
    }
}
