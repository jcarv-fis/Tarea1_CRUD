package com.carvajal.tarea1_crud.service;

import com.carvajal.tarea1_crud.DTO.CategoryDTO;
import com.carvajal.tarea1_crud.mapper.CategoryMapper;
import com.carvajal.tarea1_crud.models.Category;
import com.carvajal.tarea1_crud.repository.CategoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository,
                           CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public ResponseEntity<CategoryDTO> guardarCategoria(Category category) {
        Category saved = categoryRepository.save(category);
        return ResponseEntity.ok(categoryMapper.toDTO(saved));
    }

    public ResponseEntity<List<CategoryDTO>> listarCategorias() {
        return ResponseEntity.ok(
                categoryMapper.toDTO(categoryRepository.findAll())
        );
    }

    public ResponseEntity<CategoryDTO> buscarPorId(Long id) {
        Optional<Category> categoria = categoryRepository.findById(id);
        return categoria
                .map(value -> ResponseEntity.ok(categoryMapper.toDTO(value)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<CategoryDTO> actualizarCategoria(Long id, Category nuevaCategoria) {
        Optional<Category> existente = categoryRepository.findById(id);

        if (existente.isPresent()) {
            Category categoria = existente.get();
            categoria.setName(nuevaCategoria.getName());
            categoria.setDescription(nuevaCategoria.getDescription());

            Category updated = categoryRepository.save(categoria);
            return ResponseEntity.ok(categoryMapper.toDTO(updated));
        }

        return ResponseEntity.notFound().build();
    }

    public ResponseEntity<Void> borrarCategoria(Long id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}