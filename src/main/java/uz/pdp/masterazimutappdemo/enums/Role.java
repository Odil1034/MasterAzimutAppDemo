package uz.pdp.masterazimutappdemo.enums;

import lombok.Getter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.Set;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 22:39
 */

@Getter
public enum Role {

    SUPER_ADMIN("SUPER_ADMIN", Set.of()),
    ADMIN("ADMIN", Set.of()),
    MANAGER("Ish boshqaruvchi", Set.of()),
//    ACCOUNTANT("Bugalter", Set.of()),
    WORKER("Ishchi", Set.of()),
    USER("Oddiy foydalanuvchi", Set.of());

    private final String uzbekLabel;
    private String description;
    private final Set<Permission> permissions;

    Role(String uzbekLabel, Set<Permission> permissions) {
        this.uzbekLabel = uzbekLabel;
        this.permissions = permissions;
    }

    Role(String uzbekLabel, Set<Permission> permissions, String description) {
        this.uzbekLabel = uzbekLabel;
        this.permissions = permissions;
        this.description = description;
    }

    public List<SimpleGrantedAuthority> getAuthorities() {
        var authorities = getPermissions()
                .stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getAccess()))
                .toList();
        return authorities;
    }

}
