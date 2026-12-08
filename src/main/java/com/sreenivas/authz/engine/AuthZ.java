package com.sreenivas.authz.engine;

import com.sreenivas.authz.model.action.ActionSingletonManager;

public class AuthZ {
    public static void initialize(){
        ActionSingletonManager.initialize();
    }
}
