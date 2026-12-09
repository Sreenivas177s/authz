package com.sreenivas.authz.internal.rule;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;

public class RuleContext {
    private final Map<String, Object> attributes;

    private RuleContext(Map<String, Object> attributes) {
        this.attributes = Map.copyOf(attributes);
    }

    public static RuleContext empty() {
        return new RuleContext(Collections.emptyMap());
    }

    public static RuleContext of(Map<String, Object> attributes) {
        return new RuleContext(attributes);
    }

    // Type-safe getter with clear error messages
    public <V> V getRequired(String key, Class<V> type) {
        Object val = attributes.get(key);
        if (val == null) {
            throw new IllegalArgumentException("Missing required rule parameter: " + key);
        }
        if (!type.isInstance(val)) {
            throw new IllegalArgumentException("Parameter '" + key + "' must be of type " + type.getSimpleName());
        }
        return type.cast(val);
    }

    public <V> Optional<V> getOptional(String key, Class<V> type) {
        Object val = attributes.get(key);
        return type.isInstance(val) ? Optional.of(type.cast(val)) : Optional.empty();
    }
}
