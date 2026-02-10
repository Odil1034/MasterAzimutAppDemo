package uz.pdp.masterazimutappdemo.entity.productAndProduction;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.entity.Document;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "productModels")
@SuperBuilder(toBuilder = true)
public class ProductModel extends Auditable {

    private String model;  // Z-barniy, Duatan-Barniy

    private String description;

    @ManyToOne
    @JoinColumn(name = "document_id")
    private Document image;

    @ManyToOne
    @JoinColumn(name = "size_id")
     private Size size;

    @Column(precision = 15, scale = 2)
    private BigDecimal price;

    private Integer stockQuantity;

    @ManyToOne
    private Product product; // Qaysi turdagi stol ekanligi belgilaydi
}
