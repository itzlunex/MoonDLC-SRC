package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_746;

@ModuleInfo(name = "Physics Auditor", category = ModuleCategory.id_2772, desc = "Enterprise-grade real-time Polar AntiCheat & ML behavioral auditor for Aura debugging")
public class PhysicsAuditorModule extends ModuleBase {
    public final Cls_214 id_5321 = new Cls_214(this, "Aim Kinematics (Jerk/BÃ©zier)").id_0305(true);
    public final Cls_214 id_5322 = new Cls_214(this, "Post-Attack".concat(" (post(default))")).id_0305(true);
    public final Cls_214 Cls_770 = new Cls_214(this, "GCD & Sensitivity").id_0305(true);
    public final Cls_214 id_3757 = new Cls_214(this, "ML & Ent".concat("ropy / Lock")).id_0305(true);
    public final Cls_214 id_0069 = new Cls_214(this, "Combat / Rea".concat("ch / Raycast")).id_0305(true);
    public final Cls_214 id_5323 = new Cls_214(this, "Clicker Distribution").id_0305(true);
    public final Cls_214 id_5324 = new Cls_214(this, "Protocol & Order").id_0305(true);
    public final Cls_214 id_5325 = new Cls_214(this, "Movement & Gravity").id_0305(true);
    public final Cls_575 id_4005 = new Cls_575(this, "Strictness ".concat("Profile"));
    public final Cls_743 id_5326 = new Cls_743(this.id_4005, "Polar ".concat("Enterprise")).id_1416();
    public final Cls_743 id_1473 = new Cls_743(this.id_4005, "Strict");
    public final Cls_743 id_5327 = new Cls_743(this.id_4005, "Standard");
    public final Cls_743 id_0065 = new Cls_743(this.id_4005, "Lenient");
    public final Cls_214 id_5328 = new Cls_214(this, "Chat Alerts").id_0305(true);
    public final Cls_214 id_0236 = new Cls_214(this, "Sound Alert").id_0305(true);
    public final Cls_214 id_5329 = new Cls_214(this, "Telemet".concat("ry HUD")).id_0305(true);
    public final Cls_214 id_5330 = new Cls_214(this, "Fix Advice in Chat").id_0305(true);
    public final Cls_366 id_5331 = new Cls_366(this, "VL Buffer Threshold").id_0154(1.0F).id_0155(Float.intBitsToFloat(294961665 + 789265919)).id_0156(1.0F).id_0157(1.0F);
    private final Cls_467 TracersModule = new Cls_467();
    private final Cls_655 id_5332 = new Cls_655();
    private final Cls_174 id_0830 = new Cls_174();
    private final Cls_814 id_0072 = new Cls_814();
    private final Cls_262 id_5333 = new Cls_262();
    private final Cls_649 id_5334 = new Cls_649();
    private float id_5335 = 0.0F;
    private float AnticheatDetectModule = 0.0F;
    private boolean id_5336 = false;
    private final Map<String, Float> id_5337 = new HashMap<>();
    private final Map id_5338 = new HashMap();
    private final Cls_255<Cls_024> id_4691 = this::id_5339;
    private final Cls_255<Cls_729> id_1426 = this::id_5340;
    private final Cls_255<Cls_021> id_4917 = this::id_5341;
    private static final int id_5342 = 234282884;
    private static final int id_5343 = -1237121080;
    private static final int id_3118 = 1183214472;
    private static final int Cls_009 = 1889365533;
    private static final int s4qa2cq8vupe = 1350384611;
    private static final int va0sivonvv3 = -1809741745;



    @Override
    public void nt() {
        int var1 = 1809787925;
        var1 = Integer.rotateLeft(var1 * 1200399625, 9) ^ -1511579991;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ 343610888;
        if ((var2 ^ var1) != 343610888) {
            int var10000 = (2141469213 ^ var1) - -1627252909;
        }

        id_5344(this);
        this.id_5345("Â§aEnabledÂ§f. Polar Enterprise ML, Kinematics, Protocol & Statistical Auditing active.");
    }

    @Override
    public void nc() {
        int var1 = 920120677;
        var1 = Integer.rotateLeft(var1 * -1147152451, 3) ^ -94389410;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 772815442;
        if ((var2 ^ var1) != 772815442) {
            int var10000 = (415749943 ^ var1) - -657151791;
        }

        this.id_5346();
    }

