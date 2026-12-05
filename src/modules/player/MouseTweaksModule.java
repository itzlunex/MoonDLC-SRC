package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;

@ModuleInfo(name = "Mouse Tweaks", category = ModuleCategory.id_2774, desc = "Enhances inventory management")
public class MouseTweaksModule extends ModuleBase {
    private static MouseTweaksModule id_0152;
    public final Cls_366 id_0153 = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-770089955 ^ -768018403, 9)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1766429522 ^ 1766437634, 17)))
        .id_0157(0.0F);
    private boolean Cls_701 = false;
    private final Cls_255<Cls_249> id_0158 = this::id_0159;
    private static final int id_0160 = -1347482378;
    private static final int id_0161 = -1300347165;
    private static final int ItemESPModule = -2124961605;
    private static final int id_0162 = 1034616469;
    private static final int r6uthwhs1 = 1634847057;
    private static final int z66wu4bimyqi = -1256933982;

    public MouseTweaksModule() {
        id_0152 = this;
    }



    public static MouseTweaksModule id_0163() {
        int var0 = Cls_158.id_0164(792489720);
        int var1 = var0 ^ -1839222283;
        if ((var1 ^ var0) != -1839222283) {
            int var10000 = Integer.rotateLeft(-1117528307 ^ var0, 10) - -210394674;
            var10000 = (int)(9210267164590009167L ^ var0 ^ 2238433163262644851L);
        }

        return id_0152;
    }

    private static CallSite g0fcnjch3op(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ r6uthwhs1 ^ var1.hashCode() ^ var5 + z66wu4bimyqi + var8 * 646877779) + r6uthwhs1) ^ z66wu4bimyqi
                );
            }

            String[] var9 = smgjslj64ob(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] smgjslj64ob(String var0) {
        return var0.split("\u0007\u0018", -1);
    }

    private void id_0159(Cls_249 var1) {
        int var4 = Cls_158.id_0164(307233333);
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 23);
        int var5 = var4 ^ 930540238;
        if ((var5 ^ var4) != 930540238) {
            int var10000 = (Integer.rotateRight(623307003 ^ var4, 7) + -2079074912) * 623307003;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if ((Cls_119.id_0080(-578858229 - -578858569) || Cls_119.id_0080(735145218 + -735144874))
            && (Cls_119.id_0080(-450682328 + 450682669) || Cls_119.id_0080(-1303011317 + 1303011662))
            && var1.Cls_279() == class_1713.field_7795
            && !this.Cls_701) {
            if (mc.field_1724 == null || mc.field_1724.field_7512 == null || mc.field_1761 == null) {
                return;
            }

            class_1792 var2 = ((class_1735)mc.field_1724.field_7512.field_7761.get(var1.id_0165())).method_7677().method_7909();
            this.Cls_701 = true;

            for (int var3 = 0; var3 < mc.field_1724.field_7512.field_7761.size(); var3++) {
                if (((class_1735)mc.field_1724.field_7512.field_7761.get(var3)).method_7677().method_7909() == var2) {
                    mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, var3, 1, class_1713.field_7795, mc.field_1724);
                }
            }

            this.Cls_701 = false;
        }
    }

    private static String MultiTaskModule(String var0, int var1, int var2, int var3) {
        int var6 = Cls_158.id_0164(-845063397);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ -1236408796;
        if ((var7 ^ var6) != -1236408796) {
            int var10000 = (Integer.rotateRight(2079112511 ^ var6, 18) - 101222876) * 2079112511;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1311702601) + var2 ^ var5 * -243656375) ^ id_0160) + id_0161);
        }

        return new String(var4);
    }

    private static CallSite id_0166(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1024738337;
            var15 = Integer.rotateLeft(var15 * -235784273, 14) ^ 735925963;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 13);
            int var16 = var15 ^ 1779237487;
            if ((var16 ^ var15) != 1779237487) {
                int var10000 = (1461274190 ^ var15) - 863997094;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ ItemESPModule ^ var1.hashCode()) + var5 + id_0162 + var8 ^ ItemESPModule, 27) + id_0162);
            }

            String[] var9 = id_0167(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_0167(String var0) {
        int var1 = -1776226501;
        var1 = Integer.rotateLeft(var1 * -547462091, 13) ^ -1195476489;
        int var2 = var1 ^ -189586309;
        if ((var2 ^ var1) != -189586309) {
            int var10000 = (1653852992 ^ var1) + 2082042994;
        }

        return var0.split("\u0001\u0015", -1);
    }
}
