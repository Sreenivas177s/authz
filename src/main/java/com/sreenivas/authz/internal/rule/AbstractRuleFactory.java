package com.sreenivas.authz.internal.rule;

import com.sreenivas.authz.internal.model.User;
import com.sreenivas.authz.internal.operation.Operation;
import com.sreenivas.authz.internal.common.PermissionEffect;
import com.sreenivas.authz.internal.model.Resource;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public abstract class AbstractRuleFactory<T extends Rule> {
    private static final ConcurrentHashMap<String, AbstractRuleFactory<?>> factoryRegistry = new ConcurrentHashMap<>();

    public abstract T createRule(Resource resource, Operation operation, PermissionEffect effect, User creator, RuleContext ruleContext);

    public static void register(String name,AbstractRuleFactory<?> factoryObj) {
        Objects.requireNonNull(name, "Factory name cannot be null");
        Objects.requireNonNull(factoryObj, "Factory instance cannot be null");
        factoryRegistry.putIfAbsent(name, factoryObj);
    }

    public static <T extends Rule> T create(String name, Resource resource, Operation operation, PermissionEffect effect, RuleContext context, User creator){
        Objects.requireNonNull(name, "Rule name cannot be null");
        AbstractRuleFactory<T> factory = (AbstractRuleFactory<T>) factoryRegistry.get(name);
        if (factory == null) {
            throw new IllegalArgumentException("No rule factory registered for: " + name);
        }
        RuleContext safeContext = (context != null) ? context : RuleContext.empty();
        return factory.createRule(resource, operation, effect, creator, safeContext);
    }
}
