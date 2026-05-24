package bike.store.spring.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "production_products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer Id;

    @Column(name = "product_name")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @Column(name = "model_year")
    private Integer modelYear;

    @Column(name = "list_price")
    private Double listPrice;

    public Integer getId(){return Id; }
    public String getName(){return name; }
    public Brand getBrand(){return brand; }
    public Integer getModelYear(){return modelYear; }
    public Double getListPrice(){return listPrice; }

}
