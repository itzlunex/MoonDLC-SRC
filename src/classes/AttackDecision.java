package us.m0vy.moondlc.m0vyguard;

public enum AttackDecision {
    ALWAYS,
    SMART,
    CRITICALS_ONLY;

    private static final AttackDecision[] VALUES = $values();

    private static AttackDecision[] $values() {
        return new AttackDecision[]{ALWAYS, SMART, CRITICALS_ONLY};
    }
}
