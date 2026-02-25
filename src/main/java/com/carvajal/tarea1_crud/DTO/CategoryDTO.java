package com.carvajal.tarea1_crud.DTO;

import lombok.Data;

import java.util.List;

@Data
public class CategoryDTO {
    private Long categoryId;
    private String name;
    private String description;

    // Esto me permite ver productos de una categoría sin devolver toda la entidad Product
    private List<Long> products;
}