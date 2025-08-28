package com.mpt.journal.model;

import org.springframework.security.core.GrantedAuthority;

public enum roleEnum implements GrantedAuthority {
    ADMIN,
    USER,
    MECHANIC;

    @Override
    public String getAuthority() {
        return name();
    }
}