package com.disa.ecommercebackendapi.repository;

import com.disa.ecommercebackendapi.domain.WishList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WishListRepository extends JpaRepository<WishList, Long> {

    Optional<WishList> findByUserId(Long id);
}
