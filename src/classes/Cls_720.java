package us.m0vy.moondlc.m0vyguard;

public final class Cls_720 {
    public final double id_4590;
    public final boolean id_9573;
    public final boolean Cls_620;
    public final boolean id_4967;
    public final boolean id_3160;
    public final boolean id_5749;
    public final boolean id_9563;
    public final boolean id_9566;
    public final String Cls_639;
    public final double id_9565;

    public Cls_720(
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
        this.id_4590 = searchRange;
        this.id_9573 = targetPlayers;
        this.Cls_620 = targetMobs;
        this.id_4967 = targetAnimals;
        this.id_3160 = targetInvisibles;
        this.id_5749 = targetNaked;
        this.id_9563 = focusTarget;
        this.id_9566 = ignoreWalls;
        this.Cls_639 = sortMode;
        this.id_9565 = maxFov;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_720 that)) return false;
        return java.util.Objects.equals(this.id_4590, that.id_4590) && java.util.Objects.equals(this.id_9573, that.id_9573) && java.util.Objects.equals(this.Cls_620, that.Cls_620) && java.util.Objects.equals(this.id_4967, that.id_4967) && java.util.Objects.equals(this.id_3160, that.id_3160) && java.util.Objects.equals(this.id_5749, that.id_5749) && java.util.Objects.equals(this.id_9563, that.id_9563) && java.util.Objects.equals(this.id_9566, that.id_9566) && java.util.Objects.equals(this.Cls_639, that.Cls_639) && java.util.Objects.equals(this.id_9565, that.id_9565);
    }

    @Override
    public final String toString() {
        return "Cls_720[" + "id_4590=" + this.id_4590 + ", " + "id_9573=" + this.id_9573 + ", " + "Cls_620=" + this.Cls_620 + ", " + "id_4967=" + this.id_4967 + ", " + "id_3160=" + this.id_3160 + ", " + "id_5749=" + this.id_5749 + ", " + "id_9563=" + this.id_9563 + ", " + "id_9566=" + this.id_9566 + ", " + "Cls_639=" + this.Cls_639 + ", " + "id_9565=" + this.id_9565 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4590, this.id_9573, this.Cls_620, this.id_4967, this.id_3160, this.id_5749, this.id_9563, this.id_9566, this.Cls_639, this.id_9565);
    }

    public double searchRange() {
        return this.id_4590;
    }

    public boolean targetNaked() {
        return this.id_5749;
    }

    public boolean targetAnimals() {
        return this.id_4967;
    }

    public boolean targetInvisibles() {
        return this.id_3160;
    }

    public boolean focusTarget() {
        return this.id_9563;
    }

    public boolean targetPlayers() {
        return this.id_9573;
    }

    public boolean ignoreWalls() {
        return this.id_9566;
    }

    public String sortMode() {
        return this.Cls_639;
    }

    public double maxFov() {
        return this.id_9565;
    }

    public boolean targetMobs() {
        return this.Cls_620;
    }
}
