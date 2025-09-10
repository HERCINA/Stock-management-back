package com.example.demo.repository;

import com.example.demo.model.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
}