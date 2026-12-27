package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Protect", category = ModuleCategory.id_2774, desc = "Protect mode for hiding identity")
public class ProtectModule extends ModuleBase {
    private final Cls_682 Cls_202 = new Cls_682(this, "Custom Name", "Custom Name").id_1085("Protected");
    private final Cls_214 InventoryMoveModule = new Cls_214(this, "Hide Name").id_0305(true);
    private final Cls_214 id_1086 = new Cls_214(this, "Hide friends", this::id_1087).id_0305(true);
    private final Cls_214 id_1088 = new Cls_214(this, "SpeedModule Fun Time").id_0305(true);
    private final ConcurrentHashMap<String, Integer> id_1089 = new ConcurrentHashMap<>();
    private final AtomicInteger id_1090 = new AtomicInteger(1);
    private static ProtectModule id_1091;
    private static final int id_1092 = 1178352845;
    private static final int id_1093 = -677695571;

    public ProtectModule() {
        id_1091 = this;
    }

    public static ProtectModule id_1095() {
        return id_1091;
    }

    public Cls_214 id_1098() {
        return this.InventoryMoveModule;
    }

    private boolean id_1087() {
        return this.InventoryMoveModule.id_0179();
    }

    public Cls_214 id_1099() {
        return this.id_1088;
    }

    public String id_1100(String var1) {
        return this.id_0007() && this.InventoryMoveModule.id_0179() && this.id_1086.id_0179() && Moondlc.getInstance().getFriendManager().id_0177(var1) ? this.id_1110(var1) : var1;
    }

    public Cls_214 id_1102() {
        return this.id_1086;
    }

    public String id_1105(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1 != null && !var1.isBlank()) {
            Cls_769 var2 = Moondlc.getInstance().getFriendManager();

            for (String var4 : var2.id_1107()) {
                if (var4.equalsIgnoreCase(var1)) {
                    return var4;
                }
            }

            if (this.id_0007() && this.InventoryMoveModule.id_0179() && this.id_1086.id_0179()) {
                for (String var10 : var2.id_1107()) {
                    Integer var5 = (Integer)this.id_1089.get(var10.toLowerCase());
                    if (var5 != null && ("Friend " + var5).equalsIgnoreCase(var1)) {
                        return var10;
                    }
                }

                for (String var11 : var2.id_1107()) {
                    if (this.id_1110(var11).equalsIgnoreCase(var1)) {
                        return var11;
                    }
                }

                return var1;
            } else {
                return var1;
            }
        } else {
            return var1;
        }
    }

    public String Cls_557() {
        return this.id_0007() && this.InventoryMoveModule.id_0179() ? this.Cls_202.id_1111() : mc.getSession().getUsername();
    }

    public String id_1110(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            int var2 = this.id_1089.computeIfAbsent(var1.toLowerCase(), this::id_1115);
            return "Friend " + var2;
        }
    }

    private Integer id_1115(String var1) {
        return this.id_1090.getAndIncrement();
    }
}
