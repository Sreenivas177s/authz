package com.sreenivas.authz.model.action;

public interface Action {
    String getName();
    boolean isReadOnly();
    boolean isPrivileged();
}
