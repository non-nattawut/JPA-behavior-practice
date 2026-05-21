package com.udong.databasebehaviorpractice.repositories;

import com.udong.databasebehaviorpractice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
