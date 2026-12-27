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

    private static Moondlc id_1094() {
        return Moondlc.getInstance();
    }

    public static ProtectModule id_1095() {
        return id_1091;
    }

    private static boolean Cls_693(ProtectModule var0) {
        return var0.id_0007();
    }

    public Cls_214 id_1098() {
        return this.InventoryMoveModule;
    }

    private static String[] rhp7u180hl7u(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_1087() {
        return this.InventoryMoveModule.id_0179();
    }

    public Cls_214 id_1099() {
        return this.id_1088;
    }

    public String id_1100(String var1) {
        return this.id_0007() && this.InventoryMoveModule.id_0179() && this.id_1086.id_0179() && Moondlc.getInstance().getFriendManager().id_0177(var1) ? id_1101(this, var1) : var1;
    }

    public Cls_214 id_1102() {
        return this.id_1086;
    }

    public String id_1105(String var1) {
        if (!Cls_834.id_0021()) {
            id_1106();
            throw null;
        }

        if (var1 != null && !var1.isBlank()) {
            Cls_769 var2 = id_1094().getFriendManager();

            for (String var4 : var2.id_1107()) {
                if (id_1108(var4, var1)) {
                    return var4;
                }
            }

            if (this.id_0007() && this.InventoryMoveModule.id_0179() && this.id_1086.id_0179()) {
                for (String var10 : var2.id_1107()) {
                    Integer var5 = (Integer)this.id_1089.get(var10.toLowerCase());
                    if (var5 != null && id_1109("Friend " + var5, var1)) {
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
        return Cls_693(this) && this.InventoryMoveModule.id_0179() ? this.Cls_202.id_1111() : id_1112(mc).getUsername();
    }

    public String id_1110(String var1) {
        if (!id_1113()) {
            id_1114();
            throw null;
        } else {
            int var2 = this.id_1089.computeIfAbsent(var1.toLowerCase(), this::id_1115);
            return "Friend " + var2;
        }
    }

    private Integer id_1115(String var1) {
        return this.id_1090.getAndIncrement();
    }

    private static boolean id_1113() {
        return Cls_834.id_0021();
    }

    private static String[] id_1104(String var0) {
        return var0.split("\u0002\u001a", -1);
    }

    private static String id_1101(ProtectModule var0, String var1) {
        return var0.id_1110(var1);
    }

    private static boolean id_1108(String var0, String var1) {
        return var0.equalsIgnoreCase(var1);
    }

    private static Session id_1112(MinecraftClient var0) {
        return var0.getSession();
    }

    private static void id_1114() {
        Cls_834.id_0022();
    }

    private static String id_1116(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -919655796 ^ var2 - var5) + id_1093, 6) ^ id_1092 + var5 * 2074156001);
        }

        return new String(var4);
    }

    private static void id_1106() {
        Cls_834.id_0022();
    }

    private static boolean id_1109(String var0, String var1) {
        return var0.equalsIgnoreCase(var1);
    }
}
