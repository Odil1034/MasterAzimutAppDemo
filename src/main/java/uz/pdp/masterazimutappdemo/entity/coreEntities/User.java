package uz.pdp.masterazimutappdemo.entity.coreEntities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.entity.Auditable;
import uz.pdp.masterazimutappdemo.entity.Document;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.Product;
import uz.pdp.masterazimutappdemo.enums.Role;

import java.util.List;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:23
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "all_users")
@SuperBuilder(toBuilder = true)
public class User extends Auditable {

    private String username;

    private String password;

    private String fullName;

    private Role role;

    @OneToMany
    private List<Product> products;

    @OneToMany
    private List<Document> profileImages;

    @Builder.Default
    private boolean isActive = true;

}
