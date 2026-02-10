package uz.pdp.masterazimutappdemo.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Profession {
    BOSS("Boshliq"),
    MANAGER("Ish boshqaruvchi"),
    WELDER("Payvandchi"),
    PAINTER("Kraska sepuvchi"),
    COOK("Oshpaz"),
    DRIVER("Haydovchi"),
    GUARD("Qorovul"),
    FABRICATOR("Zagatovkachi"),
    CARPENTER("Yog‘och ustasi"),
    ADMIN("Admin admin");

    private final String UzbLabel;

}
