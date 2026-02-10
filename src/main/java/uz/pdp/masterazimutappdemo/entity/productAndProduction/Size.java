package uz.pdp.masterazimutappdemo.entity.productAndProduction;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:28
 */
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@Table(name = "product_sizes")
public class Size extends Auditable {

    private Float height;
    private Float width;
    private Float length;
    private String unit; // sm, mm

}
