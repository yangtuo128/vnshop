package com.vnshop.service.impl;

import com.vnshop.entity.Product;
import com.vnshop.repository.ProductRepository;
import com.vnshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    @CacheEvict(value = "products", allEntries = true)
    public Product createProduct(Product product) {
        // 确保会员等级为2
        product.setMemberLevel(2);
        return productRepository.save(product);
    }

    @Override
    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        return optionalProduct.orElse(null);
    }

    @Override
    @CacheEvict(value = "products", allEntries = true)
    public Product updateProduct(Long id, Product product) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            Product existingProduct = optionalProduct.get();
            existingProduct.setProductName(product.getProductName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setSalePrice(product.getSalePrice());
            existingProduct.setCategory(product.getCategory());
            existingProduct.setGrade(product.getGrade());
            // 确保会员等级为2
            existingProduct.setMemberLevel(2);
            existingProduct.setProductImage(product.getProductImage());
            return productRepository.save(existingProduct);
        }
        return null;
    }

    @Override
    @CacheEvict(value = "products", allEntries = true)
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    @Cacheable(value = "products", key = "'all_products'")
    public List<Product> getAllProducts() {
        return productRepository.findAllOrderByGradeAsc();
    }

    @Override
    @Cacheable(value = "products", key = "#category")
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    @Cacheable(value = "products", key = "#grade")
    public List<Product> getProductsByGrade(Integer grade) {
        return productRepository.findByGrade(grade);
    }

    @Override
    @Cacheable(value = "products", key = "#category + '_' + #grade")
    public List<Product> getProductsByCategoryAndGrade(String category, Integer grade) {
        return productRepository.findByCategoryAndGrade(category, grade);
    }

    @Override
    public List<Product> searchProductsByName(String productName) {
        return productRepository.findByProductNameContaining(productName);
    }

    @Override
    @CacheEvict(value = "products", allEntries = true)
    public List<Product> generateSampleProducts() {
        List<Product> sampleProducts = new ArrayList<>();

        // 电子设备类别
        Product product1 = new Product();
        product1.setProductName("智能手机");
        product1.setDescription("高性能智能手机，大屏设计");
        product1.setSalePrice(new BigDecimal(2999.00));
        product1.setCategory("电子设备");
        product1.setGrade(1); // 高级
        product1.setProductImage("phone.jpg");
        sampleProducts.add(product1);

        Product product2 = new Product();
        product2.setProductName("无线耳机");
        product2.setDescription("降噪无线耳机，音质出色");
        product2.setSalePrice(new BigDecimal(799.00));
        product2.setCategory("电子设备");
        product2.setGrade(2); // 中级
        product2.setProductImage("headphones.jpg");
        sampleProducts.add(product2);

        Product product3 = new Product();
        product3.setProductName("移动电源");
        product3.setDescription("大容量移动电源，快速充电");
        product3.setSalePrice(new BigDecimal(129.00));
        product3.setCategory("电子设备");
        product3.setGrade(3); // 低级
        product3.setProductImage("powerbank.jpg");
        sampleProducts.add(product3);

        // 家居用品类别
        Product product4 = new Product();
        product4.setProductName("智能台灯");
        product4.setDescription("智能调光台灯，护眼设计");
        product4.setSalePrice(new BigDecimal(199.00));
        product4.setCategory("家居用品");
        product4.setGrade(2); // 中级
        product4.setProductImage("lamp.jpg");
        sampleProducts.add(product4);

        Product product5 = new Product();
        product5.setProductName("舒适枕头");
        product5.setDescription("记忆棉枕头，舒适支撑");
        product5.setSalePrice(new BigDecimal(89.00));
        product5.setCategory("家居用品");
        product5.setGrade(3); // 低级
        product5.setProductImage("pillow.jpg");
        sampleProducts.add(product5);

        // 服装类别
        Product product6 = new Product();
        product6.setProductName("时尚T恤");
        product6.setDescription("纯棉时尚T恤，透气舒适");
        product6.setSalePrice(new BigDecimal(59.00));
        product6.setCategory("服装");
        product6.setGrade(3); // 低级
        product6.setProductImage("tshirt.jpg");
        sampleProducts.add(product6);

        Product product7 = new Product();
        product7.setProductName("牛仔裤");
        product7.setDescription("修身牛仔裤，经典款式");
        product7.setSalePrice(new BigDecimal(159.00));
        product7.setCategory("服装");
        product7.setGrade(2); // 中级
        product7.setProductImage("jeans.jpg");
        sampleProducts.add(product7);

        // 食品类别
        Product product8 = new Product();
        product8.setProductName("有机大米");
        product8.setDescription("有机种植大米，健康营养");
        product8.setSalePrice(new BigDecimal(49.00));
        product8.setCategory("食品");
        product8.setGrade(1); // 高级
        product8.setProductImage("rice.jpg");
        sampleProducts.add(product8);

        Product product9 = new Product();
        product9.setProductName("新鲜水果");
        product9.setDescription("新鲜时令水果，产地直供");
        product9.setSalePrice(new BigDecimal(29.00));
        product9.setCategory("食品");
        product9.setGrade(2); // 中级
        product9.setProductImage("fruit.jpg");
        sampleProducts.add(product9);

        Product product10 = new Product();
        product10.setProductName("休闲零食");
        product10.setDescription("美味休闲零食，多种口味");
        product10.setSalePrice(new BigDecimal(19.00));
        product10.setCategory("食品");
        product10.setGrade(3); // 低级
        product10.setProductImage("snacks.jpg");
        sampleProducts.add(product10);

        return productRepository.saveAll(sampleProducts);
    }
}