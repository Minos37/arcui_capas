package minos.capas.service;

import minos.capas.dto.CreateProductRequest;
import minos.capas.dto.ProductDTO;
import minos.capas.exception.BusinessException;
import minos.capas.exception.ProductNotFoundException;
import minos.capas.model.Product;
import minos.capas.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Capa de Servicio (Lógica de Negocio).
 * Contiene las reglas del negocio, validaciones y orquestación.
 * Se comunica con la Capa de Persistencia (ProductRepository)
 * y devuelve DTOs a la Capa de Presentación (Controller).
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Inyección de dependencias por constructor (Práctica recomendada por sobre @Autowired)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return convertToDTO(product);
    }

    public ProductDTO createProduct(CreateProductRequest request) {
        validateProductRequest(request);

        // Validar que el SKU sea único (Regla de negocio)
        if (productRepository.findBySku(request.getSku()).isPresent()) {
            throw new BusinessException("El SKU '" + request.getSku() + "' ya está registrado por otro producto.");
        }

        Product product = new Product(
                null,
                request.getName(),
                request.getSku().toUpperCase(),
                request.getPrice(),
                request.getStock(),
                request.getCategory()
        );

        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    public ProductDTO updateProduct(Long id, CreateProductRequest request) {
        // Verificar si existe el producto
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        validateProductRequest(request);

        // Validar que si el SKU cambia, no choque con otro existente
        if (!existingProduct.getSku().equalsIgnoreCase(request.getSku())) {
            if (productRepository.findBySku(request.getSku()).isPresent()) {
                throw new BusinessException("El SKU '" + request.getSku() + "' ya está registrado.");
            }
        }

        existingProduct.setName(request.getName());
        existingProduct.setSku(request.getSku().toUpperCase());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setStock(request.getStock());
        existingProduct.setCategory(request.getCategory());

        Product updatedProduct = productRepository.save(existingProduct);
        return convertToDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.deleteById(id)) {
            throw new ProductNotFoundException(id);
        }
    }

    // Reglas de validación comunes
    private void validateProductRequest(CreateProductRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new BusinessException("El nombre del producto es obligatorio.");
        }
        if (request.getSku() == null || request.getSku().trim().isEmpty()) {
            throw new BusinessException("El SKU es obligatorio.");
        }
        if (request.getPrice() == null || request.getPrice() < 0) {
            throw new BusinessException("El precio no puede ser negativo ni nulo.");
        }
        if (request.getStock() == null || request.getStock() < 0) {
            throw new BusinessException("El stock no puede ser negativo ni nulo.");
        }
        if (request.getCategory() == null || request.getCategory().trim().isEmpty()) {
            throw new BusinessException("La categoría es obligatoria.");
        }
    }

    // Conversión de Entidad (Model) a DTO
    private ProductDTO convertToDTO(Product product) {
        boolean inStock = product.getStock() != null && product.getStock() > 0;
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getPrice(),
                product.getStock(),
                product.getCategory(),
                inStock
        );
    }
}
