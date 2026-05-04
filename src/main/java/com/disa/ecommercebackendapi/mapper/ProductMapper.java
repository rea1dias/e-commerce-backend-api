package com.disa.ecommercebackendapi.mapper;

import com.disa.ecommercebackendapi.domain.Product;
import com.disa.ecommercebackendapi.dto.product.ProductRequest;
import com.disa.ecommercebackendapi.dto.product.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRequest request);

    ProductResponse toResponse(Product entity);

    @Mapping(target = "id", ignore = true)
    void update(ProductRequest request, @MappingTarget Product entity);


}
