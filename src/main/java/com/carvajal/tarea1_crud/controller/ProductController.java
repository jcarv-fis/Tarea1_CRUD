package com.carvajal.tarea1_crud.controller;

import com.carvajal.tarea1_crud.DTO.ProductDTO;
import com.carvajal.tarea1_crud.models.Product;
import com.carvajal.tarea1_crud.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductDTO> guardarProducto(@RequestBody Product product) {
        return productService.guardarProducto(product);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> listarProductos() {
        return productService.listarProductos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> buscarPorId(@PathVariable Long id) {
        return productService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> actualizarProducto(
            @PathVariable Long id,
            @RequestBody Product product) {

        return productService.actualizarProducto(id, product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarProducto(@PathVariable Long id) {
        return productService.borrarProducto(id);
    }
}