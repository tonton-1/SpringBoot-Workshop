package com.example.crudproductapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "ชื่อสินค้าห้ามว่าง")
    private String productName;
    @Min(value = 0,message = "ราคาต้องมีค่ามากกว่า 0")
    private double price;
    @NotNull(message = "ระบุจำนวนด้วย")
    @Min(value = 0,message = "จำนวนต้องมีค่ามากกว่า 0")
    private int quantity;
}
