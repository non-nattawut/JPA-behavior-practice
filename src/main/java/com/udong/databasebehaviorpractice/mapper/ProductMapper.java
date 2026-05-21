package com.udong.databasebehaviorpractice.mapper;

import com.udong.databasebehaviorpractice.controller.ProductDto;
import com.udong.databasebehaviorpractice.entities.Category;
import com.udong.databasebehaviorpractice.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "category", source = "categoryId", qualifiedByName = "idToCategory")
    Product toEntity(ProductDto dto);

    @Named("idToCategory")
    default Category idToCategory(Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        Category category = new Category();
        category.setId(categoryId);
        return category;
    }
}
