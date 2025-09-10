package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;
import java.time.BigDecimal;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sale {
     public  static  void  main(String []args) {

         @Id
         @GeneratedValue(strategy = GenerationType.IDENTITY)
         private Long id;

         private LocalDate date;

         private Double total;

         private Long userId;

         @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
         private List<SaleItem> items;
     }
}