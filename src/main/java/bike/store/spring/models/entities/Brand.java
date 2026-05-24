package bike.store.spring.models.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "production_brands")
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "brand_id")
    private Integer Id;

    @Column(name = "brand_name")
    private String name;

    public Integer getId(){return Id; }
    public String getName(){return name; }
}

