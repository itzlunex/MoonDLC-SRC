package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import net.minecraft.class_811;

@ModuleInfo(name = "SwingAnimation", category = ModuleCategory.Cls_213, desc = "Changes first-person item swing animations")
public class SwingAnimationModule extends ModuleBase {
    private static SwingAnimationModule id_2008;
    public final Cls_575 id_10637 = new Cls_575(this, "Mode");
    public final Cls_743 id_10962 = new Cls_743(this.id_10637, "Mode 1");
    public final Cls_743 id_8514 = new Cls_743(this.id_10637, "Mode 2");
    public final Cls_743 id_0305 = new Cls_743(this.id_10637, "Mode 3");
    public final Cls_743 id_4458 = new Cls_743(this.id_10637, "Mode 4");
    public final Cls_743 id_10963 = new Cls_743(this.id_10637, "Mode 5");
    public final Cls_743 id_2082 = new Cls_743(this.id_10637, "Module 1");
    public final Cls_743 id_4205 = new Cls_743(this.id_10637, "Module 2");
    public final Cls_743 id_10964 = new Cls_743(this.id_10637, "Module 3");
    public final Cls_743 id_10513 = new Cls_743(this.id_10637, "Module 4");
    public final Cls_743 id_1462 = new Cls_743(this.id_10637, "Module 5");
    public final Cls_743 id_4110 = new Cls_743(this.id_10637, "Module 6");
    public final Cls_743 id_9883 = new Cls_743(this.id_10637, "Module 7");
    public final Cls_743 id_10965 = new Cls_743(this.id_10637, "Module 8");
    public final Cls_743 id_10966 = new Cls_743(this.id_10637, "360");
    public final Cls_743 id_2233 = new Cls_743(this.id_10637, "Slant");
    public final Cls_743 id_6104 = new Cls_743(this.id_10637, "Triangle");
    public final Cls_743 id_10967 = new Cls_743(this.id_10637, "Shift");
    public final Cls_743 id_10968 = new Cls_743(this.id_10637, "Break");
    public final Cls_743 id_7395 = new Cls_743(this.id_10637, "Lunge");
    public final Cls_743 id_10969 = new Cls_743(this.id_10637, "Spear");
    public final Cls_743 id_10970 = new Cls_743(this.id_10637, "Down");
    public final Cls_743 id_1132 = new Cls_743(this.id_10637, "Jelly");
    public final Cls_743 Cls_698 = new Cls_743(this.id_10637, "Shake");
    public final Cls_214 id_3948 = new Cls_214(this, "Only wi".concat("th aura")).id_0305(false);
    public final Cls_366 id_10971 = new Cls_366(this, "Legacy Strength", this::id_10972)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1894832563 ^ 1911970227, 6)))
        .id_0155(Float.intBitsToFloat(1965279343 + -848152687))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(2009866458 ^ 1157567533, 22)))
        .id_0157(Float.intBitsToFloat(-1776169586 ^ -679359090));
    private final Cls_366 id_10973 = new Cls_366(this, "Swing St".concat("rength"))
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(648837689 + 443778503))
        .id_0156(Float.intBitsToFloat(Integer.reverse(873097881) ^ -1533371167))
        .id_0157(Float.intBitsToFloat(1134588559 + -44069519));
    private final Cls_366 id_10974 = new Cls_366(this, "Angle", this::id_10975)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(76789799 + 1059080153))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-2075953010 + -1098610830));
    private final Cls_366 id_6153 = new Cls_366(this, "Turn", this::id_10976)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1527064608) ^ -983605467))
        .id_0155(Float.intBitsToFloat(1756816339 + -637723603))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1188515069) ^ -3337059))
        .id_0157(0.0F);
    private final Cls_366 id_10977 = new Cls_366(this, "Down St".concat("rength"))
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-1912001797 ^ 663794524, 27)))
        .id_0157(0.0F);
    private final Cls_366 id_10978 = new Cls_366(this, "Distance")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(416170690 ^ -736250354, 12)))
        .id_0156(Float.intBitsToFloat(-1531301701 - 1754683825))
        .id_0157(Float.intBitsToFloat(1561755144 + -513179144));
    private final Cls_214 id_5647 = new Cls_214(this, "Smooth Motion").id_0305(true);
    private final Cls_366 id_7705 = new Cls_366(this, "Smooth Amount", this::id_10979)
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1276998555) ^ -1686271232))
        .id_0157(Float.intBitsToFloat(-326731603 - -1386212793));
    private final Cls_366 id_4804 = new Cls_366(this, "Motion Curve")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-63632562) ^ 1278659161))
        .id_0155(Float.intBitsToFloat(-1477239507 - 1741888813))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-536886671) ^ -1290849482))
        .id_0157(1.0F);
    private final Cls_214 id_10980 = new Cls_214(this, "Custom Position").id_0305(false);
    private final Cls_214 id_10786 = new Cls_214(this, "Offsets onl".concat("y with aura"), this::id_10981).id_0305(false);
    private final Cls_366 id_7788 = new Cls_366(this, "Right X", this::id_9499)
        .id_0154(Float.intBitsToFloat(-1046445870 + -25198802))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1577109510) ^ 533528453))
        .id_0156(Float.intBitsToFloat(-2134349555 ^ -1115380288))
        .id_0157(0.0F);
    private final Cls_366 id_10409 = new Cls_366(this, "Right Y", this::id_10982)
        .id_0154(Float.intBitsToFloat(Integer.reverse(1950635613) ^ 2053775918))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(590138395 ^ -1162520991, 23)))
        .id_0157(0.0F);
    private final Cls_366 id_9727 = new Cls_366(this, "Right Z", this::id_10983)
        .id_0154(Float.intBitsToFloat(935410223 + -2009152047))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-262175537) ^ -831703358))
        .id_0157(0.0F);
    private final Cls_366 id_8979 = new Cls_366(this, "Left X", this::id_10984)
        .id_0154(Float.intBitsToFloat(775607082 ^ -300231894))
        .id_0155(Float.intBitsToFloat(356785601 + 719053375))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(93845400 ^ -1674551807, 11)))
        .id_0157(0.0F);
    private final Cls_366 id_10985 = new Cls_366(this, "Left Y", this::id_4294)
        .id_0154(Float.intBitsToFloat(Integer.reverse(1751597841) ^ 1220732438))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(1272261930 + -243818589))
        .id_0157(0.0F);
    private final Cls_366 id_9447 = new Cls_366(this, "Left Z", this::id_8799)
        .id_0154(Float.intBitsToFloat(52518261 ^ -1021223563))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1700094366 ^ -1020066048, 25)))
        .id_0157(0.0F);
    private final Cls_214 id_0647 = new Cls_214(this, "Item 360").id_0305(false);
    private final Cls_575 id_1000 = new Cls_575(this, "Spin Axis", this::id_10986);
    private final Cls_743 id_3080 = new Cls_743(this.id_1000, "X");
    private final Cls_743 id_10987 = new Cls_743(this.id_1000, "Y");
    private final Cls_743 id_0082 = new Cls_743(this.id_1000, "Z");
    private final Cls_366 id_10414 = new Cls_366(this, "Spin Speed", this::id_7092)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1439792800) ^ 953006232))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(829708191 ^ 829740319, 15)))
        .id_0156(Float.intBitsToFloat(-804879325 - -1841711274))
        .id_0157(Float.intBitsToFloat(-2029422477 ^ -949019115));
    public final Cls_214 id_1289 = new Cls_214(this, "Slow").id_0305(false);
    public final Cls_366 id_10988 = new Cls_366(this, "Speed", this::id_9750)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(2027195952 ^ 2027259664, 14)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(166815861 - -927897483));
    private boolean id_8598 = true;
    private int id_0465 = 0;
    private int id_10989 = 0;
    private static final int id_9377 = 789934498;
    private static final int Cls_175 = 2095122996;
    private static final int id_5348 = -2113209461;
    private static final int id_10990 = -1586595426;
    private static final int tf4a4x43nf = 439879839;
    private static final int gp5ahlk = -2074726131;

    public SwingAnimationModule() {
        id_2008 = this;
    }



    private float id_6949(float var1) {
        int var2 = 924360302;
        var2 = Integer.rotateLeft(var2 * 446686651, 19) ^ -845463240;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1620176975;
        if ((var3 ^ var2) != 1620176975) {
            int var10000 = (1468624417 ^ var2) + -510149817;
        }

        return var1 < Float.intBitsToFloat(97736254 - -959228354)
            ? Float.intBitsToFloat(Integer.reverse(729616403) ^ -2004304172) * var1 * var1 * var1
            : 1.0F
                - (float)Math.pow(
                        Float.intBitsToFloat(-970394656 + -103347168) * var1 + 2.0F, Double.longBitsToDouble(114525473332782384L ^ 4728463291573855536L)
                    )
                    / 2.0F;
    }

    private void id_2773(class_4587 var1, class_1306 var2, float var3) {
        int var4 = var2 == class_1306.field_6183 ? 1 : -1;
        var1.method_46416(var4 * 0.56F, -0.52F + var3 * -0.6F, -0.72F);
    }

    private static class_1309 Cls_806() {
        int var0 = -1107059975;
        var0 = Integer.rotateLeft(var0 * -1291966663, 17) ^ -1594078609;
        int var1 = var0 ^ -1669782008;
        if ((var1 ^ var0) != -1669782008) {
            int var10000 = (578469105 ^ var0) + -1947589394;
        }

        return Cls_052.id_1118();
    }

    private void id_10991(class_4587 var1, float var2, class_1306 var3, class_1799 var4) {
        float var5 = mc.field_1724.method_6014() - var2 + 1.0F;
        float var6 = var5 / var4.method_7935(mc.field_1724);
        if (var6 < 0.8F) {
            float var7 = class_3532.method_15379(class_3532.method_15362(var5 / 4.0F * 3.1415927F) * 0.1F);
            var1.method_46416(0.0F, var7, 0.0F);
        }

        float var9 = 1.0F - (float)Math.pow(var6, 27.0);
        int var8 = var3 == class_1306.field_6183 ? 1 : -1;
        var1.method_46416(var9 * 0.6F * var8, var9 * -0.5F, var9 * 0.0F);
        var1.method_22907(class_7833.field_40716.rotationDegrees(var8 * var9 * 90.0F));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var9 * 10.0F));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var8 * var9 * 30.0F));
    }

    private static boolean id_7404(Cls_214 var0) {
        int var1 = -2030612900;
        var1 = Integer.rotateLeft(var1 * -2135402465, 18) ^ 802071070;
        int var2 = var1 ^ -780184195;
        if ((var2 ^ var1) != -780184195) {
            int var10000 = (1468537633 ^ var1) + 758596486;
        }

        return var0.id_0179();
    }

    private static Cls_743 id_1553(Cls_575 var0) {
        int var1 = -1888023193;
        var1 = Integer.rotateLeft(var1 * 518730719, 18) ^ 1366644968;
        int var2 = var1 ^ -95927922;
        if ((var2 ^ var1) != -95927922) {
            int var10000 = (1967082729 ^ var1) + 744588530;
        }

        return var0.id_0343();
    }

    private boolean id_4725() {
        int var1 = -1032440954;
        var1 = Integer.rotateLeft(var1 * -650714027, 14) ^ 2077152760;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 1214664014;
        if ((var2 ^ var1) != 1214664014) {
            int var10000 = (-1978630456 ^ var1) - 449625566;
        }

        return id_1553(this.id_10637) == this.id_4205 || this.id_10637.id_0343() == this.id_10513;
    }

    private boolean id_8799() {
        int var1 = -2123443680;
        var1 = Integer.rotateLeft(var1 * -738336181, 20) ^ 1225733296;
        int var2 = var1 ^ 795851197;
        if ((var2 ^ var1) != 795851197) {
            int var10000 = (-1375638627 ^ var1) + 426348214;
        }

        return !this.id_10980.id_0179();
    }

    public static SwingAnimationModule id_10992() {
        int var0 = -2031935065;
        var0 = Integer.rotateLeft(var0 * 408487587, 10) ^ 258361222;
        int var1 = var0 ^ -911152442;
        if ((var1 ^ var0) != -911152442) {
            int var10000 = (1330891617 ^ var0) - -521026536;
        }

        return id_2008;
    }

    private static Cls_743 id_7891(Cls_575 var0) {
        int var1 = -974517823;
        var1 = Integer.rotateLeft(var1 * 1994079225, 8) ^ -942385029;
        int var2 = var1 ^ 1449858648;
        if ((var2 ^ var1) != 1449858648) {
            int var10000 = (-1820254311 ^ var1) + -234678673;
        }

        return var0.id_0343();
    }

    private static float id_1422(float var0) {
        int var1 = 371239468;
        var1 = Integer.rotateLeft(var1 * -1462937921, 7) ^ -1441160651;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1279995170;
        if ((var2 ^ var1) != -1279995170) {
            int var10000 = (-1516996366 ^ var1) - 1285125630;
        }

        return Math.abs(var0);
    }

    public void id_3895(class_1309 var1, class_1799 var2, class_811 var3, boolean var4, class_4587 var5, class_4597 var6, int var7) {
        if (!var2.method_7960()) {
            mc.method_1480()
                .method_23177(var1, var2, var3, var4, var5, var6, var1.method_37908(), var7, class_4608.field_21444, var1.method_5628() + var3.ordinal());
        }
    }

    private boolean id_9499() {
        try {
            int var1 = -1070215085;
            var1 = Integer.rotateLeft(var1 * 1173138803, 26) ^ -583023776;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
            int var2 = var1 ^ 768970026;
            if ((var2 ^ var1) != 768970026) {
                int var10000 = (-304063111 ^ var1) + -1554729054;
            }

            if ((104 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_4294() {
        try {
            int var1 = 1863388049;
            var1 = Integer.rotateLeft(var1 * 287611883, 21) ^ 773655110;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
            int var2 = var1 ^ -1743806492;
            if ((var2 ^ var1) != -1743806492) {
                int var10000 = (-148990859 ^ var1) - 1820853493;
            }

            if ((323 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_7092() {
        int var1 = 170869222;
        var1 = Integer.rotateLeft(var1 * 1025924423, 24) ^ 2106833725;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1250644093;
        if ((var2 ^ var1) != -1250644093) {
            int var10000 = (-1084494235 ^ var1) - -1039400705;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0647.id_0179();
        }
    }

    private boolean id_10984() {
        int var1 = -1759208402;
        var1 = Integer.rotateLeft(var1 * -880377893, 25) ^ -1437558938;
        int var2 = var1 ^ 463799030;
        if ((var2 ^ var1) != 463799030) {
            int var10000 = (-1937662248 ^ var1) - -282539384;
        }

        return !this.id_10980.id_0179();
    }

    private boolean id_10986() {
        try {
            int var1 = -220728244;
            var1 = Integer.rotateLeft(var1 * -602699621, 12) ^ -137553553;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1252495590;
            if ((var2 ^ var1) != -1252495590) {
                int var10000 = (1200593750 ^ var1) + -1755598411;
            }

            if ((778 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_0647.id_0179();
    }

    private boolean id_9750() {
        try {
            int var1 = -2135632464;
            var1 = Integer.rotateLeft(var1 * -1212953523, 5) ^ -1894900040;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
            int var2 = var1 ^ -1180075597;
            if ((var2 ^ var1) != -1180075597) {
                int var10000 = (958245891 ^ var1) + 1455352990;
            }

            if ((314 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1289.id_0179();
        }
    }

    private float id_10993(float var1) {
        try {
            int var6 = -1193146262;
            var6 = Integer.rotateLeft(var6 * -2081576967, 26) ^ -1381047984;
            var6 = System.identityHashCode(this) ^ var6;
            int var7 = var6 ^ 2051495913;
            if ((var7 ^ var6) != 2051495913) {
                int var10000 = (-1029349501 ^ var6) + 595236001;
            }

            if ((893 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        float var2 = id_2389(var1, 0.0F, 1.0F);
        float var3 = this.id_4804.id_0175();
        if (id_1422(var3 - 1.0F) > Float.intBitsToFloat(-1252918392 - 2060380441)) {
            var2 = (float)Math.pow(var2, var3);
        }

        if (!this.id_5647.id_0179()) {
            return var2;
        }

        float var4 = this.id_6949(var2);
        float var5 = class_3532.method_15363(this.id_7705.id_0175(), 0.0F, 1.0F);
        return var2 + (var4 - var2) * var5;
    }

    public void id_10994(
        class_742 var1, float var2, float var3, class_1268 var4, float var5, class_1799 var6, float var7, class_4587 var8, class_4597 var9, int var10
    ) {
        if (!var1.method_31550()) {
            boolean var11 = var4 == class_1268.field_5808;
            class_1306 var12 = var11 ? var1.method_6068() : var1.method_6068().method_5928();
            var8.method_22903();
            if (var6.method_31574(class_1802.field_8399)) {
                this.id_9605(var1, var2, var4, var5, var6, var7, var8, var9, var10, var12, var11);
            } else {
                this.id_10995(var1, var2, var4, var5, var6, var7, var8, var9, var10, var12);
            }

            var8.method_22909();
        }
    }

    private void id_10996(class_4587 var1, class_1306 var2, float var3) {
        int var4 = var2 == class_1306.field_6183 ? 1 : -1;
        float var5 = class_3532.method_15374(var3 * var3 * 3.1415927F);
        float var6 = class_3532.method_15374(class_3532.method_15355(var3) * 3.1415927F);
        var1.method_22907(class_7833.field_40716.rotationDegrees(var4 * (45.0F + var5 * -20.0F)));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var4 * var6 * -20.0F));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
        var1.method_22907(class_7833.field_40716.rotationDegrees(var4 * -45.0F));
    }

    private void id_10995(
        class_742 var1, float var2, class_1268 var3, float var4, class_1799 var5, float var6, class_4587 var7, class_4597 var8, int var9, class_1306 var10
    ) {
        boolean var11 = var10 == class_1306.field_6183;
        this.id_10997(var7, var11);
        this.id_10998(var7, var10);
        if (var1.method_6115() && var1.method_6014() > 0 && var1.method_6058() == var3) {
            this.id_10999(var1, var2, var10, var5, var6, var7);
        } else if (var1.method_6123()) {
            this.id_2773(var7, var10, var6);
            int var12 = var11 ? 1 : -1;
            var7.method_46416(var12 * -0.4F, 0.8F, 0.3F);
            var7.method_22907(class_7833.field_40716.rotationDegrees(var12 * 65.0F));
            var7.method_22907(class_7833.field_40718.rotationDegrees(var12 * -85.0F));
        } else if (var10 == mc.field_1690.method_42552().method_41753() && this.id_11000()) {
            this.id_11001(var7, var4, var10);
        } else {
            this.id_11002(var7, var10, var4);
            this.id_2773(var7, var10, var6);
            this.id_10996(var7, var10, var4);
        }

        this.id_11003(var7);
        this.id_3895(var1, var5, var11 ? class_811.field_4322 : class_811.field_4321, !var11, var7, var8, var9);
    }

    private void id_10998(class_4587 var1, class_1306 var2) {
        if (this.id_10980.id_0179() && this.id_11004()) {
            if (var2 == class_1306.field_6183) {
                var1.method_46416(this.id_7788.id_0175(), this.id_10409.id_0175(), this.id_9727.id_0175());
            } else {
                var1.method_46416(-this.id_8979.id_0175(), this.id_10985.id_0175(), this.id_9447.id_0175());
            }
        }
    }

    private void id_11003(class_4587 var1) {
        if (this.id_0647.id_0179()) {
            float var2 = (float)System.nanoTime() / 1.0E9F * this.id_10414.id_0175() * 90.0F;
            if (this.id_1000.id_0343() == this.id_10987) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var2));
            } else if (this.id_1000.id_0343() == this.id_0082) {
                var1.method_22907(class_7833.field_40718.rotationDegrees(var2));
            } else {
                var1.method_22907(class_7833.field_40714.rotationDegrees(var2));
            }
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void id_10999(class_742 var1, float var2, class_1306 var3, class_1799 var4, float var5, class_4587 var6) {
        int var7 = var3 == class_1306.field_6183 ? 1 : -1;
        switch (var4.method_7976().ordinal()) {
            case 1:
            case 2:
                this.id_2773(var6, var3, var5);
                break;
            case 3:
            case 4:
                this.id_10991(var6, var2, var3, var4);
                this.id_2773(var6, var3, var5);
                break;
            case 5:
                this.id_2773(var6, var3, var5);
                var6.method_46416(var7 * -0.2785682F, 0.18344387F, 0.15731531F);
                var6.method_22907(class_7833.field_40714.rotationDegrees(-13.935F));
                var6.method_22907(class_7833.field_40716.rotationDegrees(var7 * 35.3F));
                var6.method_22907(class_7833.field_40718.rotationDegrees(var7 * -9.785F));
                float var8 = var4.method_7935(mc.field_1724) - (mc.field_1724.method_6014() - var2 + 1.0F);
                float var9 = var8 / 20.0F;
                var9 = (var9 * var9 + var9 * 2.0F) / 3.0F;
                var9 = Math.min(var9, 1.0F);
                if (var9 > 0.1F) {
                    float var16 = class_3532.method_15374((var8 - 0.1F) * 1.3F);
                    float var17 = var9 - 0.1F;
                    var6.method_46416(0.0F, var16 * var17 * 0.004F, 0.0F);
                }

                var6.method_46416(0.0F, 0.0F, var9 * 0.04F);
                var6.method_22905(1.0F, 1.0F, 1.0F + var9 * 0.2F);
                var6.method_22907(class_7833.field_40715.rotationDegrees(var7 * 45.0F));
                break;
            case 6:
                this.id_2773(var6, var3, var5);
                var6.method_46416(var7 * -0.5F, 0.7F, 0.1F);
                var6.method_22907(class_7833.field_40714.rotationDegrees(-55.0F));
                var6.method_22907(class_7833.field_40716.rotationDegrees(var7 * 35.3F));
                var6.method_22907(class_7833.field_40718.rotationDegrees(var7 * -9.785F));
                float var10 = var4.method_7935(mc.field_1724) - (mc.field_1724.method_6014() - var2 + 1.0F);
                float var11 = Math.min(var10 / 10.0F, 1.0F);
                if (var11 > 0.1F) {
                    float var12 = class_3532.method_15374((var10 - 0.1F) * 1.3F);
                    float var13 = var11 - 0.1F;
                    var6.method_46416(0.0F, var12 * var13 * 0.004F, 0.0F);
                }

                var6.method_46416(0.0F, 0.0F, var11 * 0.2F);
                var6.method_22905(1.0F, 1.0F, 1.0F + var11 * 0.2F);
                var6.method_22907(class_7833.field_40715.rotationDegrees(var7 * 45.0F));
                break;
            case 7:
                this.id_11006(var6, var2, var3, var4, var5);
                break;
            default:
                this.id_2773(var6, var3, var5);
        }
    }

    public boolean id_11000() {
        try {
            int var1 = 1608543779;
            var1 = Integer.rotateLeft(var1 * -754453551, 23) ^ 1156421827;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
            int var2 = var1 ^ -1143658540;
            if ((var2 ^ var1) != -1143658540) {
                int var10000 = (-466269705 ^ var1) - 451968482;
            }

            if ((221 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (id_7491()) {
            throw null;
        } else {
            return !id_7404(this.id_3948) || Cls_806() != null;
        }
    }

    private float id_11007(float var1, float var2) {
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = -1364348248;
        var4 = Integer.rotateLeft(var4 * -622615013, 18) ^ 1937608310;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Float.floatToIntBits(var1) ^ var4;
        int var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ -1672739092424492452L ^ -1672739092424492452L);

        while (true) {
            var6 = Integer.rotateRight(var5, 22) ^ var4;
            switch (var6 & 15) {
                case 0:
                    if (var6 == -1891590336) {
                        int var117 = (Integer.rotateRight(206153430 ^ var4, 4) - -2125933787) * 206153431;
                        var3 = this.id_10989 * Float.intBitsToFloat(Integer.reverse(-194025401) ^ -1595476433)
                            + var2 * Float.intBitsToFloat(1772189590 + -649164694);
                        var5 = Integer.rotateLeft(var4 ^ 331056088, 22) + -1981898048 - -1981898048;
                        var117 = (Integer.rotateLeft(727660593 ^ var4, 8) + 1155886378) * 727660593;
                        var117 = (int)(-1590450114439877809L ^ var4 ^ -3357289373745250806L);
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -46509494, 22)));
                        var6 += 2;
                        continue;
                    }

                    if (var6 == 537677856) {
                        int var115 = Integer.rotateLeft(651564065 ^ var4, 7) + -1203105990;
                        var115 = (int)(-1989260505300800689L ^ var4 ^ -8554443343730809576L);
                        this.id_8598 = true;
                        var3 = this.id_0465 * Float.intBitsToFloat(1778265842 - 655240946);

                        try {
                            var6 -= 4;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -46509494, 22) ^ -2591303193929516581L ^ -2591303193929516581L);
                        } catch (IllegalArgumentException var12) {
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -46509494, 22)));
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var6 == 2081183810) {
                        int var111 = (Integer.rotateLeft(1192701941 ^ var4, 11) - -1607701018) * 1192701941;
                        var111 = (int)(-8816497998846170289L ^ var4 ^ -80920644833204582L);
                        var111 = (int)(5006959454812409992L ^ var4 ^ 7728728309180606249L);
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -868997977, 22)));
                        continue;
                    }

                    if (var6 == 1552835266) {
                        int var109 = Integer.rotateRight(-151297534 ^ var4, 17) + -322011783;
                        var5 = Integer.rotateLeft(var4 ^ 752336388, 22);
                        var109 = Integer.rotateRight(-125112853 ^ var4, 18) + 489713328;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -868997977, 22)));
                        continue;
                    }

                    int var101 = (Integer.rotateRight(-1000052397 ^ var4, 11) + -863608760) * -1000052397;
                    if (var6 == 1844334802) {
                        var101 = Integer.rotateLeft(-479816920 ^ var4, 15) + -1916178157;
                        if (!(var1 < id_7982(484635880 + 538103207))) {
                            var5 = Integer.rotateLeft(var4 ^ -591614791, 22) ^ -710158928 ^ -710158928;
                            var101 = (Integer.rotateRight(-1603937261 ^ var4, 7) + 1890796936) * -1603937261;
                            var6++;
                        } else {
                            var101 = (int)(-6962043810377787384L ^ var4 ^ 5288417561668915986L);
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -373823329, 22)));
                            var101 = (int)(3588907420975828461L ^ var4 ^ 5035414426039995981L);
                            var5 = Integer.rotateLeft(var4 ^ 537677856, 22);
                            var6 += 5;
                        }
                        continue;
                    }

                    if (var6 == -132484718) {
                        var101 = Integer.rotateRight(1310414982 ^ var4, 12) - 2041403253;
                        var5 = Integer.rotateLeft(var4 ^ -550399889, 22);
                        var101 = Integer.rotateLeft(1083821953 ^ var4, 11) + -688013350;
                        var101 = (int)(-9067045964030350513L ^ var4 ^ 4469966778624682375L);

                        try {
                            if ((311380440567281989L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.rotateLeft(var4 ^ -868997977, 22);
                        } catch (ArithmeticException var8) {
                            var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ -28634105015645941L ^ -28634105015645941L);
                        }
                        continue;
                    }
                    break;
                case 3:
                    if (var6 == 2091970579) {
                        int var99 = (Integer.rotateRight(1292269470 ^ var4, 12) - 1478892381) * 1292269471;
                        var5 = (int)(Integer.rotateLeft(var4 ^ 1912607678, 22) ^ 9046869354673728539L ^ 9046869354673728539L);
                        var99 = (Integer.rotateLeft(2106160632 ^ var4, 18) + 939714627) * 2106160633;

                        try {
                            if ((-364058961671783541L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.rotateLeft(var4 ^ -868997977, 22) + 298205154 - 298205154;
                        } catch (ArithmeticException var9) {
                            var5 = Integer.rotateLeft(var4 ^ -868997977, 22) ^ -2125145310 ^ -2125145310;
                        }

                        var6++;
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == -539347852) {
                        int var95 = (Integer.rotateLeft(-1585570127 ^ var4, 7) + -1834789206) * -1585570127;
                        var95 = (int)(7191316821014014799L ^ var4 ^ -7176341857755370936L);
                        var5 = Integer.rotateLeft(var4 ^ 1012568257, 22);
                        var95 = Integer.rotateLeft(540838016 ^ var4, 7) + -340646213;
                        var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ 8011304608944392369L ^ 8011304608944392369L);
                        var95 = Integer.rotateRight(381658918 ^ var4, 5) - -980230955;
                        var6++;
                        continue;
                    }

                    if (var6 == -1546101692) {
                        int var93 = (Integer.rotateRight(-1760282310 ^ var4, 5) + 1339067713) * -1760282309;
                        var5 = Integer.rotateLeft(var4 ^ 1014066396, 22) + -1779013662 - -1779013662;
                        var93 = (Integer.rotateRight(161445595 ^ var4, 4) + 783090624) * 161445595;
                        var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ 4625451229618121005L ^ 4625451229618121005L);
                        continue;
                    }

                    int var87 = (Integer.rotateRight(-1933496609 ^ var4, 4) - 264391740) * -1933496609;
                    if (var6 == -541979484) {
                        var87 = (Integer.rotateRight(2113887419 ^ var4, 18) + 1179245024) * 2113887419;
                        var5 = Integer.rotateLeft(var4 ^ -629100159, 22) ^ 380341658 ^ 380341658;
                        var87 = (Integer.rotateLeft(1981974609 ^ var4, 17) + 1384915210) * 1981974609;
                        var87 = (int)(-5435802504269599921L ^ var4 ^ -5645117984449444623L);
                        var87 = (int)(-1450833744628154308L ^ var4 ^ -3910810955673601430L);
                        var5 = Integer.rotateLeft(var4 ^ -261484186, 22) ^ -1735663982 ^ -1735663982;
                        var87 = (int)(-5226336993833877507L ^ var4 ^ 6418544997198250785L);
                        var5 = Integer.rotateLeft(var4 ^ -868997977, 22) + -313834696 - -313834696;
                        var6++;
                        continue;
                    }
                    break;
                case 5:
                    if (var6 == -355912843) {
                        int var84 = Integer.rotateRight(498489995 ^ var4, 6) + -1653434864;
                        var5 = Integer.rotateLeft(var4 ^ 1600254116, 22) ^ 1538115461 ^ 1538115461;
                        var84 = (Integer.rotateRight(-1997932874 ^ var4, 4) - -1733132475) * -1997932873;
                        var84 = (int)(708306646840655991L ^ var4 ^ 3402528116794048121L);
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -868997977, 22)));
                        var6++;
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == 11799734) {
                        int var82 = (Integer.rotateLeft(-86970892 ^ var4, 18) - 1672114119) * -86970891;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -1681885009, 22)));
                        var82 = Integer.rotateLeft(194652616 ^ var4, 4) + 1812508275;

                        try {
                            var6--;
                            if ((-8313755082659116213L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ 3520992297631699000L ^ 3520992297631699000L);
                        } catch (IllegalStateException var10) {
                            var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ 9121966586914917972L ^ 9121966586914917972L);
                        }

                        var6++;
                        continue;
                    }
                    break;
                case 7:
                    if (var6 == -868997977) {
                        int var81 = Integer.rotateRight(-311496758 ^ var4, 16) + -993220431;
                        if (!(var1 < id_7982(484635880 + 538103207))) {
                            try {
                                var6 -= 2;
                                if ((9110372591618847401L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = Integer.rotateLeft(var4 ^ -591614791, 22) + 890045636 - 890045636;
                            } catch (NoSuchElementException var14) {
                                var5 = Integer.rotateLeft(var4 ^ -591614791, 22) + 1584259363 - 1584259363;
                            }

                            var6 -= 5;
                        } else {
                            try {
                                var6 -= 3;
                                var5 = Integer.rotateLeft(var4 ^ 537677856, 22) ^ -1513642620 ^ -1513642620;
                            } catch (IllegalArgumentException var13) {
                                var5 = Integer.rotateLeft(var4 ^ 537677856, 22) ^ 828611388 ^ 828611388;
                            }

                            var6 += 3;
                        }
                        continue;
                    }

                    if (var6 == -287387497) {
                        int var78 = Integer.rotateRight(1030332839 ^ var4, 10) - 1948791412;
                        var78 = (int)(-5276467340428091509L ^ var4 ^ -8313331442793791395L);
                        var5 = Integer.rotateLeft(var4 ^ 185595669, 22) + 1685604828 - 1685604828;
                        var78 = (int)(-1296662211073648083L ^ var4 ^ 6079114179723948499L);
                        var5 = Integer.rotateLeft(var4 ^ -868997977, 22) + -652465861 - -652465861;
                        continue;
                    }

                    int var76 = (Integer.rotateLeft(-871310027 ^ var4, 12) - -1167562586) * -871310027;
                    var76 = (int)(1054531741623315279L ^ var4 ^ 1972720785247809685L);
                    break;
                case 9:
                    if (var6 == -591614791) {
                        int var74 = (Integer.rotateRight(674548767 ^ var4, 8) - -490580228) * 674548767;
                        if (this.id_8598) {
                            try {
                                var6 += 5;
                                if ((5194709586809202267L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = (int)(Integer.rotateLeft(var4 ^ 1692995049, 22) ^ -5078358801233643393L ^ -5078358801233643393L);
                            } catch (IllegalStateException var11) {
                                var5 = (int)(Integer.rotateLeft(var4 ^ 1692995049, 22) ^ -4115720788805134809L ^ -4115720788805134809L);
                            }

                            var6 -= 2;
                        } else {
                            var5 = Integer.rotateLeft(var4 ^ 325681707, 22) + -577367804 - -577367804;
                            var74 = (Integer.rotateRight(-204993894 ^ var4, 17) + -1986598943) * -204993893;
                            var5 = Integer.rotateLeft(var4 ^ -1891590336, 22);
                            var6 -= 2;
                        }
                        continue;
                    }

                    if (var6 == 1692995049) {
                        int var70 = (Integer.rotateLeft(-409432583 ^ var4, 15) + 265736290) * -409432583;
                        var70 = (int)(2677992253814008655L ^ var4 ^ -4974081639971166331L);
                        if (var1 > Cls_122(Integer.rotateLeft(792002521 ^ -1604580837, 2))) {
                            var70 = (int)(-2703967638009604398L ^ var4 ^ -2669486543558534878L);
                            var5 = (int)(Integer.rotateLeft(var4 ^ 1288325041, 22) ^ 1888690325032324104L ^ 1888690325032324104L);
                            var70 = (int)(-199431646541924733L ^ var4 ^ 1045522826232092583L);
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -1250215910, 22)));
                            var6--;
                        } else {
                            try {
                                var6++;
                                if ((-6976753320787011953L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = Integer.rotateLeft(var4 ^ -1891590336, 22) ^ -1515503445 ^ -1515503445;
                            } catch (NoSuchElementException var15) {
                                var5 = Integer.rotateLeft(var4 ^ -1891590336, 22) + -1470210233 - -1470210233;
                            }
                        }
                        continue;
                    }
                    break;
                case 10:
                    if (var6 == -1250215910) {
                        int var68 = (Integer.rotateLeft(275544312 ^ var4, 5) + 25183555) * 275544313;
                        this.id_10989 = this.id_0465;
                        this.id_0465 = (this.id_0465 + 1) % 3;
                        this.id_8598 = false;
                        var68 = (int)(8815097435836165865L ^ var4 ^ -746618686525843078L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ -1891590336, 22) ^ 1367193035010172283L ^ 1367193035010172283L);
                        continue;
                    }

                    if (var6 == -46509494) {
                        return var3;
                    }

                    int var67 = Integer.rotateRight(-91352721 ^ var4, 18) - 1536277420;
                    break;
                case 12:
                    if (var6 == -1935088116) {
                        int var64 = Integer.rotateRight(-1822470130 ^ var4, 5) - -588754707;
                        var5 = (int)(Integer.rotateLeft(var4 ^ 904051904, 22) ^ -8583205431560853463L ^ -8583205431560853463L);
                        var64 = (Integer.rotateLeft(732287792 ^ var4, 8) + 1299329547) * 732287793;
                        var64 = (int)(-1116307740449688868L ^ var4 ^ -3063502970170749739L);
                        var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ 6747417685168213547L ^ 6747417685168213547L);
                        var6 -= 2;
                        continue;
                    }
                    break;
                case 13:
                    if (var6 == -1653313427) {
                        int var60 = (Integer.rotateLeft(-2000501539 ^ var4, 4) - -1812761090) * -2000501539;
                        var60 = (int)(5363904667171744591L ^ var4 ^ 2931987505877694769L);
                        var5 = Integer.rotateLeft(var4 ^ -606554904, 22) ^ 1200560376 ^ 1200560376;
                        var60 = (Integer.rotateRight(-1007857029 ^ var4, 11) + -1105552352) * -1007857029;
                        var60 = (int)(4116294604653786647L ^ var4 ^ -777918984664522863L);
                        var5 = Integer.rotateLeft(var4 ^ -868997977, 22) + -1992840535 - -1992840535;
                        continue;
                    }
                    break;
                case 14:
                    if (var6 == 681660286) {
                        int var58 = (Integer.rotateLeft(-1514329324 ^ var4, 7) - 373675687) * -1514329323;
                        var5 = Integer.rotateLeft(var4 ^ -1641725075, 22);
                        var58 = Integer.rotateRight(1534346318 ^ var4, 14) - 393340077;

                        try {
                            if ((8677269109275212355L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -868997977, 22)));
                        } catch (ArithmeticException var7) {
                            var5 = (int)(Integer.rotateLeft(var4 ^ -868997977, 22) ^ 2308500594183741960L ^ 2308500594183741960L);
                        }

                        var6++;
                        continue;
                    }
                    break;
                case 15:
                    if (var6 == 134611887) {
                        int var10000 = Integer.rotateLeft(-496164288 ^ var4, 15) + 1872020731;
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ 66841017, 22)));
                        var10000 = (Integer.rotateLeft(-1720148239 ^ var4, 6) + -1711743382) * -1720148239;
                        var10000 = (int)(6614152656146721615L ^ var4 ^ -7140313060736427451L);
                        var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -868997977, 22)));
                        var6 -= 3;
                        continue;
                    }
            }

            int var114 = Integer.rotateRight(1091021415 ^ var4, 11) - -464830028;
            var5 = Integer.rotateLeft(var4 ^ -868997977, 22) ^ 1895568385 ^ 1895568385;
        }
    }

    private void id_11001(class_4587 var1, float var2, class_1306 var3) {
        float var4 = this.id_10993(var2);
        float var5 = class_3532.method_15374(class_3532.method_15355(var4) * 3.1415927F);
        float var6 = (float)Math.sin(var4 * 3.141592653589793);
        float var7 = var3 == class_1306.field_6182 ? -1.0F : 1.0F;
        float var8 = this.id_10973.id_0175() * 10.0F;
        if (this.id_10637.id_0343() == this.id_10962) {
            this.id_2773(var1, var3, 0.0F);
            this.id_10996(var1, var3, var4);
        } else if (this.id_10637.id_0343() == this.id_8514) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(50.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -60.0F));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * (110.0F + this.id_10971.id_0175() * var5)));
        } else if (this.id_10637.id_0343() == this.id_0305) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(50.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (-30.0F * (1.0F - var5) - 30.0F + (this.id_10971.id_0175() - 20.0F) * var5)));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 110.0F));
        } else if (this.id_10637.id_0343() == this.id_4458) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -30.0F));
            var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F - this.id_10971.id_0175() * var6 + 10.0F));
        } else if (this.id_10637.id_0343() == this.id_10963) {
            this.id_2773(var1, var3, 0.0F);
            var1.method_22907(class_7833.field_40714.rotationDegrees(var4 * -360.0F));
        } else if (this.id_10637.id_0343() == this.id_10965) {
            this.id_11002(var1, var3, var4);
            this.id_2773(var1, var3, 0.0F);
            this.id_10996(var1, var3, var4);
        } else {
            this.id_2773(var1, var3, 0.0F);
            if (this.id_10977.id_0175() > 0.0F) {
                var1.method_46416(0.0F, -this.id_10977.id_0175() * 0.18F * var6, 0.0F);
            }

            if (this.id_10637.id_0343() == this.id_2082) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (-45.0F + var5 * -20.0F)));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var5 * -20.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var5 * -80.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_4205) {
                var1.method_46416(0.0F, 0.15F, -0.3F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -60.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-this.id_10974.id_0175() - var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_10964) {
                var1.method_22907(class_7833.field_40714.rotationDegrees(var4 * 3.1415927F - var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_10513) {
                var1.method_46416(0.0F, 0.15F, -0.3F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 70.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -30.0F));
                var1.method_22905(0.9F, 0.9F, 0.9F);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-this.id_10974.id_0175() - var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_1462) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -20.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var6 * -20.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -45.0F));
            } else if (this.id_10637.id_0343() == this.id_4110) {
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (45.0F + var6 * -20.0F)));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var6 * -20.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -80.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-var8 * var6));
            } else if (this.id_10637.id_0343() == this.id_9883) {
                var1.method_46416(0.0F, 0.0F, this.id_10973.id_0175() * -0.1F * var6);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 75.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * (-37.5F * var6 - 60.0F)));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-75.0F));
            } else if (this.id_10637.id_0343() == this.id_10966) {
                var1.method_22907(class_7833.field_40714.rotationDegrees(-360.0F * var4));
            } else if (this.id_10637.id_0343() == this.id_2233) {
                var1.method_46416(0.0F, 0.0F, -0.3F * var6 - this.id_10978.id_0175() * var6);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-35.0F * var6));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 35.0F * var6));
            } else if (this.id_10637.id_0343() == this.id_6104) {
                float var9 = this.id_11007(var2, var4);
                var1.method_46416(0.0F, 0.02F * var6, -this.id_10978.id_0175() * 0.35F * var6);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 45.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-var9));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 10.0F * var6));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * -45.0F));
            } else if (this.id_10637.id_0343() == this.id_10967) {
                var1.method_46416(var7 * 0.18F, 0.17F, -0.35F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -60.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F - var8 * var6 + this.id_6153.id_0175()));
            } else if (this.id_10637.id_0343() == this.id_10968) {
                var1.method_46416(var7 * 0.18F, 0.17F, -0.35F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 90.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * -30.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F - var8 * var6 + this.id_6153.id_0175()));
            } else if (this.id_10637.id_0343() == this.id_7395) {
                float var10 = this.id_10973.id_0175() * 10.0F;
                var1.method_46416(var7 * (0.22F + 0.2F * var6), -0.04F + 0.1F * var6, -0.35F - this.id_10978.id_0175() - 0.28F * var6);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (45.0F - var6 * var10 * 0.35F)));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * var6 * -var10 * 0.3F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -var10));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 30.0F));
            } else if (this.id_10637.id_0343() == this.id_10969) {
                var1.method_46416(0.0F, 0.07F, -0.18F - this.id_10978.id_0175() - var6 * 0.22F);
                var1.method_22905(1.0F, 1.0F, 1.0F + var6 * this.id_10973.id_0175() * 0.03F);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 20.0F));
            } else if (this.id_10637.id_0343() == this.id_10970) {
                var1.method_46416(var7 * (-0.18F * var6), 0.05F + var6 * 0.18F, -0.22F - this.id_10978.id_0175());
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 65.0F));
                var1.method_22907(class_7833.field_40718.rotationDegrees(var7 * 5.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-110.0F - 80.0F * var6));
            } else if (this.id_10637.id_0343() == this.id_1132) {
                var1.method_46416(0.0F, 0.04F, -0.2F - this.id_10978.id_0175() - var6 * 0.2F);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 35.0F));
                var1.method_22905(1.0F, 1.0F, 1.0F + var6 * var4 * this.id_10973.id_0175() * 0.06F);
                var1.method_22907(class_7833.field_40714.rotationDegrees(-90.0F));
            } else if (this.id_10637.id_0343() == this.Cls_698) {
                float var11 = (float)Math.sin(var4 * 3.141592653589793 * 8.0) * this.id_10973.id_0175();
                var1.method_46416(0.0F, 0.04F * var6, -0.2F - this.id_10978.id_0175() * 0.5F);
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * (110.0F + var11)));
                var1.method_22907(class_7833.field_40714.rotationDegrees(-110.0F));
                var1.method_22907(class_7833.field_40716.rotationDegrees(var7 * 75.0F));
                var1.method_22907(class_7833.field_40714.rotationDegrees(35.0F + var11));
            }
        }
    }

    private void id_10997(class_4587 var1, boolean var2) {
        ViewModelModule var3 = ViewModelModule.id_3174();
        if (var3 != null) {
            var3.id_10901(var1, var2 ? class_1306.field_6183 : class_1306.field_6182);
        }
    }

    private void id_11002(class_4587 var1, class_1306 var2, float var3) {
        int var4 = var2 == class_1306.field_6183 ? 1 : -1;
        float var5 = -0.4F * class_3532.method_15374(class_3532.method_15355(var3) * 3.1415927F);
        float var6 = 0.2F * class_3532.method_15374(class_3532.method_15355(var3) * 6.2831855F);
        float var7 = -0.2F * class_3532.method_15374(var3 * 3.1415927F);
        var1.method_46416(var4 * var5, var6, var7);
    }

    private void id_9605(
        class_742 var1,
        float var2,
        class_1268 var3,
        float var4,
        class_1799 var5,
        float var6,
        class_4587 var7,
        class_4597 var8,
        int var9,
        class_1306 var10,
        boolean var11
    ) {
        boolean var12 = class_1764.method_7781(var5);
        boolean var13 = var10 == class_1306.field_6183;
        int var14 = var13 ? 1 : -1;
        this.id_10998(var7, var10);
        if (var1.method_6115() && var1.method_6014() > 0 && var1.method_6058() == var3) {
            this.id_2773(var7, var10, var6);
            var7.method_46416(var14 * -0.4785682F, -0.094387F, 0.05731531F);
            var7.method_22907(class_7833.field_40714.rotationDegrees(-11.935F));
            var7.method_22907(class_7833.field_40716.rotationDegrees(var14 * 65.3F));
            var7.method_22907(class_7833.field_40718.rotationDegrees(var14 * -9.785F));
            float var15 = var5.method_7935(mc.field_1724) - (mc.field_1724.method_6014() - var2 + 1.0F);
            float var16 = var15 / class_1764.method_7775(var5, mc.field_1724);
            var16 = class_3532.method_15363(var16, 0.0F, 1.0F);
            if (var16 > 0.1F) {
                float var17 = class_3532.method_15374((var15 - 0.1F) * 1.3F);
                float var18 = var16 - 0.1F;
                var7.method_46416(0.0F, var17 * var18 * 0.004F, 0.0F);
            }

            var7.method_46416(0.0F, 0.0F, var16 * 0.04F);
            var7.method_22905(1.0F, 1.0F, 1.0F + var16 * 0.2F);
            var7.method_22907(class_7833.field_40715.rotationDegrees(var14 * 45.0F));
        } else {
            this.id_11002(var7, var10, var4);
            this.id_2773(var7, var10, var6);
            this.id_10996(var7, var10, var4);
            if (var12 && var4 < 0.001F && var11) {
                var7.method_46416(var14 * -0.641864F, 0.0F, 0.0F);
                var7.method_22907(class_7833.field_40716.rotationDegrees(var14 * 10.0F));
            }
        }

        this.id_11003(var7);
        this.id_3895(var1, var5, var13 ? class_811.field_4322 : class_811.field_4321, !var13, var7, var8, var9);
    }

    private void id_11006(class_4587 var1, float var2, class_1306 var3, class_1799 var4, float var5) {
        this.id_2773(var1, var3, var5);
        float var6 = mc.field_1724.method_6014() % 10;
        float var7 = var6 - var2 + 1.0F;
        float var8 = 1.0F - var7 / 10.0F;
        float var9 = -15.0F + 75.0F * class_3532.method_15362(var8 * 2.0F * 3.1415927F);
        if (var3 != class_1306.field_6183) {
            var1.method_22904(0.1, 0.83, 0.35);
            var1.method_22907(class_7833.field_40714.rotationDegrees(-80.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(-90.0F));
            var1.method_22907(class_7833.field_40714.rotationDegrees(var9));
            var1.method_22904(-0.3, 0.22, 0.35);
        } else {
            var1.method_22904(-0.25, 0.22, 0.35);
            var1.method_22907(class_7833.field_40714.rotationDegrees(-80.0F));
            var1.method_22907(class_7833.field_40716.rotationDegrees(90.0F));
            var1.method_22907(class_7833.field_40714.rotationDegrees(var9));
        }
    }

    private static Cls_743 id_10565(Cls_575 var0) {
        int var1 = 1129426737;
        var1 = Integer.rotateLeft(var1 * 1400131983, 26) ^ -951176987;
        int var2 = var1 ^ -664450378;
        if ((var2 ^ var1) != -664450378) {
            int var10000 = (-1691032185 ^ var1) + 1748372681;
        }

        return var0.id_0343();
    }

    private static String[] id_11008(String var0) {
        int var1 = Cls_436.id_7455(226211135);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -1751124244;
        if ((var2 ^ var1) != -1751124244) {
            int var10000 = (Integer.rotateRight(-1696316461 ^ var1, 6) + -972958264) * -1696316461;
        }

        return var0.split("\u0005\u001b", -1);
    }

    private static String[] h04fv5msz0(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_11009(String var0, int var1, int var2, int var3) {
        int var6 = -695101832;
        var6 = Integer.rotateLeft(var6 * 1969894927, 28) ^ 945740184;
        var6 = Integer.rotateRight(var1 ^ var6, 12);
        var6 = var2 ^ var6;
        int var7 = var6 ^ 914228481;
        if ((var7 ^ var6) != 914228481) {
            int var10000 = (-521170055 ^ var6) - -463152763;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 343569926 ^ var2 ^ var5 * -1634554049 ^ id_9377, 7) ^ Cls_175);
        }

        return new String(var4);
    }

    private boolean id_11004() {
        int var1 = 2112041363;
        var1 = Integer.rotateLeft(var1 * -953131575, 21) ^ 223918296;
        int var2 = var1 ^ 1925636959;
        if ((var2 ^ var1) != 1925636959) {
            int var10000 = (254137036 ^ var1) - -1224936513;
        }

        return !this.id_10786.id_0179() || Cls_052.id_1118() != null;
    }

    private boolean id_11010() {
        int var1 = -2134077253;
        var1 = Integer.rotateLeft(var1 * 2114591421, 5) ^ 1755730460;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -234495139;
        if ((var2 ^ var1) != -234495139) {
            int var10000 = (1925805030 ^ var1) + -462107518;
        }

        return id_7891(this.id_10637) == this.id_10967 || id_10565(this.id_10637) == this.id_10968;
    }

    private static float id_2389(float var0, float var1, float var2) {
        int var3 = Cls_436.id_7455(-476150589);
        int var4 = var3 ^ 1319918882;
        if ((var4 ^ var3) != 1319918882) {
            int var10000 = Integer.rotateLeft(-1389176351 ^ var3, 8) + -41549446;
            var10000 = (int)(8034553522673740623L ^ var3 ^ 1353475836484350673L);
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static float id_7982(int var0) {
        int var1 = -1511059745;
        var1 = Integer.rotateLeft(var1 * 125539077, 17) ^ -200503973;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 865333936;
        if ((var2 ^ var1) != 865333936) {
            int var10000 = (-1770193809 ^ var1) + -1946002708;
        }

        return Float.intBitsToFloat(var0);
    }

    private boolean id_11011() {
        int var1 = -492325117;
        var1 = Integer.rotateLeft(var1 * 1926808741, 13) ^ -1158591724;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ 1965643441;
        if ((var2 ^ var1) != 1965643441) {
            int var10000 = (-1752243790 ^ var1) + -110778904;
        }

        return this.id_10637.id_0343() == this.id_8514 || this.id_10637.id_0343() == this.id_0305 || this.id_10637.id_0343() == this.id_4458;
    }

    private static float Cls_122(int var0) {
        int var1 = 2089615544;
        var1 = Integer.rotateLeft(var1 * 1793730367, 15) ^ 719384714;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -607183387;
        if ((var2 ^ var1) != -607183387) {
            int var10000 = (-1488839331 ^ var1) - 1531705221;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_7491() {
        int var0 = Cls_436.id_7455(-32805467);
        int var1 = var0 ^ -1102630572;
        if ((var1 ^ var0) != -1102630572) {
            int var10000 = (Integer.rotateLeft(1078746353 ^ var0, 11) + -845356950) * 1078746353;
            var10000 = (int)(-9007495246038897841L ^ var0 ^ 1794828599966607404L);
        }

        return Cls_834.id_0025();
    }

    private static CallSite id_11012(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 123488461;
            var15 = Integer.rotateLeft(var15 * 1995443707, 15) ^ 1638143690;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ -1733945934;
            if ((var16 ^ var15) != -1733945934) {
                int var10000 = (-1610982017 ^ var15) + -127951840;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_5348 ^ var1.hashCode() ^ var5 + id_10990 + var8 * -1656700605) + id_5348) ^ id_10990);
            }

            String[] var9 = id_11008(new String(var7));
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

    private boolean id_10972() {
        int var1 = Cls_436.id_7455(136139486);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1199572968;
        if ((var2 ^ var1) != 1199572968) {
            int var10000 = (Integer.rotateRight(1335711030 ^ var1, 12) - -1469386555) * 1335711031;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_11011();
        }
    }

    private boolean id_10976() {
        int var1 = -987580257;
        var1 = Integer.rotateLeft(var1 * -1903619595, 9) ^ 1398538218;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -235057669;
        if ((var2 ^ var1) != -235057669) {
            int var10000 = (887092580 ^ var1) - -1517341621;
        }

        return !this.id_11010();
    }

    private boolean id_10975() {
        int var1 = Cls_436.id_7455(-1318516944);
        int var2 = var1 ^ -1196657622;
        if ((var2 ^ var1) != -1196657622) {
            int var10000 = (Integer.rotateRight(163935002 ^ var1, 4) + 860262241) * 163935003;
        }

        return !this.id_4725();
    }

    private boolean id_10979() {
        try {
            int var1 = 877916678;
            var1 = Integer.rotateLeft(var1 * -455656621, 27) ^ -1432632988;
            int var2 = var1 ^ -918677148;
            if ((var2 ^ var1) != -918677148) {
                int var10000 = (-43127966 ^ var1) + 32616657;
            }

            if ((515 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_5647.id_0179();
    }

    private boolean id_10982() {
        int var1 = -385702053;
        var1 = Integer.rotateLeft(var1 * 1746253231, 26) ^ 101437979;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1486385575;
        if ((var2 ^ var1) != -1486385575) {
            int var10000 = (1315252482 ^ var1) + -917347191;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_10983() {
        int var1 = 149668316;
        var1 = Integer.rotateLeft(var1 * -1470116507, 17) ^ 255091166;
        int var2 = var1 ^ 1537943594;
        if ((var2 ^ var1) != 1537943594) {
            int var10000 = (1396763126 ^ var1) + 1650093802;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_10980.id_0179();
        }
    }

    private boolean id_10981() {
        int var1 = Cls_436.id_7455(-1504170423);
        int var2 = var1 ^ 601270822;
        if ((var2 ^ var1) != 601270822) {
            int var10000 = Integer.rotateRight(-2054257553 ^ var1, 3) - 815769772;
        }

        return !this.id_10980.id_0179();
    }

    private static CallSite k47diibxvxf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ tf4a4x43nf ^ var1.hashCode() ^ var5 + gp5ahlk + var8 * 880011441) + tf4a4x43nf) ^ gp5ahlk
                );
            }

            String[] var9 = h04fv5msz0(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
