package uz.pdp.masterazimutappdemo.entity.finance;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "incomes")
@SuperBuilder(toBuilder = true)
public class Income extends Auditable {

    private String source; // sale, other

    private BigDecimal amount;

    private LocalDate date;

}
