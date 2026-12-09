package com.sreenivas.authz.internal.rule;

import com.sreenivas.authz.internal.common.PersistableEntity;
import com.sreenivas.authz.internal.model.User;
import com.sreenivas.authz.internal.operation.Operation;
import com.sreenivas.authz.internal.common.PermissionEffect;
import com.sreenivas.authz.internal.model.Resource;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Rule extends PersistableEntity {
    private final UUID id;
    private final Resource resource;
    private final Operation operation;
    private final PermissionEffect effect;

    public Rule(Resource resource, Operation operation, PermissionEffect effect, User user) {
        super(Instant.now(), user);
        Objects.requireNonNull(resource, "Resource is null");
        Objects.requireNonNull(operation, "Action is null");

        this.id = UUID.randomUUID();
        this.operation = operation;
        this.resource = resource;
        this.effect = effect!=null ? effect : PermissionEffect.Allow;
    }

    public UUID getId() {
        return id;
    }

    public Resource getResource() {
        return resource;
    }

    public Operation getAction() {
        return operation;
    }

    public PermissionEffect getEffect() {
        return effect;
    }

    @Override
    public String toString() {
        return String.format("%s:%s=%s",resource.getName(), operation.getName(), effect.getDisplayName());
    }
}
