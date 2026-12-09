package com.sreenivas.authz.internal.operation;

final class Delete implements Operation {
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
