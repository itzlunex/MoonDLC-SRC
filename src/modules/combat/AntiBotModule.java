package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_7828;
import net.minecraft.class_1297.class_5529;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Anti Bot", category = ModuleCategory.id_2772, desc = "Detects fake combat bots")
public class AntiBotModule extends ModuleBase {
    public static CopyOnWriteArrayList<class_1657> id_5397 = new CopyOnWriteArrayList<>();
    private static Set<UUID> id_5398 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Map<UUID, Integer> id_5399 = new HashMap<>();
    private final Cls_214 id_5400 = new Cls_214(this, "Remove From World").id_0305(false);
    private final Cls_366 id_5401 = new Cls_366(this, "Confirm Ticks").id_0154(1.0F).id_0155(10.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_214 id_5402 = new Cls_214(this, "Armor Check").id_0305(true);
    private final Cls_255<Cls_261> id_5403 = this::id_5404;
    private final Cls_255<Cls_024> id_5405 = this::id_4729;
    private static final int id_5406 = -1787021017;
    private static final int id_5407 = -24447795;

    @Override
    public void nc() {
        this.id_2615();
    }

    private static boolean id_5409(class_1657 var0) {
        return var0.method_5805();
    }

    private void id_4729(Cls_024 var1) {
        if (mc.field_1724 != null) {
            if (mc.field_1687 != null) {
                this.id_5410();
                this.id_5293();
                return;
            }
        }

        this.id_2615();
    }

    public void id_2615() {
        this.id_5399.clear();
        id_5398.clear();
        id_5397.clear();
    }

    private static UUID id_5411(class_1657 var0) {
        return var0.method_5667();
    }

    public static boolean id_5412(class_1309 var0) {
        return var0 instanceof class_1657 var1 && id_3137(var1);
    }

    private boolean id_1569(class_1657 var1) {
        if (var1 != null && var1 != mc.field_1724 && id_5409(var1) && !var1.method_7325()) {
            String var2 = var1.method_5477().getString();
            if (var2.contains("NPC") || id_5413(var2, "[ZNPC]") || id_5414(id_5415(Moondlc.getInstance()), var2)) {
                return false;
            }

            if (!id_5416(this.id_5402)) {
                return false;
            }

            class_1799 var3 = var1.method_31548().method_7372(0);
            class_1799 var4 = id_5417(var1.method_31548(), 1);
            class_1799 var5 = id_5418(var1.method_31548(), 2);
            class_1799 var6 = id_5419(id_2338(var1), 3);
            boolean var7 = !var3.method_7960() && !id_5420(var4) && !var5.method_7960() && !var6.method_7960();
            boolean var8 = id_5421(var3) && id_5422(var4) && var5.method_7923() && var6.method_7923();
            boolean var9 = id_5423(this, var3) && this.id_5424(var4) && this.id_5424(var5) && this.id_5424(var6);
            boolean var10 = var1.method_6079().method_7960();
            boolean var11 = !var1.method_6047().method_7960();
            boolean var12 = !id_5425(var3) && !var4.method_7986() && !var5.method_7986() && !id_5426(var6);
            boolean var13 = var1.method_7344().method_7586() == (20);
            return var7 && var8 && var9 && var10 && var11 && var12 && var13;
        } else {
            return false;
        }
    }

    private void id_5293() {
        id_5397.removeIf(AntiBotModule::id_5427);

        for (UUID var2 : id_5398) {
            class_1657 var3 = mc.field_1687.method_18470(var2);
            if (var3 != null && !id_5397.contains(var3)) {
                id_5397.add(var3);
            }
        }
    }

    private static boolean id_5428(Set var0, UUID var1) {
        return !var0.contains(var1);
    }

    private void id_5404(Cls_261 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_1704() instanceof class_7828 var2) {
            var2.comp_1105().forEach(this::id_4934);
        }
    }

    private void id_5410() {
        HashSet<UUID> var1 = new HashSet<>();

        for (class_1657 var3 : mc.field_1687.method_18456()) {
            if (var3 != null && var3 != mc.field_1724) {
                UUID var4 = id_5411(var3);
                var1.add(var4);
                if (id_5429(this, var3)) {
                    int var5 = this.id_5399.merge(var4, 1, Integer::sum);
                    if (var5 >= this.id_5401.id_0175()) {
                        id_5398.add(var4);
                        if (this.id_5400.id_0179()) {
                            var3.method_31745(class_5529.field_26999);
                            var3.method_36209();
                        }
                    }
                } else {
                    this.id_5399.remove(var4);
                    id_5398.remove(var4);
                }
            }
        }

        this.id_5399.keySet().removeIf(varU -> id_5430(var1, varU));
        id_5398.removeIf(varU -> id_5428(var1, varU));
    }

