package com.tranphamgiahuy.lab06.repository;

import com.tranphamgiahuy.lab06.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
