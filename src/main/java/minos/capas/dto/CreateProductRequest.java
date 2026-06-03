package minos.capas.dto;

/**
 * DTO (Data Transfer Object) para la creación/actualización de un Producto.
 * Representa los datos que el cliente envía en la solicitud HTTP.
 * Se separa del modelo de dominio (Product) para no exponer campos como el ID en la entrada.
 */
public class CreateProductRequest {
    private String name;
    private String sku;
    private Double price;
    private Integer stock;
    private String category;

    // Constructor vacío
    public CreateProductRequest() {
    }

    // Constructor completo
    public CreateProductRequest(String name, String sku, Double price, Integer stock, String category) {
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // Getters y Setters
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
