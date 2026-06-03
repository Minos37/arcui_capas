package minos.capas.repository;

import minos.capas.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Capa de Persistencia (Acceso a Datos) - Implementación en Memoria.
 * Implementa la interfaz ProductRepository.
 * Usa un ConcurrentHashMap para simular una base de datos real.
 * Anotada con @Repository para que Spring la registre en su contenedor de dependencias.
 */
@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> database = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1L);

    public InMemoryProductRepository() {
        // Inicializar algunos datos de prueba para la demostración
        save(new Product(null, "Laptop Dell Inspiron", "LAP-DELL-01", 899.99, 15, "Electrónica"));
        save(new Product(null, "Mouse Inalámbrico Logitech", "MOU-LOGI-02", 29.99, 50, "Accesorios"));
        save(new Product(null, "Teclado Mecánico Keychron", "TEC-KEY-03", 119.99, 8, "Accesorios"));
        save(new Product(null, "Monitor Gamer ASUS 27\"", "MON-ASUS-04", 349.99, 0, "Electrónica")); // Sin stock
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idGenerator.getAndIncrement());
        }
        database.put(product.getId(), product);
        return product;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return database.values().stream()
                .filter(product -> product.getSku().equalsIgnoreCase(sku))
                .findFirst();
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public boolean deleteById(Long id) {
        return database.remove(id) != null;
    }
}
