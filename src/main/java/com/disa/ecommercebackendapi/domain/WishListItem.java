package com.disa.ecommercebackendapi.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wish_items")
@Getter
@Setter
public class WishListItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "wishList_id", nullable = false)
    private WishList wishList;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

}
