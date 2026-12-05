package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_3532;

@ModuleInfo(name = "Dash", category = ModuleCategory.id_2773, desc = "Charges a short timer dash while sneaking")
public final class DashModule extends ModuleBase {
    private static final int id_6758 = 20;
    private static final int id_2067 = 3;
    private static final float id_6759 = 4.5F;
    private static Cls_349 id_1378 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3408 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static volatile float id_3135;
    private int id_6760;
    private int id_6761;
    private int id_3308;
    private int id_0827;
    private int id_6762;
    private final Cls_255<Cls_024> id_6763 = this::id_6764;
    private final Cls_255<Cls_021> id_6765 = this::id_6766;
    private static final int pweod4u01v = 2078005103;
    private static final int q2zbagy2ia5t8 = -887281727;



    @Override
    public void nt() {
        int var1 = -726596687;
        var1 = Integer.rotateLeft(var1 * 1924282773, 5) ^ 815784527;
        int var2 = var1 ^ -346787465;
        if ((var2 ^ var1) != -346787465) {
            int var10000 = (1072001734 ^ var1) - -375960066;
        }

        this.id_6767();
    }

    @Override
    public void nc() {
        int var1 = -865718191;
        var1 = Integer.rotateLeft(var1 * -1781759091, 22) ^ -1753505216;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ -979929730;
        if ((var2 ^ var1) != -979929730) {
            int var10000 = (166806831 ^ var1) + -1931717718;
        }

        this.id_6767();
    }

    private void id_6766(Cls_021 var1) {
        int var2 = -1676686969;
        var2 = Integer.rotateLeft(var2 * 1669197013, 17) ^ 1373947627;
        int var3 = var2 ^ -1268720908;
        if ((var3 ^ var2) != -1268720908) {
            int var10000 = (678368115 ^ var2) + -2131021532;
        }

        this.id_5331(var1);
    }

    private void id_6768() {
        this.id_6761 = this.id_6760;
        this.id_0827 = this.id_3308;
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (mc.field_1724.method_5715()) {
                if (this.id_6760 == 0) {
                    this.id_6762 = 3;
                }

                if (this.id_6760 < 20) {
                    this.id_6760++;
                }
            } else if (this.id_6760 > 0) {
                if (this.id_6760 < 20) {
                    float var1 = 1.0F - this.id_6762 / 3.0F;
                    this.id_3308 = Math.max(1, Math.round(20.0F * var1));
                }

                this.id_6760 = 0;
            }

            boolean var2 = this.id_6762 > 0 && mc.field_1724.method_5715();
            if (this.id_6762 > 0) {
                this.id_6762--;
            }

            if (this.id_3308 > 0) {
                this.id_3308--;
            }

            id_3135 = var2 ? 0.22222222F : (this.id_3308 > 0 ? 4.5F : 1.0F);
        } else {
            this.id_6767();
        }
    }

    private static void id_0728() {
        int var0 = id_5002.id_6769(941172738);
        int var1 = var0 ^ 702788185;
        if ((var1 ^ var0) != 702788185) {
            int var10000 = (Integer.rotateRight(301636187 ^ var0, 5) + 834031680) * 301636187;
        }

        Cls_834.id_0022();
    }

    private void id_5331(Cls_021 var1) {
        if (mc.field_1724 != null && !mc.field_1690.field_1842) {
            float var2 = class_3532.method_15363(var1.Cls_077(), 0.0F, 1.0F);
            float var3 = class_3532.method_48781(var2, this.id_6761, this.id_6760);
            float var4 = class_3532.method_48781(var2, this.id_0827, this.id_3308);
            if (!(var3 <= 0.001F) || !(var4 <= 0.001F)) {
                Cls_721 var5 = var1.id_0821();
                float var6 = 70.0F;
                float var7 = 10.0F;
                float var8 = (mc.method_22683().method_4486() - var6) * 0.5F;
                float var9 = mc.method_22683().method_4502() * 0.25F - var7 * 0.5F;
                float var10 = class_3532.method_15363(var3 / 20.0F, 0.0F, 1.0F);
                float var11 = class_3532.method_15363(var4 / 20.0F, 0.0F, 1.0F);
                var5.drawRect(var8, var9, var6 * var10, var7 * 0.5F, id_1378);
                var5.drawRect(var8, var9 + var7 * 0.5F, var6 * var11, var7 * 0.5F, id_1378);
                var5.drawRect(var8 - 1.0F, var9 - 1.0F, var6 + 2.0F, 1.0F, id_3408);
                var5.drawRect(var8 - 1.0F, var9 + var7, var6 + 2.0F, 1.0F, id_3408);
                var5.drawRect(var8 - 1.0F, var9, 1.0F, var7, id_3408);
                var5.drawRect(var8 + var6, var9, 1.0F, var7, id_3408);
                var5.drawRect(var8, var9 + var7 * 0.5F - 0.5F, var6, 1.0F, id_3408);
            }
        }
    }

    private static boolean id_6770() {
        int var0 = id_5002.id_6769(-673264985);
        int var1 = var0 ^ 1067871894;
        if ((var1 ^ var0) != 1067871894) {
            int var10000 = (Integer.rotateLeft(-394746831 ^ var0, 16) + 720994602) * -394746831;
            var10000 = (int)(3083287942212676431L ^ var0 ^ -1627907116834883515L);
        }

        return Cls_834.id_0021();
    }

    private void id_6767() {
        try {
            int var1 = -827946312;
            var1 = Integer.rotateLeft(var1 * 1998778501, 25) ^ 1065568135;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1630722867;
            if ((var2 ^ var1) != -1630722867) {
                int var10000 = (1349234293 ^ var1) + 458065551;
            }

            if ((568 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!id_6770()) {
            id_0728();
        }

        this.id_6760 = 0;
        this.id_6761 = 0;
        this.id_3308 = 0;
        this.id_0827 = 0;
        this.id_6762 = 0;
        id_3135 = 1.0F;
    }

    private void id_6764(Cls_024 var1) {
        int var2 = -393674042;
        var2 = Integer.rotateLeft(var2 * -1812847411, 9) ^ -18776641;
        int var3 = var2 ^ -1538535132;
        if ((var3 ^ var2) != -1538535132) {
            int var10000 = (1287836642 ^ var2) - 18694503;
        }

        this.id_6768();
    }

    private static CallSite jh1rfdgf6sgm4h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ pweod4u01v ^ var1.hashCode() ^ var5 + q2zbagy2ia5t8 ^ var8 * 646072171 ^ pweod4u01v, 3)
                        ^ q2zbagy2ia5t8
                );
            }

            String[] var9 = ow8y1ehn8kvp(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] ow8y1ehn8kvp(String var0) {
        return var0.split("\u0005\u0015", -1);
    }

    public static float id_6771() {
        int var0 = -1486098412;
        var0 = Integer.rotateLeft(var0 * 644295413, 23) ^ 1797396671;
        int var1 = var0 ^ -1511830775;
        if ((var1 ^ var0) != -1511830775) {
            int var10000 = (42515229 ^ var0) - 502780411;
        }

        return id_3135;
    }
}
