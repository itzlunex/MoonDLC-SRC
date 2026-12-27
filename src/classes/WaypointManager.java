package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;

public class WaypointManager {
    private final Map map = new HashMap();
    private static final int id_10325 = 814984507;
    private static final int id_10099 = -1582390757;

    public void removeWaypoint(String arguments2) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.map.remove(arguments2) != null) {
            ChatUtil.sendMessage(Text.of(Localization.id_3153("modules.waypoints.deleted", new Object[]{arguments2})));
        } else {
            ChatUtil.sendMessage(Text.of(Localization.id_3153("modules.waypoints.not_found", arguments2)));
        }
    }

    public void addWaypoint(String arguments2, int x, int y, int z) {
        Vec3d position = new Vec3d(x, y, z);
        if (this.map.containsKey(arguments2)) {
            ChatUtil.addMessage(Text.of(Localization.id_3153("modules.waypoints.exists", arguments2)));
        } else {
            this.map.put(arguments2, position);
            ChatUtil.sendMessage(Text.of(Localization.id_3153("modules.waypoints.added", arguments2, x, (Integer)y, z)));
        }
    }

    public Set<java.util.Map.Entry<String, Vec3d>> getEntries() {
        return this.map.entrySet();
    }

    public void clearWaypoints() {
        this.map.clear();
        ChatUtil.sendMessage(Text.of(Localization.translate("modules.waypoints.cleared")));
    }

    public boolean id_1044(String text) {
        return this.map.containsKey(text);
    }
}
