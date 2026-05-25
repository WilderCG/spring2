package bike.store.spring.models.entities;

import java.io.Serializable;
import java.util.Objects;

public class StockId implements Serializable {
    private Integer store;
    private Integer product;

    // Obligatorio para IDs compuestos en JPA
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StockId stockId = (StockId) o;
        return Objects.equals(store, stockId.store) && Objects.equals(product, stockId.product);
    }
    @Override public int hashCode() { return Objects.hash(store, product); }
}
