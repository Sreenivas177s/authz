package com.sreenivas.authz.internal.operation;

final class Create implements Operation {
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
