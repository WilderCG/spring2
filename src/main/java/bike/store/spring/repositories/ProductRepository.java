package bike.store.spring.repositories;

import bike.store.spring.models.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

    public interface ProductRepository extends JpaRepository<Product, Integer>{
        List<Product> findByBrandIdAndModelYear(Integer brandId, Integer modelYear);
    }

