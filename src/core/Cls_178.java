package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1268;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2848;
import net.minecraft.class_286;
import net.minecraft.class_2868;
import net.minecraft.class_287;
import net.minecraft.class_2885;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_636;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import net.minecraft.class_7827;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2848.class_2849;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public abstract class Cls_178 extends ModuleBase {
    public final Cls_575 id_3390 = new Cls_575(this, "Timing");
    public final Cls_743 id_3391 = new Cls_743(this.id_3390, "Vanilla");
    public final Cls_743 id_3392 = new Cls_743(this.id_3390, "Instant");
    public final Cls_366 id_3393 = new Cls_366(this, "Blocks Per Action")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(1429876833 - 337260641))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1361759029 - 279628597));
    public final Cls_366 id_0914 = new Cls_366(this, "Delay Per Action", this::Cls_646).id_0154(0.0F).id_0155(Float.intBitsToFloat(-667042358 - -1768047158)).id_0156(1.0F).id_0157(0.0F);
    public final Cls_214 id_3394 = new Cls_214(this, "Client Look").id_0305(true);
    public final Cls_575 id_0036 = new Cls_575(this, "Rotatio".concat("n Mode"));
    public final Cls_743 id_3395 = new Cls_743(this.id_0036, "Grim Silent");
    public final Cls_743 id_3396 = new Cls_743(this.id_0036, "Packet");
    public final Cls_743 id_1501 = new Cls_743(this.id_0036, "Custom");
    public final Cls_743 id_3397 = new Cls_743(this.id_0036, "None");
    public final Cls_575 id_3398 = new Cls_575(this, "Custom Rotation Style", this::id_3399);
    public final Cls_743 id_1125 = new Cls_743(this.id_3398, "Silent");
    public final Cls_743 Cls_518 = new Cls_743(this.id_3398, "Packet");
    public final Cls_575 Cls_163 = new Cls_575(this, "Custom Move Correction", this::id_3400);
    public final Cls_743 Cls_815 = new Cls_743(this.Cls_163, "Silent");
    public final Cls_743 id_3401 = new Cls_743(this.Cls_163, "Direct");
    public final Cls_743 id_3402 = new Cls_743(this.Cls_163, "None");
    public final Cls_366 Cls_528 = new Cls_366(this, "Custom Ya".concat("w Speed"), this::id_3403)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(153727679 - -973753665))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1867488535 ^ -1867351223, 13)));
    public final Cls_366 id_3404 = new Cls_366(this, "Custom Pitch Speed", this::id_3405)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-1190255677 - 1977230275))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1055257680 + 72223664));
    public final Cls_366 id_3406 = new Cls_366(this, "Custom Y".concat("aw Random"), this::id_3407)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(524895253) ^ -377318664))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1343710208) ^ 1039522616))
        .id_0157(0.0F);
    public final Cls_366 id_0497 = new Cls_366(this, "Custom Pitch Random", this::id_3408)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1768082535) ^ -663963287))
        .id_0156(Float.intBitsToFloat(580907468 + 455924481))
        .id_0157(0.0F);
    public final Cls_575 id_3409 = new Cls_575(this, "Custom Jit".concat("ter Mode"), this::id_3410);
    public final Cls_743 id_0431 = new Cls_743(this.id_3409, "None");
    public final Cls_743 id_3411 = new Cls_743(this.id_3409, "Random");
    public final Cls_743 id_3412 = new Cls_743(this.id_3409, "Sine Wave");
    public final Cls_743 id_3413 = new Cls_743(this.id_3409, "Noise");
    public final Cls_366 id_2538 = new Cls_366(this, "Custom Jitter Freq", this::Cls_631)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-278422277) ^ -487249350))
        .id_0155(Float.intBitsToFloat(520836515 ^ 1579898275))
        .id_0156(Float.intBitsToFloat(1915294566 - 878462617))
        .id_0157(1.0F);
    public final Cls_366 Cls_635 = new Cls_366(this, "Custom Smoothness", this::id_3414)
        .id_0154(Float.intBitsToFloat(-1877776863 + -1388747092))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(1856828259 + -828384918))
        .id_0157(1.0F);
    public final Cls_366 id_3415 = new Cls_366(this, "Custom Ac".concat("celeration"), this::id_0447)
        .id_0154(Float.intBitsToFloat(-2045982546 - 1220541409))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-1052441259 - -2080884600))
        .id_0157(1.0F);
    public final Cls_366 id_1905 = new Cls_366(this, "Custom Return Speed", this::id_3416)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(1878433501 + -750952157))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-146589739 ^ -1267255339));
    public final Cls_366 ElytraMotionModule = new Cls_366(this, "Custom Min Pitch", this::id_3417)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1584366223 ^ 1584911375, 11)))
        .id_0155(Float.intBitsToFloat(-1386065910 + -1789808650))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1135703070 - -107312158));
    public final Cls_366 id_3418 = new Cls_366(this, "Custom M".concat("ax Pitch"), this::id_3419)
        .id_0154(Float.intBitsToFloat(-1335741218 - -307350306))
        .id_0155(Float.intBitsToFloat(-188962810 - -1308055546))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1631614570 ^ -603223658));
    public final Cls_575 id_3420 = new Cls_575(this, "Place Mode");
    public final Cls_743 id_3421 = new Cls_743(this.id_3420, "Packet");
    public final Cls_743 id_3422 = new Cls_743(this.id_3420, "Normal");
    public final Cls_575 id_0302 = new Cls_575(this, "Interact Mode");
    public final Cls_743 id_3423 = new Cls_743(this.id_0302, "Grim");
    public final Cls_743 id_3424 = new Cls_743(this.id_0302, "Strict");
    public final Cls_743 id_3425 = new Cls_743(this.id_0302, "Vanilla");
    public final Cls_743 id_3426 = new Cls_743(this.id_0302, "Airplace");
    public final Cls_575 id_3427 = new Cls_575(this, "Switch Mode");
    public final Cls_743 id_3428 = new Cls_743(this.id_3427, "Silent");
    public final Cls_743 id_3429 = new Cls_743(this.id_3427, "Normal");
    public final Cls_743 id_2321 = new Cls_743(this.id_3427, "Alternative");
    public final Cls_743 id_3430 = new Cls_743(this.id_3427, "None");
    public final Cls_366 id_3431 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-11864671) ^ -982560001))
        .id_0156(Float.intBitsToFloat(2130380576 ^ 1127730157))
        .id_0157(Float.intBitsToFloat(-1634088247 + -1578538902));
    public final Cls_366 id_3432 = new Cls_366(this, "Wall Range")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-759519817) ^ -1385865909))
        .id_0156(Float.intBitsToFloat(-667568335 + 1704400284))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-546540543 ^ -329355214, 13)));
    public final Cls_214 id_3433 = new Cls_214(this, "Thro".concat("ugh Walls")).id_0305(true);
    public final Cls_214 id_3434 = new Cls_214(this, "Alternati".concat("ve Block")).id_0305(false);
    public final Cls_350 id_3435 = new Cls_350(this, "Alterna".concat("tive Blocks"), this::Cls_788).id_3436(class_2246.field_10161);
    public final Cls_019 id_3437 = new Cls_019(this, "Pause");
    public final Cls_658 id_3438 = new Cls_658(this.id_3437, "Mining").id_0577();
    public final Cls_658 id_1842 = new Cls_658(this.id_3437, "Eating").id_0577();
    public final Cls_658 id_3439 = new Cls_658(this.id_3437, "Inventory").id_0577();
    public final Cls_658 id_3440 = new Cls_658(this.id_3437, "On Flag").id_0577();
    public final Cls_575 id_3441 = new Cls_575(this, "Render Mode");
    public final Cls_743 id_2234 = new Cls_743(this.id_3441, "Both");
    public final Cls_743 id_3442 = new Cls_743(this.id_3441, "Outline");
    public final Cls_743 id_3443 = new Cls_743(this.id_3441, "Fill");
    public final Cls_743 id_3444 = new Cls_743(this.id_3441, "None");
    public final Cls_575 id_3445 = new Cls_575(this, "Render An".concat("imation"));
    public final Cls_743 id_3446 = new Cls_743(this.id_3445, "Fade");
    public final Cls_743 id_3447 = new Cls_743(this.id_3445, "Slide");
    public final Cls_743 id_3448 = new Cls_743(this.id_3445, "None");
    public final Cls_214 id_3449 = new Cls_214(this, "Sync Colors").id_0305(false);
    public final Cls_208 id_3450 = new Cls_208(this, "Fill Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-1176054124) ^ 1779722141),
                Float.intBitsToFloat(-382687438 + 1515083982),
                Float.intBitsToFloat(Integer.reverse(1623102575) ^ -1252623098),
                Float.intBitsToFloat(1615547782 ^ 590630278)
            )
        );
    public final Cls_208 id_3451 = new Cls_208(this, "Outline Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-695670772) ^ 1936200043),
                Float.intBitsToFloat(Integer.reverse(-1449399747) ^ -14100075),
                Float.intBitsToFloat(Integer.rotateLeft(-388914641 ^ 684831472, 18)),
                Float.intBitsToFloat(Integer.reverse(593509638) ^ 599983812)
            )
        );
    protected long id_3452 = 0L;
    protected final List<Cls_354> id_3453 = new CopyOnWriteArrayList<>();
    protected float id_3454 = 0.0F;
    protected float id_0449 = 0.0F;
    public static int id_3455;
    private final Cls_255<Cls_257> id_3456 = Cls_178::id_3457;
    protected int id_3458 = 0;
    protected long id_3459 = 0L;
    protected boolean id_0511 = false;
    private final Cls_255<Cls_261> id_1684 = this::id_3460;
    private final Cls_255<Cls_657> id_3461 = this::id_3462;
    private static final int id_3463 = -1229128525;
    private static final int id_3464 = 233879412;
    private static final int id_3465 = -2063663769;
    private static final int id_3466 = 2109455595;
    private static final int dxaqjx4ks = -1974372147;
    private static final int phiplrptnh = -332683996;



    @Override
    public void nt() {
        int var1 = -596090836;
        var1 = Integer.rotateLeft(var1 * -1817452993, 11) ^ 1093494495;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -581730462;
        if ((var2 ^ var1) != -581730462) {
            int var10000 = (19603278 ^ var1) - 238499064;
        }

        this.id_3458 = 0;
        this.id_0511 = false;
        this.id_3452 = 0L;
        this.id_3454 = 0.0F;
        this.id_0449 = 0.0F;
        super.nt();
    }

    @Override
    public void nc() {
        int var1 = id_2160.id_3467(-1873629581);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -466834284;
        if ((var2 ^ var1) != -466834284) {
            int var10000 = Integer.rotateRight(1954415335 ^ var1, 17) - 530577716;
        }

        id_3192();
        this.id_3458 = 0;
        this.id_0511 = false;
        this.id_3454 = 0.0F;
        this.id_0449 = 0.0F;
        super.nc();
    }

    private static CallSite qx3e1oy4mq60(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ dxaqjx4ks ^ var1.hashCode()) + var5 + phiplrptnh + var8 ^ dxaqjx4ks, 4) + phiplrptnh
                );
            }

            String[] var9 = f61tbu4e2ik(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private void id_2772(
        class_287 var1,
        Matrix4f var2,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        double var15,
        double var17,
        double var19,
        double var21,
        double var23,
        double var25,
        Cls_349 var27
    ) {
        try {
            int var32 = -998096817;
            var32 = Integer.rotateLeft(var32 * -616235919, 20) ^ 25851187;
            var32 = System.identityHashCode(this) ^ var32;
            var32 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var32;
            int var33 = var32 ^ -1884660501;
            if ((var33 ^ var32) != -1884660501) {
                int var10000 = (1260919972 ^ var32) + 230263010;
            }

            if ((882 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var34) {
            throw null;
        }

        int var28 = (int)var27.id_0349();
        int var29 = (int)var27.id_0325();
        int var30 = (int)var27.id_0352();
        int var31 = (int)id_3468(var27);
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var9, (float)var11, (float)var13).method_1336(var28, var29, var30, var31);
        id_2348(var1, var2, (float)var15, (float)var17, (float)var19).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var21, (float)var23, (float)var25).method_1336(var28, var29, var30, var31);
    }

    private static String[] f61tbu4e2ik(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_3399() {
        int var1 = 1964721256;
        var1 = Integer.rotateLeft(var1 * -2043522775, 19) ^ 477100440;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -1532919692;
        if ((var2 ^ var1) != -1532919692) {
            int var10000 = (-776289252 ^ var1) + 1890874238;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom");
        }
    }

    private static CallSite id_3469(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1623820927;
            var15 = Integer.rotateLeft(var15 * -506589025, 24) ^ 1051074924;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 16);
            var15 = Integer.rotateLeft(var4 ^ var15, 5);
            int var16 = var15 ^ 858216009;
            if ((var16 ^ var15) != 858216009) {
                int var10000 = (1408162870 ^ var15) + 731757439;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_3465 ^ var1.hashCode() ^ var5 + id_3466 + var8 * 1250292089) + id_3465) ^ id_3466);
            }

            String[] var9 = id_3470(new String(var7));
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

    public static void id_3192() {
        int var2 = 584879187;
        var2 = Integer.rotateLeft(var2 * 2134210051, 28) ^ 1510177930;
        int var3 = var2 ^ -1779166316;
        if ((var3 ^ var2) != -1779166316) {
            int var10000 = (-1222074425 ^ var2) + 1202407424;
        }

        class_310 var0 = id_3471();
        if (var0.field_1724 != null && var0.field_1761 != null) {
            if (id_3455 != -1) {
                int var1 = id_3455;
                id_3455 = -1;
                id_3472(var1);
            }
        }
    }

    private boolean id_3400() {
        int var1 = -343410893;
        var1 = Integer.rotateLeft(var1 * 1745956243, 6) ^ 2025043905;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 997129357;
        if ((var2 ^ var1) != 997129357) {
            int var10000 = (-790033474 ^ var1) + -226127828;
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3403() {
        try {
            int var1 = -1596567969;
            var1 = Integer.rotateLeft(var1 * -2070923601, 23) ^ -416414082;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
            int var2 = var1 ^ 1612954438;
            if ((var2 ^ var1) != 1612954438) {
                int var10000 = (-1057622759 ^ var1) + 1929310810;
            }

            if ((546 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3408() {
        int var1 = id_2160.id_3467(1170934002);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -1909030405;
        if ((var2 ^ var1) != -1909030405) {
            int var10000 = Integer.rotateLeft(-872576759 ^ var1, 12) + -1206831278;
            var10000 = (int)(670797974461541199L ^ var1 ^ -5541535193019859121L);
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean Cls_631() {
        int var1 = 261079909;
        var1 = Integer.rotateLeft(var1 * 1522153991, 3) ^ 271263893;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1964484975;
        if ((var2 ^ var1) != 1964484975) {
            int var10000 = (2056808970 ^ var1) - 600581143;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom") || this.id_3409.id_1907("None") || this.id_3409.id_1907("Random");
        }
    }

    private boolean id_3410() {
        int var1 = id_2160.id_3467(741847685);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ 1071168739;
        if ((var2 ^ var1) != 1071168739) {
            int var10000 = Integer.rotateRight(334433894 ^ var1, 5) - 1850760597;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom");
        }
    }

    private boolean id_3405() {
        int var1 = -2134669552;
        var1 = Integer.rotateLeft(var1 * -371220881, 17) ^ -300732446;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -544233983;
        if ((var2 ^ var1) != -544233983) {
            int var10000 = (1598824721 ^ var1) + -1737379610;
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3407() {
        try {
            int var1 = 746538240;
            var1 = Integer.rotateLeft(var1 * 1097741107, 26) ^ 374034194;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 2119639447;
            if ((var2 ^ var1) != 2119639447) {
                int var10000 = (1378378903 ^ var1) - 2133950080;
            }

            if ((149 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = !this.id_0036.id_1907("Custom") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 46028;
        }

        return var6 != 0;
    }

    private boolean id_3416() {
        try {
            int var1 = -1508494298;
            var1 = Integer.rotateLeft(var1 * 630612619, 11) ^ -882508853;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
            int var2 = var1 ^ -1558407416;
            if ((var2 ^ var1) != -1558407416) {
                int var10000 = (84583214 ^ var1) + -1917484386;
            }

            if ((680 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_3417() {
        int var1 = id_2160.id_3467(-636431129);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1892283940;
        if ((var2 ^ var1) != 1892283940) {
            int var10000 = Integer.rotateRight(-1428610365 ^ var1, 8) + -1264003880;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0036.id_1907("Custom");
        }
    }

    private boolean id_3414() {
        int var1 = 2129737406;
        var1 = Integer.rotateLeft(var1 * 970674819, 27) ^ 391149584;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -647092666;
        if ((var2 ^ var1) != -647092666) {
            int var10000 = (-1482747656 ^ var1) + 1321150847;
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean id_0447() {
        int var1 = id_2160.id_3467(1221739495);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 437877162;
        if ((var2 ^ var1) != 437877162) {
            int var10000 = Integer.rotateLeft(1389050445 ^ var1, 13) - 184135310;
            var10000 = (int)(-8036228850640426161L ^ var1 ^ -3057799998525108958L);
        }

        int var5 = !this.id_0036.id_1907("Custom") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 30515;
        }

        return var5 != 0;
    }

    private boolean id_3419() {
        int var1 = 2082406891;
        var1 = Integer.rotateLeft(var1 * -1388523511, 10) ^ -110934161;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 357599747;
        if ((var2 ^ var1) != 357599747) {
            int var10000 = (1766820840 ^ var1) + -805017047;
        }

        return !this.id_0036.id_1907("Custom");
    }

    private boolean Cls_788() {
        int var1 = -695406947;
        var1 = Integer.rotateLeft(var1 * 705790449, 21) ^ 713210724;
        int var2 = var1 ^ -1688368422;
        if ((var2 ^ var1) != -1688368422) {
            int var10000 = (1305568327 ^ var1) + -691180796;
        }

        return !this.id_3434.id_0179();
    }

    private static boolean Cls_362(class_1309 var0) {
        int var1 = -1675493860;
        var1 = Integer.rotateLeft(var1 * 1971361385, 17) ^ 6386443;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1878775416;
        if ((var2 ^ var1) != 1878775416) {
            int var10000 = (-203806620 ^ var1) - -1817351270;
        }

        int var5 = !var0.method_7325() && var0.method_5805() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 49515;
        }

        return var5 != 0;
    }

    private class_1511 id_3473(class_2338 var1) {
        class_310 var2 = class_310.method_1551();
        if (var2.field_1687 == null) {
            return null;
        }

        class_238 var3 = new class_238(var1);
        List var4 = var2.field_1687.method_8390(class_1511.class, var3, Cls_178::id_3474);
        return var4.isEmpty() ? null : (class_1511)var4.get(0);
    }

    protected boolean id_3475(class_2338 var1) {
        int var5 = 380897115;
        var5 = Integer.rotateLeft(var5 * -1613794171, 17) ^ 1661071923;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 3);
        var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 11);
        int var6 = var5 ^ -2088882533;
        if ((var6 ^ var5) != -2088882533) {
            int var10000 = (-1781913152 ^ var5) - 859913317;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1687 == null) {
            int var10 = 0;
            if (Cls_834.id_0661() == 0) {
                var10 = 0 ^ 28979;
            }

            return var10 != 0;
        } else {
            class_238 var3 = new class_238(var1);
            List var4 = var2.field_1687.method_8390(class_1309.class, var3, Cls_178::Cls_362);
            return !var4.isEmpty();
        }
    }

    private static boolean id_3474(class_1511 var0) {
        return true;
    }

    private void id_3460(Cls_261 var1) {
        int var8 = 1111122817;
        var8 = Integer.rotateLeft(var8 * -1568264807, 21) ^ 1384486944;
        var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 6);
        int var9 = var8 ^ -1975053861;
        if ((var9 ^ var8) != -1975053861) {
            int var10000 = (-931302822 ^ var8) - 258153087;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 != null) {
            String var3 = null;
            if (var1.id_1704() instanceof class_7439 var4) {
                var3 = var4.comp_763().getString();
            } else if (var1.id_1704() instanceof class_7827 var5) {
                var3 = var5.comp_1097().getString();
            }

            if (var3 != null) {
                String var10 = var3.toLowerCase(Locale.ROOT);
                String var11 = var2.field_1724.method_5477().getString().toLowerCase(Locale.ROOT);
                if (var10.contains(var11) && (var10.contains("failed") || var10.contains("flagged")) && this.id_3440.id_0525()) {
                    long var13 = System.currentTimeMillis();
                    if (var13 - this.id_3459 > (-8793869120901675462L ^ -8793869120901668566L)) {
                        this.id_3458 = 0;
                    }

                    this.id_3458++;
                    this.id_3459 = var13;
                    Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_3476, "Flag detected! (" + this.id_3458 + "/3)");
                    if (this.id_3458 >= 3) {
                        this.id_0511 = true;
                        Moondlc.getInstance()
                            .getNotificationManager()
                            .id_1397(Cls_754.id_0120, "Pausing placeme".concat("nt for 5 secon").concat("ds due to repe").concat("ated flags!"));
                    }
                }
            }
        }
    }

    private void id_3462(Cls_657 var1) {
        int var22 = 1332053120;
        var22 = Integer.rotateLeft(var22 * 529100903, 22) ^ -1998161404;
        var22 = System.identityHashCode(this) ^ var22;
        int var23 = var22 ^ -1565978700;
        if ((var23 ^ var22) != -1565978700) {
            int var10000 = (-305362124 ^ var22) + 28366870;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1687 != null && !this.id_3441.id_1907("None")) {
            long var3 = System.currentTimeMillis();
            long var5 = -5372033598446332643L ^ -5372033598446332695L;
            this.id_3453.removeIf(x -> Cls_178.id_3477(var3, var5, x));
            class_4587 var7 = var1.id_0335();
            class_243 var8 = var2.field_1773.method_19418().method_19326();
            Matrix4f var9 = var7.method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.setShader(class_10142.field_53876);

            for (Cls_354 var11 : this.id_3453) {
                double var12 = var3 - var11.id_1982;
                double var14 = var12 / var5;
                float var16 = var11.id_3478 && this.id_3446.id_0328() ? (float)(1.0 - var14) : 1.0F;
                class_238 var17 = new class_238(var11.id_3479);
                if (var11.id_3478 && this.id_3447.id_0328()) {
                    double var18 = Double.longBitsToDouble(-6741050099669911235L ^ -7092330870604809923L) * var14;
                    var17 = var17.method_1002(var18, var18, var18);
                }

                class_238 var24 = var17.method_989(-var8.field_1352, -var8.field_1351, -var8.field_1350);
                Cls_349 var19 = var11.id_3480;
                Cls_349 var20 = var11.id_3481;
                if (var16 < 1.0F) {
                    var19 = var19.id_0249(var19.id_0326() * var16);
                    var20 = var20.id_0249(var20.id_0326() * var16);
                }

                if (var19.id_0326() > 0.0F) {
                    class_287 var21 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1321,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1321,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1324,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1321,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1321,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1322,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1322,
                        var24.field_1324,
                        var19
                    );
                    this.id_2772(
                        var21,
                        var9,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1321,
                        var24.field_1320,
                        var24.field_1325,
                        var24.field_1324,
                        var24.field_1323,
                        var24.field_1325,
                        var24.field_1324,
                        var19
                    );
                    class_286.method_43433(var21.method_60800());
                }

                if (var20.id_0326() > 0.0F) {
                    RenderSystem.lineWidth(Float.intBitsToFloat(Integer.rotateLeft(-1079202285 ^ -1080857069, 8)));
                    class_287 var25 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1322, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1322, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1324, var24.field_1323, var24.field_1322, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1324, var24.field_1323, var24.field_1322, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1325, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1325, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1325, var24.field_1324, var24.field_1323, var24.field_1325, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1325, var24.field_1324, var24.field_1323, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1321, var24.field_1323, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1321, var20);
                    this.id_3482(var25, var9, var24.field_1323, var24.field_1322, var24.field_1324, var24.field_1323, var24.field_1325, var24.field_1324, var20);
                    this.id_3482(var25, var9, var24.field_1320, var24.field_1322, var24.field_1324, var24.field_1320, var24.field_1325, var24.field_1324, var20);
                    class_286.method_43433(var25.method_60800());
                    RenderSystem.lineWidth(1.0F);
                }
            }

            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        } else {
            this.id_3453.clear();
        }
    }

    private static void id_3457(Cls_257 var0) {
        int var1 = -1403952751;
        var1 = Integer.rotateLeft(var1 * 1813228307, 3) ^ -315189916;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1604107679;
        if ((var2 ^ var1) != -1604107679) {
            int var10000 = (204612592 ^ var1) - 118357368;
        }

        id_3192();
    }

    protected boolean id_3483() {
        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null && var1.field_1687 != null) {
            if (this.id_3440.id_0525() && this.id_0511) {
                if (System.currentTimeMillis() - this.id_3459 <= 5000L) {
                    return true;
                }

                this.id_0511 = false;
                this.id_3458 = 0;
                Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, "Resuming placement after flag cooldown.");
            }

            if (this.id_3439.id_0525() && var1.field_1755 != null) {
                return true;
            } else {
                return this.id_1842.id_0525() && Cls_766.id_2260() ? true : this.id_3438.id_0525() && var1.field_1761 != null && var1.field_1761.method_2923();
            }
        } else {
            return true;
        }
    }

    private void id_3484() {
        int var2 = -169307727;
        var2 = Integer.rotateLeft(var2 * -1061185675, 25) ^ 1260974351;
        int var3 = var2 ^ -765951335;
        if ((var3 ^ var2) != -765951335) {
            int var10000 = (665850664 ^ var2) + -1820416200;
        }

        class_310 var1 = class_310.method_1551();
        if (var1.field_1724 != null) {
            var1.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        var1.field_1724.method_23317(),
                        var1.field_1724.method_23318(),
                        id_3485(var1.field_1724),
                        id_3486(var1.field_1724),
                        var1.field_1724.method_36455(),
                        var1.field_1724.method_24828(),
                        var1.field_1724.field_5976
                    )
                );
        }
    }

    protected boolean id_3487(List var1, List var2, boolean var3) {
        class_310 var4 = class_310.method_1551();
        if (var4.field_1724 == null || var4.field_1687 == null) {
            return false;
        }

        if (!var1.isEmpty() && !var2.isEmpty() && !this.id_3483()) {
            long var5 = var4.field_1687.method_8510();
            if (var5 < this.id_3452) {
                this.id_3452 = 0L;
            }

            if (this.id_3390.id_1907("Vanilla") && (float)(var5 - this.id_3452) < this.id_0914.id_0175()) {
                return false;
            }

            int var7 = var4.field_1724.method_31548().field_7545;
            int var8 = var7;
            int var9 = 0;
            boolean var10 = false;
            ArrayList<class_2338> var11 = new ArrayList<class_2338>(var1);
            ArrayList var12 = new ArrayList();

            boolean var13;
            do {
                var13 = false;
                ArrayList var14 = new ArrayList();

                for (class_2338 var16 : var11) {
                    if (var9 >= this.id_3393.id_0175() || var3 && this.id_0036.id_1907("Grim Silent") && !this.id_3390.id_1907("Instant") && var9 >= 1) {
                        break;
                    }

                    if (!var4.field_1687.method_8320(var16).method_45474()) {
                        var14.add(var16);
                    } else {
                        class_1511 var17 = this.id_3473(var16);
                        if (var17 != null) {
                            class_2824 var40 = class_2824.method_34206(var17, var4.field_1724.method_5715());
                            var4.field_1724.field_3944.method_52787(var40);
                            var4.field_1724.method_6104(class_1268.field_5808);
                        } else {
                            List var18 = var2;
                            if (this.id_3434.id_0179() && !id_0306.id_3418(var16)) {
                                var18 = this.id_3435.id_3488();
                            }

                            int var19 = this.id_3489(var18);
                            if (var19 != -1) {
                                if (var8 != var19 && !this.id_3427.id_1907("None")) {
                                    if (this.id_3427.id_1907("Silent")) {
                                        id_0432.id_3490(var19);
                                        id_3455 = var7;
                                        var10 = true;
                                    } else if (this.id_3427.id_1907("Normal")) {
                                        id_0432.id_3491(var19);
                                    } else {
                                        this.id_3492(var19, var18);
                                        var10 = true;
                                    }

                                    var8 = var19;
                                }

                                Cls_130 var20 = this.id_2102();
                                id_3493 var21 = id_3493.id_2568;
                                id_2777 var22 = id_0306.id_3494(var16, var19, var20, var21, this.id_3431.id_0175(), this.id_3431.id_0175(), var12, this.id_3433.id_0179());
                                if (var22 != null) {
                                    if (var3) {
                                        if (this.id_0036.id_1907("Grim Silent")) {
                                            Cls_187.id_0613(var22.yaw(), var22.pitch());
                                            if (this.id_3394.id_0179()) {
                                                Cls_772 var23 = new Cls_772(var22.yaw(), var22.pitch());
                                                Moondlc.getInstance().getRotationHandler().id_3495(var23, Cls_299.id_3496, 180.0F, 180.0F, 180.0F, Cls_294.id_3497);
                                            }
                                        } else if (this.id_0036.id_1907("Packet")) {
                                            if (this.id_3394.id_0179()) {
                                                Cls_772 var41 = new Cls_772(var22.yaw(), var22.pitch());
                                                Moondlc.getInstance().getRotationHandler().id_3495(var41, Cls_299.id_3496, 180.0F, 180.0F, 180.0F, Cls_294.id_3497);
                                            }

                                            this.id_3498(var22.yaw(), var22.pitch());
                                        } else if (this.id_0036.id_1907("Custom")) {
                                            float var42 = var22.yaw();
                                            float var24 = var22.pitch();
                                            if (var4.field_1724 != null) {
                                                float var25 = var4.field_1724.method_36454();
                                                float var26 = var4.field_1724.method_36455();
                                                float var27 = id_0406.id_1475(var25, var42);
                                                float var28 = var24 - var26;
                                                float var29 = this.Cls_528.id_0175();
                                                float var30 = this.id_3404.id_0175();
                                                float var31 = this.id_3415.id_0175();
                                                this.id_3454 = Math.min(var29, this.id_3454 + var29 * var31);
                                                this.id_0449 = Math.min(var30, this.id_0449 + var30 * var31);
                                                if (Math.abs(var27) < 1.0F) {
                                                    this.id_3454 = 0.0F;
                                                }

                                                if (Math.abs(var28) < 1.0F) {
                                                    this.id_0449 = 0.0F;
                                                }

                                                float var32 = Math.max(-this.id_3454, Math.min(this.id_3454, var27));
                                                float var33 = Math.max(-this.id_0449, Math.min(this.id_0449, var28));
                                                float var34 = this.Cls_635.id_0175();
                                                var32 *= var34;
                                                var33 *= var34;
                                                float var35 = 0.0F;
                                                float var36 = 0.0F;
                                                float var37 = this.id_3406.id_0175();
                                                float var38 = this.id_0497.id_0175();
                                                if (this.id_3409.id_1907("Random")) {
                                                    if (var37 > 0.0F) {
                                                        var35 = (float)ThreadLocalRandom.current().nextDouble(-var37, var37);
                                                    }

                                                    if (var38 > 0.0F) {
                                                        var36 = (float)ThreadLocalRandom.current().nextDouble(-var38, var38);
                                                    }
                                                } else if (this.id_3409.id_1907("Sine Wave")) {
                                                    float var39 = (float)(System.currentTimeMillis() % 100000L) * 0.001F * this.id_2538.id_0175();
                                                    var35 = (float)Math.sin(var39) * var37;
                                                    var36 = (float)Math.cos(var39 * 1.2F) * var38;
                                                } else if (this.id_3409.id_1907("Noise")) {
                                                    float var54 = (float)(System.currentTimeMillis() % 100000L) * 0.001F * this.id_2538.id_0175();
                                                    var35 = (float)(Math.sin(var54) * Math.sin(var54 * 1.567F) + Math.cos(var54 * 0.345F)) * 0.5F * var37;
                                                    var36 = (float)(Math.cos(var54 * 0.987F) * Math.sin(var54 * 1.234F) + Math.sin(var54 * 0.456F))
                                                        * 0.5F
                                                        * var38;
                                                }

                                                var32 += var35;
                                                var33 += var36;
                                                var42 = var25 + var32;
                                                var24 = Math.max(this.ElytraMotionModule.id_0175(), Math.min(this.id_3418.id_0175(), var26 + var33));
                                            }

                                            Cls_299 var45 = Cls_299.id_3496;
                                            if (this.Cls_163.id_1907("Direct")) {
                                                var45 = Cls_299.id_3499;
                                            } else if (this.Cls_163.id_1907("None")) {
                                                var45 = Cls_299.id_2450;
                                            }

                                            if (this.id_3398.id_1907("Silent")) {
                                                Cls_187.id_0613(var42, var24);
                                                if (this.id_3394.id_0179()) {
                                                    Cls_772 var47 = new Cls_772(var42, var24);
                                                    Moondlc.getInstance()
                                                        .getRotationHandler()
                                                        .id_3495(var47, var45, this.Cls_528.id_0175(), this.id_3404.id_0175(), this.id_1905.id_0175(), Cls_294.id_3497);
                                                }
                                            } else if (this.id_3398.id_1907("Packet")) {
                                                if (this.id_3394.id_0179()) {
                                                    Cls_772 var48 = new Cls_772(var42, var24);
                                                    Moondlc.getInstance()
                                                        .getRotationHandler()
                                                        .id_3495(var48, var45, this.Cls_528.id_0175(), this.id_3404.id_0175(), this.id_1905.id_0175(), Cls_294.id_3497);
                                                }

                                                this.id_3498(var42, var24);
                                            }
                                        }
                                    }

                                    this.id_3500(var22.hitResult());
                                    var9++;
                                    var13 = true;
                                    var12.add(var16);
                                    var14.add(var16);
                                    if (var3 && (this.id_0036.id_1907("Packet") || this.id_0036.id_1907("Custom") && this.id_3398.id_1907("Packet"))) {
                                        this.id_3498(var4.field_1724.method_36454(), var4.field_1724.method_36455());
                                    }

                                    if (!this.id_3441.id_1907("None")) {
                                        boolean var43 = this.id_3441.id_1907("Both") || this.id_3441.id_1907("Fill");
                                        boolean var44 = this.id_3441.id_1907("Both") || this.id_3441.id_1907("Outline");
                                        Cls_349 var46 = var43 ? this.id_3450.id_0337() : new Cls_349(0.0F, 0.0F, 0.0F, 0.0F);
                                        Cls_349 var49 = var44 ? this.id_3451.id_0337() : new Cls_349(0.0F, 0.0F, 0.0F, 0.0F);
                                        this.id_3453.add(new Cls_354(var16, var46, var49, !this.id_3445.id_1907("None")));
                                    }
                                }
                            }
                        }
                    }
                }

                var11.removeAll(var14);
            } while (!(var9 >= this.id_3393.id_0175()) && (!var3 || !this.id_0036.id_1907("Grim Silent") || this.id_3390.id_1907("Instant") || var9 < 1) && var13 && !var11.isEmpty());

            if (var10 && var8 != var7 && !this.id_3427.id_1907("Silent")) {
                this.Cls_807(var7);
            }

            if (var9 > 0) {
                this.id_3452 = var5;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    protected boolean id_3501(List var1, List var2) {
        return this.id_3487(var1, var2, true);
    }

    private int id_3502(List var1) {
        int var7 = id_2160.id_3467(554236688);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -2077486102;
        if ((var8 ^ var7) != -2077486102) {
            int var10000 = (Integer.rotateRight(-1524307718 ^ var7, 7) + 64345473) * -1524307717;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 == null) {
            int var10 = -1;
            if (Cls_834.id_0661() == 0) {
                var10 = ~'꧙';
            }

            return var10;
        } else {
            for (int var3 = -822254202 ^ -822254193; var3 <= 600681699 - 600681655; var3++) {
                class_1799 var4 = id_3503(var2.field_1724.field_7512.method_7611(var3));
                if (!var4.method_7960() && var4.method_7909() instanceof class_1747 var5 && var1.contains(var5.method_7711())) {
                    return var3;
                }
            }

            return -1;
        }
    }

    private void id_3492(int var1, List var2) {
        try {
            int var5 = -1626799844;
            var5 = Integer.rotateLeft(var5 * -1689202881, 6) ^ -149277172;
            var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 14);
            var5 = Integer.rotateRight(var1 ^ var5, 12);
            int var6 = var5 ^ 1744514720;
            if ((var6 ^ var5) != 1744514720) {
                int var10000 = (-118345796 ^ var5) + 1477296921;
            }

            if ((106 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null && var3.field_1761 != null) {
            if (this.id_3427.id_1907("Alternative")) {
                int var4 = this.id_3502(var2);
                if (var4 != -1) {
                    id_3504(var3.field_1761, var3.field_1724.field_7512.field_7763, var4, 0, class_1713.field_7791, var3.field_1724);
                    id_3505(var3.field_1724).field_7545 = 0;
                }
            } else {
                var3.field_1724.method_31548().field_7545 = var1;
                var3.field_1724.field_3944.method_52787(new class_2868(var1));
            }
        }
    }

    private static class_2596 id_3506(class_3965 var0, int var1) {
        return new class_2885(class_1268.field_5808, var0, var1);
    }

    private void Cls_807(int var1) {
        int var3 = -1146621604;
        var3 = Integer.rotateLeft(var3 * 1755943189, 22) ^ 1064664784;
        int var4 = var3 ^ -1915230014;
        if ((var4 ^ var3) != -1915230014) {
            int var10000 = (913316254 ^ var3) + 1062080836;
        }

        if (!id_2099()) {
            Cls_834.id_0022();
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 != null && var2.field_1761 != null) {
            if (id_3507(this.id_3427, "Alternative")) {
                var2.field_1761.method_2906(var2.field_1724.field_7512.field_7763, var1, 0, class_1713.field_7791, var2.field_1724);
            } else {
                id_3508(var2.field_1724).field_7545 = var1;
                var2.field_1724.field_3944.method_52787(new class_2868(var1));
            }
        }
    }

    private void id_3500(class_3965 var1) {
        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 != null && var2.field_1761 != null) {
            class_2248 var3 = var2.field_1687.method_8320(var1.method_17777()).method_26204();
            boolean var4 = Cls_187.id_3509(var3) && !var2.field_1724.method_5715();
            if (var4) {
                var2.field_1724.field_3944.method_52787(new class_2848(var2.field_1724, class_2849.field_12979));
            }

            if (!this.id_3420.id_1907("Packet") && !this.id_3427.id_1907("Silent")) {
                var2.field_1761.method_2896(var2.field_1724, class_1268.field_5808, var1);
            } else {
                Cls_430.id_3510(varSeq -> id_3506(var1, varSeq));
            }

            var2.field_1724.method_6104(class_1268.field_5808);
            if (var4) {
                var2.field_1724.field_3944.method_52787(new class_2848(var2.field_1724, class_2849.field_12984));
            }
        }
    }

    protected int id_3489(List var1) {
        try {
            int var7 = 602069758;
            var7 = Integer.rotateLeft(var7 * -1813293025, 3) ^ 1054065165;
            int var8 = var7 ^ 1966888035;
            if ((var8 ^ var7) != 1966888035) {
                int var10000 = (1457426077 ^ var7) - -380229137;
            }

            if ((898 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (id_3511()) {
            throw null;
        }

        class_310 var2 = class_310.method_1551();
        if (var2.field_1724 == null) {
            return -1;
        }

        for (int var3 = 0; var3 <= (Integer.reverse(-1795172990) ^ 1101791009); var3++) {
            class_1799 var4 = id_3512(var2.field_1724.method_31548(), var3);
            if (!var4.method_7960() && id_3513(var4) instanceof class_1747 var5 && var1.contains(id_3514(var5))) {
                return var3;
            }
        }

        return -1;
    }

    private void id_3498(float var1, float var2) {
        int var4 = id_2160.id_3467(-270868119);
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 3);
        var4 = Float.floatToIntBits(var1) ^ var4;
        int var5 = var4 ^ -1335315831;
        if ((var5 ^ var4) != -1335315831) {
            int var10000 = Integer.rotateLeft(1605522400 ^ var4, 14) + -1695168677;
        }

        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null) {
            var3.field_1724
                .field_3944
                .method_52787(
                    new class_2830(
                        var3.field_1724.method_23317(),
                        var3.field_1724.method_23318(),
                        var3.field_1724.method_23321(),
                        var1,
                        var2,
                        id_3515(var3.field_1724),
                        var3.field_1724.field_5976
                    )
                );
        }
    }

    private void id_3482(class_287 var1, Matrix4f var2, double var3, double var5, double var7, double var9, double var11, double var13, Cls_349 var15) {
        try {
            int var20 = -385514286;
            var20 = Integer.rotateLeft(var20 * -1214188565, 6) ^ -1100459743;
            var20 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var20, 17);
            var20 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var20;
            int var21 = var20 ^ 1881690928;
            if ((var21 ^ var20) != 1881690928) {
                int var10000 = (-1725048862 ^ var20) - 1072646507;
            }

            if ((834 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var22) {
            throw null;
        }

        int var16 = (int)var15.id_0349();
        int var17 = (int)var15.id_0325();
        int var18 = (int)var15.id_0352();
        int var19 = (int)var15.id_0326();
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_1336(var16, var17, var18, var19);
        var1.method_22918(var2, (float)var9, (float)var11, (float)var13).method_1336(var16, var17, var18, var19);
    }

    private static String id_3516(String var0, int var1, int var2, int var3) {
        int var4 = 1044296121;
        var4 = Integer.rotateLeft(var4 * 117978779, 15) ^ -888039079;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 4);
        int var5 = var4 ^ 1756200420;
        if ((var5 ^ var4) != 1756200420) {
            int var10000 = (1452526685 ^ var4) - -324149608;
        }

        return id_3517(var0, var1, var2, var3);
    }

    private static boolean id_3507(Cls_575 var0, String var1) {
        int var2 = -809081650;
        var2 = Integer.rotateLeft(var2 * 1380133317, 14) ^ -723124786;
        int var3 = var2 ^ -1837817169;
        if ((var3 ^ var2) != -1837817169) {
            int var10000 = (1572030049 ^ var2) + 1587552704;
        }

        return var0.id_1907(var1);
    }

    private static int id_3518(int var0, int var1) {
        int var2 = 1319037685;
        var2 = Integer.rotateLeft(var2 * 217210439, 14) ^ -189303720;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1155304574;
        if ((var3 ^ var2) != 1155304574) {
            int var10000 = (172123787 ^ var2) + 1157741993;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String Cls_153(String var0, int var1, int var2, int var3) {
        int var4 = id_2160.id_3467(1663106130);
        var4 = var1 ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ 1025088040;
        if ((var5 ^ var4) != 1025088040) {
            int var10000 = (Integer.rotateRight(1580820090 ^ var4, 14) + 1834027009) * 1580820091;
        }

        return id_3517(var0, var1, var2, var3);
    }

    private static class_1799 id_3512(class_1661 var0, int var1) {
        int var2 = -1331544181;
        var2 = Integer.rotateLeft(var2 * -838984027, 3) ^ -1368742100;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 968609713;
        if ((var3 ^ var2) != 968609713) {
            int var10000 = (-1994788806 ^ var2) - 1438966393;
        }

        return var0.method_5438(var1);
    }

    private static float id_3468(Cls_349 var0) {
        int var1 = -546332481;
        var1 = Integer.rotateLeft(var1 * 252767715, 23) ^ -35087632;
        int var2 = var1 ^ 486518435;
        if ((var2 ^ var1) != 486518435) {
            int var10000 = (-1013969380 ^ var1) - -1895091420;
        }

        return var0.id_0326();
    }

    private static void id_3504(class_636 var0, int var1, int var2, int var3, class_1713 var4, class_1657 var5) {
        int var6 = -1724998620;
        var6 = Integer.rotateLeft(var6 * -281821727, 4) ^ -1706127747;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1422533492;
        if ((var7 ^ var6) != 1422533492) {
            int var10000 = (-840646832 ^ var6) + 1602853219;
        }

        var0.method_2906(var1, var2, var3, var4, var5);
    }

    private static class_1661 id_3505(class_746 var0) {
        int var1 = id_2160.id_3467(-1686300949);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ -2117373719;
        if ((var2 ^ var1) != -2117373719) {
            int var10000 = Integer.rotateRight(448161282 ^ var1, 6) + 1081342329;
        }

        return var0.method_31548();
    }

    private static class_1661 id_3508(class_746 var0) {
        int var1 = -1054759155;
        var1 = Integer.rotateLeft(var1 * 757002511, 27) ^ 1292775111;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1980006972;
        if ((var2 ^ var1) != -1980006972) {
            int var10000 = (1222302409 ^ var1) + 952980568;
        }

        return var0.method_31548();
    }

    private static String id_3517(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -2011655288;
            var6 = Integer.rotateLeft(var6 * 454002457, 24) ^ -698121981;
            var6 = Integer.rotateLeft(var1 ^ var6, 2);
            var6 = Integer.rotateRight(var2 ^ var6, 8);
            int var7 = var6 ^ 172143107;
            if ((var7 ^ var6) != 172143107) {
                int var10000 = (-2108022389 ^ var6) - 2105856642;
            }

            if ((932 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 626294671) + var5 ^ id_3463, 26) ^ var2 + id_3464);
        }

        return new String(var4);
    }

    private static class_1792 id_3513(class_1799 var0) {
        int var1 = id_2160.id_3467(454925103);
        int var2 = var1 ^ 1851490332;
        if ((var2 ^ var1) != 1851490332) {
            int var10000 = (Integer.rotateRight(1967528755 ^ var1, 17) + 937093736) * 1967528755;
        }

        return var0.method_7909();
    }

    private static float id_3486(class_746 var0) {
        int var1 = 133344922;
        var1 = Integer.rotateLeft(var1 * 1465866495, 18) ^ 93546414;
        int var2 = var1 ^ 1495685711;
        if ((var2 ^ var1) != 1495685711) {
            int var10000 = (1591014613 ^ var1) + -1869772183;
        }

        return var0.method_36454();
    }

    private static class_310 id_3471() {
        int var0 = -2100044603;
        var0 = Integer.rotateLeft(var0 * 221006637, 18) ^ 434611748;
        int var1 = var0 ^ 616662145;
        if ((var1 ^ var0) != 616662145) {
            int var10000 = (-1508747196 ^ var0) + -475217401;
        }

        return class_310.method_1551();
    }

    private static boolean id_3511() {
        int var0 = -484234060;
        var0 = Integer.rotateLeft(var0 * 1662988071, 13) ^ 1796045263;
        int var1 = var0 ^ 1365294665;
        if ((var1 ^ var0) != 1365294665) {
            int var10000 = (-1304194307 ^ var0) + -115223266;
        }

        return Cls_834.id_0025();
    }

    private static class_2248 id_3514(class_1747 var0) {
        int var1 = 464892864;
        var1 = Integer.rotateLeft(var1 * 1793404841, 11) ^ -1001669856;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ 97560797;
        if ((var2 ^ var1) != 97560797) {
            int var10000 = (509942557 ^ var1) + 700893781;
        }

        return var0.method_7711();
    }

    private static String[] id_3470(String var0) {
        int var5 = -909324982;
        var5 = Integer.rotateLeft(var5 * -377239865, 17) ^ 1522577127;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 5);
        int var6 = var5 ^ 1650787204;
        if ((var6 ^ var5) != 1650787204) {
            int var10000 = (-1414934834 ^ var5) + 1766502237;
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

    private static class_1799 id_3503(class_1735 var0) {
        int var1 = id_2160.id_3467(-207936342);
        int var2 = var1 ^ -913230050;
        if ((var2 ^ var1) != -913230050) {
            int var10000 = (Integer.rotateLeft(973738932 ^ var1, 10) - 194380295) * 973738933;
        }

        return var0.method_7677();
    }

    private static void id_3472(int var0) {
        int var1 = id_2160.id_3467(-1802364341);
        int var2 = var1 ^ -594342704;
        if ((var2 ^ var1) != -594342704) {
            int var10000 = (Integer.rotateRight(1208030875 ^ var1, 12) + -1132504064) * 1208030875;
        }

        id_0432.id_3490(var0);
    }

    private static boolean id_3515(class_746 var0) {
        int var1 = -760461547;
        var1 = Integer.rotateLeft(var1 * -115809569, 28) ^ -547630951;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1957927819;
        if ((var2 ^ var1) != -1957927819) {
            int var10000 = (1507861344 ^ var1) - -767339566;
        }

        return var0.method_24828();
    }

    private static double id_3485(class_746 var0) {
        int var1 = 1850492310;
        var1 = Integer.rotateLeft(var1 * -1081428575, 8) ^ -1537387191;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 284412147;
        if ((var2 ^ var1) != 284412147) {
            int var10000 = (2126482789 ^ var1) + -54237721;
        }

        return var0.method_23321();
    }

    private static boolean id_3519(Cls_575 var0, String var1) {
        int var2 = -247563431;
        var2 = Integer.rotateLeft(var2 * 335756955, 7) ^ 1766953781;
        int var3 = var2 ^ 1252687603;
        if ((var3 ^ var2) != 1252687603) {
            int var10000 = (-1147927126 ^ var2) - -1100400806;
        }

        return var0.id_1907(var1);
    }

    private static boolean id_3520(Cls_575 var0, String var1) {
        int var2 = -1525409662;
        var2 = Integer.rotateLeft(var2 * 1411199765, 18) ^ -798602914;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1990351455;
        if ((var3 ^ var2) != 1990351455) {
            int var10000 = (-743030051 ^ var2) - -1943796860;
        }

        return var0.id_1907(var1);
    }

    private static boolean id_3477(long var0, long var2, Cls_354 var4) {
        int var5 = 2138498453;
        var5 = Integer.rotateLeft(var5 * -26302579, 8) ^ 1632608394;
        var5 = Integer.rotateRight((var4 != null ? System.identityHashCode(var4) : 0) ^ var5, 7);
        int var6 = var5 ^ 502196979;
        if ((var6 ^ var5) != 502196979) {
            int var10000 = (1654132582 ^ var5) + 1321750729;
        }

        return var0 - var4.id_1982 > var2;
    }

    private static class_4588 id_2348(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 834302535;
        var5 = Integer.rotateLeft(var5 * -1826412227, 8) ^ 120779994;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 1645811397;
        if ((var6 ^ var5) != 1645811397) {
            int var10000 = (1403217026 ^ var5) - 805518317;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static boolean id_2099() {
        int var0 = -1624082252;
        var0 = Integer.rotateLeft(var0 * -1549458931, 6) ^ 1626323625;
        int var1 = var0 ^ 715937033;
        if ((var1 ^ var0) != 715937033) {
            int var10000 = (-1247924803 ^ var0) + 1778501854;
        }

        return Cls_834.id_0021();
    }

    private boolean Cls_646() {
        int var1 = -488438542;
        var1 = Integer.rotateLeft(var1 * -249397485, 8) ^ -615380910;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -34318976;
        if ((var2 ^ var1) != -34318976) {
            int var10000 = (521621874 ^ var1) - -39998099;
        }

        return !this.id_3390.id_1907("Vanilla");
    }

    private static String id_3521(String var0, int var1, int var2, int var3) {
        int var4 = -1536787902;
        var4 = Integer.rotateLeft(var4 * -1682947733, 3) ^ 448427859;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 18);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 2143829347;
        if ((var5 ^ var4) != 2143829347) {
            int var10000 = (-609335519 ^ var4) - 1456019969;
        }

        return id_3517(var0, var1, var2, var3);
    }

    protected Cls_130 id_2102() {
        Cls_130 var1 = null;
        int var4 = 0;
        int var2 = id_2160.id_3467(905210262);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 6);
        int var3 = Integer.reverse(Integer.reverse(2973802 + var2));

        while (true) {
            var4 = var3 - var2;
            switch (var4 & 15) {
                case 0:
                    if (var4 == 267312416) {
                        int var103 = (Integer.rotateLeft(1584616593 ^ var2, 14) + 1951718602) * 1584616593;
                        var103 = (int)(-7151159115978052785L ^ var2 ^ 587863899831309394L);
                        var1 = Cls_130.id_2671;

                        try {
                            var4 -= 2;
                            if ((-539072357941922607L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = -1967373310 + var2 + -570688379 - -570688379;
                        } catch (UnsupportedOperationException var8) {
                            var3 = -1967373310 + var2;
                        }
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == 403312961) {
                        int var99 = (Integer.rotateLeft(535876345 ^ var2, 6) + -494458014) * 535876345;
                        var99 = (int)(-2503301260940874929L ^ var2 ^ 358180318835382101L);
                        if (!id_3519(this.id_0302, "Vanilla")) {
                            try {
                                var4 -= 5;
                                if ((8078557587790735727L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = -1190223993 + var2 + 758172481 - 758172481;
                            } catch (UnsupportedOperationException var9) {
                                var3 = -1190223993 + var2 + -1768633765 - -1768633765;
                            }
                        } else {
                            var99 = (int)(-8680124536450226921L ^ var2 ^ -287507150081056059L);
                            var3 = -1419920009 + var2 ^ 1484882988 ^ 1484882988;
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -788940350) {
                        int var95 = (Integer.rotateLeft(1096139705 ^ var2, 11) + -306163038) * 1096139705;
                        var95 = (int)(-8942058120749454513L ^ var2 ^ 2772109719106005535L);
                        var3 = Integer.reverse(Integer.reverse(411519536 + var2));
                        var95 = Integer.rotateRight(-1093690682 ^ var2, 10) - 528571701;
                        var3 = 2973802 + var2;
                        var95 = Integer.rotateLeft(-1668868380 ^ var2, 6) - -122067753;
                        continue;
                    }

                    if (var4 == 212745442) {
                        int var91 = (Integer.rotateLeft(1742268916 ^ var2, 15) - -1750993977) * 1742268917;
                        var3 = 1673854098 + var2 ^ 1011075451 ^ 1011075451;
                        var91 = Integer.rotateLeft(1132251009 ^ var2, 11) + 813287386;
                        var91 = (int)(-9093214340771419313L ^ var2 ^ 3317045274017836621L);
                        var3 = -15484614 + var2;
                        var91 = (Integer.rotateRight(196318546 ^ var2, 4) + 1864152105) * 196318547;
                        var3 = 2973802 + var2 ^ 1166417675 ^ 1166417675;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -1967373310) {
                        return var1;
                    }

                    if (var4 == -610115070) {
                        int var89 = (Integer.rotateLeft(-1468143248 ^ var2, 8) + 1805444043) * -1468143247;
                        var3 = Integer.reverse(Integer.reverse(-195433969 + var2));
                        var89 = Integer.rotateRight(-685576629 ^ var2, 13) + 295205456;

                        try {
                            var4 += 3;
                            if ((9186345483086703779L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (int)(2973802 + var2 ^ 657209227504084125L ^ 657209227504084125L);
                        } catch (ArithmeticException var6) {
                            var3 = Integer.reverse(Integer.reverse(2973802 + var2));
                        }

                        var4 += 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == -1439657613) {
                        int var87 = (Integer.rotateLeft(-1649354371 ^ var2, 6) - 482866526) * -1649354371;
                        var87 = (int)(6846165500986452815L ^ var2 ^ 1436792429590680533L);
                        var3 = (int)(2973802 + var2 ^ -6292251993085580364L ^ -6292251993085580364L);
                        continue;
                    }

                    if (var4 == 271525939) {
                        int var85 = (Integer.rotateLeft(1126169520 ^ var2, 11) + 624761227) * 1126169521;
                        var3 = (int)(-701747552 + var2 ^ 1247793341775852051L ^ 1247793341775852051L);
                        var85 = (Integer.rotateRight(1713073075 ^ var2, 15) + 1638902248) * 1713073075;
                        var3 = 2973802 + var2 + 840360817 - 840360817;
                        var4 += 4;
                        continue;
                    }

                    int var83 = (Integer.rotateLeft(-1435146319 ^ var2, 8) + -1466618454) * -1435146319;
                    var83 = (int)(7550224904110795599L ^ var2 ^ 7955752890209500254L);
                    break;
                case 5:
                    if (var4 == -721018651) {
                        int var81 = (Integer.rotateRight(-1509803822 ^ var2, 7) + 513966249) * -1509803821;
                        var81 = (int)(6062112081936206858L ^ var2 ^ 1788822273783956880L);
                        var3 = 2973802 + var2;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -671935467) {
                        int var78 = (Integer.rotateLeft(-1348618960 ^ var2, 8) + 1215729675) * -1348618959;
                        var3 = -47747774 + var2 ^ -909189448 ^ -909189448;
                        var78 = (Integer.rotateRight(1092959419 ^ var2, 11) + -404751904) * 1092959419;
                        var3 = -1486845375 + var2 + -86477501 - -86477501;
                        var78 = Integer.rotateLeft(-102240504 ^ var2, 18) + 1198756147;
                        var3 = 2973802 + var2 ^ 1305895158 ^ 1305895158;
                        var4++;
                        continue;
                    }

                    int var76 = (Integer.rotateLeft(-637115339 ^ var2, 14) - 1797505446) * -637115339;
                    var76 = (int)(1780269889095002959L ^ var2 ^ 7593213120206183608L);
                    break;
                case 6:
                    if (var4 == -872383626) {
                        int var75 = (Integer.rotateRight(94293398 ^ var2, 3) - -1298627483) * 94293399;

                        try {
                            var4 += 4;
                            var3 = Integer.reverse(Integer.reverse(2973802 + var2));
                        } catch (IllegalStateException var5) {
                            var3 = (int)(2973802 + var2 ^ 873750582418294211L ^ 873750582418294211L);
                        }

                        var4 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -1190223993) {
                        int var72 = Integer.rotateLeft(-1384034328 ^ var2, 8) + 117853267;
                        var1 = Cls_130.id_2673;
                        var72 = (int)(-1407155000069683762L ^ var2 ^ 8252834699013682464L);
                        var3 = -569404826 + var2 + -492560279 - -492560279;
                        var72 = (int)(-5470539904625061608L ^ var2 ^ -8894201614331099656L);
                        var3 = Integer.reverse(Integer.reverse(-1967373310 + var2));
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -1419920009) {
                        int var69 = (Integer.rotateRight(-1487817034 ^ var2, 7) - 1195556677) * -1487817033;
                        var1 = Cls_130.id_2672;
                        var3 = (int)(-133312076 + var2 ^ -2872584005149564507L ^ -2872584005149564507L);
                        var69 = Integer.rotateLeft(1777239777 ^ var2, 16) + -666897286;
                        var69 = (int)(-6098954869340312753L ^ var2 ^ -5996398755384329367L);
                        var3 = -1967373310 + var2 + -683198037 - -683198037;
                        var4 += 5;
                        continue;
                    }
                    break;
                case 10:
                    if (var4 == 2973802) {
                        int var66 = (Integer.rotateLeft(-1213734255 ^ var2, 9) + 1102188234) * -1213734255;
                        var66 = (int)(8436733779234843471L ^ var2 ^ 7217162551320725499L);
                        if (id_3520(this.id_0302, "Grim")) {
                            var3 = -133803401 + var2;
                            var66 = Integer.rotateRight(382844334 ^ var2, 5) - -943483059;
                            var3 = (int)(267312416 + var2 ^ 8325331153623255511L ^ 8325331153623255511L);
                        } else {
                            try {
                                var4++;
                                if ((7012925651371375851L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = (int)(-2066538325 + var2 ^ 8688969086465593131L ^ 8688969086465593131L);
                            } catch (ArithmeticException var12) {
                                var3 = -2066538325 + var2;
                            }
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var4 == -2066538325) {
                        int var63 = Integer.rotateRight(1509984230 ^ var2, 14) - -361884651;
                        if (this.id_0302.id_1907(id_3517("떞둹됿들뒮띹", 174254298 - -1431883599, id_3518(1878099265 ^ 986000491, 1), 125270547 + -759520302))) {
                            var63 = (int)(8201930282456317264L ^ var2 ^ -4236356643244781961L);
                            var3 = -1294713634 + var2 + -503337844 - -503337844;
                            var63 = (int)(-3669446432988693167L ^ var2 ^ -98372794210568202L);
                            var3 = 3315614 + var2;
                            var4++;
                        } else {
                            try {
                                if ((5063290457383680011L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(Integer.reverse(403312961 + var2));
                            } catch (IllegalStateException var11) {
                                var3 = Integer.reverse(Integer.reverse(403312961 + var2));
                            }

                            var4--;
                        }
                        continue;
                    }

                    if (var4 == 1024617579) {
                        int var62 = Integer.rotateRight(-198329654 ^ var2, 17) + -1780007503;

                        try {
                            var4 -= 2;
                            if ((8453016528127389543L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(Integer.reverse(2973802 + var2));
                        } catch (IllegalArgumentException var7) {
                            var3 = (int)(2973802 + var2 ^ 8663159212181414416L ^ 8663159212181414416L);
                        }

                        var4 -= 4;
                        continue;
                    }

                    int var61 = (Integer.rotateLeft(-962319748 ^ var2, 11) - 306103359) * -962319747;
                    break;
                case 12:
                    if (var4 == 1632156652) {
                        int var57 = Integer.rotateLeft(-1151905235 ^ var2, 10) - -1276079442;
                        var57 = (int)(8783703794573962063L ^ var2 ^ 382950116786003482L);
                        var3 = 2973802 + var2 ^ -1536658749 ^ -1536658749;
                        var57 = (Integer.rotateLeft(1899166097 ^ var2, 17) + -1182148662) * 1899166097;
                        var57 = (int)(-5512309546987230385L ^ var2 ^ 5920125858637990609L);
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 442275324) {
                        int var53 = Integer.rotateLeft(1891375464 ^ var2, 17) + -1423658285;
                        var3 = (int)(1561975119 + var2 ^ 3361454817079461532L ^ 3361454817079461532L);
                        var53 = (Integer.rotateRight(372232246 ^ var2, 5) - -1272457787) * 372232247;
                        var3 = 2973802 + var2;
                        var53 = (Integer.rotateLeft(1312276213 ^ var2, 12) - 2099101414) * 1312276213;
                        var53 = (int)(-8321226284649354417L ^ var2 ^ -2530878842122750757L);
                        var4 += 3;
                        continue;
                    }
                    break;
                case 13:
                    if (var4 == -549605363) {
                        int var51 = Integer.rotateRight(549192846 ^ var2, 7) - -81646483;
                        var3 = (int)(2973802 + var2 ^ 1965104435794297900L ^ 1965104435794297900L);
                        var51 = Integer.rotateRight(-66363962 ^ var2, 18) - -1984038347;
                        var4 += 5;
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == 3315614) {
                        int var50 = (Integer.rotateLeft(-924797636 ^ var2, 12) - 1469288831) * -924797635;
                        var1 = Cls_130.id_0244;

                        try {
                            var4 += 3;
                            var3 = -1967373310 + var2;
                        } catch (ArithmeticException var10) {
                            var3 = Integer.reverse(Integer.reverse(-1967373310 + var2));
                        }

                        var4 += 2;
                        continue;
                    }
                    break;
                case 15:
                    if (var4 == 528277199) {
                        int var46 = (Integer.rotateLeft(535798069 ^ var2, 6) - -496884570) * 535798069;
                        var46 = (int)(-2495822090790966449L ^ var2 ^ -2062504480876259477L);
                        var3 = 349272435 + var2 + 1868130970 - 1868130970;
                        var46 = Integer.rotateLeft(-425778163 ^ var2, 15) - -240976690;
                        var46 = (int)(2606891698748713807L ^ var2 ^ -1652676914785426038L);
                        var3 = Integer.reverse(Integer.reverse(2973802 + var2));
                        continue;
                    }

                    if (var4 == 732406367) {
                        int var10000 = (Integer.rotateRight(-2040334145 ^ var2, 3) - 1247395420) * -2040334145;
                        var1 = Cls_130.id_2673;
                        var3 = (int)(-1967373310 + var2 ^ -1063798092102030828L ^ -1063798092102030828L);
                        continue;
                    }
            }

            int var102 = (Integer.rotateRight(1322022167 ^ var2, 12) - -1893741308) * 1322022167;
            var3 = 2973802 + var2 ^ -1670994132 ^ -1670994132;
        }
    }
}
