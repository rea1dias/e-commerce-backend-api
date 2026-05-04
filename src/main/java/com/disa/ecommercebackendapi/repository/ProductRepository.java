package com.disa.ecommercebackendapi.repository;

import com.disa.ecommercebackendapi.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Product existsProductById(Long id);
    Product findProductById(Long id);

}
