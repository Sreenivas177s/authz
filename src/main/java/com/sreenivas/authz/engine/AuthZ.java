package com.sreenivas.authz.engine;

import com.sreenivas.authz.internal.operation.OperationSingletonFactory;

public class AuthZ {
    public static void initialize(){
        OperationSingletonFactory.initialize();
    }
}
