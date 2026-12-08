package com.sreenivas.authz.model.action;

final class Create implements Action{
    /// @return
    @Override
    public String getName() {
        return "Create";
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
