package minos.capas.model;

/**
 * Capa de Modelo / Entidad (Dominio).
 * Representa la estructura de datos interna del negocio.
 */
public class Product {
    private Long id;
    private String name;
    private String sku;
    private Double price;
    private Integer stock;
    private String category;

    // Constructor vacío (necesario para serialización)
    public Product() {
    }

    // Constructor completo
    public Product(Long id, String name, String sku, Double price, Integer stock, String category) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.stock = stock;
        this.category = category;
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
}
