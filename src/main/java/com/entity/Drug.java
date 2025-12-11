package com.entity;

//药品实体类

public class Drug {
    private int id; //药品id，自增
    private String name; //药品名称
    private int stock; //库存数量
    private double price; //价格

    public Drug() {
    }

    public Drug(String name, int stock, double price) {
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

