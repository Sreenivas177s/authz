package com.sreenivas.authz.model.action;

final class Edit implements Action {
    /// @return
    @Override
    public String getName() {
        return "Edit";
    }

    /// @return
    @Override
    public boolean isReadOnly() {
        return false;
    }

    /// @return
    @Override
    public boolean isPrivileged() {
        return false;
    }
}
