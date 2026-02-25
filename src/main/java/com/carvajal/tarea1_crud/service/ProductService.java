package com.carvajal.tarea1_crud.service;

import com.carvajal.tarea1_crud.DTO.ProductDTO;
import com.carvajal.tarea1_crud.mapper.ProductMapper;
import com.carvajal.tarea1_crud.models.Category;
import com.carvajal.tarea1_crud.models.Product;
import com.carvajal.tarea1_crud.repository.CategoryRepository;
import com.carvajal.tarea1_crud.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository,
                          ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.productMapper = productMapper;
    }

    public ResponseEntity<ProductDTO> guardarProducto(Product product) {

        // Validar que la categoría exista
        if (product.getCategory() == null ||
                product.getCategory().getCategoryId() == null) {
            return ResponseEntity.badRequest().build();
        }

        Optional<Category> categoria =
                categoryRepository.findById(product.getCategory().getCategoryId());

        if (categoria.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        product.setCategory(categoria.get());

        Product saved = productRepository.save(product);
        return ResponseEntity.ok(productMapper.toDTO(saved));
    }

    public ResponseEntity<List<ProductDTO>> listarProductos() {
        return ResponseEntity.ok(
                productMapper.toDTO(productRepository.findAll())
        );
    }

    public ResponseEntity<ProductDTO> buscarPorId(Long id) {
        Optional<Product> producto = productRepository.findById(id);

        return producto
                .map(value -> ResponseEntity.ok(productMapper.toDTO(value)))
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<ProductDTO> actualizarProducto(Long id, Product nuevoProducto) {

        Optional<Product> existente = productRepository.findById(id);

        if (existente.isPresent()) {

            Product producto = existente.get();

            producto.setName(nuevoProducto.getName());
            producto.setDescription(nuevoProducto.getDescription());
            producto.setPrice(nuevoProducto.getPrice());
            producto.setStockQuantity(nuevoProducto.getStockQuantity());

            // Validar categoría nueva
            if (nuevoProducto.getCategory() != null &&
                    nuevoProducto.getCategory().getCategoryId() != null) {

                Optional<Category> categoria =
                        categoryRepository.findById(nuevoProducto.getCategory().getCategoryId());

                categoria.ifPresent(producto::setCategory);
            }

            Product updated = productRepository.save(producto);
            return ResponseEntity.ok(productMapper.toDTO(updated));
        }

        return ResponseEntity.notFound().build();
    }

    public ResponseEntity<Void> borrarProducto(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
}