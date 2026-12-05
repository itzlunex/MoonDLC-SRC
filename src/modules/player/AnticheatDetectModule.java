package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2658;
import net.minecraft.class_2678;
import net.minecraft.class_2772;
import net.minecraft.class_310;
import net.minecraft.class_6373;
import net.minecraft.class_642;
import net.minecraft.class_7439;
import net.minecraft.class_7827;
import net.minecraft.class_8709;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Anticheat Detect", category = ModuleCategory.id_2774, desc = "Detects server anticheat from packets, brand and text hints")
public class AnticheatDetectModule extends ModuleBase {
    private final Cls_366 id_1298 = new Cls_366(this, "Samples")
        .id_0154(Float.intBitsToFloat(-1639371186 + -1573465678))
        .id_0155(Float.intBitsToFloat(1349190816 - 250283168))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(763089899 - -327429141));
    private final Cls_214 id_9333 = new Cls_214(this, "Brand").id_0305(true);
    private final Cls_214 id_8312 = new Cls_214(this, "Text Hints").id_0305(true);
    private final Cls_214 id_10389 = new Cls_214(this, "Notify").id_0305(true);
    private final Cls_214 id_10390 = new Cls_214(this, "Auto Disable").id_0305(false);
    private final List<Integer> id_10391 = new ArrayList<>();
    private String id_10392 = "";
    private String id_7461 = "";
    private int id_4750;
    private boolean id_10393;
    private final Cls_255<Cls_261> id_3745 = this::id_10394;
    private static final int id_10395 = 591688510;
    private static final int id_10396 = -758776351;
    private static final int Cls_128 = -373938260;
    private static final int id_9279 = 1822862540;
    private static final int lg2t0xhzul6 = 159900177;
    private static final int me4ch3eaj = -1902368049;



    @Override
    public void nt() {
        int var1 = -25004281;
        var1 = Integer.rotateLeft(var1 * 2126354731, 10) ^ 361958883;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -448708930;
        if ((var2 ^ var1) != -448708930) {
            int var10000 = (465783225 ^ var1) + 316445593;
        }

        if (id_10397()) {
            throw null;
        }

        this.id_10398();
        this.id_10393 = mc.field_1724 != null && mc.field_1687 != null;
        id_10399(this);
    }

    @Override
    public void nc() {
        int var1 = -1335169319;
        var1 = Integer.rotateLeft(var1 * -1377248385, 20) ^ 1100988235;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2043537720;
        if ((var2 ^ var1) != 2043537720) {
            int var10000 = (-911800351 ^ var1) - -2033678996;
        }

        id_0008(this);
    }

    private static String id_6060(String var0, String var1) {
        int var2 = -761344505;
        var2 = Integer.rotateLeft(var2 * 81732301, 19) ^ 2142989415;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 4);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ 836564046;
        if ((var3 ^ var2) != 836564046) {
            int var10000 = (-482198967 ^ var2) + -683640136;
        }

        return var0.concat(var1);
    }

    private static String[] id_2923(String var0) {
        int var1 = 858465919;
        var1 = Integer.rotateLeft(var1 * 172236695, 10) ^ -1101071792;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 543624423;
        if ((var2 ^ var1) != 543624423) {
            int var10000 = (323758744 ^ var1) - -102134675;
        }

        return var0.split("\u0004\u0018", -1);
    }

    private void id_9208(String var1, int var2) {
        try {
            int var5 = 1638613591;
            var5 = Integer.rotateLeft(var5 * -161136697, 13) ^ 1728744118;
            var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 20);
            var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
            int var6 = var5 ^ -2040896746;
            if ((var6 ^ var5) != -2040896746) {
                int var10000 = (-403627711 ^ var5) + -917659982;
            }

            if ((252 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var1 != null && !var1.isBlank()) {
            if (var2 >= this.id_4750 || !this.id_7461.equals(var1)) {
                boolean var3 = !this.id_7461.equals(var1) || var2 > this.id_4750;
                this.id_7461 = var1;
                this.id_4750 = Math.max(this.id_4750, var2);
                if (var3 && this.id_10389.id_0179()) {
                    String var4 = var1 + " (" + this.id_4750 + "%)";
                    if (mc.field_1724 != null) {
                        mc.field_1724.method_7353(class_2561.method_43470(class_124.field_1080 + "Anticheat detected: " + class_124.field_1068 + var4), false);
                    }

                    Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_3476, var4);
                }

                if (this.id_10390.id_0179() && this.id_4750 >= (2106681990 ^ 2106682070)) {
                    this.id_2790();
                }
            }
        }
    }

    private Cls_164 id_5936() {
        int var3 = id_10400.id_10401(1000738530);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 10);
        int var4 = var3 ^ 371670163;
        if ((var4 ^ var3) != 371670163) {
            int var10000 = (Integer.rotateLeft(763441777 ^ var3, 8) + -2029864214) * 763441777;
            var10000 = (int)(-1210452023932818609L ^ var3 ^ -4185951705181424714L);
        }

        if (this.id_10391.size() < 5) {
            return null;
        }

        ArrayList var1 = new ArrayList();

        for (int var2 = 1; var2 < this.id_10391.size(); var2++) {
            var1.add((Integer)this.id_10391.get(var2) - (Integer)this.id_10391.get(var2 - 1));
        }

        int var5 = (Integer)this.id_10391.get(0);
        if (this.id_10402(var1, 1)) {
            if (this.id_5012(var5, Integer.reverse(273161185) ^ 2015867156, Integer.reverse(926931036) ^ -974889002)) {
                return new Cls_164("Vulcan", -1716615364 - -1716615452);
            } else if (this.id_5012(var5, 1152783503 - 1152783413, -392163645 + 392163755)
                || this.id_5012(var5, Integer.rotateLeft(-121473874 ^ -1556247959, 6), -896587460 + 896567470)) {
                return new Cls_164("Matrix", Integer.reverse(1795230050) ^ 1183875200);
            } else if (this.id_5012(var5, Integer.rotateLeft(-869950266 ^ 872047097, 26), 630625528 + -630658278)) {
                return new Cls_164("Grizzly", 1907073154 ^ 1907073232);
            } else {
                return this.id_5012(var5, -625288140 - -625257360, Integer.rotateLeft(2032490566 ^ -1982265415, 19))
                    ? new Cls_164("Vulcan", Integer.reverse(-224754619) ^ -1574872831)
                    : new Cls_164("Verus", Integer.reverse(-770168475) ^ -1500243953);
            }
        } else if (this.id_10402(var1, -1)) {
            if (this.id_5012(var5, 1266023253 - 1266023261, 2)) {
                return new Cls_164("Grim", 1019212862 ^ 1019212907);
            } else if (this.id_5012(var5, Integer.reverse(-509822312) ^ -425538108, Integer.reverse(-958099090) ^ -1988701391)) {
                return new Cls_164("Karhu", 112551146 + -112551064);
            } else {
                return var5 < (Integer.reverse(789808322) ^ -1126286148)
                    ? new Cls_164("Intave", -835169585 - -835169663)
                    : new Cls_164("Polar", Integer.rotateLeft(1519099549 ^ 1519386269, 20));
            }
        } else if (((Integer)this.id_10391.get(0)).equals(this.id_10391.get(1)) && this.id_6891(2, 1)) {
            return new Cls_164("Verus", -603978510 - -603978592);
        } else if ((Integer)var1.get(0) >= Integer.rotateLeft(-1949829381 ^ -1949829669, 29) && (Integer)var1.get(1) == -1 && this.id_10403(2, -1)) {
            return new Cls_164("Grim / ".concat("Polar"), 661939406 - 661939331);
        } else if (var5 < 1843556585 - 1843559585 && this.id_10391.contains(0)) {
            return new Cls_164("Intave", -1839772688 ^ -1839772746);
        } else {
            return this.id_10391.size() >= 4
                    && this.id_10391.get(0) == 1173108492 - 1173139259
                    && this.id_10391.get(1) == 950685675 - 950716441
                    && this.id_10391.get(2) == Integer.rotateLeft(1851576398 ^ -2004176975, 18)
                    && this.id_6891(3, 1)
                ? new Cls_164("Old Vulcan", Integer.rotateLeft(-339794397 ^ -339794109, 30))
                : null;
        }
    }

    private void id_2587() {
        int var2 = id_10400.id_10401(-789217085);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 27);
        int var3 = var2 ^ 2117578366;
        if ((var3 ^ var2) != 2117578366) {
            int var10000 = (Integer.rotateLeft(-1363005763 ^ var2, 8) - 769738782) * -1363005763;
            var10000 = (int)(7813886641400245071L ^ var2 ^ -256561030300601040L);
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        String var1 = id_7936(mc) != null ? this.id_10404(mc.method_1558().field_3761) : "";
        if (!var1.isEmpty()) {
            if (var1.contains("hypixel")) {
                this.id_9208("Watchdog", -1336492491 - -1336492581);
            } else if (!var1.contains("grim") && !id_10405(var1, "grimac")) {
                if (var1.contains(id_10406("ê®„å‰¬ç«ŒÊ¬à¤·ã†“", Cls_585(203800196) ^ -1700087103, Integer.reverse(1213435024) ^ 1794694834, -152316524 ^ -725681746))) {
                    this.id_9208("Vulcan", 1390016871 + -1390016786);
                } else if (id_0002(var1, "matrix")) {
                    id_10407(this, "Matrix", -1060013966 ^ -1060014041);
                } else if (var1.contains(id_10406("ä›‡ä¼³áž‰ç¿«â‘¡", 1788958200 - -554045353, id_6581(393976738 ^ -339032774, 4), 1543723116 + -967715890))) {
                    id_10408(this, "Polar", Integer.rotateLeft(1877624272 ^ 1206535632, 9));
                }
            } else {
                this.id_9208("Grim", 692710348 - 692710263);
            }
        }
    }

    private static float id_8369(Cls_366 var0) {
        int var1 = 1851739730;
        var1 = Integer.rotateLeft(var1 * 1716890883, 22) ^ 1982985147;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1802335367;
        if ((var2 ^ var1) != -1802335367) {
            int var10000 = (-87177941 ^ var1) - 46120158;
        }

        return var0.id_0175();
    }

    private boolean id_5012(int var1, int var2, int var3) {
        int var4 = id_10400.id_10401(-1736268886);
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 13);
        int var5 = var4 ^ 1999682678;
        if ((var5 ^ var4) != 1999682678) {
            int var10000 = (Integer.rotateLeft(-273539108 ^ var4, 16) - 183466719) * -273539107;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1 >= var2 && var1 <= var3;
        }
    }

    private static boolean id_1280(String var0) {
        int var1 = -1959725134;
        var1 = Integer.rotateLeft(var1 * -1999116549, 14) ^ -1665182076;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -1340254489;
        if ((var2 ^ var1) != -1340254489) {
            int var10000 = (992846165 ^ var1) + 1143263806;
        }

        return var0.isEmpty();
    }

    private void id_10409(String var1) {
        try {
            int var3 = 1028378523;
            var3 = Integer.rotateLeft(var3 * -1848330223, 8) ^ -1616156527;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 24);
            int var4 = var3 ^ -360845310;
            if ((var4 ^ var3) != -360845310) {
                int var10000 = (-684310631 ^ var3) + -1913081117;
            }

            if ((202 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!id_7099()) {
            Cls_834.id_0022();
        }

        String var2 = this.id_10404(var1);
        if (!id_1280(var2)) {
            if (var2.contains("grimac") || id_10410(var2, id_6060("grim anti", "cheat")) || id_10411(var2, "[grim")) {
                this.id_9208("Grim", Integer.reverse(1260430869) ^ -1469774707);
            } else if (var2.contains("vulcan")) {
                this.id_9208("Vulcan", Integer.rotateLeft(-1752556081 ^ -1752556365, 30));
            } else if (var2.contains("matrix")) {
                this.id_9208(
                    id_10406(
                        "á–€à±‡â“«ã²‚ëœ€â¾º",
                        id_10412(-1758922596 ^ 1356123565, 2),
                        Integer.rotateLeft(871901591 ^ -516077087, 12),
                        Integer.rotateLeft(615819281 ^ -926214103, 10)
                    ),
                    114203422 ^ 114203457
                );
            } else if (id_10298(var2, "polar")) {
                this.id_9208(
                    id_10406("ç” è³´ê‘Žå°¬áž¦", 1097710629 ^ -413110008, Integer.rotateLeft(2024295950 ^ 577543197, 24), id_10413(-382251397 ^ 835202570, 9)),
                    1996227104 - 1996227014
                );
            } else if (var2.contains("karhu")) {
                Cls_506(this, "Karhu", Integer.reverse(520589594) ^ 1485430946);
            } else if (id_0188(var2, "intave")) {
                this.id_9208("Intave", 1909321615 ^ 1909321685);
            } else if (var2.contains("watchdog")) {
                this.id_9208("Watchdog", -1710636718 - -1710636808);
            } else if (var2.contains("verus")) {
                this.id_9208("Verus", 1004511148 + -1004511063);
            } else if (var2.contains("aac")) {
                this.id_9208("AAC", Integer.rotateLeft(477141636 ^ 476355204, 18));
            } else if (var2.contains("ncp") || var2.contains("no cheat plus") || var2.contains("nocheatplus")) {
                this.id_9208("NoCheatPlus", -776809206 - -776809286);
            }
        }
    }

    private static int id_10414(int var0) {
        int var1 = id_10400.id_10401(-26570993);
        var1 = var0 ^ var1;
        int var2 = var1 ^ 524535594;
        if ((var2 ^ var1) != 524535594) {
            int var10000 = Integer.rotateLeft(-517388251 ^ var1, 15) - 1214077878;
            var10000 = (int)(2565897404139498319L ^ var1 ^ 3548980654827498214L);
        }

        return Integer.reverse(var0);
    }

    private static int id_6581(int var0, int var1) {
        int var2 = -729476888;
        var2 = Integer.rotateLeft(var2 * 810874465, 20) ^ 2120031957;
        int var3 = var2 ^ 138744281;
        if ((var3 ^ var2) != 138744281) {
            int var10000 = (-591396559 ^ var2) - 936533103;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_7099() {
        int var0 = id_10400.id_10401(1245180759);
        int var1 = var0 ^ 529335586;
        if ((var1 ^ var0) != 529335586) {
            int var10000 = (Integer.rotateLeft(1438316149 ^ var0, 13) - 1711372134) * 1438316149;
            var10000 = (int)(-7563698507239593137L ^ var0 ^ 5611629284163093441L);
        }

        return Cls_834.id_0021();
    }

    private static String[] mg2t9oy22gf(String var0) {
        return var0.split("\b\u0012", -1);
    }

    private void id_10394(Cls_261 var1) {
        int var6 = -1565209644;
        var6 = Integer.rotateLeft(var6 * 172629839, 7) ^ 763535891;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ -2028319288;
        if ((var7 ^ var6) != -2028319288) {
            int var10000 = (632194588 ^ var6) + -1312134505;
        }

        if (var1.id_1704() instanceof class_2678) {
            this.id_10398();
            this.id_10393 = true;
            this.id_2587();
        } else {
            if (this.id_9333.id_0179() && var1.id_1704() instanceof class_2658 var2 && var2.comp_1646() instanceof class_8709 var3) {
                this.id_10392 = this.id_10404(var3.comp_1677());
                this.NitroFireworkModule();
            }

            if (this.id_10393 && var1.id_1704() instanceof class_6373 var8) {
                this.Cls_792(var8.method_36950());
            }

            if (this.id_8312.id_0179()) {
                if (var1.id_1704() instanceof class_7439 var9) {
                    this.id_10409(var9.comp_763().getString());
                } else if (var1.id_1704() instanceof class_7827 var11) {
                    this.id_10409(var11.comp_1097().getString());
                } else if (var1.id_1704() instanceof class_2772 var13) {
                    this.id_10409(var13.comp_2282().getString() + " " + var13.comp_2283().getString());
                }
            }
        }
    }

    private static CallSite id_10415(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1530595315;
            var15 = Integer.rotateLeft(var15 * -18990777, 28) ^ -2067464052;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 26);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -467576832;
            if ((var16 ^ var15) != -467576832) {
                int var10000 = (-1088790541 ^ var15) + 1284869597;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_128 ^ var1.hashCode() ^ var5 + id_9279 + var8 * -2089424799) + Cls_128) ^ id_9279);
            }

            String[] var9 = id_2923(new String(var7));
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

    private static CallSite zw67r5ln(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ lg2t0xhzul6 ^ var1.hashCode()) + var5 + me4ch3eaj + var8 ^ lg2t0xhzul6, 13) + me4ch3eaj
                );
            }

            String[] var9 = mg2t9oy22gf(new String(var7));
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

    private void Cls_792(int var1) {
        int var4 = id_10400.id_10401(1929496812);
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 19);
        int var5 = var4 ^ -1604783631;
        if ((var5 ^ var4) != -1604783631) {
            int var10000 = (Integer.rotateLeft(-749127395 ^ var4, 13) - -1674868290) * -749127395;
            var10000 = (int)(1291291882534792015L ^ var4 ^ -3228936784365122042L);
        }

        this.id_10391.add(id_6224(var1));
        int var2 = Math.round(id_8369(this.id_1298));
        if (this.id_10391.size() > var2) {
            this.id_10391.remove(0);
        }

        if (this.id_10391.size() >= Math.min(5, var2)) {
            Cls_164 var3 = this.id_5936();
            if (var3 != null) {
                this.id_9208(id_10416(var3), var3.confidence());
            }
        }
    }

    private void NitroFireworkModule() {
        try {
            int var1 = 290135639;
            var1 = Integer.rotateLeft(var1 * 1369969639, 10) ^ -949256093;
            int var2 = var1 ^ 1308035737;
            if ((var2 ^ var1) != 1308035737) {
                int var10000 = (1555829966 ^ var1) - 1668189636;
            }

            if ((713 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!this.id_10392.isEmpty()) {
            if (this.id_10392.contains("paper")
                || this.id_10392.contains("purpur")
                || id_10417(this.id_10392, id_10406("ë±“ë–»æ´›Õºá»«á™›", -1675886235 ^ -715437318, id_10414(1561706613) ^ -997725781, 414840487 ^ -1761675040))) {
                this.id_9208("Server brand: " + this.id_10392, Integer.reverse(-144463546) ^ 1653982966);
            }

            this.id_10409(this.id_10392);
        }
    }

    private boolean id_10403(int var1, int var2) {
        int var4 = 2028784895;
        var4 = Integer.rotateLeft(var4 * 1213469509, 23) ^ 1312653800;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1427380632;
        if ((var5 ^ var4) != -1427380632) {
            int var10000 = (-771282281 ^ var4) - -42220260;
        }

        for (int var3 = var1; var3 < this.id_10391.size() - 1; var3++) {
            if ((Integer)this.id_10391.get(var3 + 1) - (Integer)this.id_10391.get(var3) != var2) {
                int var9 = 0;
                if (Cls_834.id_0661() == 0) {
                    var9 = 0 ^ 16286;
                }

                return var9 != 0;
            }
        }

        return true;
    }

    private boolean id_10402(List<Integer> var1, int var2) {
        try {
            int var5 = -1226058500;
            var5 = Integer.rotateLeft(var5 * 1887372711, 19) ^ -731685340;
            int var6 = var5 ^ 1465533810;
            if ((var6 ^ var5) != 1465533810) {
                int var10000 = (-508456562 ^ var5) + -1721376187;
            }

            if ((640 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var1.isEmpty()) {
            return false;
        }

        for (int var4 : var1) {
            if (var4 != var2) {
                return false;
            }
        }

        return true;
    }

    private boolean id_6891(int var1, int var2) {
        int var4 = 1618009753;
        var4 = Integer.rotateLeft(var4 * -1307193963, 12) ^ -1521406435;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 23);
        var4 = Integer.rotateLeft(var1 ^ var4, 28);
        int var5 = var4 ^ -1271522727;
        if ((var5 ^ var4) != -1271522727) {
            int var10000 = (-733559616 ^ var4) + -389885892;
        }

        for (int var3 = var1 + 1; var3 < this.id_10391.size(); var3++) {
            if ((Integer)this.id_10391.get(var3) - (Integer)this.id_10391.get(var3 - 1) != var2) {
                int var9 = 0;
                if (Cls_834.id_0661() == 0) {
                    var9 = 0 ^ 29935;
                }

                return var9 != 0;
            }
        }

        return true;
    }

    private void id_10398() {
        int var3 = 0;
        int var1 = -1997500082;
        var1 = Integer.rotateLeft(var1 * -829112715, 4) ^ -1989132451;
        int var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047;

        while (true) {
            switch (var2 - -918962047 ^ -918962047 ^ var1) {
                case -1650686852:
                    int var46 = Integer.rotateRight(1704805098 ^ var1, 15) + 1382594961;
                    var46 = (int)(-1431982007131557683L ^ var1 ^ -2695434151393462896L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1252337631 ^ -918962047) + -918962047));
                    var3--;
                    break;
                case -1252337631:
                    int var43 = (Integer.rotateRight(1323331263 ^ var1, 12) - -1853159332) * 1323331263;
                    if (Cls_834.id_0025()) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -583232180 ^ -918962047) + -918962047));
                        var43 = Integer.rotateLeft(2074173349 ^ var1, 18) - -51891146;
                        var43 = (int)(-5110475516329792689L ^ var1 ^ 2179886368106799094L);
                        var3 -= 2;
                    } else {
                        try {
                            if ((2676677078084585251L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1191455759 ^ -918962047) + -918962047));
                        } catch (IllegalStateException var9) {
                            var2 = Integer.reverse(Integer.reverse((var1 ^ -1191455759 ^ -918962047) + -918962047));
                        }

                        var3 -= 2;
                    }
                    break;
                case -1191455759:
                    int var42 = Integer.rotateLeft(824330816 ^ var1, 9) + -142304005;
                    this.id_10391.clear();
                    this.id_10392 = "";
                    this.id_7461 = "";
                    this.id_4750 = 0;
                    this.id_10393 = false;
                    return;
                case -1151829934:
                    int var39 = Integer.rotateLeft(1824545281 ^ var1, 16) + 799573338;
                    var39 = (int)(-5876366024561595569L ^ var1 ^ 1515605423069655348L);
                    var2 = (var1 ^ -865631927 ^ -918962047) + -918962047 ^ -2005811674 ^ -2005811674;
                    var39 = (Integer.rotateLeft(-1295187152 ^ var1, 9) + -1422851573) * -1295187151;

                    try {
                        var3 += 2;
                        if ((-7136154705455851825L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047 ^ -1482914810 ^ -1482914810;
                    } catch (ArithmeticException var6) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1252337631 ^ -918962047) + -918962047));
                    }
                    break;
                case -583329459:
                    int var38 = Integer.rotateRight(836464366 ^ var1, 9) - 233836045;

                    try {
                        if ((-5713104512483866209L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047 + -1242046108 - -1242046108;
                    } catch (IllegalStateException var5) {
                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047 + 416645752 - 416645752;
                    }
                    break;
                case -583232180:
                    int var37 = Integer.rotateRight(123807755 ^ var1, 3) + -383682416;
                    throw null;
                case 42440751:
                    int var35 = (Integer.rotateRight(1164223354 ^ var1, 11) + 1804430081) * 1164223355;
                    var35 = (int)(5330819277789367915L ^ var1 ^ 4807452220808314404L);
                    var2 = (int)((var1 ^ -1252337631 ^ -918962047) + -918962047 ^ -7908983269692301347L ^ -7908983269692301347L);
                    var3--;
                    break;
                case 65679736:
                    int var32 = Integer.rotateLeft(-471616475 ^ var1, 15) - -1661964362;
                    var32 = (int)(2400728767414987599L ^ var1 ^ -3945009125117005965L);
                    var2 = (int)((var1 ^ -1929010729 ^ -918962047) + -918962047 ^ -4145237521983134954L ^ -4145237521983134954L);
                    var32 = (Integer.rotateLeft(-12393508 ^ var1, 18) - -310954273) * -12393507;

                    try {
                        var3 -= 4;
                        if ((-8095399699401609287L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = (int)((var1 ^ -1252337631 ^ -918962047) + -918962047 ^ -9214097392658915954L ^ -9214097392658915954L);
                    } catch (ArithmeticException var7) {
                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047 + 974667689 - 974667689;
                    }

                    var3 += 5;
                    break;
                case 908749904:
                    int var31 = Integer.rotateRight(-1315463510 ^ var1, 9) + -2051418671;
                    var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047 + -831008188 - -831008188;
                    var3 += 4;
                    break;
                case 1054808099:
                    int var28 = (Integer.rotateRight(997372314 ^ var1, 10) + 927015137) * 997372315;
                    var2 = (var1 ^ 412725794 ^ -918962047) + -918962047 ^ -252625262 ^ -252625262;
                    var28 = Integer.rotateRight(545233698 ^ var1, 7) + -204380071;
                    var2 = (var1 ^ 1206726836 ^ -918962047) + -918962047 + -516493290 - -516493290;
                    var28 = Integer.rotateLeft(1667022216 ^ var1, 15) + 211325619;
                    var2 = (int)((var1 ^ -1252337631 ^ -918962047) + -918962047 ^ 1219794523750913818L ^ 1219794523750913818L);
                    break;
                case 1055590221:
                    int var25 = (Integer.rotateRight(1103088114 ^ var1, 11) + -90762359) * 1103088115;
                    var2 = (var1 ^ -1601137930 ^ -918962047) + -918962047 ^ 1867366045 ^ 1867366045;
                    var25 = Integer.rotateLeft(-855214520 ^ var1, 12) + -668601869;
                    var25 = (int)(7387904889937956379L ^ var1 ^ -4195874304886218529L);
                    var2 = (int)((var1 ^ -1252337631 ^ -918962047) + -918962047 ^ 8997688698214948196L ^ 8997688698214948196L);
                    var3 -= 4;
                    break;
                case 1057068846:
                    int var22 = (Integer.rotateLeft(-659791503 ^ var1, 14) + 1094544362) * -659791503;
                    var22 = (int)(1882169620280175439L ^ var1 ^ 7199148152811264492L);
                    var2 = (var1 ^ 1277850962 ^ -918962047) + -918962047;
                    var22 = (Integer.rotateRight(1609262718 ^ var1, 14) - -1579218819) * 1609262719;

                    try {
                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047;
                    } catch (IllegalArgumentException var4) {
                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047 ^ 532824514 ^ 532824514;
                    }
                    break;
                case 1683244623:
                    int var21 = (Integer.rotateRight(865781842 ^ var1, 9) + 1142677801) * 865781843;

                    try {
                        var3 -= 4;
                        if ((-2259662966149393949L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ -1252337631 ^ -918962047) + -918962047));
                    } catch (IllegalArgumentException var8) {
                        var2 = (var1 ^ -1252337631 ^ -918962047) + -918962047;
                    }

                    var3 -= 3;
                    break;
                case 2100005320:
                    int var18 = (Integer.rotateRight(-1109462698 ^ var1, 10) - 39639205) * -1109462697;
                    var2 = (int)((var1 ^ 912588726 ^ -918962047) + -918962047 ^ 6271968277622935438L ^ 6271968277622935438L);
                    var18 = (Integer.rotateRight(-1895383653 ^ var1, 4) + 1445893376) * -1895383653;
                    var18 = (int)(-2729483641049239150L ^ var1 ^ 2836927713758026220L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1252337631 ^ -918962047) + -918962047));
                    var3 -= 4;
                    break;
                default:
                    int var10000 = (Integer.rotateLeft(224679924 ^ var1, 4) - -1551612473) * 224679925;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ -1252337631 ^ -918962047) + -918962047));
            }
        }
    }

    private String id_10404(String var1) {
        try {
            int var2 = -426129534;
            var2 = Integer.rotateLeft(var2 * 1634752265, 3) ^ -609928465;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ -1432575195;
            if ((var3 ^ var2) != -1432575195) {
                int var10000 = (1275421863 ^ var2) + -627760769;
            }

            if ((401 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1 == null ? "" : var1.toLowerCase(Locale.ROOT).replace("Â§", "").trim();
        }
    }

    private static void id_10399(AnticheatDetectModule var0) {
        int var1 = -37033440;
        var1 = Integer.rotateLeft(var1 * 1320569311, 14) ^ -307895800;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -675000806;
        if ((var2 ^ var1) != -675000806) {
            int var10000 = (705602618 ^ var1) + -1663633167;
        }

        var0.id_2587();
    }

    private static boolean id_0188(String var0, CharSequence var1) {
        int var2 = -685350695;
        var2 = Integer.rotateLeft(var2 * -58535853, 11) ^ -441974128;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -503071193;
        if ((var3 ^ var2) != -503071193) {
            int var10000 = (891674366 ^ var2) + -1525301964;
        }

        return var0.contains(var1);
    }

    private static String id_10418(String var0, int var1, int var2, int var3) {
        int var4 = -1820271663;
        var4 = Integer.rotateLeft(var4 * 1238385671, 23) ^ -1771695933;
        var4 = var1 ^ var4;
        var4 = Integer.rotateLeft(var2 ^ var4, 17);
        int var5 = var4 ^ -1794655891;
        if ((var5 ^ var4) != -1794655891) {
            int var10000 = (109535932 ^ var4) - 986574454;
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static void id_0008(AnticheatDetectModule var0) {
        int var1 = id_10400.id_10401(1667932709);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 15);
        int var2 = var1 ^ 951769453;
        if ((var2 ^ var1) != 951769453) {
            int var10000 = Integer.rotateLeft(1540389704 ^ var1, 14) + 580685043;
        }

        var0.id_10398();
    }

    private static String id_3563(String var0, int var1, int var2, int var3) {
        int var4 = id_10400.id_10401(604198008);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 7);
        int var5 = var4 ^ 1476170611;
        if ((var5 ^ var4) != 1476170611) {
            int var10000 = Integer.rotateRight(1946142475 ^ var4, 17) + 274119056;
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static String id_10419(String var0, int var1, int var2, int var3) {
        int var4 = -46394254;
        var4 = Integer.rotateLeft(var4 * -1690486357, 12) ^ -1415806437;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 27);
        var4 = Integer.rotateLeft(var1 ^ var4, 18);
        int var5 = var4 ^ 1501337821;
        if ((var5 ^ var4) != 1501337821) {
            int var10000 = (-1539273553 ^ var4) + -481628650;
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static int id_10412(int var0, int var1) {
        int var2 = 253266406;
        var2 = Integer.rotateLeft(var2 * 843229479, 12) ^ -234695750;
        var2 = Integer.rotateLeft(var0 ^ var2, 29);
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1983254113;
        if ((var3 ^ var2) != 1983254113) {
            int var10000 = (2033092487 ^ var2) + -70663069;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_0002(String var0, CharSequence var1) {
        int var2 = 1296704662;
        var2 = Integer.rotateLeft(var2 * -690945579, 5) ^ -1819285627;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 5);
        int var3 = var2 ^ -1904865334;
        if ((var3 ^ var2) != -1904865334) {
            int var10000 = (-1019466916 ^ var2) + 1567178900;
        }

        return var0.contains(var1);
    }

    private static int id_10413(int var0, int var1) {
        int var2 = 1153737313;
        var2 = Integer.rotateLeft(var2 * 1542850651, 17) ^ -295191969;
        var2 = var0 ^ var2;
        var2 = Integer.rotateRight(var1 ^ var2, 21);
        int var3 = var2 ^ 1139770391;
        if ((var3 ^ var2) != 1139770391) {
            int var10000 = (120268406 ^ var2) - -1465392408;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_1188(String var0, int var1, int var2, int var3) {
        int var4 = id_10400.id_10401(726642835);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 21);
        int var5 = var4 ^ 1255828910;
        if ((var5 ^ var4) != 1255828910) {
            int var10000 = (Integer.rotateLeft(1637211453 ^ var4, 15) - -712808034) * 1637211453;
            var10000 = (int)(-6690252276930122929L ^ var4 ^ 1977224384875129759L);
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static String id_10406(String var0, int var1, int var2, int var3) {
        int var6 = -1745096878;
        var6 = Integer.rotateLeft(var6 * -1865039895, 20) ^ -287042919;
        var6 = var1 ^ var6;
        var6 = Integer.rotateRight(var3 ^ var6, 8);
        int var7 = var6 ^ -1568130447;
        if ((var7 ^ var6) != -1568130447) {
            int var10000 = (896783651 ^ var6) + -1262664073;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1132216463 ^ var2 - var5) + id_10396, 21) ^ id_10395 + var5 * 1197404055);
        }

        return new String(var4);
    }

    private static void id_10408(AnticheatDetectModule var0, String var1, int var2) {
        int var3 = id_10400.id_10401(2086464764);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        var3 = Integer.rotateRight(var2 ^ var3, 16);
        int var4 = var3 ^ -580938348;
        if ((var4 ^ var3) != -580938348) {
            int var10000 = Integer.rotateLeft(-1593607832 ^ var3, 7) + -2083958061;
        }

        var0.id_9208(var1, var2);
    }

    private static class_642 id_7936(class_310 var0) {
        int var1 = 1421260142;
        var1 = Integer.rotateLeft(var1 * -1100994221, 9) ^ -1943728148;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 566267703;
        if ((var2 ^ var1) != 566267703) {
            int var10000 = (1970682457 ^ var1) - 295568593;
        }

        return var0.method_1558();
    }

    private static Integer id_6224(int var0) {
        int var1 = 1749062281;
        var1 = Integer.rotateLeft(var1 * -2034849243, 6) ^ 906097335;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1227870703;
        if ((var2 ^ var1) != -1227870703) {
            int var10000 = (-560939880 ^ var1) + -884407706;
        }

        return var0;
    }

    private static String id_10420(String var0, int var1, int var2, int var3) {
        int var4 = 1572765200;
        var4 = Integer.rotateLeft(var4 * 95927679, 12) ^ 1448865279;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1492406172;
        if ((var5 ^ var4) != -1492406172) {
            int var10000 = (-88748428 ^ var4) + 1663279483;
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static boolean id_10410(String var0, CharSequence var1) {
        int var2 = -1085339687;
        var2 = Integer.rotateLeft(var2 * -1656658333, 21) ^ -1417684798;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        int var3 = var2 ^ -36188848;
        if ((var3 ^ var2) != -36188848) {
            int var10000 = (1117309577 ^ var2) - 1001752713;
        }

        return var0.contains(var1);
    }

    private static int Cls_585(int var0) {
        int var1 = id_10400.id_10401(-1902707295);
        int var2 = var1 ^ -778830576;
        if ((var2 ^ var1) != -778830576) {
            int var10000 = (Integer.rotateLeft(1594163377 ^ var1, 14) + -2047298390) * 1594163377;
            var10000 = (int)(-7081999972029895857L ^ var1 ^ -6888111481603713346L);
        }

        return Integer.reverse(var0);
    }

    private static boolean id_10298(String var0, CharSequence var1) {
        int var2 = -259135150;
        var2 = Integer.rotateLeft(var2 * 455208801, 23) ^ 1284211939;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -1681647170;
        if ((var3 ^ var2) != -1681647170) {
            int var10000 = (1800007916 ^ var2) - -464797910;
        }

        return var0.contains(var1);
    }

    private static boolean id_10411(String var0, CharSequence var1) {
        int var2 = -1055345470;
        var2 = Integer.rotateLeft(var2 * 298221549, 20) ^ -1251038153;
        int var3 = var2 ^ -440013132;
        if ((var3 ^ var2) != -440013132) {
            int var10000 = (618486390 ^ var2) + 1239258052;
        }

        return var0.contains(var1);
    }

    private static void Cls_506(AnticheatDetectModule var0, String var1, int var2) {
        int var3 = id_10400.id_10401(1190072434);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 12);
        int var4 = var3 ^ 1464504243;
        if ((var4 ^ var3) != 1464504243) {
            int var10000 = Integer.rotateLeft(296067009 ^ var3, 5) + 661387162;
            var10000 = (int)(-3236062848172627121L ^ var3 ^ -7023219470424863745L);
        }

        var0.id_9208(var1, var2);
    }

    private static void id_10407(AnticheatDetectModule var0, String var1, int var2) {
        int var3 = -1969453303;
        var3 = Integer.rotateLeft(var3 * 225849983, 15) ^ -1837737945;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 19);
        var3 = Integer.rotateLeft(var2 ^ var3, 27);
        int var4 = var3 ^ -279901581;
        if ((var4 ^ var3) != -279901581) {
            int var10000 = (1707969914 ^ var3) - -1736585299;
        }

        var0.id_9208(var1, var2);
    }

    private static boolean id_10397() {
        int var0 = -1657248338;
        var0 = Integer.rotateLeft(var0 * 1010388867, 24) ^ 23184100;
        int var1 = var0 ^ -785833585;
        if ((var1 ^ var0) != -785833585) {
            int var10000 = (1276199969 ^ var0) + -1278715720;
        }

        return Cls_834.id_0025();
    }

    private static String id_10421(String var0, int var1, int var2, int var3) {
        int var4 = 541672162;
        var4 = Integer.rotateLeft(var4 * -1023132407, 19) ^ -304080032;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 20);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -316496681;
        if ((var5 ^ var4) != -316496681) {
            int var10000 = (-848566731 ^ var4) - -1186627409;
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static String id_10422(String var0, int var1, int var2, int var3) {
        int var4 = id_10400.id_10401(-1817534229);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 23);
        int var5 = var4 ^ -1667493770;
        if ((var5 ^ var4) != -1667493770) {
            int var10000 = (Integer.rotateLeft(255242397 ^ var4, 4) - -604175810) * 255242397;
            var10000 = (int)(-3637748925796652209L ^ var4 ^ -4598031071085840679L);
        }

        return id_10406(var0, var1, var2, var3);
    }

    private static boolean id_10417(String var0, CharSequence var1) {
        int var2 = 1532351268;
        var2 = Integer.rotateLeft(var2 * -1181047229, 23) ^ 1531210926;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 315698908;
        if ((var3 ^ var2) != 315698908) {
            int var10000 = (1233452536 ^ var2) + 882583589;
        }

        return var0.contains(var1);
    }

    private static String id_10416(Cls_164 var0) {
        int var1 = -925067324;
        var1 = Integer.rotateLeft(var1 * -292944793, 11) ^ -953230140;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 1929546302;
        if ((var2 ^ var1) != 1929546302) {
            int var10000 = (-1143071238 ^ var1) + 172973882;
        }

        return var0.name();
    }

    private static boolean id_10405(String var0, CharSequence var1) {
        int var2 = -19233841;
        var2 = Integer.rotateLeft(var2 * 199126657, 13) ^ 895469696;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 24);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = var2 ^ 1669332090;
        if ((var3 ^ var2) != 1669332090) {
            int var10000 = (-1650098251 ^ var2) + 516022568;
        }

        return var0.contains(var1);
    }
}
