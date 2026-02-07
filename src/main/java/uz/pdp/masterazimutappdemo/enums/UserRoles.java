package uz.pdp.masterazimutappdemo.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 22:39
 */

@Getter
@AllArgsConstructor
public enum UserRoles {

    BOSS("Boshliq"),
    MANAGER("Ish boshqaruvchi"),
    WELDER("Payvandchi"),
    PAINTER("Kraska sepuvchi"),
    COOK("Oshpaz"),
    DRIVER("Haydovchi"),
    GUARD("Qorovul"),
    FABRICATOR("Zagatovkachi"),
    CARPENTER("Yog‘och ustasi"),
    USER("Oddiy foydalanuvchi"),
//    CUSTOMER("Xaridor"),
    SUPER_ADMIN("Super admin");

    private final String uzbekLabel;

}
