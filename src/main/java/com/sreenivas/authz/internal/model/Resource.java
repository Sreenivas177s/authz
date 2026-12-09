package com.sreenivas.authz.internal.model;

import com.sreenivas.authz.internal.operation.Operation;

import java.util.UUID;
import java.util.stream.Stream;

public interface Resource{
    UUID getId();
    String getName();
    Stream<Operation> getOperations();
}
