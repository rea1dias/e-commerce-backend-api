package com.disa.ecommercebackendapi.mapper;

import com.disa.ecommercebackendapi.domain.Cart;
import com.disa.ecommercebackendapi.domain.CartItem;
import com.disa.ecommercebackendapi.domain.Product;
import com.disa.ecommercebackendapi.dto.cart.CartItemResponse;
import com.disa.ecommercebackendapi.dto.cart.CartResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cart", source = "cart")
    @Mapping(target = "product", source = "product")
    @Mapping(target = "quantity", source = "quantity")
    CartItem toCartItem(Cart cart, Product product, Integer quantity);

    @Mapping(target = "productName", source = "cartItem.product.name")
    @Mapping(target = "price", source = "cartItem.product.price")
    CartItemResponse toCartItemResponse(CartItem cartItem);

    @Mapping(target = "totalPrice", ignore = true)
    CartResponse toCartResponse(Cart cart);






}
