package com.example.inayath_e_kart.repositories;

import com.example.inayath_e_kart.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
