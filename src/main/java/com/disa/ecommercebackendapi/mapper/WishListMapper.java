package com.disa.ecommercebackendapi.mapper;

import com.disa.ecommercebackendapi.domain.Product;
import com.disa.ecommercebackendapi.domain.WishList;
import com.disa.ecommercebackendapi.domain.WishListItem;
import com.disa.ecommercebackendapi.dto.wishlist.WishListItemResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WishListMapper {

    @Mapping(target = "id", ignore = true)
    WishListItem toWishListItem(WishList wishList, Product product);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "productDescription", source = "product.description")
    @Mapping(target = "productPrice", source = "product.price")
    WishListItemResponse toWishListItemResponse(WishListItem item);


}
