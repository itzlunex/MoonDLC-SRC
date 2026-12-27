package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Protect", category = ModuleCategory.PLAYER, desc = "Protect mode for hiding identity")
public class ProtectModule extends ModuleBase {
    private final TextSetting customName = new TextSetting(this, "Custom Name", "Custom Name").withText("Protected");
    private final BooleanSetting hideName = new BooleanSetting(this, "Hide Name").defaultValue(true);
    private final BooleanSetting hideFriends = new BooleanSetting(this, "Hide friends", this::isHideName).defaultValue(true);
    private final BooleanSetting noFunTime = new BooleanSetting(this, "No Fun Time").defaultValue(true);
    private final ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
    private final AtomicInteger counter = new AtomicInteger(1);
    private static ProtectModule instance;
    private static final int id_1092 = 1178352845;
    private static final int id_1093 = -677695571;

    public ProtectModule() {
        instance = this;
    }

    public static ProtectModule getInstance() {
        return instance;
    }

    public BooleanSetting getHideName() {
        return this.hideName;
    }

    private boolean isHideName() {
        return this.hideName.isEnabled();
    }

    public BooleanSetting getNoFunTime() {
        return this.noFunTime;
    }

    public String protectFriendName(String name) {
        return this.isEnabled() && this.hideName.isEnabled() && this.hideFriends.isEnabled() && Moondlc.getInstance().getFriendManager().isFriend(name) ? this.getAlias(name) : name;
    }

    public BooleanSetting getHideFriends() {
        return this.hideFriends;
    }

    public String id_1105(String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (text != null && !text.isBlank()) {
            FriendManager friendManager = Moondlc.getInstance().getFriendManager();

            for (String text2 : friendManager.unmodifiableList()) {
                if (text2.equalsIgnoreCase(text)) {
                    return text2;
                }
            }

            if (this.isEnabled() && this.hideName.isEnabled() && this.hideFriends.isEnabled()) {
                for (String text2 : friendManager.unmodifiableList()) {
                    Integer map = (Integer)this.map.get(text2.toLowerCase());
                    if (map != null && ("Friend " + map).equalsIgnoreCase(text)) {
                        return text2;
                    }
                }

                for (String name : friendManager.unmodifiableList()) {
                    if (this.getAlias(name).equalsIgnoreCase(text)) {
                        return name;
                    }
                }

                return text;
            } else {
                return text;
            }
        } else {
            return text;
        }
    }

    public String Cls_557() {
        return this.isEnabled() && this.hideName.isEnabled() ? this.customName.getText() : mc.getSession().getUsername();
    }

    public String getAlias(String name) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            int var2 = this.map.computeIfAbsent(name.toLowerCase(), this::getAndIncrement);
            return "Friend " + var2;
        }
    }

    private Integer getAndIncrement(String text) {
        return this.counter.getAndIncrement();
    }
}
