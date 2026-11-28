package com.example.inayath_e_kart.repositories;

import com.example.inayath_e_kart.models.Products;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface ProductsRepository extends
        JpaRepository<Products, Integer>,
        JpaSpecificationExecutor<Products> {

    List<Products> findByCategory_Id(int categoryId);

    List<Products> findByStockQuantityLessThanEqual(Integer threshold);
}