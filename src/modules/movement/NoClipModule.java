package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2830;

@ModuleInfo(name = "NoClip", category = ModuleCategory.id_2773, desc = "Attempts to phase through blocks and desync position safely")
public class NoClipModule extends ModuleBase {
    private final List<class_2596> id_8163 = new CopyOnWriteArrayList<>();
    private boolean id_9630 = false;
    private boolean id_3414 = false;
    private final Cls_255<Cls_729> id_9817 = this::Cls_316;
    private final Cls_255<Cls_301> id_7827 = NoClipModule::id_0725;
    private final Cls_255<Cls_024> id_8017 = this::id_5186;
    private static final int id_8140 = 478283340;
    private static final int id_8927 = 66521948;
    private static final int a9lsnllqoxim = -533218485;
    private static final int efx4wdi6h2 = 2129995062;



    @Override
    public void nt() {
        int var1 = -299445983;
        var1 = Integer.rotateLeft(var1 * -2057644325, 23) ^ 410789937;
        int var2 = var1 ^ 1265620654;
        if ((var2 ^ var1) != 1265620654) {
            int var10000 = (-1521940593 ^ var1) - -1029067027;
        }

        this.id_8163.clear();
        this.id_9630 = false;
        this.id_3414 = false;
    }

    @Override
    public void nc() {
        int var10 = 1520760010;
        var10 = Integer.rotateLeft(var10 * -2129695217, 19) ^ 566243975;
        var10 = System.identityHashCode(this) ^ var10;
        int var11 = var10 ^ 72883504;
        if ((var11 ^ var10) != 72883504) {
            int var10000 = (1593633274 ^ var10) - 1912346786;
        }

        if (!this.id_3414 && this.id_9630 && mc.field_1724 != null && mc.field_1724.field_3944 != null) {
            double var1 = mc.field_1724.method_23317();
            double var3 = mc.field_1724.method_23318();
            double var5 = mc.field_1724.method_23321();
            float var7 = id_10733(mc.field_1724);
            float var8 = id_10734(mc.field_1724);
            mc.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        var1 - Double.longBitsToDouble(7071038026099968051L ^ 2491290621436217395L),
                        var3,
                        var5 - Double.longBitsToDouble(6183552590945936660L ^ 1541335333638464788L),
                        var7,
                        var8,
                        false,
                        false
                    )
                );
            mc.field_1724.field_3944.method_52787(new class_2830(var1, var3, var5, var7, var8, id_0300(mc.field_1724), false));
        }

        if (mc.field_1724 != null && mc.field_1724.field_3944 != null && !this.id_8163.isEmpty()) {
            boolean var14 = Cls_768.id_4385;

            try {
                Cls_768.id_4385 = true;

                for (class_2596 var15 : this.id_8163) {
                    mc.field_1724.field_3944.method_52787(var15);
                }
            } finally {
                Cls_768.id_4385 = var14;
            }

            this.id_8163.clear();
        }
    }

    private static float id_10733(class_746 var0) {
        int var1 = -1546283382;
        var1 = Integer.rotateLeft(var1 * 1246288657, 27) ^ 913616849;
        int var2 = var1 ^ 170091458;
        if ((var2 ^ var1) != 170091458) {
            int var10000 = (-1443433144 ^ var1) - -1880405754;
        }

        return var0.method_36454();
    }

    private static CallSite id_10735(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -711232055;
            var15 = Integer.rotateLeft(var15 * -1205726695, 19) ^ -332651259;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 4);
            int var16 = var15 ^ 1832740016;
            if ((var16 ^ var15) != 1832740016) {
                int var10000 = (-1197076103 ^ var15) + -71359886;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_8140 ^ var1.hashCode()) + var5 + id_8927 + var8 ^ id_8140, 25) + id_8927);
            }

            String[] var9 = id_10736(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static float id_10734(class_746 var0) {
        int var1 = 1989546922;
        var1 = Integer.rotateLeft(var1 * -233755481, 5) ^ 1740700036;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1304478400;
        if ((var2 ^ var1) != 1304478400) {
            int var10000 = (995545450 ^ var1) - -447659508;
        }

        return var0.method_36455();
    }

    private static String[] id_10736(String var0) {
        int var1 = -433973788;
        var1 = Integer.rotateLeft(var1 * -470044559, 23) ^ -900894082;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 25);
        int var2 = var1 ^ 1434185285;
        if ((var2 ^ var1) != 1434185285) {
            int var10000 = (-1285948511 ^ var1) - 2727420;
        }

        return var0.split("\u0006\u001c", -1);
    }

    private void Cls_316(Cls_729 var1) {
        int var3 = id_3781.id_10737(1649731446);
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 1765043553;
        if ((var4 ^ var3) != 1765043553) {
            int var10000 = (Integer.rotateRight(190876183 ^ var3, 4) - 1695438852) * 190876183;
        }

        if (mc.field_1724 != null) {
            class_2596 var2 = var1.id_2280();
            if (var2 instanceof class_2828) {
                this.id_8163.add(var2);
                var1.id_4322();
            }
        }
    }

    private static boolean id_0300(class_746 var0) {
        int var1 = 2086545347;
        var1 = Integer.rotateLeft(var1 * -1185865743, 26) ^ 1079186357;
        int var2 = var1 ^ -19995996;
        if ((var2 ^ var1) != -19995996) {
            int var10000 = (-2104441497 ^ var1) + -1842452687;
        }

        return var0.method_24828();
    }

    private void id_5186(Cls_024 var1) {
        int var25 = -950961936;
        var25 = Integer.rotateLeft(var25 * 415240057, 13) ^ -2849123;
        var25 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var25, 18);
        int var26 = var25 ^ 1286446358;
        if ((var26 ^ var25) != 1286446358) {
            int var10000 = (-1946360346 ^ var25) - 962189413;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            mc.field_1724.method_18800(mc.field_1724.method_18798().field_1352, 0.0, mc.field_1724.method_18798().field_1350);
            class_238 var2 = mc.field_1724.method_5829().method_1014(Double.longBitsToDouble(-6353450424378896676L ^ -7456728646915004640L));
            int var3 = class_3532.method_15357(var2.field_1323);
            int var4 = class_3532.method_15357(var2.field_1322);
            int var5 = class_3532.method_15357(var2.field_1321);
            int var6 = class_3532.method_15357(var2.field_1320);
            int var7 = class_3532.method_15357(var2.field_1325);
            int var8 = class_3532.method_15357(var2.field_1324);
            long var9 = 0L;
            long var11 = 0L;

            for (int var13 = var3; var13 <= var6; var13++) {
                for (int var14 = var4; var14 <= var7; var14++) {
                    for (int var15 = var5; var15 <= var8; var15++) {
                        class_2338 var16 = new class_2338(var13, var14, var15);
                        class_2680 var17 = mc.field_1687.method_8320(var16);
                        var9++;
                        if (var17.method_51367()) {
                            var11++;
                        }
                    }
                }
            }

            boolean var27 = var11 == 0L;
            boolean var28 = var11 > 0L && var11 < var9;
            if (!this.id_9630 && var28) {
                double var29 = mc.field_1724.method_23317();
                double var30 = mc.field_1724.method_23318();
                double var19 = mc.field_1724.method_23321();
                float var21 = mc.field_1724.method_36454();
                float var22 = mc.field_1724.method_36455();
                boolean var23 = mc.field_1724.method_24828();

                for (int var24 = 0; var24 < 2; var24++) {
                    mc.field_1724.field_3944.method_52787(new class_2830(var29, var30, var19, var21, var22, var23, false));
                }

                this.id_9630 = true;
            } else {
                if (this.id_9630 && var27) {
                    this.id_3414 = true;
                    this.id_3000();
                }
            }
        }
    }

    private static void id_0725(Cls_301 var0) {
        int var1 = -1240911953;
        var1 = Integer.rotateLeft(var1 * -2112171131, 9) ^ -299653437;
        int var2 = var1 ^ -1194546609;
        if ((var2 ^ var1) != -1194546609) {
            int var10000 = (247825888 ^ var1) - -834607689;
        }

        var0.id_4322();
    }

    private static CallSite lf03orqnv1x(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ a9lsnllqoxim ^ var1.hashCode() ^ var5 + efx4wdi6h2 ^ var8 * -1852524393 ^ a9lsnllqoxim, 5)
                        ^ efx4wdi6h2
                );
            }

            String[] var9 = nxryv4u1zbon(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] nxryv4u1zbon(String var0) {
        return var0.split("\u0007\u001a", -1);
    }
}
