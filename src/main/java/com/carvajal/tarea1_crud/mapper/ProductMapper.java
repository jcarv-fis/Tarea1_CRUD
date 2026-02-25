package com.carvajal.tarea1_crud.mapper;

import com.carvajal.tarea1_crud.DTO.ProductDTO;
import com.carvajal.tarea1_crud.models.Category;
import com.carvajal.tarea1_crud.models.Product;
import com.carvajal.tarea1_crud.repository.CategoryRepository;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ProductMapper {

    @Autowired
    CategoryRepository categoryRepository;

    public abstract ProductDTO toDTO(Product entity);
    public abstract List<ProductDTO> toDTO(List<Product> entities);
    public abstract Product toEntity(ProductDTO dto);
    public abstract List<Product> toEntity(List<ProductDTO> dto);

    Long map(Category category) {
        return category.getCategoryId();
    }

    Category map(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}