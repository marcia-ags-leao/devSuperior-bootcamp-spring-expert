package com.magsl.dscatalog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.magsl.dscatalog.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
