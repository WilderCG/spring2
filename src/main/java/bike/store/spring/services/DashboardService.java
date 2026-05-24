package bike.store.spring.services;

import bike.store.spring.models.entities.Product;
import bike.store.spring.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {
    private final ProductRepository productRepo;

    // Inyección de dependencias por constructor
    public DashboardService (ProductRepository productRepo){
        this.productRepo = productRepo;
    }

    public List<Product> getBikesByBrandAndYear(Integer brandId, Integer year){
        return productRepo.findByBrandIdAndModelYear(brandId, year);
    }

}