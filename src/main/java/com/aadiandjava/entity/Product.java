package com.aadiandjava.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "product")
public class Product {

    @Id
    private Integer id;

    private String name;

    private Double price;

    private Integer qty;

    private String category;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate mfgDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expDate;

    @CreationTimestamp
    private LocalDateTime saveAt;

    // Default Constructor
    public Product() {
    }

    // Parameterized Constructor
    public Product(Integer id, String name, Double price, Integer qty,
                   String category, LocalDate mfgDate,
                   LocalDate expDate, LocalDateTime saveAt) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.category = category;
        this.mfgDate = mfgDate;
        this.expDate = expDate;
        this.saveAt = saveAt;
    }

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getMfgDate() {
        return mfgDate;
    }

    public void setMfgDate(LocalDate mfgDate) {
        this.mfgDate = mfgDate;
    }

    public LocalDate getExpDate() {
        return expDate;
    }

    public void setExpDate(LocalDate expDate) {
        this.expDate = expDate;
    }

    public LocalDateTime getSaveAt() {
        return saveAt;
    }

    public void setSaveAt(LocalDateTime saveAt) {
        this.saveAt = saveAt;
    }

    @Override
    public String toString() {
        return "Product [id=" + id +
                ", name=" + name +
                ", price=" + price +
                ", qty=" + qty +
                ", category=" + category +
                ", mfgDate=" + mfgDate +
                ", expDate=" + expDate +
                ", saveAt=" + saveAt + "]";
    }
}