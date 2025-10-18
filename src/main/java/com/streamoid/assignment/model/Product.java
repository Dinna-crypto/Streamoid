package com.streamoid.assignment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
@Table(name = "products")
public class Product {

    @Id
    @NotBlank(message = "SKU must not be blank")
    @Column(nullable = false, unique = true)
    private String sku;

    @NotBlank(message = "Name must not be blank")
    @Column(nullable = false)
    private String name; 

    @NotBlank(message = "Brand must not be blank")
    @Column(nullable = false)
    private String brand;

    private String color;
    private String size;

    @NotNull(message = "MRP must be specified")
    @Min(value = 0, message = "MRP must be non-negative")
    @Column(nullable = false)
    private Double mrp;

    @NotNull(message = "Price must be specified")
    @Min(value = 0, message = "Price must be non-negative")
    @Column(nullable = false)
    private Double price; 

    @NotNull(message = "Quantity must be specified")
    @Min(value = 0, message = "Quantity must be non-negative")
    private Integer quantity; 

    public Product() {
    }



    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}