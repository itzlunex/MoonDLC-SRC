package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_310;
import net.minecraft.class_320;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Protect", category = ModuleCategory.id_2774, desc = "Protect mode for hiding identity")
public class ProtectModule extends ModuleBase {
    private final Cls_682 Cls_202 = new Cls_682(this, "Custom Name", "Custom Name").id_1085("Protected");
    private final Cls_214 InventoryMoveModule = new Cls_214(this, "Hide Name").id_0305(true);
    private final Cls_214 id_1086 = new Cls_214(this, "Hide fri".concat("ends"), this::id_1087).id_0305(true);
    private final Cls_214 id_1088 = new Cls_214(this, "SpeedModule Fun Time").id_0305(true);
    private final ConcurrentHashMap<String, Integer> id_1089 = new ConcurrentHashMap<>();
    private final AtomicInteger id_1090 = new AtomicInteger(1);
    private static ProtectModule id_1091;
    private static final int id_1092 = 1178352845;
    private static final int id_1093 = -677695571;
    private static final int Cls_465 = 1449339706;
    private static final int Cls_830 = 1078059502;
    private static final int o1row9gx30rq0 = -1330902815;
    private static final int icbrpr7w4xq8 = -568246430;

    public ProtectModule() {
        id_1091 = this;
    }



    private static Moondlc id_1094() {
        int var0 = 1388656349;
        var0 = Integer.rotateLeft(var0 * -2016526937, 4) ^ 141491774;
        int var1 = var0 ^ -1050462851;
        if ((var1 ^ var0) != -1050462851) {
            int var10000 = (-1817836640 ^ var0) - 1721063636;
        }

        return Moondlc.getInstance();
    }

    public static ProtectModule id_1095() {
        int var0 = 1981140664;
        var0 = Integer.rotateLeft(var0 * -720326825, 18) ^ -964864382;
        int var1 = var0 ^ -1515170015;
        if ((var1 ^ var0) != -1515170015) {
            int var10000 = (-744121959 ^ var0) + 807223550;
        }

        return id_1091;
    }

    private static boolean Cls_693(ProtectModule var0) {
        int var1 = id_1096.id_1097(-201173393);
        int var2 = var1 ^ -476686036;
        if ((var2 ^ var1) != -476686036) {
            int var10000 = Integer.rotateRight(395579203 ^ var1, 5) + -548702120;
        }

        return var0.id_0007();
    }

    public Cls_214 id_1098() {
        int var1 = id_1096.id_1097(1588529070);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 885704785;
        if ((var2 ^ var1) != 885704785) {
            int var10000 = (Integer.rotateRight(1785057279 ^ var1, 16) - -424554724) * 1785057279;
        }

        return this.InventoryMoveModule;
    }

