package com.sreenivas.authz.model.action;

import java.util.concurrent.ConcurrentHashMap;

public class ActionSingletonManager {

    private static final ConcurrentHashMap<String, Action> actionRegistry = new ConcurrentHashMap<>();

    public static void register(String actionName, Class<? extends Action> actionClass) throws IllegalArgumentException {
        if(actionRegistry.containsKey(actionName)){
            String message = String.format("Action - %s already registered", actionName);
            throw new IllegalArgumentException(message);
        }
        try {
            actionRegistry.putIfAbsent(actionName, actionClass.getDeclaredConstructor().newInstance());
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public static void initialize() {
        register("create", Create.class);
        register("edit", Edit.class);
        register("read", Read.class);
        register("delete", Delete.class);
    }

    public static Action get(String name){
       return actionRegistry.get(name);
    }
}
