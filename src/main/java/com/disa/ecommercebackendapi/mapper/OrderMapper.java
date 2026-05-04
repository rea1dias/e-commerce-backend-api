package com.disa.ecommercebackendapi.mapper;

import com.disa.ecommercebackendapi.domain.*;
import com.disa.ecommercebackendapi.dto.order.OrderItemResponse;
import com.disa.ecommercebackendapi.dto.order.OrderRequest;
import com.disa.ecommercebackendapi.dto.order.OrderResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "items", ignore = true)

    @Mapping(target = "status", expression = "java(com.disa.ecommercebackendapi.enums.OrderStatus.NEW)")
    @Mapping(target = "orderDate", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "cancelReason", ignore = true)
    Order toEntity(OrderRequest request, Cart cart);

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "orderDate", target = "createdAt")
    OrderResponse toResponse(Order order);

    OrderItemResponse toOrderItemResponse(OrderItem item);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", source = "order")
    @Mapping(target = "productId", source = "cartItem.product.id")
    @Mapping(target = "productName", source = "cartItem.product.name")
    @Mapping(target = "price", source = "cartItem.product.price")
    @Mapping(target = "quantity", source = "cartItem.quantity")
    OrderItem toOrderItem(CartItem cartItem, Order order);



}
