package uz.pdp.masterazimutappdemo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 21:21
 */

@Entity
@Getter
@Setter
@Table(name = "documents")
@SuperBuilder(toBuilder = true)
public class Document extends BaseEntity {

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "url", nullable = false)
    private String url;

    private String extension;

    private Double size;

    @Column(name = "generatedName")
    private String generatedName;

    @ManyToOne
    private Product product;
}
