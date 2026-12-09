package com.sreenivas.authz.internal.common;

public enum PermissionEffect {
    Allow("allow"),
    Deny("deny");

    private final String displayName;

    PermissionEffect(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
