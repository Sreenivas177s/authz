package com.sreenivas.authz.internal.operation;

class Read implements Operation {
    /// @return
    @Override
    public String getName() {
        return "Read";
    }

    /// @return
    @Override
    public boolean isReadOnly() {
        return true;
    }

    /// @return
    @Override
    public boolean isPrivileged() {
        return false;
    }
}
