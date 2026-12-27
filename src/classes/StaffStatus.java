package us.m0vy.moondlc.m0vyguard;

public enum StaffStatus {
    ONLINE("Online"),
    NEAR("Near"),
    GM3("Gm3"),
    VANISH("Vanish"),
    OFFLINE("Offline");

    private final String text;
    private static final StaffStatus[] VALUES = $values();

    StaffStatus(String text) {
        this.text = text;
    }

    private static StaffStatus[] $values() {
        return new StaffStatus[]{ONLINE, NEAR, GM3, VANISH, OFFLINE};
    }

    public String getLabel() {
        return this.text;
    }
}