    private static boolean id_5427(class_1657 var0) {
        return mc.field_1687.method_18470(var0.method_5667()) == null || !id_5398.contains(var0.method_5667());
    }

    private static boolean id_5430(Set var0, UUID var1) {
        return !var0.contains(var1);
    }

    private boolean id_5424(class_1799 var1) {
        if (!Cls_834.id_0021()) {
            id_5432();
        }

        return var1.method_31574(class_1802.field_8370)
            || var1.method_31574(class_1802.field_8570)
            || var1.method_31574(class_1802.field_8577)
            || var1.method_31574(class_1802.field_8267)
            || var1.method_31574(class_1802.field_8660)
            || id_5433(var1, class_1802.field_8396)
            || var1.method_31574(class_1802.field_8523)
            || var1.method_31574(class_1802.field_8743);
    }

    private static boolean id_5434(UUID var0, class_1657 var1) {
        return var1.method_5667().equals(var0);
    }

    private void id_4934(UUID var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_5399.remove(var1);
        id_5398.remove(var1);
        id_5397.removeIf(varP -> id_5434(var1, varP));
    }

    public static boolean id_5435(UUID var0) {
        return id_5398.contains(var0);
    }

    private static boolean id_5429(AntiBotModule var0, class_1657 var1) {
        return var0.id_1569(var1);
    }

    private static boolean id_5413(String var0, String var1) {
        return var0.startsWith(var1);
    }

    private static Cls_769 id_5415(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static boolean id_5414(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_5416(Cls_214 var0) {
        return var0.id_0179();
    }

    public static boolean id_5436(class_1297 var0) {
        if (id_5437()) {
            throw null;
        } else {
            return var0 instanceof class_1657 var1 && id_5438(var1);
        }
    }

    public static boolean id_5439(int var0) {
        if (!Cls_834.id_0021()) {
            id_5440();
            throw null;
        } else {
            return id_5441().field_1687 == null ? false : class_310.method_1551().field_1687.method_8469(var0) instanceof class_1657 var2 && id_5442(var2);
        }
    }

    private static class_1799 id_5417(class_1661 var0, int var1) {
        return var0.method_7372(var1);
    }

    private static class_1799 id_5418(class_1661 var0, int var1) {
        return var0.method_7372(var1);
    }

    private static class_1661 id_2338(class_1657 var0) {
        return var0.method_31548();
    }

    private static String id_5443(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -374031216) + var5 ^ id_5406, 8) ^ var2 + id_5407);
        }

        return new String(var4);
    }

    public static boolean id_3137(class_1657 var0) {
        return var0 != null && id_5398.contains(var0.method_5667());
    }

    private static boolean id_5437() {
        return Cls_834.id_0025();
    }

    private static boolean id_5422(class_1799 var0) {
        return var0.method_7923();
    }

    private static boolean id_5442(class_1657 var0) {
        return id_3137(var0);
    }

    private static void id_5440() {
        Cls_834.id_0022();
    }

    private static boolean id_5426(class_1799 var0) {
        return var0.method_7986();
    }

    private static void id_5432() {
        Cls_834.id_0022();
    }

    private static class_1799 id_5419(class_1661 var0, int var1) {
        return var0.method_7372(var1);
    }

    private static boolean id_5421(class_1799 var0) {
        return var0.method_7923();
    }

    private static class_310 id_5441() {
        return class_310.method_1551();
    }

    private static boolean id_5438(class_1657 var0) {
        return id_3137(var0);
    }

    private static boolean id_5420(class_1799 var0) {
        return var0.method_7960();
    }

    private static boolean id_5423(AntiBotModule var0, class_1799 var1) {
        return var0.id_5424(var1);
    }

    private static boolean id_5425(class_1799 var0) {
        return var0.method_7986();
    }

    private static boolean id_5433(class_1799 var0, class_1792 var1) {
        return var0.method_31574(var1);
    }
}
