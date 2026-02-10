package uz.pdp.masterazimutappdemo.entity.productAndProduction;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "modelProfile")
@SuperBuilder(toBuilder = true)
public class ModelProfile extends Auditable {

    private String profileType; // 40x40, 40x60
    private Integer length;     // 80, 80
    private Integer width;      // 110, 120
    private Integer quantityRequired; // har bir stol uchun necha metr/profil ketadi

    @ManyToOne
    private ProductModel productModel; // qaysi modelga tegishli
}
