package com.sreenivas.authz.internal.operation;

public interface Operation {
    String getName();
    boolean isReadOnly();
    boolean isPrivileged();
}
