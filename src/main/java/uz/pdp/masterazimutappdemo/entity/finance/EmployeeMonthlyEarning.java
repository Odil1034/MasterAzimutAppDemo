package uz.pdp.masterazimutappdemo.entity.finance;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.entity.coreEntities.Employee;

import java.math.BigDecimal;
import java.time.YearMonth;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employeeSalaries")
@SuperBuilder(toBuilder = true)
public class EmployeeMonthlyEarning extends Auditable {

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(nullable = false)
    private YearMonth workPeriod;       // Qaysi oy uchun ishlangan

    @Column(precision = 15, scale = 2)
    private BigDecimal earnedAmount;    // Qancha pul ishlab togani (hisoblangani)
    // productionTaskdan hisoblanadi
}
