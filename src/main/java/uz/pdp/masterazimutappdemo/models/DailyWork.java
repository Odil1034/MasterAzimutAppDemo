package uz.pdp.masterazimutappdemo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.masterazimutappdemo.enums.UserRoles;

import java.time.LocalDate;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 23:12
 */

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "daily_work")
public class DailyWork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate workDate; // Qaysi kunga tegishli

    @ManyToOne
    private User employee; // Qaysi xodim


}
