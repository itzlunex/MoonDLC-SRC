package us.m0vy.moondlc.m0vyguard;

import java.util.UUID;

public final class id_8113 {
    private id_8113() {}

    public static UUID id_10023(String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes());
    }
}
