package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    public static void  main(String[] args){
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(unique = true, nullable = false)
        private String sku;

        private String name;
        private Double unitPrice;
        private Integer quantityOnHand;
        private Integer minThreshold;
        private Boolean isActive;

        SpringApplication.run(DemoApplication.class, args)
    }

}