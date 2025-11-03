package com.admin.demo.service.impl;

import com.admin.demo.dao.DiscountProductDao;
import com.admin.demo.entity.DiscountProduct;
import com.admin.demo.service.DiscountProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscountProductServiceImpl implements DiscountProductService {
    
    @Autowired
    private DiscountProductDao discountProductDao;
    
    @Override
    public void addDiscountProduct(DiscountProduct product) {
        discountProductDao.addDiscountProduct(product);
    }
    
    @Override
    public void deleteDiscountProductById(Long id) {
        discountProductDao.deleteDiscountProductById(id);
    }
    
    @Override
    public void updateDiscountProduct(DiscountProduct product) {
        discountProductDao.updateDiscountProduct(product);
    }
    
    @Override
    public DiscountProduct getDiscountProductById(Long id) {
        return discountProductDao.getDiscountProductById(id);
    }
    
    @Override
    public List<DiscountProduct> getAllDiscountProducts() {
        return discountProductDao.getAllDiscountProducts();
    }
    
    @Override
    public List<DiscountProduct> getDiscountProductsByLevel(Integer level) {
        return discountProductDao.getDiscountProductsByLevel(level);
    }
}