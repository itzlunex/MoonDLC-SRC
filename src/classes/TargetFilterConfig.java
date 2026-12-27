package us.m0vy.moondlc.m0vyguard;

public final class TargetFilterConfig {
    public final double searchRange;
    public final boolean targetPlayers;
    public final boolean targetMobs;
    public final boolean targetAnimals;
    public final boolean targetInvisibles;
    public final boolean targetNaked;
    public final boolean focusTarget;
    public final boolean ignoreWalls;
    public final String sortMode;
    public final double maxFov;

    public TargetFilterConfig(
        double searchRange,
        boolean targetPlayers,
        boolean targetMobs,
        boolean targetAnimals,
        boolean targetInvisibles,
        boolean targetNaked,
        boolean focusTarget,
        boolean ignoreWalls,
        String sortMode,
        double maxFov
    ) {
        this.searchRange = searchRange;
        this.targetPlayers = targetPlayers;
        this.targetMobs = targetMobs;
        this.targetAnimals = targetAnimals;
        this.targetInvisibles = targetInvisibles;
        this.targetNaked = targetNaked;
        this.focusTarget = focusTarget;
        this.ignoreWalls = ignoreWalls;
        this.sortMode = sortMode;
        this.maxFov = maxFov;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof TargetFilterConfig that)) return false;
        return java.util.Objects.equals(this.searchRange, that.searchRange) && java.util.Objects.equals(this.targetPlayers, that.targetPlayers) && java.util.Objects.equals(this.targetMobs, that.targetMobs) && java.util.Objects.equals(this.targetAnimals, that.targetAnimals) && java.util.Objects.equals(this.targetInvisibles, that.targetInvisibles) && java.util.Objects.equals(this.targetNaked, that.targetNaked) && java.util.Objects.equals(this.focusTarget, that.focusTarget) && java.util.Objects.equals(this.ignoreWalls, that.ignoreWalls) && java.util.Objects.equals(this.sortMode, that.sortMode) && java.util.Objects.equals(this.maxFov, that.maxFov);
    }

    @Override
    public final String toString() {
        return "TargetFilterConfig[searchRange=" + this.searchRange + ", " + "targetPlayers=" + this.targetPlayers + ", " + "targetMobs=" + this.targetMobs + ", " + "targetAnimals=" + this.targetAnimals + ", " + "targetInvisibles=" + this.targetInvisibles + ", " + "targetNaked=" + this.targetNaked + ", " + "focusTarget=" + this.focusTarget + ", " + "ignoreWalls=" + this.ignoreWalls + ", " + "sortMode=" + this.sortMode + ", " + "maxFov=" + this.maxFov + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.searchRange, this.targetPlayers, this.targetMobs, this.targetAnimals, this.targetInvisibles, this.targetNaked, this.focusTarget, this.ignoreWalls, this.sortMode, this.maxFov);
    }

    public double searchRange() {
        return this.searchRange;
    }

    public boolean targetNaked() {
        return this.targetNaked;
    }

    public boolean targetAnimals() {
        return this.targetAnimals;
    }

    public boolean targetInvisibles() {
        return this.targetInvisibles;
    }

    public boolean focusTarget() {
        return this.focusTarget;
    }

    public boolean targetPlayers() {
        return this.targetPlayers;
    }

    public boolean ignoreWalls() {
        return this.ignoreWalls;
    }

    public String sortMode() {
        return this.sortMode;
    }

    public double maxFov() {
        return this.maxFov;
    }

    public boolean targetMobs() {
        return this.targetMobs;
    }
}
