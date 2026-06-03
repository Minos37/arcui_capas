package minos.capas.controller;

import minos.capas.dto.CreateProductRequest;
import minos.capas.dto.ProductDTO;
import minos.capas.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Capa de Presentación / Controlador REST (API).
 * Expone los endpoints HTTP para realizar operaciones sobre los productos.
 * Recibe las solicitudes HTTP, delega el trabajo a la Capa de Servicio (ProductService)
 * y retorna las respuestas en formato JSON.
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen (útil para pruebas)
public class ProductController {

    private final ProductService productService;

    // Inyección de dependencias por constructor
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        ProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody CreateProductRequest request) {
        ProductDTO created = productService.createProduct(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED); // 201 Created
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable Long id,
            @RequestBody CreateProductRequest request) {
        ProductDTO updated = productService.updateProduct(id, request);
        return ResponseEntity.ok(updated); // 200 OK
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
