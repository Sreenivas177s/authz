package com.sreenivas.authz.model.action;

final class Delete implements Action {
    /// @return
    @Override
    public String getName() {
        return "Delete";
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
