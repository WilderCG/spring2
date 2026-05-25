package bike.store.spring.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "production_stocks")
@IdClass(StockId.class) // Le decimos a JPA cuál es la clase del ID compuesto
public class Stock {
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id")
    private Store store;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer quantity;

    public Store getStore() {
        return store;
    }

    public Product getProduct() {
        return product;
    }

    public Integer getQuantity() {
        return quantity;
    }
}