    private static CallSite g6ae115pq5r4j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ s4qa2cq8vupe ^ var1.hashCode() ^ var5 + va0sivonvv3 + var8 * -1025456409) + s4qa2cq8vupe)
                        ^ va0sivonvv3
                );
            }

            String[] var9 = sxt7msv1cd2z(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite Cls_468(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -373444358;
            var15 = Integer.rotateLeft(var15 * 641912561, 10) ^ 288383873;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 23);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 690546871;
            if ((var16 ^ var15) != 690546871) {
                int var10000 = (-1063954355 ^ var15) + 881978501;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3118 ^ var1.hashCode() ^ var5 + Cls_009 ^ var8 * 1724838219 ^ id_3118, 11) ^ Cls_009);
            }

            String[] var9 = id_5347(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_5339(Cls_024 var1) {
        int var3 = -2120793820;
        var3 = Integer.rotateLeft(var3 * -1678371499, 9) ^ -1419352923;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 18);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -913111798;
        if ((var4 ^ var3) != -913111798) {
            int var10000 = (1208239150 ^ var3) - 1053664417;
        }

        class_746 var2 = mc.field_1724;
        if (var2 != null && mc.field_1687 != null) {
            if (!this.id_5336) {
                this.id_5335 = var2.method_36454();
                this.AnticheatDetectModule = var2.method_36455();
                this.id_5336 = true;
            }

            this.id_0072.id_5348(var2);
            if (!this.id_5337.isEmpty()) {
                this.id_5337.entrySet().removeIf(PhysicsAuditorModule::id_5349);
            }
        }
    }

    private void id_5340(Cls_729 var1) {
        int var12 = Cls_049.id_1072(128949760);
        var12 = System.identityHashCode(this) ^ var12;
        int var13 = var12 ^ -1232846748;
        if ((var13 ^ var12) != -1232846748) {
            int var10000 = Integer.rotateLeft(-1322525084 ^ var12, 9) - 2024639831;
        }

        class_746 var2 = mc.field_1724;
        if (var2 != null && mc.field_1687 != null && this.id_5336) {
            class_2596 var3 = var1.id_2280();
            String var4 = this.id_4005.id_0343() != null ? this.id_4005.id_0343().getName() : "Polar ".concat("Enterprise");
            if (var3 instanceof class_2828 var5) {
                if (var5.method_36172()) {
                    float var6 = var5.method_12271(this.id_5335);
                    float var7 = var5.method_12270(this.AnticheatDetectModule);
                    float var8 = class_3532.method_15393(var6 - this.id_5335);
                    float var9 = var7 - this.AnticheatDetectModule;
                    if (this.id_5321.id_0179() || this.id_5322.id_0179()) {
                        List var10 = this.TracersModule.id_5350(var2, var8, var9, var4, false);
                        this.id_5351(var10);
                    }

                    if (this.Cls_770.id_0179()) {
                        List var17 = this.id_5332.id_0009(mc, var8, var9, var4);
                        this.id_5351(var17);
                    }

                    if (this.id_3757.id_0179()) {
                        class_1309 var18 = this.Cls_587();
                        List var11 = this.id_0830.id_3315(var2, var18, var6, var7, var8, var9, var4);
                        this.id_5351(var11);
                    }

                    this.id_5335 = var6;
                    this.AnticheatDetectModule = var7;
                }

                if (this.id_5325.id_0179()) {
                    List var16 = this.id_5334.id_5352(mc, var2, var5, var4);
                    this.id_5351(var16);
                }
            }

            if (var3 instanceof class_2824) {
                this.TracersModule.id_5353(this.id_5335, this.AnticheatDetectModule);
                this.id_0830.id_3314(this.id_5335);
                if (this.id_5323.id_0179()) {
                    List var14 = this.id_5333.id_5214(var4);
                    this.id_5351(var14);
                }
            }

            if (this.id_0069.id_0179() || this.id_5324.id_0179()) {
                List var15 = this.id_0072.id_5354(mc, var3, var4);
                this.id_5351(var15);
            }
        }
    }

    private void id_5341(Cls_021 var1) {
        int var32 = -256251661;
        var32 = Integer.rotateLeft(var32 * -927501473, 16) ^ -904230839;
        int var33 = var32 ^ 352200877;
        if ((var33 ^ var32) != 352200877) {
            int var10000 = (-465059746 ^ var32) - -1297620429;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_5329.id_0179() && mc.field_1724 != null && mc.field_1772 != null) {
            Cls_721 var2 = var1.id_0821();
            int var3 = 212641707 - 212641701;
            int var4 = Integer.rotateLeft(2066216821 ^ 2066191221, 23);
            int var5 = Integer.rotateLeft(-329430192 ^ -165852336, 11);
            int var6 = 1510382864 + -1510382726;
            var2.method_25294(var3, var4, var3 + var5, var4 + var6, 50791955 - 854913529);
            var2.method_25294(var3, var4, var3 + var5, var4 + 1, 875387293 + -887292981);
            var2.method_25294(var3, var4, var3 + 1, var4 + var6, 2146388220 + 2136673388);
            var2.method_25294(var3 + var5 - 1, var4, var3 + var5, var4 + var6, -9933124 ^ 2243540);
            var2.method_25294(var3, var4 + var6 - 1, var3 + var5, var4 + var6, -2099890117 + 2087984429);
            var2.method_51433(
                mc.field_1772,
                "Â§6[Polar ML Auditor] Â§7Telemetry",
                var3 + Integer.rotateLeft(-1555728252 ^ -1606059900, 9),
                var4 + 5,
                Integer.reverse(-531689128) ^ 444009976,
                true
            );
            var2.method_51433(
                mc.field_1772,
                "Â§8Profile: Â§f" + (this.id_4005.id_0343() != null ? this.id_4005.id_0343().getName() : "Polar"),
                var3 + Integer.rotateLeft(-1065698472 ^ -1065727144, 23),
                var4 + 5,
                -1360300431 ^ -1374385778,
                true
            );
            var2.method_25294(
                var3 + 4, var4 + (295625777 - 295625761), var3 + var5 - 4, var4 + -801809706 + 801809723, Integer.rotateLeft(2031957268 ^ -1665410037, 27)
            );
            int var7 = var4 + 556415562 + -556415541;
            int var8 = Integer.rotateLeft(1150302070 ^ 1151022966, 16);
            float var9 = this.TracersModule.id_5355;
            String var10 = var9 > Float.intBitsToFloat(Integer.reverse(-461576185) ^ -1561903577)
                ? "Â§c"
                : (var9 > Float.intBitsToFloat(-948651952 - -2066433968) ? "Â§e" : "Â§a");
            var2.method_51433(mc.field_1772, "Angular Je".concat("rk (j):"), var3 + (-512091114 - -512091120), var7, -1908329513 ^ -1903296741, true);
            var2.method_51433(
                mc.field_1772, String.format("%s%.1fÂ°/tÂ²", var10, var9), var3 + (Integer.reverse(-495285190) ^ 1546739397), var7, 1097905712 - 1081128497, true
            );
            var7 += var8;
            float var11 = this.TracersModule.id_4380;
            String var12 = var11 > Float.intBitsToFloat(1163596342 ^ 2049335954)
                ? "Â§c"
                : (var11 > Float.intBitsToFloat(Integer.rotateLeft(2132712506 ^ -590945590, 15)) ? "Â§e" : "Â§a");
            var2.method_51433(
                mc.field_1772,
                "BÃ©zier Linear".concat("ity (RÂ²):"),
                var3 + Integer.rotateLeft(512899829 ^ 512948981, 19),
                var7,
                Integer.rotateLeft(59394474 ^ -813005466, 8),
                true
            );
            var2.method_51433(
                mc.field_1772, String.format("%s%.4f", var12, var11), var3 + Integer.rotateLeft(-469694223 ^ -335476493, 6), var7, -279277595 + 296054810, true
            );
            var7 += var8;
            float var13 = this.TracersModule.id_3314;
            String var14 = var13 < Float.intBitsToFloat(-395534102 - -1437399216)
                ? "Â§c"
                : (var13 < Float.intBitsToFloat(-144201841 + 1196133284) ? "Â§e" : "Â§a");
            var2.method_51433(
                mc.field_1772, "Post-Attack Ratio (R):", var3 + Integer.rotateLeft(-194847876 ^ -194847812, 27), var7, 312246769 ^ 307252541, true
            );
            var2.method_51433(
                mc.field_1772, String.format("%s%.3f", var14, var13), var3 + Integer.rotateLeft(795993131 ^ -1385044949, 8), var7, 573522411 + -556745196, true
            );
            var7 += var8;
            float var15 = this.id_5332.id_2068 * Float.intBitsToFloat(Integer.rotateLeft(686094428 ^ 1290074237, 25));
            String var16 = var15 > Float.intBitsToFloat(570983909 + 521632283)
                ? "Â§c"
                : (var15 > Float.intBitsToFloat(Integer.rotateLeft(-747776317 ^ -76687661, 26)) ? "Â§e" : "Â§a");
            var2.method_51433(mc.field_1772, "GCD Err".concat("or (%):"), var3 + (-1042320024 ^ -1042320018), var7, -1060969769 - -1074391541, true);
            var2.method_51433(mc.field_1772, String.format("%s%.1f%%", var16, var15), var3 + (-598472139 - -598472269), var7, -1091462697 ^ -1106352600, true);
            var7 += var8;
            float var17 = this.id_0830.Cls_340;
            String var18 = var17 > Float.intBitsToFloat(-472036042 + 1549133309) ? "Â§c" : (var17 > Float.intBitsToFloat(840096631 ^ 1915935607) ? "Â§e" : "Â§a");
            var2.method_51433(mc.field_1772, "Noise Ent".concat("ropy (H):"), var3 + (-546857676 ^ -546857678), var7, 1379676632 + -1366254860, true);
            var2.method_51433(mc.field_1772, String.format("%s%.2f", var18, var17), var3 + (1254475634 - 1254475504), var7, -770130370 + 786907585, true);
            var7 += var8;
            float var19 = this.id_0830.id_3303;
            String var20 = var19 < Float.intBitsToFloat(Integer.reverse(1943328257) ^ -1129847037)
                ? "Â§c"
                : (var19 < Float.intBitsToFloat(-1776894266 ^ -1419543479) ? "Â§e" : "Â§a");
            var2.method_51433(mc.field_1772, "Target Lock ".concat("Var (ÏƒÂ²):"), var3 + (-2042559320 - -2042559326), var7, -983265096 + 996686868, true);
            var2.method_51433(
                mc.field_1772,
                String.format("%s%.4f", var20, var19),
                var3 + Integer.rotateLeft(1779841842 ^ 1779857970, 25),
                var7,
                Integer.reverse(424728799) ^ -68881049,
                true
            );
            var7 += var8;
            double var21 = this.id_5333.id_5202;
            double var23 = this.id_5333.id_2070;
            String var25 = var21 < Double.longBitsToDouble(7116539263499542715L ^ -2507653140191207237L) ? "Â§c" : (var21 < 0.0 ? "Â§e" : "Â§a");
            var2.method_51433(
                mc.field_1772, "Kurtosis ".concat("/ Skew:"), var3 + 590895201 + -590895195, var7, Integer.rotateLeft(797794917 ^ 907344869, 27), true
            );
            var2.method_51433(
                mc.field_1772, String.format("%s%.2f Â§7/ Â§f%.2f", var25, var21, var23), var3 + (580599016 - 580598886), var7, -157057668 + 173834883, true
            );
            var7 += var8;
            long var26 = this.id_0072.id_1226;
            String var28 = var26 > 0L && var26 < (3461122399368372431L ^ 3461122399368372433L)
                ? "Â§c"
                : (var26 < (6720466856277314014L ^ 6720466856277314025L) && var26 > 0L ? "Â§e" : "Â§a");
            var2.method_51433(mc.field_1772, "Bot-8 Delay (ms):", var3 + Integer.rotateLeft(1230325034 ^ -917158613, 2), var7, 1624583809 - 1611162037, true);
            var2.method_51433(mc.field_1772, String.format("%s%dms", var28, var26), var3 + 1242248632 + -1242248502, var7, -1838565463 ^ -1835644842, true);
            var7 += var8;
            double var29 = this.id_0072.id_5356;
            String var31 = var29 > Double.longBitsToDouble(-683465647797764829L ^ -5276715055250604765L)
                ? "Â§c"
                : (var29 > Double.longBitsToDouble(6977299064893944803L ^ 2376309095581561827L) ? "Â§e" : "Â§a");
            var2.method_51433(mc.field_1772, "Silent M".concat("ove Angle:"), var3 + (1267117377 ^ 1267117383), var7, -1242279053 - -1255700825, true);
            var2.method_51433(
                mc.field_1772,
                String.format("%s%.1fÂ°", var31, var29),
                var3 + (1175681591 - 1175681461),
                var7,
                Integer.rotateLeft(-1059468093 ^ -819580109, 28),
                true
            );
        }
    }

    private void id_5346() {
        int var3 = 0;
        int var1 = 845668471;
        var1 = Integer.rotateLeft(var1 * 367213795, 8) ^ -4000002;
        int var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) ^ -1068830773 ^ -1068830773;

        while (true) {
            switch (Integer.rotateRight(var2, 6) ^ var1) {
                case -1741293099:
                    int var53 = (Integer.rotateRight(-129359622 ^ var1, 18) + 358063489) * -129359621;
                    var2 = Integer.rotateLeft(var1 ^ 940576275, 6) ^ 1983498912 ^ 1983498912;
                    var53 = Integer.rotateLeft(-1565815455 ^ var1, 7) + -1222394374;
                    var53 = (int)(6924604780771076943L ^ var1 ^ -4915534844815381021L);
                    var2 = (int)(Integer.rotateLeft(var1 ^ 1032970074, 6) ^ 6367575693044846791L ^ 6367575693044846791L);
                    var3++;
                    break;
                case -1675042425:
                    int var51 = Integer.rotateRight(805790115 ^ var1, 9) + -717065736;
                    var2 = Integer.rotateLeft(var1 ^ 1821401647, 6) + 888183293 - 888183293;
                    var51 = (Integer.rotateRight(182505718 ^ var1, 4) - 1435954437) * 182505719;

                    try {
                        var3 -= 4;
                        if ((6215962858145854067L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6);
                    } catch (IllegalStateException var5) {
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6);
                    }

                    var3--;
                    break;
                case -1483916303:
                    int var48 = Integer.rotateLeft(-633424800 ^ var1, 14) + 1911912155;
                    var2 = Integer.rotateLeft(var1 ^ -1270334516, 6);
                    var48 = (Integer.rotateLeft(-1371612579 ^ var1, 8) - 502927486) * -1371612579;
                    var48 = (int)(7821754609169656655L ^ var1 ^ 1562893219157079241L);

                    try {
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) + 1991247691 - 1991247691;
                    } catch (IllegalArgumentException var11) {
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6);
                    }

                    var3++;
                    break;
                case -1462763862:
                    int var46 = (Integer.rotateLeft(1820701105 ^ var1, 16) + 680403882) * 1820701105;
                    var46 = (int)(-5893206900566856881L ^ var1 ^ -4438153284314140225L);

                    try {
                        var3 -= 2;
                        if ((-7894313930479159415L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1032970074, 6)));
                    } catch (UnsupportedOperationException var8) {
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1032970074, 6)));
                    }

                    var3 += 4;
                    break;
                case -1456406957:
                    int var43 = (Integer.rotateRight(1289180982 ^ var1, 12) - 1383149253) * 1289180983;
                    var2 = Integer.rotateLeft(var1 ^ 1604068887, 6) ^ -1405284991 ^ -1405284991;
                    var43 = (Integer.rotateLeft(1503990161 ^ var1, 14) + -547700790) * 1503990161;
                    var43 = (int)(-7271132327242831025L ^ var1 ^ -9067853701251032066L);

                    try {
                        if ((1138780546400578631L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) + 2121483293 - 2121483293;
                    } catch (NoSuchElementException var9) {
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) ^ 1835712447 ^ 1835712447;
                    }

                    var3++;
                    break;
                case -1019529259:
                    int var42 = Integer.rotateLeft(-1525087032 ^ var1, 7) + 40186739;
                    throw null;
                case -820002972:
                    int var40 = (Integer.rotateLeft(-388039812 ^ var1, 16) - 928912191) * -388039811;
                    var2 = Integer.rotateLeft(var1 ^ 1705799664, 6) + 1610765798 - 1610765798;
                    var40 = (Integer.rotateRight(-1736322918 ^ var1, 6) + 2081808865) * -1736322917;

                    try {
                        var3 -= 2;
                        if ((233274506164391397L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = (int)(Integer.rotateLeft(var1 ^ 1032970074, 6) ^ 4399099190761338881L ^ 4399099190761338881L);
                    } catch (NoSuchElementException var10) {
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6);
                    }

                    var3 -= 4;
                    break;
                case 624477792:
                    int var35 = Integer.rotateLeft(-690107155 ^ var1, 13) - 154759150;
                    var35 = (int)(1472504249334426447L ^ var1 ^ 4093916209739302159L);
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 664814617, 6)));
                    var35 = Integer.rotateLeft(-719905492 ^ var1, 13) - -768989297;
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 216402674, 6)));
                    var35 = Integer.rotateLeft(1517422085 ^ var1, 14) - -131311146;
                    var35 = (int)(-7439761625276159153L ^ var1 ^ -5980636156688556976L);
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1032970074, 6)));
                    var3++;
                    break;
                case 1032970074:
                    int var34 = (Integer.rotateRight(-1961911074 ^ var1, 4) - -616456675) * -1961911073;
                    if (!Cls_834.id_0025()) {
                        try {
                            if ((-2848900496719165369L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (int)(Integer.rotateLeft(var1 ^ 1295269302, 6) ^ 4027199294235176443L ^ 4027199294235176443L);
                        } catch (IllegalArgumentException var13) {
                            var2 = Integer.rotateLeft(var1 ^ 1295269302, 6);
                        }

                        var3 += 3;
                    } else {
                        try {
                            var3 -= 2;
                            if ((-8714779396344636071L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ -1019529259, 6) + -270407334 - -270407334;
                        } catch (UnsupportedOperationException var12) {
                            var2 = (int)(Integer.rotateLeft(var1 ^ -1019529259, 6) ^ 2344795445354220683L ^ 2344795445354220683L);
                        }
                    }
                    break;
                case 1295269302:
                    int var33 = Integer.rotateRight(1504551535 ^ var1, 14) - -530298196;
                    this.id_5336 = false;
                    this.TracersModule.id_5357();
                    id_5358(this.id_5332);
                    this.id_0830.id_3333();
                    id_5359(this.id_0072);
                    id_5360(this.id_5333);
                    this.id_5334.id_5361();
                    this.id_5337.clear();
                    this.id_5338.clear();
                    return;
                case 1759431023:
                    int var31 = (Integer.rotateRight(-959313702 ^ var1, 11) + 399290785) * -959313701;
                    var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -24633460, 6)));
                    var31 = Integer.rotateLeft(1882558508 ^ var1, 17) - -1696983921;

                    try {
                        var3 += 2;
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) + 1754446831 - 1754446831;
                    } catch (IllegalStateException var7) {
                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) + 217695925 - 217695925;
                    }

                    var3++;
                    break;
                case 1816070997:
                    int var30 = (Integer.rotateRight(1097597011 ^ var1, 11) + -260986552) * 1097597011;

                    try {
                        var3 += 5;
                        if ((-8588945857794654987L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = (int)(Integer.rotateLeft(var1 ^ 1032970074, 6) ^ 6970424838764002841L ^ 6970424838764002841L);
                    } catch (NoSuchElementException var6) {
                        var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 1032970074, 6)));
                    }
                    break;
                case 2087540558:
                    int var29 = Integer.rotateRight(-885832177 ^ var1, 12) - -1617749236;

                    try {
                        var3 -= 5;
                        if ((-7780804957896328905L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = Integer.rotateLeft(var1 ^ 1032970074, 6);
                    } catch (UnsupportedOperationException var4) {
                        var2 = (int)(Integer.rotateLeft(var1 ^ 1032970074, 6) ^ 5485773741582156622L ^ 5485773741582156622L);
                    }

                    var3--;
                    break;
                case 2132171653:
                    int var25 = Integer.rotateRight(1407737219 ^ var1, 13) + 763425304;
                    var2 = Integer.rotateLeft(var1 ^ 1400805871, 6);
                    var25 = Integer.rotateLeft(-304216927 ^ var1, 16) + -767545670;
                    var25 = (int)(3417293804927249231L ^ var1 ^ -6320657928554941688L);
                    var25 = (int)(-7771589454454033937L ^ var1 ^ 8382037297456514458L);
                    var2 = Integer.rotateLeft(var1 ^ 1032970074, 6);
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(-1487416139 ^ var1, 7) - 1207984422) * -1487416139;
                    var10000 = (int)(7342409492699867983L ^ var1 ^ 603626498527159835L);
                    var2 = Integer.rotateLeft(var1 ^ 1032970074, 6) + -86657104 - -86657104;
            }
        }
    }

    private class_1309 Cls_587() {
        int var2 = Cls_049.id_1072(1073601603);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1222465632;
        if ((var3 ^ var2) != 1222465632) {
            int var10000 = Integer.rotateRight(1998619683 ^ var2, 17) + 1900912504;
        }

        AuraModule var1 = id_5362();
        return var1 != null && var1.id_0007() ? var1.id_4673() : null;
    }

    private void id_5351(List<Cls_640> var1) {
        int var7 = 77188737;
        var7 = Integer.rotateLeft(var7 * -917492069, 22) ^ 1672463750;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 9);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -1223021815;
        if ((var8 ^ var7) != -1223021815) {
            int var10000 = (-1283201656 ^ var7) - 2054967261;
        }

        if (var1 != null && !var1.isEmpty()) {
            float var2 = Cls_275(this.id_5331);

            for (Cls_640 var4 : var1) {
                String var5 = var4.id_5363();
                float var6 = this.id_5337.getOrDefault(var5, 0.0F) + id_5364(var4);
                this.id_5337.put(var5, var6);
                if (var6 >= var2) {
                    id_5365(this, var4, var6);
                }
            }
        }
    }

    private void id_5345(String var1) {
        int var4 = 0;
        int var2 = -1314442595;
        var2 = Integer.rotateLeft(var2 * 1198537605, 25) ^ 344939738;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = (-426671594 * 504361465 + 804699062 ^ var2) + 1448090246 - 1448090246;

        while (true) {
            var4 = ((var3 ^ var2) - 804699062) * 907280457;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 1370366912) {
                        int var66 = (Integer.rotateLeft(821214268 ^ var2, 9) - -238916993) * 821214269;

                        try {
                            var4 += 5;
                            var3 = (int)(-426671594 * 504361465 + 804699062 ^ var2 ^ -8776311843244742977L ^ -8776311843244742977L);
                        } catch (IllegalStateException var6) {
                            var3 = (int)(-426671594 * 504361465 + 804699062 ^ var2 ^ 6667224010699839772L ^ 6667224010699839772L);
                        }

                        var4 += 4;
                        continue;
                    }

                    if (var4 == 1934046880) {
                        int var65 = Integer.rotateLeft(-1680431388 ^ var2, 6) - -480521001;
                        return;
                    }
                    break;
                case 3:
                    if (var4 == 173775539) {
                        int var60 = (Integer.rotateLeft(1988257116 ^ var2, 17) - 1579672927) * 1988257117;
                        var3 = Integer.reverse(Integer.reverse(-2138616742 * 504361465 + 804699062 ^ var2));
                        var60 = Integer.rotateRight(1772844547 ^ var2, 16) + -803149416;
                        var60 = (int)(6510672777575760024L ^ var2 ^ -2181408147366274716L);
                        var3 = Integer.reverse(Integer.reverse(-1797874968 * 504361465 + 804699062 ^ var2));
                        var60 = (int)(3205278199214153142L ^ var2 ^ 2478282023774188839L);
                        var3 = -426671594 * 504361465 + 804699062 ^ var2 ^ 425350469 ^ 425350469;
                        var4 += 3;
                        continue;
                    }

                    if (var4 == -469868101) {
                        int var56 = Integer.rotateRight(-56465465 ^ var2, 18) - -1677184940;
                        var3 = -663139033 * 504361465 + 804699062 ^ var2;
                        var56 = Integer.rotateLeft(292246536 ^ var2, 5) + 542952499;
                        var3 = Integer.reverse(Integer.reverse(-426671594 * 504361465 + 804699062 ^ var2));
                        var56 = (Integer.rotateLeft(-371718147 ^ var2, 16) - 1434883806) * -371718147;
                        var56 = (int)(3128499533929311055L ^ var2 ^ -5841024568239981820L);
                        var4 += 4;
                        continue;
                    }

                    int var53 = Integer.rotateRight(712253807 ^ var2, 8) - 678276012;
                    if (var4 == -499067453) {
                        var53 = Integer.rotateRight(906959275 ^ var2, 9) + -1875789072;
                        var3 = (-426671594 * 504361465 + 804699062 ^ var2) + -1116902155 - -1116902155;
                        var53 = Integer.rotateLeft(2125194668 ^ var2, 18) - 1529769743;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1351385900) {
                        int var52 = (Integer.rotateRight(190599763 ^ var2, 4) + 1686869832) * 190599763;

                        try {
                            var4 += 4;
                            var3 = -426671594 * 504361465 + 804699062 ^ var2 ^ 1300334495 ^ 1300334495;
                        } catch (UnsupportedOperationException var8) {
                            var3 = Integer.reverse(Integer.reverse(-426671594 * 504361465 + 804699062 ^ var2));
                        }

                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -1239223636) {
                        int var48 = (Integer.rotateLeft(-532589447 ^ var2, 15) + 742840802) * -532589447;
                        var48 = (int)(2518631787263224655L ^ var2 ^ 718468289025140790L);
                        var3 = -1151535621 * 504361465 + 804699062 ^ var2 ^ -1260158658 ^ -1260158658;
                        var48 = Integer.rotateLeft(1080188077 ^ var2, 11) - -800663506;
                        var48 = (int)(-9020443352665625777L ^ var2 ^ 1752044403506587760L);

                        try {
                            var4++;
                            var3 = Integer.reverse(Integer.reverse(-426671594 * 504361465 + 804699062 ^ var2));
                        } catch (IllegalArgumentException var5) {
                            var3 = Integer.reverse(Integer.reverse(-426671594 * 504361465 + 804699062 ^ var2));
                        }

                        var4++;
                        continue;
                    }

                    if (var4 == 44151884) {
                        int var46 = (Integer.rotateRight(-243920557 ^ var2, 17) + 1101641800) * -243920557;
                        var3 = 178063701 * 504361465 + 804699062 ^ var2;
                        var46 = Integer.rotateLeft(-1807338904 ^ var2, 5) + -119686701;

                        try {
                            if ((-4620095466676293421L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = -426671594 * 504361465 + 804699062 ^ var2;
                        } catch (ArithmeticException var7) {
                            var3 = (-426671594 * 504361465 + 804699062 ^ var2) + 731006047 - 731006047;
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 1107797476) {
                        int var44 = Integer.rotateRight(-1892989598 ^ var2, 4) + 1520109081;
                        var3 = (-116899856 * 504361465 + 804699062 ^ var2) + 1097347161 - 1097347161;
                        var44 = Integer.rotateLeft(-498076892 ^ var2, 15) - 1812730007;
                        var3 = (int)(-426671594 * 504361465 + 804699062 ^ var2 ^ 3654920174565584816L ^ 3654920174565584816L);
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 335176477) {
                        int var41 = (Integer.rotateRight(-1699864522 ^ var2, 6) - -1082948155) * -1699864521;
                        var41 = (int)(5780373668734750953L ^ var2 ^ -359303519209714271L);
                        var3 = -271106757 * 504361465 + 804699062 ^ var2 ^ 1419549819 ^ 1419549819;
                        var41 = (int)(-3331484505372580231L ^ var2 ^ -7094196723251933607L);
                        var3 = -426671594 * 504361465 + 804699062 ^ var2;
                        continue;
                    }

                    if (var4 == 435019093) {
                        int var39 = (Integer.rotateRight(-150751746 ^ var2, 17) - -305092355) * -150751745;
                        mc.field_1724.method_7353(id_5366("Â§8[Â§6PhysicsAuditorÂ§8] Â§f" + var1), false);
                        var3 = 1934046880 * 504361465 + 804699062 ^ var2 ^ -1428682639 ^ -1428682639;
                        var39 = (Integer.rotateRight(1632785722 ^ var2, 15) + -850005695) * 1632785723;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -426671594) {
                        int var38 = (Integer.rotateLeft(818761180 ^ var2, 9) - -314962721) * 818761181;
                        if (mc.field_1724 == null) {
                            try {
                                if ((4386871936702559461L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = 1934046880 * 504361465 + 804699062 ^ var2;
                            } catch (NoSuchElementException var10) {
                                var3 = (int)(1934046880 * 504361465 + 804699062 ^ var2 ^ 8510718132314350404L ^ 8510718132314350404L);
                            }
                        } else {
                            try {
                                if ((6647639921364801771L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = (435019093 * 504361465 + 804699062 ^ var2) + -12504238 - -12504238;
                            } catch (IllegalArgumentException var9) {
                                var3 = (int)(435019093 * 504361465 + 804699062 ^ var2 ^ -7130371333752855921L ^ -7130371333752855921L);
                            }
                        }
                        continue;
                    }

                    if (var4 == 1543449358) {
                        int var34 = (Integer.rotateRight(-432030249 ^ var2, 15) - -434791356) * -432030249;
                        var3 = 1585649381 * 504361465 + 804699062 ^ var2;
                        var34 = Integer.rotateLeft(-1879447251 ^ var2, 4) - 1939921838;
                        var34 = (int)(5569623498887064399L ^ var2 ^ 8309285460958066503L);
                        var3 = (int)(-426671594 * 504361465 + 804699062 ^ var2 ^ -84752272540648297L ^ -84752272540648297L);
                        var34 = Integer.rotateRight(783544771 ^ var2, 8) + -1406671400;
                        continue;
                    }

                    int var32 = (Integer.rotateLeft(429344409 ^ var2, 6) + 498019266) * 429344409;
                    var32 = (int)(-2655460613524493489L ^ var2 ^ 3186440884824054682L);
                    break;
                case 7:
                    if (var4 == -900552289) {
                        int var10000 = (Integer.rotateLeft(558766928 ^ var2, 7) + 215150059) * 558766929;
                        var3 = Integer.reverse(Integer.reverse(311708384 * 504361465 + 804699062 ^ var2));
                        var10000 = (Integer.rotateRight(-1103331946 ^ var2, 10) - 229692517) * -1103331945;
                        var3 = Integer.reverse(Integer.reverse(-426671594 * 504361465 + 804699062 ^ var2));
                        var4 += 4;
                        continue;
                    }
            }

            int var64 = Integer.rotateRight(-1037169214 ^ var2, 11) + -2014230087;
            var3 = Integer.reverse(Integer.reverse(-426671594 * 504361465 + 804699062 ^ var2));
        }
    }

    private void id_4046(Cls_640 var1, float var2) {
        int var8 = -2081716025;
        var8 = Integer.rotateLeft(var8 * -522317245, 3) ^ 769745763;
        var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 24);
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ -1142645796;
        if ((var9 ^ var8) != -1142645796) {
            int var10000 = (940512027 ^ var8) + -212427094;
        }

        if (!Cls_834.id_0021()) {
            id_5367();
            throw null;
        }

        long var3 = System.currentTimeMillis();
        String var5 = var1.id_5363() + "_" + var1.id_2593();
        Long var6 = (Long)this.id_5338.get(var5);
        if (var6 == null || var3 - var6 >= (-4754156344717922519L ^ -4754156344717923759L)) {
            this.id_5338.put(var5, var3);
            if (this.id_5328.id_0179() && mc.field_1724 != null) {
                String var7 = id_5368(var1, this.id_5330.id_0179());
                id_3718(mc.field_1724, class_2561.method_43470(var7), false);
            }

            if (this.id_0236.id_0179() && mc.field_1724 != null && mc.field_1687 != null) {
                mc.field_1687
                    .method_43128(
                        mc.field_1724,
                        mc.field_1724.method_23317(),
                        mc.field_1724.method_23318(),
                        id_5369(mc.field_1724),
                        (class_3414)class_3417.field_14622.comp_349(),
                        class_3419.field_15248,
                        Float.intBitsToFloat(109008595 + 951311456),
                        Float.intBitsToFloat(Integer.rotateLeft(1587736116 ^ 952832338, 13))
                    );
            }
        }
    }

    private static float Cls_275(Cls_366 var0) {
        int var1 = Cls_049.id_1072(-1318667593);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -668295835;
        if ((var2 ^ var1) != -668295835) {
            int var10000 = (Integer.rotateRight(1766598610 ^ var1, 16) + -996773463) * 1766598611;
        }

        return var0.id_1840();
    }

    private static float id_5364(Cls_640 var0) {
        int var1 = Cls_049.id_1072(2071186129);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -1024670752;
        if ((var2 ^ var1) != -1024670752) {
            int var10000 = (Integer.rotateLeft(-1180759759 ^ var1, 10) + 2124397610) * -1180759759;
            var10000 = (int)(8875934111266827087L ^ var1 ^ -5519017194883032182L);
        }

        return var0.id_5370();
    }

    private static boolean id_5349(Entry var0) {
        try {
            int var2 = -1129556171;
            var2 = Integer.rotateLeft(var2 * 1860534883, 23) ^ -98492199;
            int var3 = var2 ^ 1413419214;
            if ((var3 ^ var2) != 1413419214) {
                int var10000 = (-393000965 ^ var2) + 839494723;
            }

            if ((233 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        float var1 = (Float)var0.getValue() - Float.intBitsToFloat(592107729 + 436335612);
        if (var1 <= 0.0F) {
            return true;
        }

        var0.setValue(var1);
        return false;
    }

    private static void id_5365(PhysicsAuditorModule var0, Cls_640 var1, float var2) {
        int var3 = Cls_049.id_1072(17620262);
        int var4 = var3 ^ 317363659;
        if ((var4 ^ var3) != 317363659) {
            int var10000 = Integer.rotateLeft(333859053 ^ var3, 5) - 1832940526;
            var10000 = (int)(-3362809240043066545L ^ var3 ^ 3517455457435783032L);
        }

        var0.id_4046(var1, var2);
    }

    private static void id_5367() {
        int var0 = 1815269880;
        var0 = Integer.rotateLeft(var0 * 2057459233, 24) ^ 839673311;
        int var1 = var0 ^ 1982259804;
        if ((var1 ^ var0) != 1982259804) {
            int var10000 = (437531556 ^ var0) - -1724956856;
        }

        Cls_834.id_0022();
    }

    private static void id_5358(Cls_655 var0) {
        int var1 = Cls_049.id_1072(-1368702814);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -915202139;
        if ((var2 ^ var1) != -915202139) {
            int var10000 = Integer.rotateRight(1729650439 ^ var1, 15) - -2142166764;
        }

        var0.id_5371();
    }

    private static void id_5360(Cls_262 var0) {
        int var1 = -1690525839;
        var1 = Integer.rotateLeft(var1 * -378904343, 28) ^ 785607634;
        int var2 = var1 ^ -284112814;
        if ((var2 ^ var1) != -284112814) {
            int var10000 = (1949062947 ^ var1) + 1585032596;
        }

        var0.id_5211();
    }

    private static AuraModule id_5362() {
        int var0 = Cls_049.id_1072(-798729941);
        int var1 = var0 ^ -1528261947;
        if ((var1 ^ var0) != -1528261947) {
            int var10000 = Integer.rotateRight(1955384302 ^ var0, 17) - 560615693;
        }

        return AuraModule.id_4217();
    }

    private static String id_2605(String var0, int var1, int var2, int var3) {
        int var4 = Cls_049.id_1072(237548082);
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var3 ^ var4, 5);
        int var5 = var4 ^ 966056278;
        if ((var5 ^ var4) != 966056278) {
            int var10000 = Integer.rotateLeft(935095140 ^ var4, 9) - -1003577257;
        }

        return Cls_095(var0, var1, var2, var3);
    }

    private static void id_5359(Cls_814 var0) {
        int var1 = 2091584710;
        var1 = Integer.rotateLeft(var1 * 194597761, 11) ^ 2125028986;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -263253034;
        if ((var2 ^ var1) != -263253034) {
            int var10000 = (-1931206896 ^ var1) - 1537112912;
        }

        var0.id_5372();
    }

    private static void id_5344(PhysicsAuditorModule var0) {
        int var1 = 1748380953;
        var1 = Integer.rotateLeft(var1 * 1511670197, 22) ^ -1593962504;
        int var2 = var1 ^ -963387109;
        if ((var2 ^ var1) != -963387109) {
            int var10000 = (-1364866046 ^ var1) + -1250641590;
        }

        var0.id_5346();
    }

    private static String Cls_095(String var0, int var1, int var2, int var3) {
        int var6 = -1885332413;
        var6 = Integer.rotateLeft(var6 * -256705305, 27) ^ -659362405;
        var6 = var3 ^ var6;
        int var7 = var6 ^ -17284086;
        if ((var7 ^ var6) != -17284086) {
            int var10000 = (1901615177 ^ var6) + -862321265;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 544403546) + var2 ^ var5 * -179144779) ^ id_5342) + id_5343);
        }

        return new String(var4);
    }

    private static double id_5369(class_746 var0) {
        int var1 = -805643602;
        var1 = Integer.rotateLeft(var1 * 534771901, 23) ^ -1816992406;
        int var2 = var1 ^ -1663534559;
        if ((var2 ^ var1) != -1663534559) {
            int var10000 = (1394778255 ^ var1) - 1952442417;
        }

        return var0.method_23321();
    }

    private static String id_5368(Cls_640 var0, boolean var1) {
        int var2 = -376295559;
        var2 = Integer.rotateLeft(var2 * 1621874355, 8) ^ 1519920580;
        int var3 = var2 ^ -2043567216;
        if ((var3 ^ var2) != -2043567216) {
            int var10000 = (1872989417 ^ var2) + 1135542228;
        }

        return var0.id_5373(var1);
    }

    private static String[] id_5347(String var0) {
        int var5 = Cls_049.id_1072(1002710062);
        int var6 = var5 ^ 2060882871;
        if ((var6 ^ var5) != 2060882871) {
            int var10000 = (Integer.rotateLeft(1091745689 ^ var5, 11) + -442377534) * 1091745689;
            var10000 = (int)(-8962135065633690801L ^ var5 ^ -3586972954741134703L);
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

    private static class_5250 id_5366(String var0) {
        int var1 = 2064488129;
        var1 = Integer.rotateLeft(var1 * -797747021, 17) ^ -1628847321;
        int var2 = var1 ^ 1641077991;
        if ((var2 ^ var1) != 1641077991) {
            int var10000 = (450710054 ^ var1) + 1106120567;
        }

        return class_2561.method_43470(var0);
    }

    private static void id_3718(class_746 var0, class_2561 var1, boolean var2) {
        int var3 = Cls_049.id_1072(1420540801);
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 29);
        var3 = Integer.rotateLeft((var2 ? 1 : 0) ^ var3, 6);
        int var4 = var3 ^ -410147257;
        if ((var4 ^ var3) != -410147257) {
            int var10000 = Integer.rotateRight(-1289347642 ^ var3, 9) - -1241826763;
        }

        var0.method_7353(var1, var2);
    }

    private static String[] sxt7msv1cd2z(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
