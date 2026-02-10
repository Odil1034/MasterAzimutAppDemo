package uz.pdp.masterazimutappdemo.entity.productAndProduction;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.entity.coreEntities.Employee;
import uz.pdp.masterazimutappdemo.enums.OperationType;
import uz.pdp.masterazimutappdemo.enums.TaskCategory;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@Table(name = "production_task")
public class ProductionTask extends Auditable {

    @ManyToOne
    @JoinColumn(name = "production_order_id", nullable = true)
    private ProductionOrder productionOrder;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Enumerated(EnumType.STRING)
    private OperationType operationType;

    private Integer quantity;

    @Column(precision = 15, scale = 2)
    private BigDecimal pricePerUnit;

    @Column(precision = 15, scale = 2)
    private BigDecimal totalPrice;

    private LocalDate date;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private TaskCategory taskCategory = TaskCategory.STOCK;

    // Svarkachi Odil 20 ta stol svarka qildi

    // Employee role = Worker,
    // Profession = WELDER,
    // productionOrder = #102
    // employee = 'Odiljon'
    // operationType = SVARKA,
    // quantity = 20
    // pricePerUnit = 15.000
    // total price = 15.000 * 20 = 300.000
    // 10/02/2026
}
