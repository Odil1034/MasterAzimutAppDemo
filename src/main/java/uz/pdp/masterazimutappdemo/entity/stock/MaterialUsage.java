package uz.pdp.masterazimutappdemo.entity.stock;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.ProductionOrder;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.ProductionTask;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "materialUsage")
@SuperBuilder(toBuilder = true)
public class MaterialUsage extends Auditable { // Ishlab chiqarishda sarflangan material

    @ManyToOne
    @JoinColumn(name = "production_order_id", nullable = true)
    private ProductionOrder productionOrder;

    @ManyToOne
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;

    @ManyToOne
    @JoinColumn(name = "production_task_id", nullable = false)
    private ProductionTask productionTask;

    private Integer quantityUsed;

    private LocalDate date;
}
