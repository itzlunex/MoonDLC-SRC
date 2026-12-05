package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@ModuleInfo(name = "Kill Effects", category = ModuleCategory.Cls_213, desc = "Displays lightning, particle bursts, or a 3D voxel Soul assembling from particles when targets die")
public class KillEffectsModule extends ModuleBase {
    private static Random id_7073;
    private static class_2960 id_7074 = us.movy.moondlc.Moondlc.id("images/bloom.png");
    private static class_2960 id_7075 = us.movy.moondlc.Moondlc.id("images/star.png");
    private static class_2960 id_3281 = us.movy.moondlc.Moondlc.id("textures/images/particles/lightning.png");
    private static final float Cls_467 = 16.67F;
    public final Cls_575 id_7076 = new Cls_575(this, "Mode");
    public final Cls_743 id_7077 = new Cls_743(this.id_7076, "Particles");
    public final Cls_743 id_7078 = new Cls_743(this.id_7076, "Lightning");
    public final Cls_743 id_7079 = new Cls_743(this.id_7076, "Soul").id_1416();
    public final Cls_214 id_7080 = new Cls_214(this, "Trigg".concat("er on Hit")).id_0305(false);
    public final Cls_208 id_3191 = new Cls_208(this, "Color 1")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(504379739 ^ 504632923, 12)),
                Float.intBitsToFloat(Integer.rotateLeft(173490827 ^ 173366059, 13)),
                Float.intBitsToFloat(521889113 ^ 1550083417),
                Float.intBitsToFloat(243820841 - -888575703)
            )
        );
    public final Cls_208 id_7081 = new Cls_208(this, "Color 2", this::id_7082)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-1967611659) ^ -329704111),
                Float.intBitsToFloat(1566734041 + -442529497),
                Float.intBitsToFloat(Integer.rotateLeft(-1625816142 ^ -1625782964, 15)),
                Float.intBitsToFloat(-1394458139 + -1768112613)
            )
        );
    public final Cls_366 id_7083 = new Cls_366(this, "Particl".concat("e Size"), this::id_7084)
        .id_0154(Float.intBitsToFloat(1640000637 + -631018867))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(2061841311 ^ 2100638623, 3)))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(-565668762 ^ -730646607, 8)))
        .id_0157(Float.intBitsToFloat(-2056545991 + -1207293610));
    public final Cls_366 Cls_717 = new Cls_366(this, "Count", this::id_6014)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-645766809 ^ -1719508509, 23)))
        .id_0155(Float.intBitsToFloat(-1232973063 ^ -221621511))
        .id_0156(Float.intBitsToFloat(-1908044577 + -1285917919))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-374486906 ^ -642922104, 22)));
    public final Cls_366 Cls_610 = new Cls_366(this, "Lifetime", this::id_7085)
        .id_0154(Float.intBitsToFloat(-315824102 ^ -1453004774))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(177245172 ^ -682587178, 25)))
        .id_0156(Float.intBitsToFloat(1395474423 + -275070967))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1107116584 ^ -441630176, 27)));
    public final Cls_366 id_7086 = new Cls_366(this, "Flight D".concat("uration"), this::id_7087)
        .id_0154(Float.intBitsToFloat(-107151969 ^ -947559419))
        .id_0155(Float.intBitsToFloat(Integer.reverse(559381299) ^ -201814814))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-585089852) ^ 510707830))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1067435877) ^ -1736810394));
    public final Cls_366 id_7088 = new Cls_366(this, "Sprea".concat("d / Burst"), this::id_7089)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-1499739476 ^ 516566962, 13)))
        .id_0155(Float.intBitsToFloat(-100874377 + 1149450377))
        .id_0156(Float.intBitsToFloat(-172538528 - -1181520298))
        .id_0157(Float.intBitsToFloat(1891029155 - 856881561));
    public final Cls_366 id_7090 = new Cls_366(this, "Soul F".concat("loat Speed"), this::id_2058)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(525665527 - -550173449))
        .id_0156(Float.intBitsToFloat(-1990463223 ^ -1273545276))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1182807504 ^ 1974666279, 21)));
    public final Cls_366 id_4931 = new Cls_366(this, "Glow Inte".concat("nsity"), this::id_6999)
        .id_0154(Float.intBitsToFloat(Integer.reverse(168393281) ^ -1080927075))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(692487838 ^ 344607315))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(183560481 ^ 968296978, 11)));
    public final Cls_214 id_2395 = new Cls_214(this, "Gravity", this::id_7091).id_0305(true);
    private final List<id_6582> id_6207 = new CopyOnWriteArrayList<>();
    private final List<id_3908> id_7092 = new CopyOnWriteArrayList<>();
    private final List<id_7114> id_0253 = new CopyOnWriteArrayList<>();
    private final Cls_813 Cls_481;
    private final Cls_813 id_7093;
    private final Cls_813 id_7094;
    private final Int2LongOpenHashMap id_7095;
    private final Cls_255<Cls_048> id_6268;
    private final Cls_255<Cls_235> id_6354;
    private final Cls_255<Cls_261> id_7096;
    private final Cls_255<Cls_024> id_7097;
    private final Cls_255<Cls_657> Cls_253;
    private static final int Cls_190 = 345006385;
    private static final int id_7098 = 1378776290;
    private static final int id_0292 = -1104095097;
    private static final int id_7099 = 1854774640;
    private static final int hbxqsrg8yy0 = -1781762702;
    private static final int dsu039q = 1790606815;

    public KillEffectsModule() {
        this.Cls_481 = new Cls_813(id_7074);
        this.id_7093 = new Cls_813(id_7075);
        this.id_7094 = new Cls_813(id_3281);
        this.id_7095 = new Int2LongOpenHashMap();
        this.id_6268 = this::id_7100;
        this.id_6354 = this::id_7101;
        this.id_7096 = this::Cls_780;
        this.id_7097 = this::id_2720;
        this.Cls_253 = this::id_7102;
    }



    @Override
    public void nc() {
        int var1 = -1020690664;
        var1 = Integer.rotateLeft(var1 * 1389826361, 13) ^ 1487749311;
        int var2 = var1 ^ 915538316;
        if ((var2 ^ var1) != 915538316) {
            int var10000 = (-172261740 ^ var1) - 13986741;
        }

        this.id_6207.clear();
        this.id_7092.clear();
        this.id_0253.clear();
        this.id_7095.clear();
    }

    private static float id_7103(int var0) {
        int var1 = id_1893.id_7104(1187349479);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -34219411;
        if ((var2 ^ var1) != -34219411) {
            int var10000 = Integer.rotateRight(-1154459254 ^ var1, 10) + -1355254031;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_7105(String var0, int var1, int var2, int var3) {
        int var4 = -519294101;
        var4 = Integer.rotateLeft(var4 * -1967597099, 27) ^ -1493997092;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 22);
        int var5 = var4 ^ -289237962;
        if ((var5 ^ var4) != -289237962) {
            int var10000 = (265201501 ^ var4) + -1365274834;
        }

        return id_7106(var0, var1, var2, var3);
    }

    private void id_7107(class_243 var1, float var2, int var3, Cls_349 var4, long var5, boolean var7, boolean var8) {
        int var30 = id_1893.id_7104(-1257212666);
        var30 = Integer.rotateLeft(System.identityHashCode(this) ^ var30, 28);
        var30 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var30;
        int var31 = var30 ^ 25844357;
        if ((var31 ^ var30) != 25844357) {
            int var10000 = Integer.rotateRight(-1264963709 ^ var30, 9) + -485924840;
        }

        for (int var9 = 0; var9 < var3; var9++) {
            double var10 = id_7073.nextDouble()
                * Double.longBitsToDouble(224364822214684061L ^ 4833553612241567877L)
                * Double.longBitsToDouble(7687069100689316163L ^ 3075383082261928259L);
            double var12 = Math.acos(Double.longBitsToDouble(-8567450421310428962L ^ -3955764402883041058L) * id_7073.nextDouble() - 1.0);
            double var14 = var2 * Math.cbrt(id_7073.nextDouble());
            double var16 = var14 * Math.sin(var12) * Math.cos(var10);
            double var18 = var14 * Math.cos(var12);
            double var20 = var14 * Math.sin(var12) * Math.sin(var10);
            double var22 = var8
                ? Double.longBitsToDouble(-2284635357435480530L ^ -2311689718595379246L)
                : (
                    var7
                        ? Double.longBitsToDouble(5936148872579934544L ^ 7910259097114316042L)
                        : Double.longBitsToDouble(-4038273197777454828L ^ -545577014181754898L)
                );
            double var24 = (id_7073.nextDouble() - Double.longBitsToDouble(7586628760836199861L ^ 6244556071879792053L)) * var22;
            double var26 = var8
                ? Double.longBitsToDouble(58556771371018326L ^ 4564567987241686700L)
                    + id_7073.nextDouble() * Double.longBitsToDouble(6780682966940529198L ^ 7028920190247628053L)
                : (
                    var7
                        ? Double.longBitsToDouble(8710029276211013184L ^ 5150608090458477177L)
                            + id_7073.nextDouble() * Double.longBitsToDouble(6224459258793000892L ^ 7621711622650817479L)
                        : (id_7073.nextDouble() - Double.longBitsToDouble(-2326815582754604461L ^ -2281779586480899501L))
                            * Double.longBitsToDouble(1603427024120870766L ^ 3014313890626560789L)
                );
            double var28 = (id_7073.nextDouble() - Double.longBitsToDouble(-2287304062771507012L ^ -2332340059045211972L)) * var22;
            this.id_7108(var1, var16, var18, var20, var24, var26, var28, var4, var5, var7, var8);
        }
    }

    private void Cls_780(Cls_261 var1) {
        int var5 = 1675845320;
        var5 = Integer.rotateLeft(var5 * -1836678125, 13) ^ -1192345035;
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 2);
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 5);
        int var6 = var5 ^ 2130693169;
        if ((var6 ^ var5) != 2130693169) {
            int var10000 = (488411897 ^ var5) - -1732296243;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (var1.id_1704() instanceof class_2663 var2
                && var2.method_11470() == 3
                && var2.method_11469(mc.field_1687) instanceof class_1309 var4
                && var4 != mc.field_1724) {
                this.id_6619(var4);
            }
        }
    }

    private static float Cls_099(int var0) {
        int var1 = id_1893.id_7104(-347025971);
        int var2 = var1 ^ -1953383030;
        if ((var2 ^ var1) != -1953383030) {
            int var10000 = Integer.rotateRight(1623289927 ^ var1, 15) - -1144375340;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_5343(int var0) {
        int var1 = -1222972521;
        var1 = Integer.rotateLeft(var1 * -1332665611, 26) ^ -1843899290;
        int var2 = var1 ^ -2051023212;
        if ((var2 ^ var1) != -2051023212) {
            int var10000 = (849687811 ^ var1) + -1210102988;
        }

        return Float.intBitsToFloat(var0);
    }

    private static int Cls_749(int var0) {
        int var1 = id_1893.id_7104(-1662158934);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1625745300;
        if ((var2 ^ var1) != -1625745300) {
            int var10000 = Integer.rotateRight(66351046 ^ var1, 3) - 2130126901;
        }

        return Integer.reverse(var0);
    }

    private boolean id_7084() {
        int var1 = id_1893.id_7104(189643570);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1177020171;
        if ((var2 ^ var1) != 1177020171) {
            int var10000 = (Integer.rotateLeft(1298816057 ^ var1, 12) + 1681836578) * 1298816057;
            var10000 = (int)(-8081443431654298801L ^ var1 ^ 1835360996612944480L);
        }

        return this.id_7076.id_0172(this.id_7078);
    }

    private void id_7100(Cls_048 var1) {
        int var4 = id_1893.id_7104(1838326027);
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 4);
        var4 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 6);
        int var5 = var4 ^ -366672329;
        if ((var5 ^ var4) != -366672329) {
            int var10000 = (Integer.rotateLeft(-2018007236 ^ var4, 3) - 1939529599) * -2018007235;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_7080.id_0179()) {
            if (var1.id_0453() instanceof class_1309 var2 && var2 != mc.field_1724) {
                this.id_6619(var2);
            }
        }
    }

    private static String[] rht9vu8jn2dxmj(String var0) {
        return var0.split("\u0001\u0017", -1);
    }

    private void id_1728(class_1309 var1, Cls_349 var2) {
        int var10 = -1679082764;
        var10 = Integer.rotateLeft(var10 * -1757543781, 21) ^ -169754185;
        var10 = System.identityHashCode(this) ^ var10;
        var10 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var10;
        int var11 = var10 ^ -2030015755;
        if ((var11 ^ var10) != -2030015755) {
            int var10000 = (485183489 ^ var10) - 190732464;
        }

        class_243 var3 = var1.method_19538();
        float var4 = var1 instanceof class_1657 ? Float.intBitsToFloat(-1845376083 + -1390948883) : var1.method_17681();
        float var5 = var1 instanceof class_1657 ? Float.intBitsToFloat(Integer.reverse(1989764178) ^ 1975582472) : var1.method_17682();
        int var6 = Math.max(-1090383207 - -1090383219, Math.round(this.Cls_717.id_0175()));
        long var7 = Math.max(-8431225985470130719L ^ -8431225985470130903L, Math.round(this.Cls_610.id_0175()));
        boolean var9 = this.id_2395.id_0179();
        this.id_7107(
            var3.method_1031(0.0, var5 - Float.intBitsToFloat(Integer.rotateLeft(1823364253 ^ -1699657547, 9)), 0.0),
            var4 * Float.intBitsToFloat(839878001 - -212388987),
            var6 / (1941454705 + -1941454698),
            var2,
            var7,
            var9,
            false
        );
        this.id_7109(
            var3,
            var4 * Float.intBitsToFloat(356077427 - -700216092),
            var5 * Float.intBitsToFloat(Integer.rotateLeft(-9495512 ^ 1726006705, 10)),
            var6 / 2,
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(var4 * Float.intBitsToFloat(1083904409 ^ 2121946679), var5 * Float.intBitsToFloat(-1938752148 - 1295056236), 0.0),
            var4 * Float.intBitsToFloat(1374309092 - 330430712),
            var5 * Float.intBitsToFloat(-333098558 + 1384023368),
            var6 / Integer.rotateLeft(719217152 ^ 786326016, 9),
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(
                -var4 * Float.intBitsToFloat(Integer.reverse(2128758777) ^ -1593638704),
                var5 * Float.intBitsToFloat(Integer.reverse(1276834997) ^ -1838196686),
                0.0
            ),
            var4 * Float.intBitsToFloat(Integer.rotateLeft(1498351233 ^ -373823546, 6)),
            var5 * Float.intBitsToFloat(-1752867036 + -1491175450),
            var6 / (715167053 ^ 715167045),
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(
                var4 * Float.intBitsToFloat(Integer.reverse(-1685589409) ^ -999541037),
                var5 * Float.intBitsToFloat(Integer.reverse(-837182033) ^ -881946034),
                0.0
            ),
            var4 * Float.intBitsToFloat(-1571426282 + -1681004812),
            var5 * Float.intBitsToFloat(1549196517 + -494916264),
            var6 / (Integer.reverse(1648748853) ^ -1399348671),
            var2,
            var7,
            var9
        );
        this.id_7110(
            var3,
            new class_243(-var4 * Float.intBitsToFloat(-1747507596 + -1504923498), var5 * Float.intBitsToFloat(1172183378 + -117903125), 0.0),
            var4 * Float.intBitsToFloat(410690476 + 631845726),
            var5 * Float.intBitsToFloat(Integer.reverse(-1723256030) ^ 2048628900),
            var6 / Integer.rotateLeft(-764003882 ^ -764036650, 17),
            var2,
            var7,
            var9
        );
        this.id_7107(
            var3.method_1031(0.0, var5 * Float.intBitsToFloat(Integer.reverse(778329645) ^ -1955701611), 0.0),
            var4 * Float.intBitsToFloat(-1089501411 ^ -2116514528),
            var6 / (485118948 - 485118942),
            var2,
            Math.round((float)var7 * Float.intBitsToFloat(-148281681 ^ -932861342)),
            false,
            true
        );
    }

    private void id_6996(class_1309 var1, Cls_349 var2, Cls_349 var3) {
        int var45 = id_1893.id_7104(-1331125769);
        var45 = System.identityHashCode(this) ^ var45;
        var45 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var45;
        int var46 = var45 ^ -264008171;
        if ((var46 ^ var45) != -264008171) {
            int var10000 = Integer.rotateRight(1089155042 ^ var45, 11) + -522687591;
        }

        class_243 var4 = var1.method_19538();
        float var5 = var1 instanceof class_1657 ? Float.intBitsToFloat(Integer.rotateLeft(-711281968 ^ -872208145, 24)) : var1.method_17681();
        float var6 = var1 instanceof class_1657 ? Float.intBitsToFloat(1365208874 + -293144772) : var1.method_17682();
        float var7 = var1.field_6283 != 0.0F ? var1.field_6283 : var1.method_36454();
        int var8 = Math.max(Integer.reverse(-1125667798) ^ 1412818723, Math.round(this.Cls_717.id_0175()));
        long var9 = Math.max(3837188036033197808L ^ 3837188036033197520L, Math.round(this.Cls_610.id_0175()));
        float var11 = this.id_7083.id_0175();
        float var12 = this.id_7088.id_0175();
        boolean var13 = this.id_2395.id_0179();
        List<id_1523> var14 = id_7111(var1);
        float var15 = 0.0F;

        for (id_1523 var17 : var14) {
            var15 += var17.id_7112;
        }

        float var47 = (float)Math.toRadians(var7);
        float var48 = class_3532.method_15374(var47);
        float var18 = class_3532.method_15362(var47);

        for (int var19 = 0; var19 < var8; var19++) {
            float var20 = (float)var19 / var8;
            float var21 = id_7073.nextFloat() * var15;
            id_1523 var22 = (id_1523)var14.get(0);
            float var23 = 0.0F;

            for (id_1523 var25 : var14) {
                var23 += var25.id_7112;
                if (var21 <= var23) {
                    var22 = var25;
                    break;
                }
            }

            class_243 var49 = var22.id_7113();
            float var50 = (float)(var49.field_1352 * var18 - var49.field_1350 * var48);
            float var26 = (float)var49.field_1351;
            float var27 = (float)(var49.field_1352 * var48 + var49.field_1350 * var18);
            double var28 = var12
                * (
                    Double.longBitsToDouble(-292873140988160203L ^ -4319881828658456779L)
                        + id_7073.nextDouble() * Double.longBitsToDouble(-7572508245175290597L ^ -6268849849477876453L)
                );
            double var30 = (id_7073.nextDouble() - Double.longBitsToDouble(-6565114197342402951L ^ -7276682938466941319L))
                * var28
                * Double.longBitsToDouble(7178659007801525433L ^ 2566972989374137529L);
            double var32 = var13
                ? Double.longBitsToDouble(5727348397781402434L ^ 8131893995016131246L)
                    + id_7073.nextDouble() * Double.longBitsToDouble(-5921006639215009551L ^ -7892431761960633128L)
                : (id_7073.nextDouble() - Double.longBitsToDouble(-8040247264008456088L ^ -5797454649577949080L))
                    * var28
                    * Double.longBitsToDouble(3389063935388054274L ^ 1220580714809160450L);
            double var34 = (id_7073.nextDouble() - Double.longBitsToDouble(-905314096321064280L ^ -3706553064545512792L))
                * var28
                * Double.longBitsToDouble(5739414785001911753L ^ 1127728766574523849L);
            double var36 = var4.field_1352
                + (id_7073.nextDouble() - Double.longBitsToDouble(5568261095765851117L ^ 8261413672933407725L))
                    * var5
                    * Double.longBitsToDouble(-8234012071230115983L ^ -5594438565184763625L);
            double var38 = var4.field_1351 + id_7073.nextDouble() * var6;
            double var40 = var4.field_1350
                + (id_7073.nextDouble() - Double.longBitsToDouble(6844195654215544999L ^ 6997318041546141863L))
                    * var5
                    * Double.longBitsToDouble(6891854856464597813L ^ 6936298912331982163L);
            class_2960 var42 = var19 % 3 == 0 ? id_7074 : id_7075;
            long var43 = var9 + id_7073.nextInt(Integer.rotateLeft(557271292 ^ 538659068, 16));
            this.id_0253.add(new id_7114(this, var4, var36, var38, var40, var50, var26, var27, var30, var32, var34, var2, var3, var20, var13, var43, var11, var42));
        }
    }

    private void id_7109(class_243 var1, float var2, float var3, int var4, Cls_349 var5, long var6, boolean var8) {
        int var22 = -992762046;
        var22 = Integer.rotateLeft(var22 * 1754727299, 22) ^ -44916274;
        var22 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var22, 4);
        int var23 = var22 ^ 1376377847;
        if ((var23 ^ var22) != 1376377847) {
            int var10000 = (-1764066123 ^ var22) + 361246931;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        for (int var9 = 0; var9 < var4; var9++) {
            double var10 = (id_7073.nextDouble() - Double.longBitsToDouble(720542899684936579L ^ 3900084236608506755L))
                * var2
                * Double.longBitsToDouble(-7462548648380626118L ^ -2850862629953238214L);
            double var12 = id_7073.nextDouble() * var3;
            double var14 = (id_7073.nextDouble() - Double.longBitsToDouble(-5463038330685301513L ^ -8372363689966641929L))
                * var2
                * Double.longBitsToDouble(-7005380386792977885L ^ -6831532091896681403L);
            double var16 = (id_7073.nextDouble() - Double.longBitsToDouble(-4138590128910138614L ^ -472660032230554870L))
                * (
                    var8
                        ? Double.longBitsToDouble(-8967383458373252759L ^ -4888359839214019310L)
                        : Double.longBitsToDouble(3597442542080144334L ^ 1043192192301857396L)
                );
            double var18 = var8
                ? Double.longBitsToDouble(8137712968100980431L ^ 5725875716396275765L)
                    + id_7073.nextDouble() * Double.longBitsToDouble(-2314920052141811208L ^ -2270466300739893565L)
                : (id_7073.nextDouble() - Double.longBitsToDouble(-277953583124161033L ^ -4340200447012348425L))
                    * Double.longBitsToDouble(3979555894574857176L ^ 625512032507801507L);
            double var20 = (id_7073.nextDouble() - Double.longBitsToDouble(-6416282552400438929L ^ -7416081669676689041L))
                * (
                    var8
                        ? Double.longBitsToDouble(3108433351282748001L ^ 1479191996609429018L)
                        : Double.longBitsToDouble(6790690877281184557L ^ 7037972232040669847L)
                );
            this.id_7108(var1, var10, var12, var14, var16, var18, var20, var5, var6, var8, false);
        }
    }

    private void id_7110(class_243 var1, class_243 var2, float var3, float var4, int var5, Cls_349 var6, long var7, boolean var9) {
        try {
            int var24 = 539266016;
            var24 = Integer.rotateLeft(var24 * 1761968197, 3) ^ 1347733503;
            var24 = Integer.rotateLeft(System.identityHashCode(this) ^ var24, 26);
            var24 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var24, 10);
            int var25 = var24 ^ -620562374;
            if ((var25 ^ var24) != -620562374) {
                int var10000 = (-81366054 ^ var24) + 1715137931;
            }

            if ((658 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var26) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        class_243 var10 = var1.method_1019(var2);

        for (int var11 = 0; var11 < var5; var11++) {
            double var12 = (id_7073.nextDouble() - Double.longBitsToDouble(6604366097290774070L ^ 7225862845867902518L))
                * var3
                * Double.longBitsToDouble(2101727049017588028L ^ 6713413067444975932L);
            double var14 = -id_7073.nextDouble() * var4;
            double var16 = (id_7073.nextDouble() - Double.longBitsToDouble(7372188662035660801L ^ 6462461537306820609L))
                * var3
                * Double.longBitsToDouble(4351125657138188343L ^ 8962811675565576247L);
            double var18 = (id_7073.nextDouble() - Double.longBitsToDouble(-8977537833194247156L ^ -4861247773777613812L))
                * (
                    var9
                        ? Double.longBitsToDouble(-5062007240637860903L ^ -8763932899102516699L)
                        : Double.longBitsToDouble(-4829035774341817809L ^ -8977434255676406508L)
                );
            double var20 = var9
                ? Double.longBitsToDouble(-4885496717346422790L ^ -8961789384945475391L)
                    + id_7073.nextDouble() * Double.longBitsToDouble(3902652196202099790L ^ 699656043698904375L)
                : (id_7073.nextDouble() - Double.longBitsToDouble(7131706456342860488L ^ 6708368091370033864L))
                    * Double.longBitsToDouble(-7935306788812876436L ^ -5877124082261967728L);
            double var22 = (id_7073.nextDouble() - Double.longBitsToDouble(3115926609018992090L ^ 1503637942420354522L))
                * (
                    var9
                        ? Double.longBitsToDouble(-4079237859402288946L ^ -521361431716570830L)
                        : Double.longBitsToDouble(1111972570884324073L ^ 3529955413166810578L)
                );
            this.id_7108(var10, var12, var14, var16, var18, var20, var22, var6, var7, var9, false);
        }
    }

    private static double id_7115(double var0, double var2, double var4) {
        int var6 = 309330293;
        var6 = Integer.rotateLeft(var6 * -1426671303, 3) ^ -891116034;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var6, 26);
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var6, 2);
        int var7 = var6 ^ -1233617797;
        if ((var7 ^ var6) != -1233617797) {
            int var10000 = (-1542947570 ^ var6) + 1507584567;
        }

        return var0 + (var2 - var0) * var4;
    }

    private static int id_7116(int var0, int var1, float var2) {
        int var15 = 1407339877;
        var15 = Integer.rotateLeft(var15 * 319233947, 7) ^ 816586837;
        var15 = var0 ^ var15;
        int var16 = var15 ^ -315494494;
        if ((var16 ^ var15) != -315494494) {
            int var10000 = (-1093426489 ^ var15) + 514633037;
        }

        var2 = class_3532.method_15363(var2, 0.0F, 1.0F);
        int var3 = var0 >> (Integer.reverse(1160329539) ^ -1029925702) & -468964160 + 468964415;
        int var4 = var0 >> (Integer.reverse(1468186212) ^ 645743098) & 947659675 + -947659420;
        int var5 = var0 >> (1898062690 ^ 1898062698) & (Integer.reverse(1284961016) ^ 525298125);
        int var6 = var0 & (Integer.reverse(-217240856) ^ 391426096);
        int var7 = var1 >> (Integer.reverse(-1878583674) ^ 1634263057) & -2002629911 - -2002630166;
        int var8 = var1 >> Integer.rotateLeft(-2033780624 ^ -2033813392, 21) & 1589233574 - 1589233319;
        int var9 = var1 >> 6551377 + -6551369 & (Integer.reverse(775033293) ^ -1282913141);
        int var10 = var1 & (Integer.reverse(2105834751) ^ -12705471);
        int var11 = (int)(var3 + (var7 - var3) * var2);
        int var12 = (int)(var4 + (var8 - var4) * var2);
        int var13 = (int)(var5 + (var9 - var5) * var2);
        int var14 = (int)(var6 + (var10 - var6) * var2);
        return var11 << -2102082262 + 2102082286 | var12 << (-1823725850 ^ -1823725834) | var13 << -1737904662 + 1737904670 | var14;
    }

    private static int id_7117(int var0, float var1) {
        int var3 = 543322078;
        var3 = Integer.rotateLeft(var3 * 1273334999, 8) ^ 801942146;
        var3 = var0 ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 23);
        int var4 = var3 ^ 826948346;
        if ((var4 ^ var3) != 826948346) {
            int var10000 = (287855908 ^ var3) + 630723514;
        }

        int var2 = class_3532.method_15340(
            Math.round((var0 >> 924148231 - 924148207 & 549523357 + -549523102) * class_3532.method_15363(var1, 0.0F, 1.0F)),
            0,
            Integer.rotateLeft(-159650343 ^ -159650267, 30)
        );
        return var2 << (1359572493 ^ 1359572501) | var0 & (Integer.reverse(-1180545419) ^ -1366443422);
    }

    private static float id_7118(float var0) {
        try {
            int var1 = -792187950;
            var1 = Integer.rotateLeft(var1 * -1065507487, 4) ^ 1477944189;
            var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 15);
            int var2 = var1 ^ -147020406;
            if ((var2 ^ var1) != -147020406) {
                int var10000 = (670338648 ^ var1) + -694969060;
            }

            if ((812 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
        return var0 < Float.intBitsToFloat(-1722441279 - 1515561409)
            ? Float.intBitsToFloat(999768883 - -82361549) * var0 * var0 * var0
            : 1.0F
                - (float)Math.pow(
                        Float.intBitsToFloat(1793978217 ^ -1427247255) * var0 + 2.0F, Double.longBitsToDouble(5662087046001603506L ^ 1052652827387900850L)
                    )
                    / 2.0F;
    }

    private void id_7108(
        class_243 var1, double var2, double var4, double var6, double var8, double var10, double var12, Cls_349 var14, long var15, boolean var17, boolean var18
    ) {
        int var22 = 1420351357;
        var22 = Integer.rotateLeft(var22 * 2096760991, 27) ^ -1716271328;
        var22 = Integer.rotateLeft(System.identityHashCode(this) ^ var22, 22);
        var22 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var22;
        int var23 = var22 ^ 311192235;
        if ((var23 ^ var22) != 311192235) {
            int var10000 = (1176813014 ^ var22) + 1967664116;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        class_2960 var19 = !var18 && !id_7073.nextBoolean() ? id_7075 : id_7074;
        float var20 = this.id_7083.id_0175();
        float var21 = (var18 ? Float.intBitsToFloat(-1678217547 ^ -1536467578) : Float.intBitsToFloat(-1820570473 ^ -1408270428))
            * var20
            * (Float.intBitsToFloat(-1344672191 - 1887458471) + id_7073.nextFloat() * Float.intBitsToFloat(Integer.rotateLeft(-1591118276 ^ -1789639409, 7)));
        this.id_6207
            .add(
                new id_6582(
                    this,
                    var1.method_1031(var2, var4, var6),
                    var8,
                    var10,
                    var12,
                    var14.id_0249(var18 ? Float.intBitsToFloat(181543138 ^ 1239818466) : Float.intBitsToFloat(1190058683 + -57662139)),
                    var17,
                    var15 + id_7073.nextInt(Integer.rotateLeft(-378265214 ^ -378102398, 23)),
                    var21,
                    var19
                )
            );
    }

    private static float id_7119(float var0) {
        try {
            int var1 = 1090195510;
            var1 = Integer.rotateLeft(var1 * -1737972151, 12) ^ 2073701391;
            int var2 = var1 ^ -1354850624;
            if ((var2 ^ var1) != -1354850624) {
                int var10000 = (-272265482 ^ var1) + 1580517950;
            }

            if ((841 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
            return 1.0F - (float)Math.pow(1.0 - var0, Double.longBitsToDouble(718189819848429083L ^ 5332127638089502235L));
        }
    }

    private static float id_7120(int var0) {
        int var1 = id_1893.id_7104(1818520981);
        var1 = Integer.rotateRight(var0 ^ var1, 24);
        int var2 = var1 ^ 1621789150;
        if ((var2 ^ var1) != 1621789150) {
            int var10000 = Integer.rotateRight(214885451 ^ var1, 4) + -1855241136;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_3286(int var0) {
        int var1 = 867386846;
        var1 = Integer.rotateLeft(var1 * 1822383145, 8) ^ 75192302;
        var1 = Integer.rotateRight(var0 ^ var1, 22);
        int var2 = var1 ^ -709607297;
        if ((var2 ^ var1) != -709607297) {
            int var10000 = (-435747423 ^ var1) + -1612306184;
        }

        return Float.intBitsToFloat(var0);
    }

    private static Cls_349 id_0823(Cls_208 var0) {
        int var1 = 1902715410;
        var1 = Integer.rotateLeft(var1 * 725276469, 9) ^ 386894411;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2101872724;
        if ((var2 ^ var1) != 2101872724) {
            int var10000 = (203500102 ^ var1) - 1554132570;
        }

        return var0.id_0337();
    }

    private static void id_0736(KillEffectsModule var0, class_1309 var1, Cls_349 var2) {
        int var3 = -539995535;
        var3 = Integer.rotateLeft(var3 * -1948633201, 11) ^ -236883050;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 26);
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 1506169640;
        if ((var4 ^ var3) != 1506169640) {
            int var10000 = (-2045378215 ^ var3) + 547653452;
        }

        var0.Cls_253(var1, var2);
    }

    private static int id_7121(int var0) {
        int var1 = id_1893.id_7104(-1976748584);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 634442714;
        if ((var2 ^ var1) != 634442714) {
            int var10000 = Integer.rotateRight(-1342315006 ^ var1, 8) + 1411152249;
        }

        return Integer.reverse(var0);
    }

    private static float id_7122(int var0) {
        int var1 = 2137014491;
        var1 = Integer.rotateLeft(var1 * 2112499513, 24) ^ 340850634;
        int var2 = var1 ^ 770577553;
        if ((var2 ^ var1) != 770577553) {
            int var10000 = (1385059402 ^ var1) - 30671052;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_7123(int var0) {
        int var1 = -703109388;
        var1 = Integer.rotateLeft(var1 * -1713094709, 12) ^ 1339237941;
        int var2 = var1 ^ -1054203369;
        if ((var2 ^ var1) != -1054203369) {
            int var10000 = (389891299 ^ var1) - 2032552899;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_0979(KillEffectsModule var0, class_1309 var1, Cls_349 var2) {
        int var3 = 191405654;
        var3 = Integer.rotateLeft(var3 * -373618133, 11) ^ -1141678831;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 22);
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 1539559514;
        if ((var4 ^ var3) != 1539559514) {
            int var10000 = (1353403916 ^ var3) - 701562642;
        }

        var0.id_1728(var1, var2);
    }

    private static String[] id_7124(String var0) {
        int var5 = 1371317680;
        var5 = Integer.rotateLeft(var5 * 233910481, 28) ^ -1560462228;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 16);
        int var6 = var5 ^ 1015022475;
        if ((var6 ^ var5) != 1015022475) {
            int var10000 = (1832691259 ^ var5) - 1111479451;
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

    private static String id_7125(String var0, int var1, int var2, int var3) {
        int var4 = 1743645815;
        var4 = Integer.rotateLeft(var4 * 2056642191, 12) ^ 2130357535;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 10);
        var4 = Integer.rotateLeft(var2 ^ var4, 14);
        int var5 = var4 ^ -14932338;
        if ((var5 ^ var4) != -14932338) {
            int var10000 = (-1728984327 ^ var4) + 968663255;
        }

        return id_7106(var0, var1, var2, var3);
    }

    private static float id_7126(int var0) {
        int var1 = 371731147;
        var1 = Integer.rotateLeft(var1 * -1748425999, 18) ^ -1659239450;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -345791903;
        if ((var2 ^ var1) != -345791903) {
            int var10000 = (-45381462 ^ var1) + 1210377108;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_7127(Cls_575 var0, Cls_743 var1) {
        int var2 = -1172768969;
        var2 = Integer.rotateLeft(var2 * 1865065367, 26) ^ -45914519;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 4);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1686683286;
        if ((var3 ^ var2) != 1686683286) {
            int var10000 = (-560969311 ^ var2) + 1995413160;
        }

        return var0.id_0172(var1);
    }

    private static int id_7128(int var0, int var1) {
        int var2 = 645714946;
        var2 = Integer.rotateLeft(var2 * -678783565, 3) ^ -455230987;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1914938525;
        if ((var3 ^ var2) != 1914938525) {
            int var10000 = (1415540895 ^ var2) + -308193923;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_7129(int var0) {
        int var1 = -1811343666;
        var1 = Integer.rotateLeft(var1 * -349971613, 11) ^ 1487334895;
        int var2 = var1 ^ -209841693;
        if ((var2 ^ var1) != -209841693) {
            int var10000 = (1735853869 ^ var1) - -401930095;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_7130(int var0) {
        int var1 = id_1893.id_7104(691477027);
        int var2 = var1 ^ -1303469925;
        if ((var2 ^ var1) != -1303469925) {
            int var10000 = (Integer.rotateLeft(-1686521160 ^ var1, 6) + -669303933) * -1686521159;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_7131(Cls_575 var0, Cls_743 var1) {
        int var2 = -1297215864;
        var2 = Integer.rotateLeft(var2 * -779895027, 4) ^ 1799439804;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ -1332356489;
        if ((var3 ^ var2) != -1332356489) {
            int var10000 = (37475583 ^ var2) + -1560663314;
        }

        return var0.id_0172(var1);
    }

    private static float id_5736(int var0) {
        int var1 = 423136082;
        var1 = Integer.rotateLeft(var1 * 1339924843, 10) ^ 70833630;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1286309543;
        if ((var2 ^ var1) != -1286309543) {
            int var10000 = (-1435700725 ^ var1) + 1358252681;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_7132(int var0) {
        int var1 = -33005435;
        var1 = Integer.rotateLeft(var1 * 1062277033, 4) ^ -599900992;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 554872498;
        if ((var2 ^ var1) != 554872498) {
            int var10000 = (-551891401 ^ var1) + 1973435496;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_7133(int var0) {
        int var1 = -707474959;
        var1 = Integer.rotateLeft(var1 * 216057785, 9) ^ -1343571570;
        int var2 = var1 ^ 1487426600;
        if ((var2 ^ var1) != 1487426600) {
            int var10000 = (-1921212967 ^ var1) - -1076031289;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_7134(int var0) {
        int var1 = 496395372;
        var1 = Integer.rotateLeft(var1 * 1865086467, 6) ^ -652093112;
        int var2 = var1 ^ -2112040329;
        if ((var2 ^ var1) != -2112040329) {
            int var10000 = (-1618299365 ^ var1) + -1326925536;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String id_7135(String var0, int var1, int var2, int var3) {
        int var4 = id_1893.id_7104(1027976123);
        var4 = Integer.rotateLeft(var1 ^ var4, 14);
        int var5 = var4 ^ -1285505201;
        if ((var5 ^ var4) != -1285505201) {
            int var10000 = (Integer.rotateLeft(-1910172428 ^ var4, 4) - 987441351) * -1910172427;
        }

        return id_7106(var0, var1, var2, var3);
    }

    private static String id_7136(class_1299 var0) {
        int var1 = -50761689;
        var1 = Integer.rotateLeft(var1 * -2050432729, 21) ^ -911201110;
        int var2 = var1 ^ 1950862421;
        if ((var2 ^ var1) != 1950862421) {
            int var10000 = (-2000765838 ^ var1) - 1465604144;
        }

        return var0.toString();
    }

    private static float id_7137(class_1309 var0) {
        int var1 = -304262341;
        var1 = Integer.rotateLeft(var1 * 422218419, 13) ^ 1723429314;
        int var2 = var1 ^ 723434776;
        if ((var2 ^ var1) != 723434776) {
            int var10000 = (-960238045 ^ var1) - -1695037223;
        }

        return var0.method_17682();
    }

    private static int id_7138(int var0, int var1) {
        int var2 = 1111472531;
        var2 = Integer.rotateLeft(var2 * -478072123, 26) ^ 432453154;
        var2 = Integer.rotateLeft(var1 ^ var2, 19);
        int var3 = var2 ^ -188542033;
        if ((var3 ^ var2) != -188542033) {
            int var10000 = (-1224955332 ^ var2) - 816298414;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_7106(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -881675387;
            var6 = Integer.rotateLeft(var6 * 2088003315, 17) ^ 1774254281;
            var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
            var6 = Integer.rotateLeft(var3 ^ var6, 8);
            int var7 = var6 ^ 1340449241;
            if ((var7 ^ var6) != 1340449241) {
                int var10000 = (-2070474148 ^ var6) + 1523686289;
            }

            if ((725 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -347340828 ^ var2 - var5) + id_7098, 13) ^ Cls_190 + var5 * 1238375803);
        }

        return new String(var4);
    }

    private static int id_7139(class_1309 var0) {
        int var1 = -1290859451;
        var1 = Integer.rotateLeft(var1 * 559010863, 17) ^ 442990745;
        int var2 = var1 ^ -1220987442;
        if ((var2 ^ var1) != -1220987442) {
            int var10000 = (70662539 ^ var1) - -1288332129;
        }

        return var0.method_5628();
    }

    private static class_1299 id_7140(class_1309 var0) {
        int var1 = id_1893.id_7104(-943559593);
        int var2 = var1 ^ -1759534771;
        if ((var2 ^ var1) != -1759534771) {
            int var10000 = (Integer.rotateRight(1356713242 ^ var1, 13) + -818317983) * 1356713243;
        }

        return var0.method_5864();
    }

    private static float id_7141(int var0) {
        int var1 = id_1893.id_7104(-2040168378);
        int var2 = var1 ^ -499024102;
        if ((var2 ^ var1) != -499024102) {
            int var10000 = (Integer.rotateLeft(1680146268 ^ var1, 15) - 618171231) * 1680146269;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_7142(int var0) {
        int var1 = -1905552601;
        var1 = Integer.rotateLeft(var1 * -1984663077, 21) ^ -1850163305;
        var1 = Integer.rotateLeft(var0 ^ var1, 17);
        int var2 = var1 ^ -1781408441;
        if ((var2 ^ var1) != -1781408441) {
            int var10000 = (465194592 ^ var1) - -1319953206;
        }

        return Float.intBitsToFloat(var0);
    }

    private static CallSite id_2947(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1466044017;
            var15 = Integer.rotateLeft(var15 * -485711219, 12) ^ 1235511124;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 449414199;
            if ((var16 ^ var15) != 449414199) {
                int var10000 = (-1303087688 ^ var15) + 943292281;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0292 ^ var1.hashCode()) + var5 + id_7099 + var8 ^ id_0292, 11) + id_7099);
            }

            String[] var9 = id_7124(new String(var7));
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

    private boolean id_7082() {
        int var1 = 1683020213;
        var1 = Integer.rotateLeft(var1 * 103762047, 4) ^ -1183195877;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -915662579;
        if ((var2 ^ var1) != -915662579) {
            int var10000 = (-1388527432 ^ var1) - 1438457689;
        }

        return this.id_7076.id_0172(this.id_7078);
    }

    private void Cls_253(class_1309 var1, Cls_349 var2) {
        int var7 = id_1893.id_7104(1605601262);
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 11);
        var7 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var7;
        int var8 = var7 ^ 528944385;
        if ((var8 ^ var7) != 528944385) {
            int var10000 = Integer.rotateRight(1077185263 ^ var7, 11) - -893750740;
        }

        class_243 var3 = var1.method_19538().method_1031(0.0, Double.longBitsToDouble(3893634096430792662L ^ 698460420582843980L), 0.0);
        float var4 = var1 instanceof class_1657 ? Float.intBitsToFloat(1024087964 ^ 49033722) : var1.method_17682();
        float var5 = var1 instanceof class_1657 ? Float.intBitsToFloat(Integer.reverse(-1939749554) ^ 1304043435) : var1.method_17681();
        this.id_7092.add(new id_3908(this, var3, var4, var2));
        int var6 = Math.max(999185745 - 999185727, Math.round(this.Cls_717.id_0175() * Float.intBitsToFloat(Integer.reverse(1017562430) ^ 1111162022)));
        this.id_7107(
            var3.method_1031(0.0, var4 * Float.intBitsToFloat(-550959924 ^ -535152641), 0.0),
            var5 * Float.intBitsToFloat(Integer.reverse(-513659352) ^ 729040519),
            var6,
            var2,
            Math.round(this.Cls_610.id_0175() * Float.intBitsToFloat(-1937599351 - 1299564476)),
            false,
            true
        );
    }

    private static CallSite eplwgrm4o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ hbxqsrg8yy0 ^ var1.hashCode()) + var5 + dsu039q + var8 ^ hbxqsrg8yy0, 27) + dsu039q
                );
            }

            String[] var9 = rht9vu8jn2dxmj(new String(var7));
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

    private boolean id_6014() {
        int var1 = 176302167;
        var1 = Integer.rotateLeft(var1 * -589741855, 17) ^ -129216016;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1064173224;
        if ((var2 ^ var1) != -1064173224) {
            int var10000 = (-904910577 ^ var1) + -814896041;
        }

        return this.id_7076.id_0172(this.id_7078);
    }

    private boolean id_7085() {
        int var1 = 997852603;
        var1 = Integer.rotateLeft(var1 * 1053723469, 22) ^ -2123547693;
        int var2 = var1 ^ -2094803391;
        if ((var2 ^ var1) != -2094803391) {
            int var10000 = (-1202072582 ^ var1) + 2097728445;
        }

        return this.id_7076.id_0172(this.id_7078);
    }

    private boolean id_7087() {
        int var1 = 784778164;
        var1 = Integer.rotateLeft(var1 * 124587929, 3) ^ -411018650;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ 940475033;
        if ((var2 ^ var1) != 940475033) {
            int var10000 = (382222637 ^ var1) + -1512539141;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_7076.id_0172(this.id_7079);
        }
    }

    private boolean id_7089() {
        try {
            int var1 = -1043160534;
            var1 = Integer.rotateLeft(var1 * 212517861, 26) ^ -1372570141;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1401283868;
            if ((var2 ^ var1) != -1401283868) {
                int var10000 = (1839773902 ^ var1) - -907432499;
            }

            if ((665 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_7076.id_0172(this.id_7079);
    }

    private boolean id_2058() {
        int var1 = 1990317013;
        var1 = Integer.rotateLeft(var1 * -277584915, 12) ^ -1224162267;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 185062196;
        if ((var2 ^ var1) != 185062196) {
            int var10000 = (2108031201 ^ var1) - -205667154;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_7076.id_0172(this.id_7079);
        }
    }

    private void id_7102(Cls_657 var1) {
        int var12 = id_1893.id_7104(-1404483212);
        var12 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var12, 15);
        int var13 = var12 ^ 395685410;
        if ((var13 ^ var12) != 395685410) {
            int var10000 = (Integer.rotateRight(-1143150762 ^ var12, 10) - -1004690779) * -1143150761;
        }

        if (!this.id_6207.isEmpty() || !this.id_7092.isEmpty() || !this.id_0253.isEmpty()) {
            class_4587 var2 = var1.id_0335();
            class_4184 var3 = mc.field_1773.method_19418();
            float var4 = var1.id_0333();
            float var5 = this.id_7090.id_0175();
            float var6 = this.id_7086.id_0175();
            float var7 = this.id_4931.id_0175();
            this.Cls_481.Cls_834();
            this.id_7093.Cls_834();
            this.id_7094.Cls_834();

            for (id_3908 var9 : this.id_7092) {
                var9.id_2801(var3, var4, this.Cls_481, this.id_7093, this.id_7094);
            }

            this.id_7092.removeIf(id_3908::id_7143);

            for (id_6582 var17 : this.id_6207) {
                var17.id_7144();
                var17.id_7145(var3, var4, this.Cls_481, this.id_7093);
            }

            this.id_6207.removeIf(id_6582::id_7146);

            for (id_7114 var18 : this.id_0253) {
                var18.id_7147(var5, var6);
                var18.id_5712(var3, var4, var5, var6, var7, this.Cls_481, this.id_7093);
            }

            this.id_0253.removeIf(id_7114::id_7148);
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            Quaternionf var16 = var3.method_23767();
            Vector3f var19 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var16);
            Vector3f var10 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var16);
            Matrix4f var11 = var2.method_23760().method_23761();
            this.Cls_481.id_7149(var11, var19, var10);
            this.id_7093.id_7149(var11, var19, var10);
            this.id_7094.id_7149(var11, var19, var10);
            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    private static List<id_1523> id_7111(class_1309 var0) {
        int var16 = -1289958098;
        var16 = Integer.rotateLeft(var16 * 282699247, 21) ^ 614552041;
        var16 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var16;
        int var17 = var16 ^ 1440651576;
        if ((var17 ^ var16) != 1440651576) {
            int var10000 = (-423472106 ^ var16) - -1354384648;
        }

        ArrayList var1 = new ArrayList();
        String var2 = id_7136(id_7140(var0)).toLowerCase();
        float var3 = id_7137(var0);
        float var4 = var0.method_17681();
        if (!(var0 instanceof class_1657) && !var2.contains("player")) {
            float var18 = Math.max(Float.intBitsToFloat(468963003 + 582968440), var3 / Float.intBitsToFloat(511511282 ^ 562336616));
            if (var2.contains("zombie") || var2.contains("drowned") || var2.contains("husk")) {
                float var25 = Float.intBitsToFloat(Integer.reverse(-1242210320) ^ 821735341) * var18;
                float var31 = Float.intBitsToFloat(-221158327 - -1278122935) * var18;
                float var37 = Float.intBitsToFloat(Integer.rotateLeft(1594041386 ^ 1594047370, 17)) * var18;
                float var42 = Float.intBitsToFloat(id_7128(-1658644675 ^ 1965233982, 28)) * var18;
                float var47 = Float.intBitsToFloat(19976337 ^ 1062311743) * var18;
                float var52 = id_7142(-114801361 - -1172604830) * var18;
                float var57 = Float.intBitsToFloat(-295229782 - -1356388694) * var18;
                float var61 = var57;
                float var63 = var61 + var37;
                float var15 = var63 + var25;
                var1.add(
                    new id_1523(
                        -var25 / 2.0F, var63, -var25 / 2.0F, var25 / 2.0F, var15, var25 / 2.0F, Float.intBitsToFloat(Integer.reverse(2044062699) ^ -1776309346)
                    )
                );
                var1.add(
                    new id_1523(
                        -var31 / 2.0F,
                        var61,
                        -var42 / 2.0F,
                        var31 / 2.0F,
                        var63,
                        var42 / 2.0F,
                        Float.intBitsToFloat(Integer.rotateLeft(-1275646439 ^ -1275780711, 13))
                    )
                );
                var1.add(
                    new id_1523(var31 / 2.0F, var63 - var47, -var42 / 2.0F, var31 / 2.0F + var47, var63, var52, Float.intBitsToFloat(-513506183 ^ -1594588039))
                );
                var1.add(
                    new id_1523(-var31 / 2.0F - var47, var63 - var47, -var42 / 2.0F, -var31 / 2.0F, var63, var52, Float.intBitsToFloat(-2008765660 + -1186245412))
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(-2084805392 ^ -1205881862),
                        0.0F,
                        -var42 / 2.0F,
                        var31 / 2.0F,
                        var61,
                        var42 / 2.0F,
                        Float.intBitsToFloat(1543420524 - 446610028)
                    )
                );
                var1.add(
                    new id_1523(
                        -var31 / 2.0F, 0.0F, -var42 / 2.0F, Float.intBitsToFloat(-1041892204 + -104998282), var61, var42 / 2.0F, id_7141(-1389729064 ^ -330667304)
                    )
                );
            } else if (var2.contains("enderman")) {
                float var19 = Float.intBitsToFloat(1833419866 ^ 1380435034);
                float var26 = Float.intBitsToFloat(1858619246 - 789491156);
                float var32 = Float.intBitsToFloat(-849629320 + 1914143675);
                var1.add(
                    new id_1523(
                        -var19 / 2.0F,
                        var3 - var19,
                        -var19 / 2.0F,
                        var19 / 2.0F,
                        var3,
                        var19 / 2.0F,
                        Float.intBitsToFloat(Integer.reverse(-661875286) ^ 336146715)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(-1693700275 ^ 629944141),
                        var26,
                        id_7120(Integer.reverse(-360510009) ^ 1571864919),
                        Float.intBitsToFloat(Integer.rotateLeft(791719687 ^ -13586688, 27)),
                        var26 + var32,
                        Float.intBitsToFloat(-1406465931 ^ -1842673547),
                        id_7122(-1857410364 - 1333930692)
                    )
                );
                var1.add(
                    new id_1523(
                        id_7129(Integer.rotateLeft(1119521457 ^ 1119524337, 17)),
                        id_5736(1044390456 - -7540987),
                        Float.intBitsToFloat(-1052931588 - 57720111),
                        id_7123(1752086518 + -699148442),
                        var26 + var32,
                        id_5343(Integer.reverse(131582727) ^ -585160915),
                        Float.intBitsToFloat(Cls_749(-1046483091) ^ -144180861)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(-409664299 - 684881273),
                        id_3286(1151832315 ^ 2048173000),
                        Float.intBitsToFloat(id_7138(1261519378 ^ -762905717, 11)),
                        id_7134(Integer.rotateLeft(236013800 ^ 235313384, 11)),
                        var26 + var32,
                        Float.intBitsToFloat(169155587 + 867676362),
                        Float.intBitsToFloat(Integer.reverse(940511932) ^ 2094592028)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(923358891 - -102400095),
                        0.0F,
                        Float.intBitsToFloat(-350183297 - 760468402),
                        id_7132(-2142236643 ^ -1105404720),
                        var26,
                        Float.intBitsToFloat(Integer.rotateLeft(-1977227239 ^ -1189683986, 22)),
                        Float.intBitsToFloat(Integer.rotateLeft(553308047 ^ 553307032, 20))
                    )
                );
                var1.add(
                    new id_1523(
                        id_7126(-1857817267 - -755554176),
                        0.0F,
                        id_7133(-594542280 ^ 1633471989),
                        Float.intBitsToFloat(-1211500535 - -89775873),
                        var26,
                        Cls_099(id_7121(-1899887616) ^ 1038913468),
                        Float.intBitsToFloat(-1816497201 ^ -758484017)
                    )
                );
            } else if (var2.contains("creeper")) {
                float var20 = Float.intBitsToFloat(-5798666 - -1062763274) * var18;
                float var27 = Float.intBitsToFloat(1400262645 + -343298037) * var18;
                float var33 = Float.intBitsToFloat(1176624438 ^ 2036456758) * var18;
                float var38 = Float.intBitsToFloat(Integer.reverse(-614002549) ^ -276240677) * var18;
                float var43 = Float.intBitsToFloat(-1588534502 + -1653494718) * var18;
                float var48 = Float.intBitsToFloat(Integer.rotateLeft(-999320375 ^ 1047499977, 30)) * var18;
                float var53 = var43 + var33;
                float var58 = var53 + var20;
                var1.add(new id_1523(-var20 / 2.0F, var53, -var20 / 2.0F, var20 / 2.0F, var58, var20 / 2.0F, Float.intBitsToFloat(399841880 - -706405800)));
                var1.add(new id_1523(-var27 / 2.0F, var43, -var38 / 2.0F, var27 / 2.0F, var53, var38 / 2.0F, Float.intBitsToFloat(-1638529160 ^ -598079624)));
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.reverse(-1678641649) ^ -853327084) * var18,
                        0.0F,
                        Float.intBitsToFloat(-1456722276 ^ -1758712164) * var18,
                        Float.intBitsToFloat(Integer.rotateLeft(2117017544 ^ -1427909861, 28)) * var18 + var48,
                        var43,
                        Float.intBitsToFloat(-573583126 + 1613770518) * var18 + var48,
                        Float.intBitsToFloat(1976089468 - 883473276)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.reverse(1054862122) ^ -375703631) * var18 - var48,
                        0.0F,
                        Float.intBitsToFloat(Integer.rotateLeft(-2089223331 ^ 58260306, 26)) * var18,
                        Float.intBitsToFloat(-1570423893 + 451383586) * var18,
                        var43,
                        Float.intBitsToFloat(Integer.reverse(1305530175) ^ -1024259150) * var18 + var48,
                        Float.intBitsToFloat(Integer.reverse(-324251650) ^ 1053963575)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.rotateLeft(1554541218 ^ 1877424529, 10)) * var18,
                        0.0F,
                        Float.intBitsToFloat(Integer.rotateLeft(-793059211 ^ 280682594, 27)) * var18 - var48,
                        Float.intBitsToFloat(532810856 + 495632485) * var18 + var48,
                        var43,
                        Float.intBitsToFloat(-381946679 + -725349577) * var18,
                        Float.intBitsToFloat(Integer.reverse(1253873709) ^ -180798126)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(1005036385 ^ -2035585108) * var18 - var48,
                        0.0F,
                        Float.intBitsToFloat(877711081 + -1985007337) * var18 - var48,
                        Float.intBitsToFloat(200997950 ^ -1229573901) * var18,
                        var43,
                        Float.intBitsToFloat(948266307 ^ -2038078141) * var18,
                        Float.intBitsToFloat(-1968807242 + -1233543862)
                    )
                );
            } else if (var2.contains("spider") || var2.contains("silverfish") || var2.contains("endermite")) {
                float var24 = Math.max(Float.intBitsToFloat(-972761088 ^ -121105203), var4 / Float.intBitsToFloat(Integer.reverse(-1574137299) ^ -1946548362));
                float var30 = Float.intBitsToFloat(Integer.rotateLeft(248401899 ^ -171674981, 30)) * var24;
                float var36 = Float.intBitsToFloat(Integer.reverse(-1934802291) ^ -1908230863) * var24;
                float var41 = Float.intBitsToFloat(1480019218 ^ 1727382094) * var24;
                float var46 = Float.intBitsToFloat(928437507 - -132721405) * var24;
                float var51 = Float.intBitsToFloat(Integer.rotateLeft(705998615 ^ 705975063, 14)) * var24;
                float var56 = Float.intBitsToFloat(-2121775125 + -1112033259) * var24;
                var1.add(
                    new id_1523(
                        -var36 / 2.0F,
                        var30,
                        Float.intBitsToFloat(Integer.rotateLeft(1112569225 ^ -1558723215, 22)) * var24,
                        var36 / 2.0F,
                        var30 + var36,
                        Float.intBitsToFloat(-918194143 - -1962072523) * var24 + var36,
                        Float.intBitsToFloat(-439998362 + 1541003162)
                    )
                );
                var1.add(
                    new id_1523(
                        -var41 / 2.0F,
                        var30,
                        Float.intBitsToFloat(1748702697 + 1442659331) * var24,
                        var41 / 2.0F,
                        var30 + var41,
                        Float.intBitsToFloat(Integer.reverse(-1243528034) ^ 1192941121) * var24,
                        Float.intBitsToFloat(-1077193106 - 2119915118)
                    )
                );
                var1.add(
                    new id_1523(
                        -var46 / 2.0F,
                        var30,
                        Float.intBitsToFloat(1983220021 - -1208142007) * var24 - var56,
                        var46 / 2.0F,
                        var30 + var51,
                        Float.intBitsToFloat(Integer.reverse(-1086924542) ^ -22856431) * var24,
                        Float.intBitsToFloat(Integer.rotateLeft(-1783792631 ^ -1645413367, 3))
                    )
                );

                for (int var60 = 0; var60 < 4; var60++) {
                    float var62 = (Float.intBitsToFloat(Integer.reverse(281546959) ^ -851124283) - var60 * Float.intBitsToFloat(506575024 + 535290090)) * var24;
                    var1.add(
                        new id_1523(
                            var41 / 2.0F,
                            0.0F,
                            var62 - Float.intBitsToFloat(Integer.reverse(1954545544) ^ 749941475),
                            var41 / 2.0F + Float.intBitsToFloat(1440437873 - 382634404) * var24,
                            var30 + Float.intBitsToFloat(Integer.rotateLeft(-2086251403 ^ 1332431737, 17)) * var24,
                            var62 + Float.intBitsToFloat(338084362 + 690358979),
                            Float.intBitsToFloat(-2114156207 ^ -1057191599)
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var41 / 2.0F - Float.intBitsToFloat(2114573444 + -1056769975) * var24,
                            0.0F,
                            var62 - Float.intBitsToFloat(1399754328 ^ 1847739029),
                            -var41 / 2.0F,
                            var30 + Float.intBitsToFloat(981616929 + 60248185) * var24,
                            var62 + Float.intBitsToFloat(1389946494 ^ 1871981235),
                            Float.intBitsToFloat(1549045472 ^ 492080864)
                        )
                    );
                }
            } else if (var2.contains("iron_golem") || var2.contains("warden") || var2.contains("ravager")) {
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.rotateLeft(-1136443990 ^ -1136444201, 23)),
                        Float.intBitsToFloat(Integer.rotateLeft(-1782534191 ^ -1493983791, 21)),
                        Float.intBitsToFloat(-941785483 - 157122165),
                        Float.intBitsToFloat(1726751257 ^ 1483481625),
                        Float.intBitsToFloat(Integer.rotateLeft(-2130177486 ^ -1304422655, 11)),
                        Float.intBitsToFloat(Integer.rotateLeft(204692097 ^ 204710017, 14)),
                        Float.intBitsToFloat(Integer.rotateLeft(1236811895 ^ -1715978153, 25))
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(-1226446113 + 136975649),
                        Float.intBitsToFloat(1879165705 - 810876476),
                        Float.intBitsToFloat(Integer.rotateLeft(322666131 ^ 322536467, 14)),
                        Float.intBitsToFloat(Integer.rotateLeft(1198583743 ^ -2089750608, 26)),
                        Float.intBitsToFloat(125101888 + 949059366),
                        Float.intBitsToFloat(-1379440862 - 1864853282),
                        Float.intBitsToFloat(Integer.rotateLeft(-542444211 ^ -672205491, 3))
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.rotateLeft(2138077625 ^ -143623770, 25)),
                        Float.intBitsToFloat(Integer.reverse(14345975) ^ -785672243),
                        Float.intBitsToFloat(Integer.rotateLeft(1550861696 ^ -1374280723, 29)),
                        Float.intBitsToFloat(-363028129 - -1425864763),
                        Float.intBitsToFloat(-1669914696 - 1550891346),
                        Float.intBitsToFloat(Integer.rotateLeft(1489776518 ^ -872473399, 26)),
                        Float.intBitsToFloat(-2082952314 - 1109961606)
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.rotateLeft(511852600 ^ 1193007751, 24)),
                        Float.intBitsToFloat(-318123820 ^ -750445543),
                        Float.intBitsToFloat(1320752710 + 1871951495),
                        Float.intBitsToFloat(Integer.rotateLeft(1612807014 ^ 1612825718, 16)),
                        Float.intBitsToFloat(940034343 - -134126911),
                        Float.intBitsToFloat(1093500609 ^ 2137109004),
                        Float.intBitsToFloat(Integer.rotateLeft(43588372 ^ 318053140, 2))
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(159737934 ^ 888187585),
                        0.0F,
                        Float.intBitsToFloat(-527819890 - 574443201),
                        Float.intBitsToFloat(-890858212 + 1943796288),
                        Float.intBitsToFloat(-946625056 ^ -130062035),
                        Float.intBitsToFloat(-2101031489 ^ -1131937422),
                        Float.intBitsToFloat(Integer.rotateLeft(2066099386 ^ -81383759, 21))
                    )
                );
                var1.add(
                    new id_1523(
                        Float.intBitsToFloat(Integer.rotateLeft(-17451491 ^ -188168986, 22)),
                        0.0F,
                        Float.intBitsToFloat(1329508526 - -1863195679),
                        Float.intBitsToFloat(Integer.reverse(897817381) ^ 430703395),
                        Float.intBitsToFloat(-1377689571 + -1848988496),
                        Float.intBitsToFloat(-671547760 - -1716768317),
                        Float.intBitsToFloat(1855441724 ^ 803719996)
                    )
                );
            } else if (!var2.contains("slime") && !var2.contains("magma_cube")) {
                if (!var2.contains("cow")
                    && !var2.contains("pig")
                    && !var2.contains("sheep")
                    && !var2.contains("horse")
                    && !var2.contains("wolf")
                    && !var2.contains("cat")
                    && !var2.contains("fox")
                    && !var2.contains("llama")
                    && !var2.contains("hoglin")
                    && !var2.contains("camel")
                    && !var2.contains("sniffer")
                    && !var2.contains("panda")
                    && !var2.contains("polar_bear")
                    && !var2.contains("goat")
                    && !var2.contains("rabbit")
                    && !var2.contains("donkey")
                    && !var2.contains("mule")
                    && !var2.contains("strider")
                    && (!(var3 < var4 * Float.intBitsToFloat(-1899505955 ^ -1318997829)) || var2.contains("player"))) {
                    if (!var2.contains("bat")
                        && !var2.contains("phantom")
                        && !var2.contains("ghast")
                        && !var2.contains("blaze")
                        && !var2.contains("bee")
                        && !var2.contains("dragon")
                        && !var2.contains("allay")
                        && !var2.contains("vex")
                        && !var2.contains("parrot")) {
                        float var23 = Float.intBitsToFloat(-442899211 + 1499863819) * var18;
                        float var29 = Float.intBitsToFloat(Integer.reverse(479898459) ^ -439002824) * var18;
                        float var35 = Float.intBitsToFloat(2098022526 + -1036863614) * var18;
                        float var40 = Float.intBitsToFloat(Integer.reverse(-1314689581) ^ -180959859) * var18;
                        float var45 = Float.intBitsToFloat(Integer.rotateLeft(-2028645840 ^ -2028623824, 14)) * var18;
                        float var50 = Float.intBitsToFloat(-984797646 ^ -99799502) * var18;
                        float var55 = var50;
                        float var59 = var55 + var35;
                        float var14 = var59 + var23;
                        var1.add(
                            new id_1523(
                                -var23 / 2.0F,
                                var59,
                                -var23 / 2.0F,
                                var23 / 2.0F,
                                var14,
                                var23 / 2.0F,
                                Float.intBitsToFloat(Integer.reverse(-1129374295) ^ -730794691)
                            )
                        );
                        var1.add(new id_1523(-var29 / 2.0F, var55, -var40 / 2.0F, var29 / 2.0F, var59, var40 / 2.0F, Float.intBitsToFloat(203569700 + 902677980)));
                        var1.add(
                            new id_1523(
                                var29 / 2.0F,
                                var55,
                                -var40 / 2.0F,
                                var29 / 2.0F + var45,
                                var59,
                                var40 / 2.0F,
                                Float.intBitsToFloat(Integer.rotateLeft(1131247198 ^ -1016236513, 24))
                            )
                        );
                        var1.add(
                            new id_1523(
                                -var29 / 2.0F - var45, var55, -var40 / 2.0F, -var29 / 2.0F, var59, var40 / 2.0F, Float.intBitsToFloat(-162705821 ^ -1211281821)
                            )
                        );
                        var1.add(
                            new id_1523(
                                Float.intBitsToFloat(Integer.reverse(-578530848) ^ 1009383089),
                                0.0F,
                                -var40 / 2.0F,
                                var29 / 2.0F,
                                var55,
                                var40 / 2.0F,
                                Float.intBitsToFloat(Integer.rotateLeft(1033838031 ^ 1033846143, 17))
                            )
                        );
                        var1.add(
                            new id_1523(
                                -var29 / 2.0F,
                                0.0F,
                                -var40 / 2.0F,
                                Float.intBitsToFloat(1965249310 - -1182827500),
                                var55,
                                var40 / 2.0F,
                                Float.intBitsToFloat(Integer.rotateLeft(617596402 ^ 613328370, 8))
                            )
                        );
                    } else {
                        var1.add(
                            new id_1523(
                                -var4 * Float.intBitsToFloat(Integer.reverse(438932755) ^ -165047208),
                                var3 * Float.intBitsToFloat(Integer.rotateLeft(-901910363 ^ -901910191, 21)),
                                -var4 * Float.intBitsToFloat(-1805385515 ^ -1427898155),
                                var4 * Float.intBitsToFloat(915200137 ^ 135059593),
                                var3 * Float.intBitsToFloat(1092752542 ^ 2120357022),
                                var4 * Float.intBitsToFloat(-147473503 + 1196049503),
                                Float.intBitsToFloat(1725525383 - 617442695)
                            )
                        );
                        var1.add(
                            new id_1523(
                                var4 * Float.intBitsToFloat(-1979394640 + -1266996656),
                                var3 * Float.intBitsToFloat(Integer.rotateLeft(-753691055 ^ 176820214, 27)),
                                -var4 * Float.intBitsToFloat(-1201135644 - 2048611095),
                                var4 * Float.intBitsToFloat(1598347688 + -537188776),
                                var3 * Float.intBitsToFloat(-713348848 ^ -362983562),
                                var4 * Float.intBitsToFloat(-645342848 + 1690563405),
                                Float.intBitsToFloat(Integer.rotateLeft(1368600596 ^ 1368617444, 16))
                            )
                        );
                        var1.add(
                            new id_1523(
                                -var4 * Float.intBitsToFloat(-332999427 + 1394158339),
                                var3 * Float.intBitsToFloat(-1001748963 + 2055358128),
                                -var4 * Float.intBitsToFloat(-1578556883 ^ -1616515360),
                                -var4 * Float.intBitsToFloat(Integer.reverse(-463894651) ^ -1620993497),
                                var3 * Float.intBitsToFloat(Integer.rotateLeft(2140387082 ^ 435521580, 16)),
                                var4 * Float.intBitsToFloat(-1678119340 + -1571627399),
                                Float.intBitsToFloat(-427357783 - -1533605463)
                            )
                        );
                    }
                } else {
                    float var22 = Math.max(Float.intBitsToFloat(254356516 + 799252649), var3 / Float.intBitsToFloat(704982908 + 363725751));
                    float var28 = Float.intBitsToFloat(2046993574 ^ 1159898278) * var22;
                    float var34 = Float.intBitsToFloat(1497928522 + -438866762) * var22;
                    float var39 = 1.0F * var22;
                    float var44 = Float.intBitsToFloat(Integer.rotateLeft(-1807288722 ^ -733546992, 23)) * var22;
                    float var49 = Float.intBitsToFloat(1559918832 ^ 1677359344) * var22;
                    float var54 = Float.intBitsToFloat(-206794553 ^ -852717369) * var22;
                    var1.add(
                        new id_1523(
                            -var28 / 2.0F,
                            var44,
                            -var39 / 2.0F,
                            var28 / 2.0F,
                            var44 + var34,
                            var39 / 2.0F,
                            Float.intBitsToFloat(Integer.reverse(1837784979) ^ -1948626506)
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var49 / 2.0F,
                            var44 + var34 * Float.intBitsToFloat(Integer.reverse(-857016015) ^ -1281403085),
                            var39 / 2.0F - Float.intBitsToFloat(1837072965 - 800241016) * var22,
                            var49 / 2.0F,
                            var44 + var34 * Float.intBitsToFloat(Integer.reverse(-133661882) ^ 1574834207) + var49,
                            var39 / 2.0F - Float.intBitsToFloat(-2118127494 + -1140007853) * var22 + var49,
                            Float.intBitsToFloat(-1096584931 + -2094756125)
                        )
                    );
                    var1.add(
                        new id_1523(
                            var28 / 2.0F - var54,
                            0.0F,
                            var39 / 2.0F - var54,
                            var28 / 2.0F,
                            var44,
                            var39 / 2.0F,
                            Float.intBitsToFloat(Integer.reverse(-838219405) ^ -1881960333)
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var28 / 2.0F,
                            0.0F,
                            var39 / 2.0F - var54,
                            -var28 / 2.0F + var54,
                            var44,
                            var39 / 2.0F,
                            Float.intBitsToFloat(-1924459656 + -1275794296)
                        )
                    );
                    var1.add(
                        new id_1523(
                            var28 / 2.0F - var54,
                            0.0F,
                            -var39 / 2.0F,
                            var28 / 2.0F,
                            var44,
                            -var39 / 2.0F + var54,
                            Float.intBitsToFloat(1616388549 + -521675205)
                        )
                    );
                    var1.add(
                        new id_1523(
                            -var28 / 2.0F,
                            0.0F,
                            -var39 / 2.0F,
                            -var28 / 2.0F + var54,
                            var44,
                            -var39 / 2.0F + var54,
                            Float.intBitsToFloat(Integer.rotateLeft(1471821687 ^ 1471692151, 13))
                        )
                    );
                }
            } else {
                float var21 = var4 * Float.intBitsToFloat(Integer.rotateLeft(-1163488878 ^ -1163488914, 22));
                var1.add(new id_1523(-var21, 0.0F, -var21, var21, var3, var21, Float.intBitsToFloat(Integer.rotateLeft(-977158889 ^ -777929451, 29))));
                var1.add(
                    new id_1523(
                        -var21 * Float.intBitsToFloat(1626456714 ^ 1609679498),
                        var3 * Float.intBitsToFloat(1403177631 - 354601631),
                        -var21 * Float.intBitsToFloat(Integer.reverse(-2056183874) ^ 1123585697),
                        var21 * Float.intBitsToFloat(Integer.rotateLeft(-1983394719 ^ -1992569759, 6)),
                        var3 * Float.intBitsToFloat(-105236065 - -1166394977),
                        var21 * Float.intBitsToFloat(Integer.reverse(373184927) ^ -962954136),
                        Float.intBitsToFloat(Integer.rotateLeft(1716520375 ^ 1982596535, 2))
                    )
                );
            }

            return var1;
        } else {
            float var5 = Float.intBitsToFloat(Integer.rotateLeft(-2010748114 ^ -2010748706, 20));
            float var6 = Float.intBitsToFloat(Integer.reverse(1739548414) ^ 1080489446);
            float var7 = Float.intBitsToFloat(-700175098 + 1761334010);
            float var8 = id_7103(-683379287 + 1731955287);
            float var9 = Float.intBitsToFloat(1134556903 + -85980903);
            float var10 = Float.intBitsToFloat(-1234561048 - 1999247336);
            float var11 = var10;
            float var12 = var11 + var7;
            float var13 = var12 + var5;
            var1.add(
                new id_1523(
                    -var5 / 2.0F, var12, -var5 / 2.0F, var5 / 2.0F, var13, var5 / 2.0F, Float.intBitsToFloat(Integer.rotateLeft(2030544375 ^ 185050599, 26))
                )
            );
            var1.add(
                new id_1523(-var6 / 2.0F, var11, -var8 / 2.0F, var6 / 2.0F, var12, var8 / 2.0F, Float.intBitsToFloat(Integer.rotateLeft(23844694 ^ 23852974, 17)))
            );
            var1.add(new id_1523(var6 / 2.0F, var11, -var8 / 2.0F, var6 / 2.0F + var9, var12, var8 / 2.0F, Float.intBitsToFloat(-1772961725 ^ -674054077)));
            var1.add(new id_1523(-var6 / 2.0F - var9, var11, -var8 / 2.0F, -var6 / 2.0F, var12, var8 / 2.0F, id_7130(-1788753591 ^ -723400375)));
            var1.add(
                new id_1523(
                    Float.intBitsToFloat(Integer.rotateLeft(-2018992117 ^ 1033228456, 28)),
                    0.0F,
                    -var8 / 2.0F,
                    var6 / 2.0F,
                    var11,
                    var8 / 2.0F,
                    Float.intBitsToFloat(Integer.rotateLeft(610486031 ^ 610494399, 17))
                )
            );
            var1.add(
                new id_1523(
                    -var6 / 2.0F,
                    0.0F,
                    -var8 / 2.0F,
                    Float.intBitsToFloat(-95796896 - 1051093590),
                    var11,
                    var8 / 2.0F,
                    Float.intBitsToFloat(-1485125402 ^ -434452250)
                )
            );
            return var1;
        }
    }

    private void id_2720(Cls_024 var1) {
        try {
            int var5 = 1863940214;
            var5 = Integer.rotateLeft(var5 * 1002454905, 28) ^ 2048063377;
            var5 = System.identityHashCode(this) ^ var5;
            int var6 = var5 ^ -1404335184;
            if ((var6 ^ var5) != -1404335184) {
                int var10000 = (-1017973818 ^ var5) + -316610256;
            }

            if ((967 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            for (class_1297 var3 : mc.field_1687.method_18112()) {
                if (var3 instanceof class_1309 var4 && var4 != mc.field_1724 && (var4.method_6032() <= 0.0F || var4.field_6213 > 0)) {
                    this.id_6619(var4);
                }
            }
        }
    }

    private void id_6619(class_1309 var1) {
        try {
            int var7 = -802547069;
            var7 = Integer.rotateLeft(var7 * -1992001279, 27) ^ 869214781;
            var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 16);
            int var8 = var7 ^ -1445704997;
            if ((var8 ^ var7) != -1445704997) {
                int var10000 = (2046709848 ^ var7) - 357486405;
            }

            if ((403 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1 != null && var1 != mc.field_1724) {
            long var2 = System.currentTimeMillis();
            int var4 = id_7139(var1);
            if (var2 - this.id_7095.getOrDefault(var4, 0L) >= (-498303413506803126L ^ -498303413506802278L)) {
                this.id_7095.put(var4, var2);
                Cls_349 var5 = id_0823(this.id_3191);
                Cls_349 var6 = this.id_7081.id_0337();
                if (this.id_7076.id_0172(this.id_7079)) {
                    this.id_6996(var1, var5, var6);
                } else if (id_7131(this.id_7076, this.id_7077)) {
                    id_0979(this, var1, var5);
                } else if (id_7127(this.id_7076, this.id_7078)) {
                    id_0736(this, var1, var5);
                }
            }
        }
    }

    private boolean id_6999() {
        int var1 = -1922625468;
        var1 = Integer.rotateLeft(var1 * -1412872501, 18) ^ -1173179295;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1354308824;
        if ((var2 ^ var1) != 1354308824) {
            int var10000 = (-572650340 ^ var1) - 91459972;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_7076.id_0172(this.id_7079);
        }
    }

    private boolean id_7091() {
        int var1 = -1053623156;
        var1 = Integer.rotateLeft(var1 * 1068268283, 17) ^ 627645773;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1320932261;
        if ((var2 ^ var1) != -1320932261) {
            int var10000 = (1886834903 ^ var1) + -461540472;
        }

        return this.id_7076.id_0172(this.id_7078);
    }

    private void id_7101(Cls_235 var1) {
        int var3 = -1702929530;
        var3 = Integer.rotateLeft(var3 * -1986805369, 15) ^ 1079724279;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 10);
        int var4 = var3 ^ -1828947359;
        if ((var4 ^ var3) != -1828947359) {
            int var10000 = (142811623 ^ var3) + -761624451;
        }

        class_1309 var2 = var1.id_4797();
        if (var2 != null && var2 != mc.field_1724) {
            this.id_6619(var2);
        }
    }
}