    private static String[] rhp7u180hl7u(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_1087() {
        int var1 = 1134337306;
        var1 = Integer.rotateLeft(var1 * -1270427835, 16) ^ -1063871796;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -1427005263;
        if ((var2 ^ var1) != -1427005263) {
            int var10000 = (-378716757 ^ var1) + -1959949138;
        }

        return this.InventoryMoveModule.id_0179();
    }

    public Cls_214 id_1099() {
        int var1 = -1657877824;
        var1 = Integer.rotateLeft(var1 * -665063577, 8) ^ -1343152411;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ 1947191388;
        if ((var2 ^ var1) != 1947191388) {
            int var10000 = (-383712612 ^ var1) - 486961939;
        }

        return this.id_1088;
    }

    private static CallSite m7h19mtlqf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ o1row9gx30rq0 ^ var1.hashCode() ^ var5 + icbrpr7w4xq8 + var8 * 1620862131) + o1row9gx30rq0)
                        ^ icbrpr7w4xq8
                );
            }

            String[] var9 = rhp7u180hl7u(new String(var7));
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

    public String id_1100(String var1) {
        int var2 = -1541775924;
        var2 = Integer.rotateLeft(var2 * -1916998367, 5) ^ -638772503;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -247885782;
        if ((var3 ^ var2) != -247885782) {
            int var10000 = (1428409830 ^ var2) - 506793983;
        }

        return this.id_0007() && this.InventoryMoveModule.id_0179() && this.id_1086.id_0179() && Moondlc.getInstance().getFriendManager().id_0177(var1) ? id_1101(this, var1) : var1;
    }

    public Cls_214 id_1102() {
        int var1 = -36362613;
        var1 = Integer.rotateLeft(var1 * 852176287, 10) ^ -1659889810;
        int var2 = var1 ^ 165082825;
        if ((var2 ^ var1) != 165082825) {
            int var10000 = (-201076670 ^ var1) + 396246655;
        }

        return this.id_1086;
    }

    private static CallSite id_1103(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1377852564;
            var15 = Integer.rotateLeft(var15 * 1002672207, 17) ^ -1040743282;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1735642789;
            if ((var16 ^ var15) != -1735642789) {
                int var10000 = (894669367 ^ var15) + -1652630902;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_465 ^ var1.hashCode()) + var5 + Cls_830 + var8 ^ Cls_465, 19) + Cls_830);
            }

            String[] var9 = id_1104(new String(var7));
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

    public String id_1105(String var1) {
        int var6 = -320545532;
        var6 = Integer.rotateLeft(var6 * 1371978127, 15) ^ 2133255970;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = var6 ^ 962943504;
        if ((var7 ^ var6) != 962943504) {
            int var10000 = (-712931564 ^ var6) + -1035964767;
        }

        if (!Cls_834.id_0021()) {
            id_1106();
            throw null;
        }

        if (var1 != null && !var1.isBlank()) {
            Cls_769 var2 = id_1094().getFriendManager();

            for (String var4 : var2.id_1107()) {
                if (id_1108(var4, var1)) {
                    return var4;
                }
            }

            if (this.id_0007() && this.InventoryMoveModule.id_0179() && this.id_1086.id_0179()) {
                for (String var10 : var2.id_1107()) {
                    Integer var5 = (Integer)this.id_1089.get(var10.toLowerCase());
                    if (var5 != null && id_1109("Friend " + var5, var1)) {
                        return var10;
                    }
                }

                for (String var11 : var2.id_1107()) {
                    if (this.id_1110(var11).equalsIgnoreCase(var1)) {
                        return var11;
                    }
                }

                return var1;
            } else {
                return var1;
            }
        } else {
            return var1;
        }
    }

    public String Cls_557() {
        int var1 = 717814415;
        var1 = Integer.rotateLeft(var1 * -809135991, 13) ^ 435003836;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 173523705;
        if ((var2 ^ var1) != 173523705) {
            int var10000 = (547305590 ^ var1) + 1700243024;
        }

        return Cls_693(this) && this.InventoryMoveModule.id_0179() ? this.Cls_202.id_1111() : id_1112(mc).method_1676();
    }

    public String id_1110(String var1) {
        try {
            int var3 = 1009463464;
            var3 = Integer.rotateLeft(var3 * -1255328437, 19) ^ -890642390;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 27);
            var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 25);
            int var4 = var3 ^ 185823389;
            if ((var4 ^ var3) != 185823389) {
                int var10000 = (926433333 ^ var3) + -1911917010;
            }

            if ((171 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!id_1113()) {
            id_1114();
            throw null;
        } else {
            int var2 = this.id_1089.computeIfAbsent(var1.toLowerCase(), this::id_1115);
            return "Friend " + var2;
        }
    }

    private Integer id_1115(String var1) {
        int var2 = 1683763258;
        var2 = Integer.rotateLeft(var2 * 1972723977, 9) ^ -1474661729;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ -833705860;
        if ((var3 ^ var2) != -833705860) {
            int var10000 = (-1441621946 ^ var2) - 460352520;
        }

        return this.id_1090.getAndIncrement();
    }

    private static boolean id_1113() {
        int var0 = id_1096.id_1097(1741220139);
        int var1 = var0 ^ -1278628369;
        if ((var1 ^ var0) != -1278628369) {
            int var10000 = Integer.rotateLeft(-738114364 ^ var0, 13) - -1333464329;
        }

        return Cls_834.id_0021();
    }

    private static String[] id_1104(String var0) {
        int var1 = 1821869097;
        var1 = Integer.rotateLeft(var1 * 835529805, 3) ^ 429990913;
        int var2 = var1 ^ -1371436658;
        if ((var2 ^ var1) != -1371436658) {
            int var10000 = (-1026159193 ^ var1) + -1737828493;
        }

        return var0.split("\u0002\u001a", -1);
    }

    private static String id_1101(ProtectModule var0, String var1) {
        int var2 = 479138867;
        var2 = Integer.rotateLeft(var2 * 1440492735, 27) ^ -2040808218;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -116636739;
        if ((var3 ^ var2) != -116636739) {
            int var10000 = (-444377202 ^ var2) - -233497461;
        }

        return var0.id_1110(var1);
    }

    private static boolean id_1108(String var0, String var1) {
        int var2 = -865338690;
        var2 = Integer.rotateLeft(var2 * 171933799, 10) ^ -1030811626;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ -394079251;
        if ((var3 ^ var2) != -394079251) {
            int var10000 = (619260243 ^ var2) - -1472709066;
        }

        return var0.equalsIgnoreCase(var1);
    }

    private static class_320 id_1112(class_310 var0) {
        int var1 = -124859240;
        var1 = Integer.rotateLeft(var1 * -672920181, 28) ^ 642923620;
        int var2 = var1 ^ 514720356;
        if ((var2 ^ var1) != 514720356) {
            int var10000 = (-434057476 ^ var1) + 457458036;
        }

        return var0.method_1548();
    }

    private static void id_1114() {
        int var0 = id_1096.id_1097(828225093);
        int var1 = var0 ^ -1064507779;
        if ((var1 ^ var0) != -1064507779) {
            int var10000 = (Integer.rotateLeft(-237940680 ^ var0, 17) + 1287017987) * -237940679;
        }

        Cls_834.id_0022();
    }

    private static String id_1116(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1441499337;
            var6 = Integer.rotateLeft(var6 * -1187083443, 12) ^ -390412904;
            int var7 = var6 ^ -1230618549;
            if ((var7 ^ var6) != -1230618549) {
                int var10000 = (481441660 ^ var6) + -74354368;
            }

            if ((156 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -919655796 ^ var2 - var5) + id_1093, 6) ^ id_1092 + var5 * 2074156001);
        }

        return new String(var4);
    }

    private static void id_1106() {
        int var0 = -480384046;
        var0 = Integer.rotateLeft(var0 * -2124269193, 26) ^ -547772886;
        int var1 = var0 ^ -1901380675;
        if ((var1 ^ var0) != -1901380675) {
            int var10000 = (1844891759 ^ var0) + -755919414;
        }

        Cls_834.id_0022();
    }

    private static boolean id_1109(String var0, String var1) {
        int var2 = 589121994;
        var2 = Integer.rotateLeft(var2 * 100859333, 9) ^ 2147018224;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 28);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 16);
        int var3 = var2 ^ 1340401576;
        if ((var3 ^ var2) != 1340401576) {
            int var10000 = (1828302434 ^ var2) - 323842248;
        }

        return var0.equalsIgnoreCase(var1);
    }
}
