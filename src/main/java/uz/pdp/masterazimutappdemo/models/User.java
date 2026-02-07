package uz.pdp.masterazimutappdemo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.masterazimutappdemo.enums.UserRoles;

import java.util.List;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:23
 */
@Table(name = "all_users")
@Entity
@Getter
@Setter
@SuperBuilder
public class User extends BaseEntity {

    private String firstName;
    private String lastName;
    private Integer age;
    private UserRoles role;
    private String phoneNumber;
    @OneToMany
    private List<Product> products;
    private Document profileImage;

}
