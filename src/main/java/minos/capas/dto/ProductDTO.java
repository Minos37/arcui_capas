package minos.capas.dto;

/**
 * DTO (Data Transfer Object) para la respuesta de Producto.
 * Representa los datos que el servidor envía de vuelta al cliente.
 * Incluye un campo calculado (inStock) que no está directamente en la entidad de dominio.
 */
public class ProductDTO {
    private Long id;
    private String name;
    private String sku;
    private Double price;
    private Integer stock;
    private String category;
    private boolean inStock; // Campo calculado de presentación

    // Constructor vacío
    public ProductDTO() {
    }

    // Constructor completo
    public ProductDTO(Long id, String name, String sku, Double price, Integer stock, String category, boolean inStock) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.inStock = inStock;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }
}
