package uz.pdp.masterazimutappdemo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 23:20
 */

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "product_step")
public class ProductStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stepName;

    private String description;

    private Integer stepOrder;

    @ManyToOne
    private Product product;


}
