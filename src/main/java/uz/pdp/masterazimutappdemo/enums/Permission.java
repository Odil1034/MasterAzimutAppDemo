package uz.pdp.masterazimutappdemo.enums;

import lombok.Getter;

public enum Permission {

    // ===== COMMON / USER =====
    VIEW_OWN_PROFILE("VIEW_OWN_PROFILE", "View own profile"),
    UPDATE_OWN_PROFILE("UPDATE_OWN_PROFILE", "Update own profile"),

    VIEW_OWN_WORKS("VIEW_OWN_WORKS", "View own completed works"),
    ADD_OWN_WORK("ADD_OWN_WORK", "Add own completed work"),

    // ===== WORK MANAGEMENT =====
    VIEW_WORK_TYPES("VIEW_WORK_TYPES", "View available work types"),
    VIEW_WORK_PRICES("VIEW_WORK_PRICES", "View work prices"),

    // ===== MANAGER =====
    MANAGE_WORK_TYPES("MANAGE_WORK_TYPES", "Create, update, delete work types"),
    MANAGE_WORK_PRICES("MANAGE_WORK_PRICES", "Update work prices"),
    VIEW_ALL_WORKS("VIEW_ALL_WORKS", "View all workers completed works"),
    VIEW_DAILY_REPORTS("VIEW_DAILY_REPORTS", "View daily reports"),
    VIEW_SUMMARY_REPORTS("VIEW_SUMMARY_REPORTS", "View total summary reports"),

    // ===== BOSS =====
    VIEW_FINANCIAL_REPORTS("VIEW_FINANCIAL_REPORTS", "View financial reports"),
    APPROVE_PAYMENTS("APPROVE_PAYMENTS", "Approve salary payments"),
    VIEW_ALL_EMPLOYEES("VIEW_ALL_EMPLOYEES", "View all employees"),

    // ===== EMPLOYEE MANAGEMENT =====
    ADD_EMPLOYEE("ADD_EMPLOYEE", "Add new employee"),
    UPDATE_EMPLOYEE("UPDATE_EMPLOYEE", "Update employee data"),
    DELETE_EMPLOYEE("DELETE_EMPLOYEE", "Delete employee"),

    // ===== CUSTOMER =====
    VIEW_PRODUCTS("VIEW_PRODUCTS", "View products"),
    CREATE_ORDER("CREATE_ORDER", "Create order"),
    VIEW_OWN_ORDERS("VIEW_OWN_ORDERS", "View own orders"),

    // ===== SYSTEM / ADMIN =====
    MANAGE_USERS("MANAGE_USERS", "Manage system users"),
    MANAGE_ROLES("MANAGE_ROLES", "Manage roles"),
    ASSIGN_ROLES("ASSIGN_ROLES", "Assign roles to users"),
    SYSTEM_CONFIGURATION("SYSTEM_CONFIGURATION", "Configure system settings"),

    // ===== SUPER ADMIN =====
    FULL_ACCESS("FULL_ACCESS", "Full system access");

    private final String access;
    private final String description;

    Permission(String access, String description) {
        this.access = access;
        this.description = description;
    }

    public String getAccess() {
        return access;
    }

    public String getDescription() {
        return description;
    }
}
