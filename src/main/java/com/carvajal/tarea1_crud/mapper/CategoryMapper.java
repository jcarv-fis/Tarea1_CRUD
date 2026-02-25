package com.carvajal.tarea1_crud.mapper;

import com.carvajal.tarea1_crud.DTO.CategoryDTO;
import com.carvajal.tarea1_crud.models.Category;
import com.carvajal.tarea1_crud.models.Product;
import com.carvajal.tarea1_crud.repository.ProductRepository;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class CategoryMapper {

    @Autowired
    ProductRepository productRepository;

    public abstract CategoryDTO toDTO(Category entity);
    public abstract List<CategoryDTO> toDTO(List<Category> entities);
    public abstract Category toEntity(CategoryDTO dto);
    public abstract List<Category> toEntity(List<CategoryDTO> dto);

    Long map(Product product) {
        return product.getProductId();
    }

    Product map(Long id) {
        return productRepository.findById(id).orElse(null);
    }
}