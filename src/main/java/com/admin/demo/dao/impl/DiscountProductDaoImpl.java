package com.admin.demo.dao.impl;

import com.admin.demo.dao.DiscountProductDao;
import com.admin.demo.entity.DiscountProduct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DiscountProductDaoImpl implements DiscountProductDao {
    
    // 模拟数据库表
    private static List<DiscountProduct> discountProducts = new ArrayList<>();
    
    // 初始化一些样例数据
    static {
        // 1级会员商品
        discountProducts.add(new DiscountProduct("基础会员专享商品", 100.00, 90.00, 1, "这是1级会员专享的优惠商品"));
        
        // 2级会员商品
        discountProducts.add(new DiscountProduct("中级会员专享商品", 200.00, 170.00, 2, "这是2级会员专享的优惠商品"));
        discountProducts.add(new DiscountProduct("中级会员额外优惠商品", 150.00, 130.00, 2, "这是2级会员额外享有的优惠商品"));
        
        // 3级会员商品
        discountProducts.add(new DiscountProduct("高级会员专享商品", 300.00, 240.00, 3, "这是3级会员专享的优惠商品"));
        discountProducts.add(new DiscountProduct("高级会员额外优惠商品1", 250.00, 210.00, 3, "这是3级会员额外享有的优惠商品1"));
        discountProducts.add(new DiscountProduct("高级会员额外优惠商品2", 350.00, 290.00, 3, "这是3级会员额外享有的优惠商品2"));
    }
    
    @Override
    public void addDiscountProduct(DiscountProduct product) {
        // 模拟自动生成ID
        product.setId((long) (discountProducts.size() + 1));
        discountProducts.add(product);
    }
    
    @Override
    public void deleteDiscountProductById(Long id) {
        discountProducts.removeIf(product -> product.getId().equals(id));
    }
    
    @Override
    public void updateDiscountProduct(DiscountProduct product) {
        Optional<DiscountProduct> optionalProduct = discountProducts.stream()
                .filter(p -> p.getId().equals(product.getId()))
                .findFirst();
        
        if (optionalProduct.isPresent()) {
            DiscountProduct existingProduct = optionalProduct.get();
            existingProduct.setProductName(product.getProductName());
            existingProduct.setOriginalPrice(product.getOriginalPrice());
            existingProduct.setDiscountPrice(product.getDiscountPrice());
            existingProduct.setApplicableLevel(product.getApplicableLevel());
            existingProduct.setDescription(product.getDescription());
        }
    }
    
    @Override
    public DiscountProduct getDiscountProductById(Long id) {
        return discountProducts.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public List<DiscountProduct> getAllDiscountProducts() {
        return discountProducts;
    }
    
    @Override
    public List<DiscountProduct> getDiscountProductsByLevel(Integer level) {
        List<DiscountProduct> products = new ArrayList<>();
        
        for (DiscountProduct product : discountProducts) {
            if (product.getApplicableLevel() <= level) {
                products.add(product);
            }
        }
        
        return products;
    }
}