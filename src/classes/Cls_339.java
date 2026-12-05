package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Comparator;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import us.movy.moondlc.Moondlc;

public class Cls_339 implements Cls_412 {
    private boolean id_6056 = false;
    private boolean id_6057 = false;
    private boolean id_6058 = false;
    private boolean id_6059 = false;
    private boolean id_6060 = false;
    private boolean Cls_713 = false;
    private boolean id_6061 = false;
    private float id_6062 = Float.intBitsToFloat(-127991224 ^ 1205797448);
    private Comparator<class_1297> id_6063 = (a, b) -> 0;
    private static final int id_0323 = 1239285130;
    private static final int id_6066 = -2015584862;
    private static final int e54czqokij = 1318638449;
    private static final int hwzvevg3448ea = -509663524;



    public boolean id_4588(class_1297 var1) {
        try {
            int var6 = 1477230484;
            var6 = Integer.rotateLeft(var6 * -137398291, 25) ^ 800332877;
            var6 = System.identityHashCode(this) ^ var6;
            int var7 = var6 ^ 734396930;
            if ((var7 ^ var6) != 734396930) {
                int var10000 = (1942666646 ^ var6) - -468302701;
            }

            if ((463 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!id_0617()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 == null || mc.field_1687 == null || var1 == null) {
            return false;
        }

        if (var1 instanceof class_1309 && var1 != mc.field_1724) {
            if (var1 instanceof class_1309 var2 && id_6067(var2)) {
                return false;
            } else {
                if (!this.id_6068(var1)) {
                    return false;
                }

                if (var1 instanceof class_1531) {
                    return this.id_6061;
                }

                if (!this.id_6059 && var1.method_5767()) {
                    return false;
                }

                if (var1 instanceof class_1657 var3) {
                    boolean var4 = id_6069(id_6070(id_4713()), id_6071(var3).getString());
                    if (!this.Cls_713 && var4) {
                        return false;
                    } else {
                        boolean var5 = this.id_3026(var3);
                        if (!this.id_6056 && !this.id_6060) {
                            return false;
                        } else if (this.id_6056 && this.id_6060) {
                            return true;
                        } else {
                            return this.id_6060 ? var5 : !var5;
                        }
                    }
                } else if (var1 instanceof class_1429) {
                    return this.id_6057;
                } else {
                    return var1 instanceof class_1308 ? this.id_6058 : false;
                }
            }
        } else {
            return false;
        }
    }

    public boolean id_6072() {
        int var1 = 575187407;
        var1 = Integer.rotateLeft(var1 * 590801187, 18) ^ -332744232;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1266703206;
        if ((var2 ^ var1) != -1266703206) {
            int var10000 = (-1774777003 ^ var1) - -701079988;
        }

        return this.id_6056;
    }

    public boolean id_6073() {
        int var1 = id_4971.id_5522(-663916847);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -547386551;
        if ((var2 ^ var1) != -547386551) {
            int var10000 = (Integer.rotateLeft(120776088 ^ var1, 3) + -477664093) * 120776089;
        }

        return this.id_6058;
    }

    public boolean id_4303() {
        return this.id_6059;
    }

    public boolean id_6074() {
        int var1 = 211214155;
        var1 = Integer.rotateLeft(var1 * 2070639983, 28) ^ -1066992705;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1026236462;
        if ((var2 ^ var1) != 1026236462) {
            int var10000 = (834535269 ^ var1) - -1701171870;
        }

        return this.id_6060;
    }

    public boolean id_6075() {
        int var1 = 346007421;
        var1 = Integer.rotateLeft(var1 * 1105310361, 22) ^ -1963214705;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 2061686448;
        if ((var2 ^ var1) != 2061686448) {
            int var10000 = (1853714893 ^ var1) + 1031628485;
        }

        return this.Cls_713;
    }

    public boolean id_6076() {
        int var1 = 929289710;
        var1 = Integer.rotateLeft(var1 * 1362939447, 22) ^ 1399715003;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -359366733;
        if ((var2 ^ var1) != -359366733) {
            int var10000 = (-570971555 ^ var1) - -929790185;
        }

        return this.id_6061;
    }

    public float id_6077() {
        int var1 = -1624175293;
        var1 = Integer.rotateLeft(var1 * -2005663151, 4) ^ 76177098;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 12331580;
        if ((var2 ^ var1) != 12331580) {
            int var10000 = (-1618139265 ^ var1) - 2005779394;
        }

        return this.id_6062;
    }

    private boolean id_3026(class_1657 var1) {
        int var4 = id_4971.id_5522(753799525);
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -1991680426;
        if ((var5 ^ var4) != -1991680426) {
            int var10000 = (Integer.rotateRight(-1515761869 ^ var4, 7) + 329266792) * -1515761869;
        }

        for (class_1799 var3 : var1.method_56674()) {
            if (var3 != null && !id_6078(var3)) {
                return false;
            }
        }

        return true;
    }

    public boolean id_6079() {
        int var1 = -643586447;
        var1 = Integer.rotateLeft(var1 * -87410863, 9) ^ -1900007038;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -236278579;
        if ((var2 ^ var1) != -236278579) {
            int var10000 = (675875516 ^ var1) - -2126246892;
        }

        return this.id_6057;
    }

    private static CallSite id_6080(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1345975029;
            var15 = Integer.rotateLeft(var15 * -1780636427, 19) ^ 168432440;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 26);
            int var16 = var15 ^ -1007913494;
            if ((var16 ^ var15) != -1007913494) {
                int var10000 = (-1814722785 ^ var15) + -1972122199;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0323 ^ var1.hashCode()) + var5 + id_6066 + var8 ^ id_0323, 13) + id_6066);
            }

            String[] var9 = id_6081(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public boolean id_6068(class_1297 var1) {
        try {
            int var2 = -860614224;
            var2 = Integer.rotateLeft(var2 * 1992444489, 20) ^ -2079943981;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ 1094026497;
            if ((var3 ^ var2) != 1094026497) {
                int var10000 = (-1920887631 ^ var2) + 1473838645;
            }

            if ((243 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return this.id_6077() <= 0.0F ? true : var1.method_5739(mc.field_1724) <= this.id_6077();
    }

    private static boolean id_0617() {
        int var0 = id_4971.id_5522(-1450504316);
        int var1 = var0 ^ 64736835;
        if ((var1 ^ var0) != 64736835) {
            int var10000 = Integer.rotateRight(-1437548089 ^ var0, 8) - -1541073324;
        }

        return Cls_834.id_0021();
    }

    private static Cls_769 id_6070(Moondlc var0) {
        int var1 = id_4971.id_5522(1892287770);
        int var2 = var1 ^ -160160556;
        if ((var2 ^ var1) != -160160556) {
            int var10000 = Integer.rotateRight(-2034359858 ^ var1, 3) - 1432598317;
        }

        return var0.getFriendManager();
    }

    private static String[] g621gjhe3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_2561 id_6071(class_1657 var0) {
        int var1 = id_4971.id_5522(-1897755427);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 470626268;
        if ((var2 ^ var1) != 470626268) {
            int var10000 = Integer.rotateLeft(-1829788927 ^ var1, 5) + -815637414;
            var10000 = (int)(5790799247885790031L ^ var1 ^ -1799043902675022485L);
        }

        return var0.method_5477();
    }

    public Comparator id_5013() {
        return this.id_6063;
    }

    private static String[] id_6081(String var0) {
        int var5 = -1458721331;
        var5 = Integer.rotateLeft(var5 * 682129989, 11) ^ 596996205;
        int var6 = var5 ^ -1125879419;
        if ((var6 ^ var5) != -1125879419) {
            int var10000 = (367647816 ^ var5) - 266316180;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6069(Cls_769 var0, String var1) {
        int var2 = id_4971.id_5522(-1592107967);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 734044662;
        if ((var3 ^ var2) != 734044662) {
            int var10000 = (Integer.rotateRight(-1965359689 ^ var2, 4) - -723363740) * -1965359689;
        }

        return var0.id_0177(var1);
    }

    private static boolean id_6078(class_1799 var0) {
        int var1 = -2066565426;
        var1 = Integer.rotateLeft(var1 * 612806101, 26) ^ -760518860;
        int var2 = var1 ^ -1100255010;
        if ((var2 ^ var1) != -1100255010) {
            int var10000 = (985253392 ^ var1) + -323282964;
        }

        return var0.method_7960();
    }

    private static CallSite yqytqbb4azb2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ e54czqokij ^ var1.hashCode()) + var5 + hwzvevg3448ea + var8 ^ e54czqokij, 22) + hwzvevg3448ea
                );
            }

            String[] var9 = g621gjhe3(new String(var7));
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

    private static Moondlc id_4713() {
        int var0 = -2062723458;
        var0 = Integer.rotateLeft(var0 * -854405527, 12) ^ -919301001;
        int var1 = var0 ^ 487901886;
        if ((var1 ^ var0) != 487901886) {
            int var10000 = (-1743151936 ^ var0) + -188114242;
        }

        return Moondlc.getInstance();
    }

    private static boolean id_6067(class_1309 var0) {
        int var1 = 1070751267;
        var1 = Integer.rotateLeft(var1 * 733272119, 15) ^ 294470107;
        int var2 = var1 ^ 134112379;
        if ((var2 ^ var1) != 134112379) {
            int var10000 = (942422616 ^ var1) + 1894873095;
        }

        return var0.method_29504();
    }
}
