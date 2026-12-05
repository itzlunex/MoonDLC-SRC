package us.m0vy.moondlc.m0vyguard;

import java.util.UUID;

public final class id_7851 {
    public UUID uuidByName(String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes());
    }
}
