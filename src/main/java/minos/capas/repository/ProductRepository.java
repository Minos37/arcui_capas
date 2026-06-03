package minos.capas.repository;

import minos.capas.model.Product;
import java.util.List;
import java.util.Optional;

/**
 * Capa de Persistencia (Acceso a Datos) - Interfaz.
 * Define el contrato para las operaciones de almacenamiento y recuperación de productos.
 * Esto permite desacoplar la lógica de negocio de la base de datos real.
 */
public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    Optional<Product> findBySku(String sku);
    List<Product> findAll();
    boolean deleteById(Long id);
}
