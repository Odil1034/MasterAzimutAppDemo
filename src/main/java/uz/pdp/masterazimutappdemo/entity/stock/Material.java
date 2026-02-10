package uz.pdp.masterazimutappdemo.entity.stock;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.enums.MaterialUnit;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
@SuperBuilder(toBuilder = true)
public class Material extends Auditable {

    private String name; // truba, fanera, kraska, ...

    private MaterialUnit unit; // Kg, dona, metr, litr ...

    private BigDecimal pricePerUnit; // 50 000 so'm
}
