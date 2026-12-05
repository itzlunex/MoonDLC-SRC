package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1738;
import net.minecraft.class_1747;
import net.minecraft.class_1766;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1812;
import net.minecraft.class_1829;
import net.minecraft.class_476;
import net.minecraft.class_9323;
import net.minecraft.class_9334;

@ModuleInfo(name = "Chest Stealer", category = ModuleCategory.id_2774, desc = "Automatically takes selected items from containers")
public class ChestStealerModule extends ModuleBase {
    private final Cls_366 id_9147 = new Cls_366(this, "Start Delay")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(982857333 ^ 2129606261))
        .id_0156(Float.intBitsToFloat(742931843 + 360694397))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1888550714) ^ 535365902));
    private final Cls_366 id_2071 = new Cls_366(this, "Item Delay")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(127734989 - -1012722483))
        .id_0156(Float.intBitsToFloat(530421007 + 553806577))
        .id_0157(Float.intBitsToFloat(-596266074 ^ -1631472730));
    private final Cls_366 id_5363 = new Cls_366(this, "Delay R".concat("andomness"))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(1216419708 + -87627644))
        .id_0156(Float.intBitsToFloat(451329671 + 632897913))
        .id_0157(Float.intBitsToFloat(951709351 + 151916889));
    private final Cls_366 TrapEscaperModule = new Cls_366(this, "Items Per Cycle").id_0154(1.0F).id_0155(Float.intBitsToFloat(Integer.reverse(-669363577) ^ -1604691941)).id_0156(1.0F).id_0157(1.0F);
    private final Cls_575 id_9148 = new Cls_575(this, "Order");
    private final Cls_743 id_8402 = new Cls_743(this.id_9148, "Sequential").id_1416();
    private final Cls_743 id_5067 = new Cls_743(this.id_9148, "Reverse");
    private final Cls_743 id_9149 = new Cls_743(this.id_9148, "Random");
    private final Cls_575 id_2786 = new Cls_575(this, "Filter");
    private final Cls_743 id_9150 = new Cls_743(this.id_2786, "All").id_1416();
    private final Cls_743 id_2069 = new Cls_743(this.id_2786, "Selected");
    private final Cls_019 id_3515 = new Cls_019(this, "Item Cate".concat("gories"), this::id_8874).id_0528(true);
    private final Cls_658 id_9151 = new Cls_658(this.id_3515, "Weapons").id_0577();
    private final Cls_658 id_9152 = new Cls_658(this.id_3515, "Armor").id_0577();
    private final Cls_658 id_6640 = new Cls_658(this.id_3515, "Tools").id_0577();
    private final Cls_658 id_7297 = new Cls_658(this.id_3515, "Food").id_0577();
    private final Cls_658 Cls_081 = new Cls_658(this.id_3515, "Blocks").id_0577();
    private final Cls_658 id_9153 = new Cls_658(this.id_3515, "Potions").id_0577();
    private final Cls_658 id_7874 = new Cls_658(this.id_3515, "Utilities").id_0577();
    private final Cls_658 id_9154 = new Cls_658(this.id_3515, "Other");
    private final Cls_214 id_9155 = new Cls_214(this, "Auto Close").id_0305(true);
    private final Cls_366 id_8129 = new Cls_366(this, "Close Delay", this::id_7669)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(855239550) ^ 984457036))
        .id_0156(Float.intBitsToFloat(Integer.reverse(1055969460) ^ 1824722812))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1512614191 ^ 1510548015, 9)));
    private final Cls_214 id_8302 = new Cls_214(this, "Stop Whe".concat("n Full")).id_0305(true);
    private int id_9091 = Integer.reverse(1708851966) ^ -12526682;
    private long id_0229;
    private long id_9156;
    private long id_9157;
    private final Cls_255<Cls_024> id_9158 = this::id_9159;
    private static final int id_9160 = -2071056097;
    private static final int id_6212 = 953665365;
    private static final int id_5544 = -1679326297;
    private static final int id_2548 = -1724891046;
    private static final int idz3at0 = -488045991;
    private static final int kivscwoai2f7h = 1360326689;



    @Override
    public void nt() {
        int var1 = -1505635273;
        var1 = Integer.rotateLeft(var1 * -110601371, 14) ^ -86440704;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -1530931242;
        if ((var2 ^ var1) != -1530931242) {
            int var10000 = (50201569 ^ var1) + 498932977;
        }

        id_9161(this);
    }

    @Override
    public void nc() {
        int var1 = 1672961962;
        var1 = Integer.rotateLeft(var1 * -756083533, 26) ^ 1281984149;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 220980821;
        if ((var2 ^ var1) != 220980821) {
            int var10000 = (1855764991 ^ var1) - 1453070464;
        }

        id_3884(this);
    }

    private static void id_9162(ChestStealerModule var0) {
        int var1 = id_1337.id_9163(1800981571);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1511897403;
        if ((var2 ^ var1) != 1511897403) {
            int var10000 = (Integer.rotateLeft(826635640 ^ var1, 9) + -70854461) * 826635641;
        }

        var0.id_9164();
    }

    private boolean id_7669() {
        int var1 = -1467489132;
        var1 = Integer.rotateLeft(var1 * 1091373065, 25) ^ -1289340041;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1261902448;
        if ((var2 ^ var1) != -1261902448) {
            int var10000 = (474939652 ^ var1) - -1518956183;
        }

        int var5 = !this.id_9155.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 39868;
        }

        return var5 != 0;
    }

    private static int id_7019(class_1799 var0) {
        int var1 = -445398622;
        var1 = Integer.rotateLeft(var1 * 736024513, 12) ^ -491282335;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1777618912;
        if ((var2 ^ var1) != -1777618912) {
            int var10000 = (1937273218 ^ var1) - -1040814995;
        }

        return var0.method_7914();
    }

    private static CallSite y8wdza9a(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ idz3at0 ^ var1.hashCode() ^ var5 + kivscwoai2f7h + var8 * 1551599545) + idz3at0) ^ kivscwoai2f7h
                );
            }

            String[] var9 = cune8pc3(new String(var7));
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

    private static CallSite id_2035(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1642818602;
            var15 = Integer.rotateLeft(var15 * -670005657, 4) ^ 1304640958;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 8);
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 21);
            int var16 = var15 ^ 800185798;
            if ((var16 ^ var15) != 800185798) {
                int var10000 = (1314566636 ^ var15) + 1274622323;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5544 ^ var1.hashCode() ^ var5 + id_2548 ^ var8 * -1711240605 ^ id_5544, 27) ^ id_2548);
            }

            String[] var9 = id_9165(new String(var7));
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

    private boolean id_8874() {
        int var1 = -709860266;
        var1 = Integer.rotateLeft(var1 * -1940587437, 10) ^ 1727052124;
        int var2 = var1 ^ 1310491895;
        if ((var2 ^ var1) != 1310491895) {
            int var10000 = (-1683169119 ^ var1) + 908232514;
        }

        int var4 = !this.id_2786.id_1907("Selected") ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 49034;
        }

        return var4 != 0;
    }

    private boolean id_0299(class_1707 var1, class_1799 var2) {
        int var6 = id_1337.id_9163(-953829016);
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ 672146599;
        if ((var7 ^ var6) != 672146599) {
            int var10000 = Integer.rotateRight(-281698865 ^ var6, 16) - -69485748;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        int var3 = var1.method_17388() * (-1001903917 - -1001903926);

        for (int var4 = var3; var4 < var1.field_7761.size(); var4++) {
            class_1799 var5 = id_2946(var1, var4).method_7677();
            if (var5.method_7960() || id_0238(var5, var2) && var5.method_7947() < id_7019(var5)) {
                return true;
            }
        }

        return false;
    }

    private void id_9166(class_1707 var1, long var2) {
        try {
            int var4 = 127806091;
            var4 = Integer.rotateLeft(var4 * 1457194385, 21) ^ 542493075;
            var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
            int var5 = var4 ^ 793986320;
            if ((var5 ^ var4) != 793986320) {
                int var10000 = (684552091 ^ var4) - -1416797973;
            }

            if ((486 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (id_9167(this.id_9155)) {
            if (this.id_9157 == 0L) {
                this.id_9157 = var2;
            }

            if (var2 - this.id_9157 >= Math.round(id_9168(this.id_8129))) {
                mc.field_1724.method_7346();
                id_9162(this);
            }
        }
    }

    private boolean id_7568(class_1799 var1) {
        int var3 = id_1337.id_9163(-323269914);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 21);
        int var4 = var3 ^ -1398677258;
        if ((var4 ^ var3) != -1398677258) {
            int var10000 = (Integer.rotateLeft(1075489296 ^ var3, 11) + -946325717) * 1075489297;
        }

        if (var1.method_7960()) {
            return false;
        } else if (this.id_9150.id_0328()) {
            return true;
        } else {
            class_1792 var2 = id_9169(var1);
            if (var2 instanceof class_1829) {
                return id_9170(this.id_9151);
            } else if (var2 instanceof class_1738) {
                return id_9171(this.id_9152);
            } else if (var2 instanceof class_1766) {
                return id_9172(this.id_6640);
            } else if (id_9173(var1).method_57832(class_9334.field_50075)) {
                return id_3196(this.id_7297);
            } else if (var2 instanceof class_1747) {
                return id_9174(this.Cls_081);
            } else if (var2 instanceof class_1812) {
                return id_9175(this.id_9153);
            } else {
                return var2 != class_1802.field_8634
                        && var2 != class_1802.field_8288
                        && var2 != class_1802.field_8639
                        && var2 != class_1802.field_8463
                        && var2 != class_1802.field_8367
                    ? id_9176(this.id_9154)
                    : Cls_656(this.id_7874);
            }
        }
    }

    private void id_9164() {
        int var1 = -677313802;
        var1 = Integer.rotateLeft(var1 * 1889810669, 20) ^ -2025090248;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ -802572530;
        if ((var2 ^ var1) != -802572530) {
            int var10000 = (126399992 ^ var1) - -736158024;
        }

        this.id_9091 = 51565010 + 2095918638;
        this.id_0229 = 0L;
        this.id_9156 = 0L;
        this.id_9157 = 0L;
    }

    private void id_9159(Cls_024 var1) {
        try {
            int var11 = 665924970;
            var11 = Integer.rotateLeft(var11 * -896678933, 11) ^ -1087437268;
            var11 = Integer.rotateLeft(System.identityHashCode(this) ^ var11, 4);
            int var12 = var11 ^ -719389947;
            if ((var12 ^ var11) != -719389947) {
                int var10000 = (-223359377 ^ var11) + -432201232;
            }

            if ((763 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var13) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1761 != null && mc.field_1755 instanceof class_476 && mc.field_1724.field_7512 instanceof class_1707 var2) {
            long var14 = System.currentTimeMillis();
            if (var2.field_7763 != this.id_9091) {
                this.id_9091 = var2.field_7763;
                this.id_0229 = var14;
                this.id_9156 = var14 + Math.round(this.id_9147.id_1840());
                this.id_9157 = 0L;
            }

            if (var14 >= this.id_0229 + Math.round(this.id_9147.id_1840()) && var14 >= this.id_9156) {
                int var5 = 0;
                int var6 = Math.round(this.TrapEscaperModule.id_1840());

                while (var5 < var6) {
                    int var7 = this.id_3663(var2);
                    if (var7 == -1) {
                        this.id_9166(var2, var14);
                        return;
                    }

                    mc.field_1761.method_2906(var2.field_7763, var7, 0, class_1713.field_7794, mc.field_1724);
                    var5++;
                    if (this.id_2071.id_1840() > 0.0F) {
                        break;
                    }
                }

                this.id_9157 = 0L;
                long var15 = Math.round(this.id_5363.id_1840());
                long var9 = var15 == 0L ? 0L : ThreadLocalRandom.current().nextLong(-var15, var15 + 1L);
                this.id_9156 = var14 + Math.max(0L, Math.round(this.id_2071.id_1840()) + var9);
            }
        } else {
            this.id_9164();
        }
    }

    private int id_3663(class_1707 var1) {
        int var6 = -187871569;
        var6 = Integer.rotateLeft(var6 * 1109625261, 24) ^ 1442015225;
        var6 = System.identityHashCode(this) ^ var6;
        int var7 = var6 ^ 1731267304;
        if ((var7 ^ var6) != 1731267304) {
            int var10000 = (-1812183993 ^ var6) + 891080117;
        }

        int var2 = var1.method_17388() * (639049090 ^ 639049099);
        if (this.id_9149.id_0328()) {
            int var8 = ThreadLocalRandom.current().nextInt(var2);

            for (int var9 = 0; var9 < var2; var9++) {
                int var5 = (var8 + var9) % var2;
                if (this.id_9177(var1, var5)) {
                    return var5;
                }
            }

            return -1;
        } else {
            for (int var3 = 0; var3 < var2; var3++) {
                int var4 = this.id_5067.id_0328() ? var2 - 1 - var3 : var3;
                if (this.id_9177(var1, var4)) {
                    return var4;
                }
            }

            return -1;
        }
    }

    private boolean id_9177(class_1707 var1, int var2) {
        int var4 = -1034301672;
        var4 = Integer.rotateLeft(var4 * 586462059, 3) ^ 1988596522;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight(var2 ^ var4, 17);
        int var5 = var4 ^ -831117005;
        if ((var5 ^ var4) != -831117005) {
            int var10000 = (204465707 ^ var4) + 1707782729;
        }

        class_1799 var3 = id_9178(var1.method_7611(var2));
        return this.id_7568(var3) && (!this.id_8302.id_0179() || id_9179(this, var1, var3));
    }

    private static class_9323 id_9173(class_1799 var0) {
        int var1 = -166554089;
        var1 = Integer.rotateLeft(var1 * 868455577, 16) ^ 555001207;
        int var2 = var1 ^ -535643803;
        if ((var2 ^ var1) != -535643803) {
            int var10000 = (369110898 ^ var1) + -188215924;
        }

        return var0.method_57353();
    }

    private static boolean id_3196(Cls_658 var0) {
        int var1 = 697202732;
        var1 = Integer.rotateLeft(var1 * -2055907843, 19) ^ 1978148645;
        int var2 = var1 ^ -1504277249;
        if ((var2 ^ var1) != -1504277249) {
            int var10000 = (-1881606957 ^ var1) + -1019725594;
        }

        return var0.id_0525();
    }

    private static class_1792 id_9169(class_1799 var0) {
        int var1 = -1639795026;
        var1 = Integer.rotateLeft(var1 * 300844859, 22) ^ -303776730;
        int var2 = var1 ^ -1269179479;
        if ((var2 ^ var1) != -1269179479) {
            int var10000 = (706440455 ^ var1) - 1662873192;
        }

        return var0.method_7909();
    }

    private static boolean id_9174(Cls_658 var0) {
        int var1 = 68558503;
        var1 = Integer.rotateLeft(var1 * -300572457, 16) ^ 801840590;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -1149501887;
        if ((var2 ^ var1) != -1149501887) {
            int var10000 = (-1083318042 ^ var1) + 778098823;
        }

        return var0.id_0525();
    }

    private static boolean id_9175(Cls_658 var0) {
        int var1 = -1148132024;
        var1 = Integer.rotateLeft(var1 * -739687077, 21) ^ 1496614289;
        int var2 = var1 ^ 1378124055;
        if ((var2 ^ var1) != 1378124055) {
            int var10000 = (-374053793 ^ var1) - 503566348;
        }

        return var0.id_0525();
    }

    private static void id_9161(ChestStealerModule var0) {
        int var1 = -570588553;
        var1 = Integer.rotateLeft(var1 * -1889819037, 21) ^ -386110217;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1384637605;
        if ((var2 ^ var1) != -1384637605) {
            int var10000 = (1887803692 ^ var1) - 444114580;
        }

        var0.id_9164();
    }

    private static void id_3884(ChestStealerModule var0) {
        int var1 = -1790581532;
        var1 = Integer.rotateLeft(var1 * -1688445319, 25) ^ -1656295625;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ -2023778772;
        if ((var2 ^ var1) != -2023778772) {
            int var10000 = (303723208 ^ var1) + -983536845;
        }

        var0.id_9164();
    }

    private static boolean id_9171(Cls_658 var0) {
        int var1 = -750141917;
        var1 = Integer.rotateLeft(var1 * 1185551445, 22) ^ -1683433136;
        int var2 = var1 ^ -1421159869;
        if ((var2 ^ var1) != -1421159869) {
            int var10000 = (2013490272 ^ var1) + -1116532237;
        }

        return var0.id_0525();
    }

    private static boolean id_9176(Cls_658 var0) {
        int var1 = id_1337.id_9163(-983681642);
        int var2 = var1 ^ -1100268387;
        if ((var2 ^ var1) != -1100268387) {
            int var10000 = Integer.rotateRight(2067073291 ^ var1, 18) + -271992944;
        }

        return var0.id_0525();
    }

    private static boolean Cls_656(Cls_658 var0) {
        int var1 = 1463101269;
        var1 = Integer.rotateLeft(var1 * 1538275883, 19) ^ 998148415;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ -2084891757;
        if ((var2 ^ var1) != -2084891757) {
            int var10000 = (-728877882 ^ var1) - 613351334;
        }

        return var0.id_0525();
    }

    private static String id_9180(String var0, int var1, int var2, int var3) {
        try {
            int var6 = 555318734;
            var6 = Integer.rotateLeft(var6 * -598900963, 3) ^ 775644684;
            var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 12);
            var6 = Integer.rotateLeft(var2 ^ var6, 29);
            int var7 = var6 ^ 911186525;
            if ((var7 ^ var6) != 911186525) {
                int var10000 = (391571347 ^ var6) - -997500861;
            }

            if ((429 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1340785058) + id_9160 ^ Integer.reverse(var2 + var5 * -1038427745), 9) - id_6212);
        }

        return new String(var4);
    }

    private static boolean id_9170(Cls_658 var0) {
        int var1 = -2057039663;
        var1 = Integer.rotateLeft(var1 * -164060609, 21) ^ -1308267391;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 396784341;
        if ((var2 ^ var1) != 396784341) {
            int var10000 = (-1832754684 ^ var1) - -932845540;
        }

        return var0.id_0525();
    }

    private static boolean id_9172(Cls_658 var0) {
        int var1 = id_1337.id_9163(86606315);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 1746678640;
        if ((var2 ^ var1) != 1746678640) {
            int var10000 = (Integer.rotateRight(1832235675 ^ var1, 16) + 1037975552) * 1832235675;
        }

        return var0.id_0525();
    }

    private static class_1799 id_9178(class_1735 var0) {
        int var1 = -547505005;
        var1 = Integer.rotateLeft(var1 * -2079507163, 23) ^ 1428320435;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 1066823303;
        if ((var2 ^ var1) != 1066823303) {
            int var10000 = (-523513324 ^ var1) + 264305013;
        }

        return var0.method_7677();
    }

    private static String[] id_9165(String var0) {
        int var1 = 2035037484;
        var1 = Integer.rotateLeft(var1 * -545023057, 13) ^ -318795430;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1735344347;
        if ((var2 ^ var1) != 1735344347) {
            int var10000 = (505640439 ^ var1) - 2127980153;
        }

        return var0.split("\b\u0010", -1);
    }

    private static boolean id_9167(Cls_214 var0) {
        int var1 = 1877111151;
        var1 = Integer.rotateLeft(var1 * -158707009, 27) ^ -1160762615;
        int var2 = var1 ^ 670899467;
        if ((var2 ^ var1) != 670899467) {
            int var10000 = (1210018916 ^ var1) + -1579074980;
        }

        return var0.id_0179();
    }

    private static String[] cune8pc3(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_9179(ChestStealerModule var0, class_1707 var1, class_1799 var2) {
        int var3 = -1383003271;
        var3 = Integer.rotateLeft(var3 * -1027881425, 6) ^ -2078835519;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 28);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 8);
        int var4 = var3 ^ -1264479850;
        if ((var4 ^ var3) != -1264479850) {
            int var10000 = (422615791 ^ var3) + -415552904;
        }

        return var0.id_0299(var1, var2);
    }

    private static boolean id_0238(class_1799 var0, class_1799 var1) {
        int var2 = -1123820229;
        var2 = Integer.rotateLeft(var2 * -401742827, 3) ^ 943846577;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2013642268;
        if ((var3 ^ var2) != 2013642268) {
            int var10000 = (-989437145 ^ var2) - 1589408040;
        }

        return class_1799.method_31577(var0, var1);
    }

    private static class_1735 id_2946(class_1707 var0, int var1) {
        int var2 = 808504136;
        var2 = Integer.rotateLeft(var2 * 957133367, 14) ^ -917651515;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -106255007;
        if ((var3 ^ var2) != -106255007) {
            int var10000 = (-912628183 ^ var2) + -1618019402;
        }

        return var0.method_7611(var1);
    }

    private static float id_9168(Cls_366 var0) {
        int var1 = 2093169688;
        var1 = Integer.rotateLeft(var1 * -438136609, 24) ^ -340744947;
        int var2 = var1 ^ -745819976;
        if ((var2 ^ var1) != -745819976) {
            int var10000 = (-1354199904 ^ var1) + 123705299;
        }

        return var0.id_1840();
    }
}
