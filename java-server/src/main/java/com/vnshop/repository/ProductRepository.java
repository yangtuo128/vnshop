package com.vnshop.repository;

import com.vnshop.entity.Product;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * 根据商品类别查询商品列表
     * @param category 商品类别
     * @return 商品列表
     */
    @Cacheable(value = "products", key = "#category")
    List<Product> findByCategory(String category);

    /**
     * 根据商品等级查询商品列表
     * @param grade 商品等级
     * @return 商品列表
     */
    @Cacheable(value = "products", key = "#grade")
    List<Product> findByGrade(Integer grade);

    /**
     * 根据商品类别和等级查询商品列表
     * @param category 商品类别
     * @param grade 商品等级
     * @return 商品列表
     */
    @Cacheable(value = "products", key = "#category + '_' + #grade")
    List<Product> findByCategoryAndGrade(String category, Integer grade);

    /**
     * 查询所有商品，并按等级降序排序
     * @return 商品列表
     */
    @Cacheable(value = "products", key = "'all_products'")
    @Query("SELECT p FROM Product p ORDER BY p.grade ASC")
    List<Product> findAllOrderByGradeAsc();

    /**
     * 根据商品名称模糊查询
     * @param productName 商品名称
     * @return 商品列表
     */
    List<Product> findByProductNameContaining(String productName);

}