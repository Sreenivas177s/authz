package com.sreenivas.authz.internal.common;

import com.sreenivas.authz.internal.model.User;

import java.time.Instant;
import java.util.Objects;

public abstract class PersistableEntity {
    private final Instant createdTime;
    private final User createdBy;
    private Instant lastUpdatedTime;
    private User lastUpdatedBy;
    private int version;

    public PersistableEntity(Instant createdTime, User createdBy) {
        Objects.requireNonNull(createdTime, "created time is null");
        Objects.requireNonNull(createdBy, "created by is null");

        this.createdTime = createdTime;
        this.createdBy = createdBy;
    }

    public Instant getCreatedTime() {
        return createdTime;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public Instant getLastUpdatedTime() {
        return lastUpdatedTime;
    }

    public User getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public int getVersion() {
        return version;
    }

    public void setLastUpdatedTime(Instant time){
        Objects.requireNonNull(time, "last updated time is null");
        lastUpdatedTime = time;
    }

    public void setLastUpdatedBy(User lastUpdatedBy) {
        Objects.requireNonNull(lastUpdatedBy, "lasst updated by is null");
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public void updateVersion() {
        this.version++;
    }
}
