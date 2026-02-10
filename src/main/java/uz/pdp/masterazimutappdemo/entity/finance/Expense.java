package uz.pdp.masterazimutappdemo.entity.finance;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.enums.ExpenseType;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "expenses")
@SuperBuilder(toBuilder = true)
public class Expense extends Auditable {   // Xarajatlar

    private ExpenseType type;

    private BigDecimal amount;

    private String description;

    private LocalDate date;

}
