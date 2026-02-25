package com.carvajal.tarea1_crud.controller;

import com.carvajal.tarea1_crud.DTO.CategoryDTO;
import com.carvajal.tarea1_crud.models.Category;
import com.carvajal.tarea1_crud.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> guardarCategoria(@RequestBody Category category) {
        return categoryService.guardarCategoria(category);
    }

    @GetMapping
    public ResponseEntity<List<CategoryDTO>> listarCategorias() {
        return categoryService.listarCategorias();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> buscarPorId(@PathVariable Long id) {
        return categoryService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDTO> actualizarCategoria(
            @PathVariable Long id,
            @RequestBody Category category) {

        return categoryService.actualizarCategoria(id, category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarCategoria(@PathVariable Long id) {
        return categoryService.borrarCategoria(id);
    }
}