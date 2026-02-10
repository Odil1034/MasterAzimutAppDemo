package uz.pdp.masterazimutappdemo.entity.productAndProduction;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.enums.ProductionStatus;

import java.time.LocalDateTime;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 23:20
 */
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@Table(name = "production_order")
public class ProductionOrder extends Auditable { // Buyurtma / Ishlab chiqarish rejasi

    // Bu yerda qaysidir mahsulotni buyurtma asosida (Zakazga) ishlab chiqarish rejasini kiritish mumkin.
    // Start date qachondan boshlab, end date esa qaysi muddatgacha ekanligini bildiradi.
    // Production status esa ishlab chiqarish qaysi bosqichda ekanligini bildiradi.
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private Integer quantity;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    @Enumerated(value = EnumType.STRING)
    private ProductionStatus status = ProductionStatus.NEW;

}
