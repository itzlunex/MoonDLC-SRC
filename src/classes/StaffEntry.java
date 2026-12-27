package us.m0vy.moondlc.m0vyguard;

public final class StaffEntry {
    private final String name;
    private final String rawName;
    private final StaffStatus status;

    public StaffEntry(String name, String rawName, StaffStatus status) {
        this.name = name;
        this.rawName = rawName;
        this.status = status;
    }

    public String name() {
        return this.name;
    }

    public StaffStatus status() {
        return this.status;
    }

    public String rawName() {
        return this.rawName;
    }
}
