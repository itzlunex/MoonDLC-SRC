package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "CustomFog", category = ModuleCategory.Cls_213, desc = "Customizes game fog distances and colors")
public class CustomFogModule extends ModuleBase {
    private final Cls_528 id_7436 = new Cls_528(this, "Distance")
        .id_1019(Float.intBitsToFloat(-550511967 ^ 504355489))
        .id_4258(Float.intBitsToFloat(Integer.reverse(38703125) ^ -336367040))
        .id_4259(1.0F)
        .id_4260(Float.intBitsToFloat(Integer.rotateLeft(1862341729 ^ 1863408737, 10)))
        .id_4261(Float.intBitsToFloat(Integer.rotateLeft(1389493070 ^ -1026425910, 23)));
    private final Cls_214 id_5729 = new Cls_214(this, "Cust".concat("om Color")).id_0305(false);
    private final Cls_208 id_5645 = new Cls_208(this, "Color", this::id_4309)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(2054707495 ^ 956782887),
                Float.intBitsToFloat(1671584819 - 539188275),
                Float.intBitsToFloat(-646459729 ^ -1710698833),
                Float.intBitsToFloat(Integer.rotateLeft(-153623225 ^ -315628219, 29))
            )
        );
    private final Cls_366 Cls_234 = new Cls_366(this, "Blur Str".concat("ength"))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1811815554 + -719199362))
        .id_0156(Float.intBitsToFloat(-1133583145 + -2124552202))
        .id_0157(1.0F);
    private final Cls_366 id_7437 = new Cls_366(this, "Blur Offset")
        .id_0154(Float.intBitsToFloat(1368039919 + 1899847185))
        .id_0155(Float.intBitsToFloat(-226108655 - -1346512111))
        .id_0156(1.0F)
        .id_0157(0.0F);
    private final Cls_214 Cls_003 = new Cls_214(this, "SpeedModule Sky Blur").id_0305(false);
    private static CustomFogModule instance;
    private static final int id_7438 = -1321751108;
    private static final int id_7439 = -308587178;
    private static final int id_7440 = -306944688;
    private static final int id_7441 = -170407112;
    private static final int m3y5mir = 1541312746;
    private static final int hlfzl7g4tm2s8 = 857317733;

    public CustomFogModule() {
        instance = this;
        this.id_1612(false);
    }

    public static CustomFogModule getInstance() {
        return instance;
    }



    public boolean id_2784(Object var1) {
        int var2 = 142225607;
        var2 = Integer.rotateLeft(var2 * -1556112419, 13) ^ 1565324567;
        int var3 = var2 ^ -1454782937;
        if ((var3 ^ var2) != -1454782937) {
            int var10000 = (-1590429984 ^ var2) - -615309001;
        }

        return this.id_0007();
    }

    private boolean id_4309() {
        int var1 = -1017891793;
        var1 = Integer.rotateLeft(var1 * 711516251, 3) ^ 1157293669;
        int var2 = var1 ^ 24656538;
        if ((var2 ^ var1) != 24656538) {
            int var10000 = (-1037300043 ^ var1) + 647662669;
        }

        return !this.id_5729.id_0179();
    }

    public Cls_349 id_7442() {
        int var1 = Cls_818.id_7443(-1022474916);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ 139680634;
        if ((var2 ^ var1) != 139680634) {
            int var10000 = Integer.rotateRight(-883089882 ^ var1, 12) - -1532738091;
        }

        return this.id_5645.id_0337();
    }

    public Cls_366 id_7444() {
        int var1 = Cls_818.id_7443(1009675159);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -941030050;
        if ((var2 ^ var1) != -941030050) {
            int var10000 = Integer.rotateLeft(-70816055 ^ var1, 18) + -2122053230;
            var10000 = (int)(4140427587309857615L ^ var1 ^ 8978070005622628154L);
        }

        return this.id_7437;
    }

    public boolean id_6101(Object var1) {
        int var2 = Cls_818.id_7443(-491829602);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 19);
        int var3 = var2 ^ -1896124697;
        if ((var3 ^ var2) != -1896124697) {
            int var10000 = (Integer.rotateLeft(1817454713 ^ var2, 16) + 579765730) * 1817454713;
            var10000 = (int)(-5843835839182476465L ^ var2 ^ -1010913967885193188L);
        }

        return id_3576(this);
    }

    public Cls_214 Cls_761() {
        int var1 = 505411064;
        var1 = Integer.rotateLeft(var1 * 1559908081, 22) ^ -1700241828;
        int var2 = var1 ^ -691068541;
        if ((var2 ^ var1) != -691068541) {
            int var10000 = (-925838213 ^ var1) + -1469971973;
        }

        return this.Cls_003;
    }

    public Cls_214 id_7445() {
        int var1 = 669649420;
        var1 = Integer.rotateLeft(var1 * 401248037, 25) ^ 1301209140;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 1228029626;
        if ((var2 ^ var1) != 1228029626) {
            int var10000 = (1859663030 ^ var1) - 827442438;
        }

        return this.id_5729;
    }

    public Cls_366 id_7446() {
        int var1 = 1173205041;
        var1 = Integer.rotateLeft(var1 * 1787666839, 24) ^ 2066891779;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -290369309;
        if ((var2 ^ var1) != -290369309) {
            int var10000 = (-1419976494 ^ var1) - -1234375645;
        }

        return this.Cls_234;
    }

    public Cls_528 id_7447() {
        int var1 = -685552090;
        var1 = Integer.rotateLeft(var1 * -1928668405, 11) ^ -1754719334;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -1068683529;
        if ((var2 ^ var1) != -1068683529) {
            int var10000 = (393109713 ^ var1) - 189577057;
        }

        return this.id_7436;
    }

    private static String[] id_7448(String var0) {
        int var1 = Cls_818.id_7443(-1141633505);
        int var2 = var1 ^ 481196823;
        if ((var2 ^ var1) != 481196823) {
            int var10000 = Integer.rotateLeft(-1487244024 ^ var1, 7) + 1213319987;
        }

        return var0.split("\u0005\u0015", -1);
    }

    private static String Cls_636(String var0, int var1, int var2, int var3) {
        int var6 = 740429484;
        var6 = Integer.rotateLeft(var6 * 1126146791, 19) ^ -1991635786;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 5);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 1350222360;
        if ((var7 ^ var6) != 1350222360) {
            int var10000 = (2086194356 ^ var6) + -903732958;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -626876499 ^ var2 ^ var5 * -1268756597 ^ id_7438, 11) ^ id_7439);
        }

        return new String(var4);
    }

    private static boolean id_3576(CustomFogModule var0) {
        int var1 = -1965149531;
        var1 = Integer.rotateLeft(var1 * 980010165, 17) ^ 336064659;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -722762983;
        if ((var2 ^ var1) != -722762983) {
            int var10000 = (1580577212 ^ var1) - -1070821035;
        }

        return var0.id_0007();
    }

    private static CallSite jv4dqq27tgc5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ m3y5mir ^ var1.hashCode() ^ var5 + hlfzl7g4tm2s8 + var8 * 1646813237) + m3y5mir) ^ hlfzl7g4tm2s8
                );
            }

            String[] var9 = umvqu3c5fic(new String(var7));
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

    private static String[] umvqu3c5fic(String var0) {
        return var0.split("\u0006\u001d", -1);
    }

    private static CallSite id_7449(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1674055827;
            var15 = Integer.rotateLeft(var15 * -1659608153, 10) ^ 1784496756;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 19);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 619331674;
            if ((var16 ^ var15) != 619331674) {
                int var10000 = (1193431241 ^ var15) + 879810548;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_7440 ^ var1.hashCode() ^ var5 + id_7441 ^ var8 * -98741031 ^ id_7440, 18) ^ id_7441);
            }

            String[] var9 = id_7448(new String(var7));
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
}
