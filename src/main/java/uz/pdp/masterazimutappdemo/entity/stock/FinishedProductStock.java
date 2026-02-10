package uz.pdp.masterazimutappdemo.entity.stock;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.Product;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "finishedProductStock")
@SuperBuilder(toBuilder = true)
public class FinishedProductStock extends Auditable {
    // Tayyor mahsulotlar ombori
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private Integer quantity;

}
