package uz.pdp.masterazimutappdemo.entity.productAndProduction;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:27
 */

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
@SuperBuilder(toBuilder = true)
public class Product extends Auditable {

    private String name;  // STOL, STUL, PARTA, BARNIY_STOL ...

}
