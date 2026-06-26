package com.aadiandjava.dto;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductDto {

    @NotNull(message = "id is required")
    private Integer id;
    
    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "price is required")
    private Double price;

    @NotNull(message = "qty is required")
    private Integer qty;

    @NotBlank(message = "category is required")
    private String category;

    @NotNull(message = "mfgDate is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate mfgDate;

    @NotNull(message = "expDate is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expDate;

    private LocalDate saveAt;

    // Default Constructor
    public ProductDto() {
    }

    // Parameterized Constructor
    public ProductDto(Integer id, String name, Double price, Integer qty,
                      String category, LocalDate mfgDate,
                      LocalDate expDate, LocalDate saveAt) {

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

    public LocalDate getSaveAt() {
        return saveAt;
    }
    public void setSaveAt(LocalDate saveAt) {
        this.saveAt = saveAt;
    }
    @Override
    public String toString() {
        return "ProductDto [id=" + id +
                ", name=" + name +
                ", price=" + price +
                ", qty=" + qty +
                ", category=" + category +
                ", mfgDate=" + mfgDate +
                ", expDate=" + expDate +
                ", saveAt=" + saveAt + "]";
    }
}