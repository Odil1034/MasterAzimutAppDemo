package uz.pdp.masterazimutappdemo.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:27
 */

@Table(name = "products")
@Entity
@Getter
@Setter
@SuperBuilder(toBuilder = true)
public class Product extends BaseEntity {

    private String name;
    @Embedded
    private Measure measure;
    private String price;
    private Integer countOfCompleted;
    @ManyToOne
    private List<User> employees;
    @OneToMany
    private List<Document> images;

}
