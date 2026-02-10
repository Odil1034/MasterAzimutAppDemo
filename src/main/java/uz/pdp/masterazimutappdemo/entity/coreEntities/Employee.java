package uz.pdp.masterazimutappdemo.entity.coreEntities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.enums.Profession;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:23
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employees")
@SuperBuilder(toBuilder = true)
public class Employee extends Auditable {

    private String fullName;

    @Enumerated(EnumType.STRING)
    private Profession profession;

    private String phoneNumber;

    @Column(precision = 15, scale = 2)
    private BigDecimal salary; // (DAILY / PIECE / MONTHLY)

    @Column(precision = 15, scale = 2)
    private BigDecimal baseSalary;

    private LocalDateTime dateOfBirth;

    @Builder.Default
    private boolean isActive = true;

}
