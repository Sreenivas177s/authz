package com.sreenivas.authz.internal.operation;

final class Edit implements Operation {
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
