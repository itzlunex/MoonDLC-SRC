package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;

public class Cls_696 {
    private final Map id_10324 = new HashMap();
    private static final int id_10325 = 814984507;
    private static final int id_10099 = -1582390757;

    public void id_8446(String var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_10324.remove(var1) != null) {
            id_0847.id_0848(Text.of(Cls_681.id_3153(id_10327(
                            "꺖灥\u137d㉚핒\uf429霠뙏备磧ᯬ㫛\uddd5id_10328龱뺙䆏挬ɵ╂쑚\ue721蘯ꤌ䠜",
                            Integer.rotateLeft(813774417, 4),
                            -1091302739,
                            Integer.rotateLeft(726297195, 5)
                        ), new Object[]{var1})));
        } else {
            id_0847.id_0848(Text.of(Cls_681.id_3153("modules.waypoints.not_found", var1)));
        }
    }

    public void id_9073(String var1, int var2, int var3, int var4) {
        Vec3d var5 = new Vec3d(var2, var3, var4);
        if (this.id_10324.containsKey(var1)) {
            id_0847.id_0850(Text.of(Cls_681.id_3153("modules.wayp".concat(id_10327("រ쥭꩹譕汃䵬⸸༗\ue017쇻ꋯ菖", -1192324951, -1741912010, Integer.reverse(-1418168740) ^ 721612545)), var1)));
        } else {
            this.id_10324.put(var1, var5);
            id_0847.id_0848(Text.of(Cls_681.id_3153("modules.waypoints.added", var1, var2, (Integer)var3, var4)));
        }
    }

    public Set<java.util.Map.Entry<String, Vec3d>> id_2493() {
        return this.id_10324.entrySet();
    }

    public void id_6664() {
        this.id_10324.clear();
        id_0847.id_0848(Text.of(Cls_681.id_1398("modules.waypoints.cleared")));
    }

    public boolean id_1044(String var1) {
        return this.id_10324.containsKey(var1);
    }

    private static String id_10327(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -303222994 ^ var2 ^ var5 * 401731055 ^ id_10325, 4) ^ id_10099);
        }

        return new String(var4);
    }
}
