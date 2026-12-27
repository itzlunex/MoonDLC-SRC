package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_243;
import net.minecraft.class_2561;

public class Cls_696 {
    private final Map id_10324 = new HashMap();
    private static final int id_10325 = 814984507;
    private static final int id_10099 = -1582390757;

    public void id_8446(String var1) {
        if (id_5569()) {
            throw null;
        }

        if (this.id_10324.remove(var1) != null) {
            id_2898(
                id_0600(
                    id_9089(
                        id_10327(
                            "꺖灥\u137d㉚핒\uf429霠뙏备磧ᯬ㫛\uddd5id_10328龱뺙䆏挬ɵ╂쑚\ue721蘯ꤌ䠜",
                            id_10329(813774417, 4),
                            -1091302739,
                            id_10330(726297195, 5)
                        ),
                        new Object[]{var1}
                    )
                )
            );
        } else {
            id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("modules.waypoints.not_found", var1)));
        }
    }

    public void id_9073(String var1, int var2, int var3, int var4) {
        class_243 var5 = new class_243(var2, var3, var4);
        if (this.id_10324.containsKey(var1)) {
            id_10331(
                id_7627(
                    Cls_681.id_3153("modules.wayp".concat(id_10327("រ쥭꩹譕汃䵬⸸༗\ue017쇻ꋯ菖", -1192324951, -1741912010, id_3301(-1418168740) ^ 721612545)), var1)
                )
            );
        } else {
            this.id_10324.put(var1, var5);
            id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("modules.waypoints.added", var1, var2, id_1857(var3), var4)));
        }
    }

    public Set<java.util.Map.Entry<String, class_243>> id_2493() {
        return this.id_10324.entrySet();
    }

    private static int id_10330(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10332(String var0, int var1, int var2, int var3) {
        return id_10327(var0, var1, var2, var3);
    }

    private static int id_3301(int var0) {
        return Integer.reverse(var0);
    }

    private static class_2561 id_0600(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String[] hp1n8b2qpu(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_2898(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    public void id_6664() {
        this.id_10324.clear();
        id_0847.id_0848(Cls_228(Cls_681.id_1398("modules.waypoints.cleared")));
    }

    private static void id_10331(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    public boolean id_1044(String var1) {
        return this.id_10324.containsKey(var1);
    }

    private static Integer id_1857(int var0) {
        return var0;
    }

    private static boolean id_5569() {
        return Cls_834.id_0025();
    }

    private static int id_10329(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_9089(String var0, Object[] var1) {
        return Cls_681.id_3153(var0, var1);
    }

    private static class_2561 Cls_228(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String[] id_10326(String var0) {
        return var0.split("\u0004\u000e", -1);
    }

    private static class_2561 id_7627(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_10333(String var0, int var1, int var2, int var3) {
        return id_10327(var0, var1, var2, var3);
    }

    private static String id_10327(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -303222994 ^ var2 ^ var5 * 401731055 ^ id_10325, 4) ^ id_10099);
        }

        return new String(var4);
    }
}
