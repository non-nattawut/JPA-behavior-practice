package com.udong.databasebehaviorpractice.repositories;

import com.udong.databasebehaviorpractice.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
