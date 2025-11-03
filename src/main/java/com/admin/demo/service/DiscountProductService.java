package com.admin.demo.service;

import com.admin.demo.entity.DiscountProduct;
import java.util.List;

public interface DiscountProductService {
    // 添加商品
    void addDiscountProduct(DiscountProduct product);
    
    // 根据ID删除商品
    void deleteDiscountProductById(Long id);
    
    // 更新商品信息
    void updateDiscountProduct(DiscountProduct product);
    
    // 根据ID查询商品
    DiscountProduct getDiscountProductById(Long id);
    
    // 查询所有商品
    List<DiscountProduct> getAllDiscountProducts();
    
    // 根据会员等级查询商品
    List<DiscountProduct> getDiscountProductsByLevel(Integer level);
}