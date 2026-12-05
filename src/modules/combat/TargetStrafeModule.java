package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3532;

@ModuleInfo(name = "TargetStrafe", category = ModuleCategory.id_2772, desc = "Strafes around your Aura combat target")
public class TargetStrafeModule extends ModuleBase {
    private final Cls_575 Cls_824 = new Cls_575(this, "Mode");
    private final Cls_743 id_7833 = new Cls_743(this.Cls_824, "Matrix");
    private final Cls_743 id_7834 = new Cls_743(this.Cls_824, "Grim");
    private final Cls_575 id_7835 = new Cls_575(this, "Grim Point", this::id_7836);
    private final Cls_743 id_7837 = new Cls_743(this.id_7835, "Cube");
    private final Cls_743 id_7838 = new Cls_743(this.id_7835, "Center");
    private final Cls_743 id_4143 = new Cls_743(this.id_7835, "Circle");
    private final Cls_575 id_2981 = new Cls_575(this, "Matrix Point", this::Cls_218);
    private final Cls_743 id_3369 = new Cls_743(this.id_2981, "Circle");
    private final Cls_743 id_7839 = new Cls_743(this.id_2981, "Cube");
    private final Cls_575 id_7840 = new Cls_575(this, "Direction");
    private final Cls_743 id_7841 = new Cls_743(this.id_7840, "Clockwise");
    private final Cls_743 id_7842 = new Cls_743(this.id_7840, "Counterclockwise");
    private final Cls_743 id_7843 = new Cls_743(this.id_7840, "Random");
    private final Cls_214 id_7844 = new Cls_214(this, "Auto Jump").id_0305(true);
    private final Cls_214 id_3904 = new Cls_214(this, "Only Key Pressed").id_0305(false);
    private final Cls_214 id_7845 = new Cls_214(this, "In Front O".concat("f Target")).id_0305(false);
    private final Cls_366 id_7846 = new Cls_366(this, "Grim Radius", this::id_4486)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1896655691 ^ -1109428345, 12)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(991621401) ^ -1487972132))
        .id_0156(Float.intBitsToFloat(1817425128 - 808443358))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-682242564) ^ 15536825));
    private final Cls_366 id_6050 = new Cls_366(this, "Matrix R".concat("adius"), this::id_6474)
        .id_0154(Float.intBitsToFloat(251516493 - -785315456))
        .id_0155(Float.intBitsToFloat(-65936086 + 1154357974))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-829479423) ^ -1136187783))
        .id_0157(Float.intBitsToFloat(-2068677229 - 1150451091));
    private final Cls_366 Cls_452 = new Cls_366(this, "Matrix S".concat("peed"), this::id_7847)
        .id_0154(Float.intBitsToFloat(128357705 + 908474244))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-954495894) ^ 1779568617))
        .id_0157(Float.intBitsToFloat(-2019601632 + -1225111942));
    private int id_0746 = 0;
    private final Cls_255<Cls_517> id_0744 = this::id_7303;
    private final Cls_255<Cls_024> id_7848 = this::id_0202;
    private static final int id_4660 = -134783599;
    private static final int id_7849 = -825708889;
    private static final int id_7850 = -1063734837;
    private static final int id_3673 = -131250326;
    private static final int skhimrgcuxyuq = -398777644;
    private static final int qwgadhf85 = -235696528;



    @Override
    public void nt() {
        int var1 = -1842599699;
        var1 = Integer.rotateLeft(var1 * -612828937, 18) ^ 791233247;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ -308745746;
        if ((var2 ^ var1) != -308745746) {
            int var10000 = (2142552323 ^ var1) + -1632234164;
        }

        this.id_0746 = 0;
    }

    private static boolean id_7851(class_304 var0) {
        int var1 = -501676728;
        var1 = Integer.rotateLeft(var1 * 1143097513, 19) ^ 561637068;
        int var2 = var1 ^ 331141705;
        if ((var2 ^ var1) != 331141705) {
            int var10000 = (-240789759 ^ var1) + -2038320522;
        }

        return var0.method_1434();
    }

    private static int id_6992() {
        int var0 = -1933026768;
        var0 = Integer.rotateLeft(var0 * 2017153453, 12) ^ 1861957587;
        int var1 = var0 ^ 1286547303;
        if ((var1 ^ var0) != 1286547303) {
            int var10000 = (-1066959529 ^ var0) + 1398080225;
        }

        return Cls_834.id_0661();
    }

    private static String[] mfz5ayw2jw(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private class_1309 id_7852() {
        return Cls_052.id_1118();
    }

    private class_243[] id_7853(class_243 var1, class_243 var2, double var3) {
        try {
            int var5 = -905904765;
            var5 = Integer.rotateLeft(var5 * -65672801, 9) ^ -1737155099;
            var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 22);
            var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
            int var6 = var5 ^ -303891049;
            if ((var6 ^ var5) != -303891049) {
                int var10000 = (669122580 ^ var5) - -35485221;
            }

            if ((884 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        return new class_243[]{
            new class_243(var1.field_1352 - var3, var2.field_1351, var1.field_1350 - var3),
            new class_243(var1.field_1352 - var3, var2.field_1351, var1.field_1350 + var3),
            new class_243(var1.field_1352 + var3, var2.field_1351, var1.field_1350 + var3),
            new class_243(var1.field_1352 + var3, var2.field_1351, var1.field_1350 - var3)
        };
    }

    private static boolean id_7854(class_304 var0) {
        int var1 = -1191364832;
        var1 = Integer.rotateLeft(var1 * -1217918875, 14) ^ -870213233;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -760702154;
        if ((var2 ^ var1) != -760702154) {
            int var10000 = (1783999510 ^ var1) - -1617079035;
        }

        return var0.method_1434();
    }

    private static String id_7855(String var0, int var1, int var2, int var3) {
        int var6 = 596031910;
        var6 = Integer.rotateLeft(var6 * 1659711077, 28) ^ -1320559571;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ -1279853340;
        if ((var7 ^ var6) != -1279853340) {
            int var10000 = (-1875884734 ^ var6) - -1330769145;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1066724678) + var5 ^ id_4660, 18) ^ var2 + id_7849);
        }

        return new String(var4);
    }

    private int id_7856() {
        if (this.id_7842.id_0328()) {
            return -1;
        } else if (this.id_7843.id_0328()) {
            return System.currentTimeMillis() / 3000L % 2L == 0L ? 1 : -1;
        } else {
            return 1;
        }
    }

    private static String[] id_7857(String var0) {
        int var5 = 311488010;
        var5 = Integer.rotateLeft(var5 * 6336679, 4) ^ -1793897007;
        int var6 = var5 ^ -61679431;
        if ((var6 ^ var5) != -61679431) {
            int var10000 = (-289261901 ^ var5) - -1679975622;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_7858(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -317033377;
            var15 = Integer.rotateLeft(var15 * -1086751789, 6) ^ -722824814;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 23);
            int var16 = var15 ^ -1837254624;
            if ((var16 ^ var15) != -1837254624) {
                int var10000 = (2137508991 ^ var15) - -109562991;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_7850 ^ var1.hashCode()) + var5 + id_3673 + var8 ^ id_7850, 22) + id_3673);
            }

            String[] var9 = id_7857(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private boolean id_7836() {
        int var1 = 1655763131;
        var1 = Integer.rotateLeft(var1 * -1071624041, 14) ^ 768977997;
        int var2 = var1 ^ -1425355145;
        if ((var2 ^ var1) != -1425355145) {
            int var10000 = (-910541108 ^ var1) - 510061641;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_7834.id_0328();
        }
    }

    private boolean Cls_218() {
        try {
            int var1 = -510136968;
            var1 = Integer.rotateLeft(var1 * 2120912031, 24) ^ -2076649087;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
            int var2 = var1 ^ 1642913671;
            if ((var2 ^ var1) != 1642913671) {
                int var10000 = (-2139409665 ^ var1) + -447832509;
            }

            if ((795 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_7833.id_0328();
    }

    private static CallSite bcgpnfacn6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ skhimrgcuxyuq ^ var1.hashCode() ^ var5 + qwgadhf85 ^ var8 * -152623977 ^ skhimrgcuxyuq, 23)
                        ^ qwgadhf85
                );
            }

            String[] var9 = mfz5ayw2jw(new String(var7));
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

    private void id_0202(Cls_024 var1) {
        try {
            int var17 = -303548822;
            var17 = Integer.rotateLeft(var17 * -1721958149, 10) ^ -1248621407;
            var17 = Integer.rotateRight(System.identityHashCode(this) ^ var17, 14);
            int var18 = var17 ^ -769311697;
            if ((var18 ^ var17) != -769311697) {
                int var10000 = (1070402117 ^ var17) + -418004704;
            }

            if ((544 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var19) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_7833.id_0328()) {
                class_1309 var2 = this.id_7852();
                if (var2 != null
                    && var2.method_5805()
                    && !(mc.field_1724.method_5739(var2) > Double.longBitsToDouble(-6701546375727086530L ^ -2096615756740754370L))) {
                    if (!this.id_3904.id_0179() || this.id_3877()) {
                        if (this.id_7844.id_0179() && mc.field_1724.method_24828()) {
                            mc.field_1724.method_6043();
                        }

                        class_243 var3 = mc.field_1724.method_19538();
                        class_243 var4 = var2.method_19538();
                        double var5 = this.id_6050.id_0175();
                        int var7 = this.id_7856();
                        double var8 = this.Cls_452.id_0175();
                        if (this.id_7845.id_0179()) {
                            float var22 = var2.method_36454();
                            double var23 = var4.field_1352 - Math.sin(Math.toRadians(var22)) * var5 * var7;
                            double var25 = var4.field_1350 + Math.cos(Math.toRadians(var22)) * var5 * var7;
                            float var15 = (float)Math.toDegrees(Math.atan2(var25 - var3.field_1350, var23 - var3.field_1352))
                                - Float.intBitsToFloat(-424482217 ^ -1543050665);
                            mc.field_1724
                                .method_18800(
                                    -Math.sin(Math.toRadians(var15)) * var8, mc.field_1724.method_18798().field_1351, Math.cos(Math.toRadians(var15)) * var8
                                );
                        } else {
                            if (this.id_7839.id_0328()) {
                                class_243[] var10 = this.id_7853(var4, var3, var5);
                                if (var3.method_1022(var10[this.id_0746]) < Double.longBitsToDouble(-8607356809254523583L ^ -5229657088726651583L)) {
                                    this.id_0746 = (this.id_0746 + var7 + var10.length) % var10.length;
                                }

                                class_243 var11 = var10[this.id_0746];
                                class_243 var12 = var11.method_1020(var3).method_1029();
                                float var13 = (float)Math.toDegrees(Math.atan2(var12.field_1350, var12.field_1352))
                                    - Float.intBitsToFloat(1636929636 - 517836900);
                                mc.field_1724
                                    .method_18800(
                                        -Math.sin(Math.toRadians(var13)) * var8,
                                        mc.field_1724.method_18798().field_1351,
                                        Math.cos(Math.toRadians(var13)) * var8
                                    );
                            } else {
                                double var20 = Math.atan2(var3.field_1350 - var4.field_1350, var3.field_1352 - var4.field_1352);
                                var20 += var7 * var8 / Math.max(var3.method_1022(var4), var5);
                                double var24 = var4.field_1352 + var5 * Math.cos(var20);
                                double var14 = var4.field_1350 + var5 * Math.sin(var20);
                                float var16 = (float)Math.toDegrees(Math.atan2(var14 - var3.field_1350, var24 - var3.field_1352))
                                    - Float.intBitsToFloat(1978924614 - 859831878);
                                mc.field_1724
                                    .method_18800(
                                        -Math.sin(Math.toRadians(var16)) * var8,
                                        mc.field_1724.method_18798().field_1351,
                                        Math.cos(Math.toRadians(var16)) * var8
                                    );
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean id_3877() {
        try {
            int var1 = 567637738;
            var1 = Integer.rotateLeft(var1 * -529665327, 24) ^ 1079354249;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1220223558;
            if ((var2 ^ var1) != 1220223558) {
                int var10000 = (1768838316 ^ var1) + -579845649;
            }

            if ((693 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = !mc.field_1690.field_1894.method_1434()
                && !id_7851(mc.field_1690.field_1881)
                && !mc.field_1690.field_1913.method_1434()
                && !id_7854(mc.field_1690.field_1849)
            ? 0
            : 1;
        if (id_6992() == 0) {
            var6 ^= 25163;
        }

        return var6 != 0;
    }

    private boolean id_7847() {
        try {
            int var1 = 2115385395;
            var1 = Integer.rotateLeft(var1 * -313193611, 22) ^ -2068061942;
            int var2 = var1 ^ 1899579358;
            if ((var2 ^ var1) != 1899579358) {
                int var10000 = (254771181 ^ var1) + 856970970;
            }

            if ((295 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_7833.id_0328();
    }

    private void id_7303(Cls_517 var1) {
        try {
            int var14 = -1365638816;
            var14 = Integer.rotateLeft(var14 * -1816843221, 14) ^ -1834414236;
            var14 = Integer.rotateLeft(System.identityHashCode(this) ^ var14, 26);
            var14 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var14;
            int var15 = var14 ^ 583081147;
            if ((var15 ^ var14) != 583081147) {
                int var10000 = (-1940185637 ^ var14) - 356271508;
            }

            if ((309 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var16) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_7834.id_0328()) {
                class_1309 var2 = this.id_7852();
                if (var2 != null
                    && var2.method_5805()
                    && !(mc.field_1724.method_5739(var2) > Double.longBitsToDouble(273404508898091432L ^ 4887342327139164584L))) {
                    if (!this.id_3904.id_0179() || this.id_3877()) {
                        class_243 var3 = mc.field_1724.method_19538();
                        class_243 var4 = var2.method_19538();
                        double var5 = this.id_7846.id_0175();
                        int var7 = this.id_7856();
                        class_243 var8;
                        if (this.id_7845.id_0179()) {
                            float var9 = var2.method_36454();
                            if (this.id_7838.id_0328()) {
                                var8 = var4.method_1031(-Math.sin(Math.toRadians(var9)) * var5 * var7, 0.0, Math.cos(Math.toRadians(var9)) * var5 * var7);
                            } else {
                                double var10 = Math.cos(System.currentTimeMillis() / Double.longBitsToDouble(6245350984049988600L ^ 1645135070923559928L))
                                    * var5
                                    * var7;
                                var8 = var4.method_1031(
                                    -Math.sin(Math.toRadians(var9)) * var5 + Math.cos(Math.toRadians(var9)) * var10,
                                    0.0,
                                    Math.cos(Math.toRadians(var9)) * var5 + Math.sin(Math.toRadians(var9)) * var10
                                );
                            }
                        } else if (this.id_7837.id_0328()) {
                            class_243[] var17 = this.id_7853(var4, var3, var5);
                            if (var3.method_1022(var17[this.id_0746]) < Double.longBitsToDouble(-645805333747822310L ^ -3969461858747248358L)) {
                                this.id_0746 = (this.id_0746 + var7 + var17.length) % var17.length;
                            }

                            var8 = var17[this.id_0746];
                        } else if (this.id_4143.id_0328()) {
                            double var18 = System.currentTimeMillis() % (6500553291353820893L ^ 6500553291353817293L)
                                / Double.longBitsToDouble(-1397737655730943802L ^ -6037606356201486138L)
                                * Double.longBitsToDouble(1232494980425831981L ^ 5839677399225849389L)
                                * Double.longBitsToDouble(4260418005427079278L ^ 8874671137421583734L);
                            double var11 = var7 > 0 ? var18 : Double.longBitsToDouble(-6292975185147711670L ^ -1678719430681951662L) - var18;
                            var8 = new class_243(var4.field_1352 + Math.cos(var11) * var5, var3.field_1351, var4.field_1350 + Math.sin(var11) * var5);
                        } else {
                            var8 = new class_243(var4.field_1352, var3.field_1351, var4.field_1350);
                        }

                        class_243 var19 = var8.method_1020(var3).method_1029();
                        float var20 = (float)Math.toDegrees(Math.atan2(var19.field_1350, var19.field_1352)) - Float.intBitsToFloat(276364423 + 842728313);
                        float var21 = class_3532.method_15393(var20 - mc.field_1724.method_36454());
                        float var12 = 0.0F;
                        float var13 = 0.0F;
                        if (var21 >= Float.intBitsToFloat(-1352688451 ^ 1860934845) && var21 < Float.intBitsToFloat(1385085431 + -282769911)) {
                            var12 = 1.0F;
                        } else if (var21 >= Float.intBitsToFloat(264619145 ^ 1316078729) && var21 < Float.intBitsToFloat(-1590339017 - 1588484663)) {
                            var12 = 1.0F;
                            var13 = Float.intBitsToFloat(944903921 + -2027034353);
                        } else if (var21 >= Float.intBitsToFloat(Integer.reverse(1861559811) ^ -2099007626)
                            && var21 < Float.intBitsToFloat(Integer.rotateLeft(510266472 ^ 1047135284, 19))) {
                            var13 = Float.intBitsToFloat(Integer.reverse(-1280463907) ^ 72725965);
                        } else if (var21 >= Float.intBitsToFloat(-1757757520 ^ -707018832)
                            && var21 < Float.intBitsToFloat(Integer.rotateLeft(-316907843 ^ -334485315, 6))) {
                            var12 = Float.intBitsToFloat(-1579540704 ^ 509222688);
                            var13 = Float.intBitsToFloat(1197957886 - -2014878978);
                        } else if (var21 >= Float.intBitsToFloat(1475037010 ^ -1788065966) && var21 < Float.intBitsToFloat(-606850791 + -438317337)) {
                            var12 = 1.0F;
                            var13 = 1.0F;
                        } else if (var21 >= Float.intBitsToFloat(653396775 ^ -468514009) && var21 < Float.intBitsToFloat(598216734 ^ -517009378)) {
                            var13 = 1.0F;
                        } else if (var21 >= Float.intBitsToFloat(Integer.rotateLeft(1182886667 ^ 2002348807, 28))
                            && var21 < Float.intBitsToFloat(Integer.rotateLeft(-2083849160 ^ -2083816966, 15))) {
                            var12 = Float.intBitsToFloat(Integer.rotateLeft(-887530830 ^ -887531444, 22));
                            var13 = 1.0F;
                        } else {
                            var12 = Float.intBitsToFloat(-1380365627 - -298235195);
                        }

                        var1.id_0511(var12);
                        var1.id_0512(var13);
                        if (this.id_7844.id_0179() && mc.field_1724.method_24828()) {
                            var1.id_2188(true);
                        }
                    }
                }
            }
        }
    }

    private boolean id_6474() {
        try {
            int var1 = 595072212;
            var1 = Integer.rotateLeft(var1 * -1062323679, 6) ^ 369405385;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -919659100;
            if ((var2 ^ var1) != -919659100) {
                int var10000 = (-363394704 ^ var1) - 1851293719;
            }

            if ((562 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_7833.id_0328();
        }
    }

    private boolean id_4486() {
        int var1 = id_0327.id_7859(2051162271);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ -590313327;
        if ((var2 ^ var1) != -590313327) {
            int var10000 = Integer.rotateRight(-1500329970 ^ var1, 7) - 807655661;
        }

        int var4 = !this.id_7834.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 9151;
        }

        return var4 != 0;
    }
}
