package com.br.mercado.rocha.familia.enums;

public enum RoleUsers {
    ADMIN("ADMIN"),
    USER("USER");
    private final String roleName;

    RoleUsers(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleName() {
        return roleName;
    }
}
