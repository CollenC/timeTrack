package com.collen.timeTrack.entities;

import org.springframework.security.core.GrantedAuthority;

public enum ROLE implements GrantedAuthority {
    ADMIN,
    USER,
    APP;

    @Override
    public String getAuthority() {
        return "";
    }
}
