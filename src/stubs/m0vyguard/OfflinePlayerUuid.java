package us.m0vy.moondlc.m0vyguard;

import java.util.UUID;

public final class OfflinePlayerUuid {
    private OfflinePlayerUuid() {}

    public static UUID nameUUIDFromBytes(String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes());
    }
}
