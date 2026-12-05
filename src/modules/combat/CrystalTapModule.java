package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import net.minecraft.class_3966;

@ModuleInfo(name = "Crystal Tap", category = ModuleCategory.id_2772, desc = "Automatically places and detonates crystals under your crosshair")
public class CrystalTapModule extends ModuleBase {
    private static CrystalTapModule id_2751;
    public final Cls_214 id_3681 = new Cls_214(this, "Auto Plac".concat("e Crystal")).id_0305(true);
    public final Cls_366 id_8278 = new Cls_366(this, "Place Delay").id_0154(0.0F).id_0155(Float.intBitsToFloat(Integer.reverse(-1111772623) ^ -856826435)).id_0156(1.0F).id_0157(0.0F);
    public final Cls_366 id_8279 = new Cls_366(this, "Attack ".concat("Delay"))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(219945511 ^ 1293687462, 23)))
        .id_0156(1.0F)
        .id_0157(0.0F);
    private int id_2926;
    private int Cls_385;
    private final Cls_255<Cls_024> id_8280 = this::id_8281;
    private static final int id_7180 = -2120891609;
    private static final int id_4522 = 245565919;
    private static final int id_8282 = 494248182;
    private static final int id_5866 = -885394963;
    private static final int brtwzes3ri4iw = 1245230344;
    private static final int lyt4mo9ioxmuu = 1883716509;



    @Override
    public void nt() {
        int var1 = -1437922583;
        var1 = Integer.rotateLeft(var1 * -928088795, 27) ^ 158196011;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -2013024365;
        if ((var2 ^ var1) != -2013024365) {
            int var10000 = (575186298 ^ var1) - 1283990311;
        }

        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    @Override
    public void nc() {
        int var1 = 1693145075;
        var1 = Integer.rotateLeft(var1 * -474446189, 20) ^ -2012161006;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 288796316;
        if ((var2 ^ var1) != 288796316) {
            int var10000 = (1977481583 ^ var1) - 1271083585;
        }

        this.id_2926 = 0;
        this.Cls_385 = 0;
    }

    private static String[] vtpm20vpj6qvr5(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static CallSite id_8283(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1373369232;
            var15 = Integer.rotateLeft(var15 * -1797505573, 11) ^ -335876711;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1693858418;
            if ((var16 ^ var15) != -1693858418) {
                int var10000 = (-892193250 ^ var15) + 854444626;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8282 ^ var1.hashCode() ^ var5 + id_5866 + var8 * -605828841) + id_8282) ^ id_5866);
            }

            String[] var9 = id_8284(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_8281(Cls_024 var1) {
        int var2 = -381121352;
        var2 = Integer.rotateLeft(var2 * -1338819209, 17) ^ -37413952;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 24);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1686246442;
        if ((var3 ^ var2) != 1686246442) {
            int var10000 = (-1916102510 ^ var2) + -1261992977;
        }

        this.id_8285();
    }

    private static CallSite wakywz5v1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ brtwzes3ri4iw ^ var1.hashCode() ^ var5 + lyt4mo9ioxmuu + var8 * 553395531) + brtwzes3ri4iw)
                        ^ lyt4mo9ioxmuu
                );
            }

            String[] var9 = vtpm20vpj6qvr5(new String(var7));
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

    private static String[] id_8284(String var0) {
        int var1 = -451399914;
        var1 = Integer.rotateLeft(var1 * 1307241913, 18) ^ -851563608;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 941845618;
        if ((var2 ^ var1) != 941845618) {
            int var10000 = (-583318684 ^ var1) + -1698782198;
        }

        return var0.split("\u0006\u000e", -1);
    }

    public static CrystalTapModule id_8286() {
        int var0 = id_8287.id_5328(13715664);
        int var1 = var0 ^ -1904340465;
        if ((var1 ^ var0) != -1904340465) {
            int var10000 = (Integer.rotateRight(-1901110561 ^ var0, 4) - 1268359228) * -1901110561;
        }

        return id_2751;
    }

    private static String id_8288(String var0, int var1, int var2, int var3) {
        int var6 = -889227289;
        var6 = Integer.rotateLeft(var6 * 2046546499, 8) ^ -1548660369;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 5);
        int var7 = var6 ^ -853796762;
        if ((var7 ^ var6) != -853796762) {
            int var10000 = (132345729 ^ var6) + -195166289;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1175892770) + id_7180 ^ Integer.reverse(var2 + var5 * -1248726917), 18) - id_4522);
        }

        return new String(var4);
    }

    private void id_8289() {
        if (mc.field_1765 instanceof class_3965 var1) {
            if (mc.field_1687.method_8320(var1.method_17777()).method_26204() != class_2246.field_10540) {
                this.Cls_385 = 0;
            } else {
                for (class_1297 var3 : mc.field_1687.method_18112()) {
                    if (var3 instanceof class_1511 var4 && var4.method_24515().method_10074().equals(var1.method_17777())) {
                        this.Cls_385 = 0;
                        return;
                    }
                }

                if (mc.field_1724.method_6047().method_7909() != class_1802.field_8301) {
                    this.Cls_385 = 0;
                } else {
                    class_2350 var6 = var1.method_17780();
                    class_3965 var7 = new class_3965(var1.method_17784(), var6, var1.method_17777(), true);
                    if (this.Cls_385 >= this.id_8278.id_1840()) {
                        mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, var7);
                        mc.field_1724.method_6104(class_1268.field_5808);
                        this.Cls_385 = 0;
                    } else {
                        this.Cls_385++;
                    }
                }
            }
        } else {
            this.Cls_385 = 0;
        }
    }

    private void id_8285() {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            if (this.id_3681.id_0179()) {
                this.id_8289();
            }

            if (mc.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1511 var2) {
                if (var2.method_31481() || !var2.method_5805()) {
                    return;
                }

                if (this.id_2926 >= this.id_8279.id_1840()) {
                    mc.field_1761.method_2918(mc.field_1724, var2);
                    mc.field_1724.method_6104(class_1268.field_5808);
                    this.id_2926 = 0;
                    return;
                }

                this.id_2926++;
            } else {
                this.id_2926 = 0;
            }
        }
    }
}
