package com.demo.models; 

import java.io.Serializable;

public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    // Các thuộc tính tương ứng với các cột trong database
    private int cateId;
    private String cateName;
    private String icons;
    
    // THÊM TRƯỜNG GIÁ TIỀN
    private double price; 

    // Constructors
    public Category() {
    }

    // Cập nhật Constructor đầy đủ tham số
    public Category(int cateId, String cateName, String icons, double price) {
        this.cateId = cateId;
        this.cateName = cateName;
        this.icons = icons;
        this.price = price; // Thêm price
    }

    // Getters và Setters
    public int getCateId() {
        return cateId;
    }

    public void setCateId(int cateId) {
        this.cateId = cateId;
    }

    public String getCateName() {
        return cateName;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    public String getIcons() {
        return icons;
    }

    public void setIcons(String icons) {
        this.icons = icons;
    }

    // GETTER và SETTER MỚI CHO GIÁ TIỀN
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}