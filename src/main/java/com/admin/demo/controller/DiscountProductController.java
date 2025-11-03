package com.admin.demo.controller;

import com.admin.demo.entity.DiscountProduct;
import com.admin.demo.service.DiscountProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/discount-products")
public class DiscountProductController {
    
    @Autowired
    private DiscountProductService discountProductService;
    
    // 添加商品
    @PostMapping
    public String addDiscountProduct(@RequestBody DiscountProduct product) {
        try {
            discountProductService.addDiscountProduct(product);
            return "商品添加成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "商品添加失败";
        }
    }
    
    // 根据ID删除商品
    @DeleteMapping("/{id}")
    public String deleteDiscountProductById(@PathVariable Long id) {
        try {
            discountProductService.deleteDiscountProductById(id);
            return "商品删除成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "商品删除失败";
        }
    }
    
    // 更新商品信息
    @PutMapping
    public String updateDiscountProduct(@RequestBody DiscountProduct product) {
        try {
            discountProductService.updateDiscountProduct(product);
            return "商品更新成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "商品更新失败";
        }
    }
    
    // 根据ID查询商品
    @GetMapping("/{id}")
    public DiscountProduct getDiscountProductById(@PathVariable Long id) {
        return discountProductService.getDiscountProductById(id);
    }
    
    // 查询所有商品
    @GetMapping
    public List<DiscountProduct> getAllDiscountProducts() {
        return discountProductService.getAllDiscountProducts();
    }
    
    // 根据会员等级查询商品
    @GetMapping("/level/{level}")
    public List<DiscountProduct> getDiscountProductsByLevel(@PathVariable Integer level) {
        return discountProductService.getDiscountProductsByLevel(level);
    }
}