package com.vnshop.service;

import com.vnshop.entity.Product;

import java.util.List;

public interface ProductService {

    /**
     * 创建商品
     * @param product 商品实体
     * @return 创建后的商品
     */
    Product createProduct(Product product);

    /**
     * 根据ID查询商品
     * @param id 商品ID
     * @return 商品实体
     */
    Product getProductById(Long id);

    /**
     * 更新商品
     * @param id 商品ID
     * @param product 商品实体
     * @return 更新后的商品
     */
    Product updateProduct(Long id, Product product);

    /**
     * 删除商品
     * @param id 商品ID
     */
    void deleteProduct(Long id);

    /**
     * 查询所有商品
     * @return 商品列表
     */
    List<Product> getAllProducts();

    /**
     * 根据商品类别查询商品
     * @param category 商品类别
     * @return 商品列表
     */
    List<Product> getProductsByCategory(String category);

    /**
     * 根据商品等级查询商品
     * @param grade 商品等级
     * @return 商品列表
     */
    List<Product> getProductsByGrade(Integer grade);

    /**
     * 根据商品类别和等级查询商品
     * @param category 商品类别
     * @param grade 商品等级
     * @return 商品列表
     */
    List<Product> getProductsByCategoryAndGrade(String category, Integer grade);

    /**
     * 根据商品名称搜索商品
     * @param productName 商品名称
     * @return 商品列表
     */
    List<Product> searchProductsByName(String productName);

    /**
     * 生成样例商品数据
     * @return 样例商品列表
     */
    List<Product> generateSampleProducts();

}