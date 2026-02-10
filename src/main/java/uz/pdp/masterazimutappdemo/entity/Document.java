package uz.pdp.masterazimutappdemo.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.coreEntities.User;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.ProductModel;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 21:21
 */

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "documents")
@SuperBuilder(toBuilder = true)
public class Document extends BaseEntity {

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "url", nullable = false)
    private String url;

    private String extension;

    private Double size;

    @Column(name = "generated_name")
    private String generatedName;

    @ManyToOne
    private ProductModel productModel;

    @ManyToOne
    private User user;

}
