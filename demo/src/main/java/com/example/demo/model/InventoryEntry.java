package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryEntry {
    public  static  void  main(String []args){

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Long productId;

        private Integer qtyChange;

        private String reason;

        private LocalDateTime createdAt = LocalDateTime.now();
    }

}