package com.example.demo.model;


import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;

import  java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleItem {
    public static void main (String[] args) {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        @JoinColumn(name = "sale_id", nullable = false)
        private Sale sale;

        private Long productId;

        private Integer qty;

        private Double unitPrice;
    }

}