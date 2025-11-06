package com.vnshop.controller;

import com.vnshop.entity.Product;
import com.vnshop.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * 获取所有商品
     * @return 商品列表
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        logger.info("获取所有商品请求");
        List<Product> products = productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * 根据ID获取商品
     * @param id 商品ID
     * @return 商品实体
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        logger.info("根据ID获取商品请求: {}", id);
        Product product = productService.getProductById(id);
        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * 创建商品
     * @param product 商品实体
     * @return 创建后的商品
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        logger.info("创建商品请求: {}", product.getProductName());
        Product createdProduct = productService.createProduct(product);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    /**
     * 更新商品
     * @param id 商品ID
     * @param product 商品实体
     * @return 更新后的商品
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        logger.info("更新商品请求: ID={}, 名称={}", id, product.getProductName());
        Product updatedProduct = productService.updateProduct(id, product);
        if (updatedProduct != null) {
            return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * 删除商品
     * @param id 商品ID
     * @return 响应状态
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        logger.info("删除商品请求: {}", id);
        productService.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * 根据类别获取商品
     * @param category 商品类别
     * @return 商品列表
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        logger.info("根据类别获取商品请求: {}", category);
        List<Product> products = productService.getProductsByCategory(category);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * 根据等级获取商品
     * @param grade 商品等级
     * @return 商品列表
     */
    @GetMapping("/grade/{grade}")
    public ResponseEntity<List<Product>> getProductsByGrade(@PathVariable Integer grade) {
        logger.info("根据等级获取商品请求: {}", grade);
        List<Product> products = productService.getProductsByGrade(grade);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * 根据类别和等级获取商品
     * @param category 商品类别
     * @param grade 商品等级
     * @return 商品列表
     */
    @GetMapping("/category/{category}/grade/{grade}")
    public ResponseEntity<List<Product>> getProductsByCategoryAndGrade(@PathVariable String category, @PathVariable Integer grade) {
        logger.info("根据类别和等级获取商品请求: 类别={}, 等级={}", category, grade);
        List<Product> products = productService.getProductsByCategoryAndGrade(category, grade);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * 搜索商品
     * @param keyword 搜索关键词
     * @return 商品列表
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        logger.info("搜索商品请求: {}", keyword);
        List<Product> products = productService.searchProductsByName(keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * 生成样例商品数据
     * @return 样例商品列表
     */
    @PostMapping("/generate-sample")
    public ResponseEntity<List<Product>> generateSampleProducts() {
        logger.info("生成样例商品数据请求");
        List<Product> sampleProducts = productService.generateSampleProducts();
        return new ResponseEntity<>(sampleProducts, HttpStatus.CREATED);
    }
}