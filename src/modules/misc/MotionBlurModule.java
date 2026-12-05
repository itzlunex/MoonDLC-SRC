package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Motion Blur", category = ModuleCategory.id_2775, desc = "Smooth natural depth-reprojected motion blur")
public class MotionBlurModule extends ModuleBase {
    private static MotionBlurModule id_5292;
    private final Cls_366 id_5293 = new Cls_366(this, "Strength")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-320444588 ^ -539678681, 18)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-14616572 ^ -14484476, 13)))
        .id_0156(Float.intBitsToFloat(1633679254 ^ 1553152859))
        .id_0157(1.0F);
    private final Cls_214 id_5294 = new Cls_214(this, "Render".concat(" in F5")).id_0305(true);
    private final Cls_214 id_5295 = new Cls_214(this, "Refresh ".concat("Rate Scaling")).id_0305(true);
    private final Cls_214 id_4767 = new Cls_214(this, "Depth Blur").id_0305(true);
    private final Cls_575 id_3332 = new Cls_575(this, "Algorithm");
    private final Cls_743 id_5296 = new Cls_743(this.id_3332, "Centered");
    private final Cls_743 id_5297 = new Cls_743(this.id_3332, "Backwards");
    private final Cls_366 id_2789 = new Cls_366(this, "Max Samples")
        .id_0154(Float.intBitsToFloat(2020135066 ^ 954781850))
        .id_0155(Float.intBitsToFloat(1453003908 - 333124740))
        .id_0156(Float.intBitsToFloat(1538274633 ^ 456144201))
        .id_0157(Float.intBitsToFloat(-882761509 ^ -1990057765));
    private static final int id_5298 = 614538058;
    private static final int id_1633 = 2086065115;
    private static final int id_0933 = 798173465;
    private static final int id_5299 = 1002063632;
    private static final int kip6kpt87w = 617644912;
    private static final int kpnqhl7szd4cv = 317079299;

    public MotionBlurModule() {
        id_5292 = this;
        this.id_1612(false);
    }



    @Override
    public void nc() {
        int var1 = 46945718;
        var1 = Integer.rotateLeft(var1 * -872013835, 13) ^ -1922405351;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ -2072112572;
        if ((var2 ^ var1) != -2072112572) {
            int var10000 = (-2035136526 ^ var1) - -1491132552;
        }

        Cls_535.id_5300().id_5301();
    }

    public Cls_214 id_5302() {
        return this.id_5294;
    }

    public Cls_366 id_0311() {
        int var1 = -1840625030;
        var1 = Integer.rotateLeft(var1 * -181397857, 26) ^ -1362501654;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1298204438;
        if ((var2 ^ var1) != 1298204438) {
            int var10000 = (-550810260 ^ var1) - 1749448781;
        }

        return this.id_2789;
    }

    private static CallSite m3l205egtn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ kip6kpt87w ^ var1.hashCode() ^ var5 + kpnqhl7szd4cv + var8 * 360784373) + kip6kpt87w) ^ kpnqhl7szd4cv
                );
            }

            String[] var9 = au2p993xxsvayu(new String(var7));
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

    public static MotionBlurModule id_5303() {
        int var0 = Cls_835.id_5304(469492575);
        int var1 = var0 ^ -1351473016;
        if ((var1 ^ var0) != -1351473016) {
            int var10000 = (Integer.rotateRight(-1266037801 ^ var0, 9) - -519221692) * -1266037801;
        }

        return id_5292;
    }

    public Cls_366 id_5305() {
        int var1 = 1581465553;
        var1 = Integer.rotateLeft(var1 * -1440611941, 17) ^ -956405385;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1519343474;
        if ((var2 ^ var1) != -1519343474) {
            int var10000 = (-80504993 ^ var1) + 1057091479;
        }

        return this.id_5293;
    }

    public Cls_214 id_5306() {
        int var1 = -1047656070;
        var1 = Integer.rotateLeft(var1 * -488377803, 19) ^ -299779214;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1026157550;
        if ((var2 ^ var1) != 1026157550) {
            int var10000 = (-56106348 ^ var1) + -916647244;
        }

        return this.id_5295;
    }

    public Cls_214 id_5307() {
        int var1 = 61064069;
        var1 = Integer.rotateLeft(var1 * 1528120145, 6) ^ 192754397;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -1125122392;
        if ((var2 ^ var1) != -1125122392) {
            int var10000 = (-1085522643 ^ var1) + 1170166010;
        }

        return this.id_4767;
    }

    private static CallSite id_5308(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1012185114;
            var15 = Integer.rotateLeft(var15 * 203944675, 25) ^ -2071844147;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 19);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 187168519;
            if ((var16 ^ var15) != 187168519) {
                int var10000 = (930303773 ^ var15) - -257212809;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0933 ^ var1.hashCode() ^ var5 + id_5299 + var8 * 832336741) + id_0933) ^ id_5299);
            }

            String[] var9 = id_2286(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public Cls_575 id_5309() {
        int var1 = -1353525114;
        var1 = Integer.rotateLeft(var1 * 1928147677, 25) ^ -239610303;
        int var2 = var1 ^ 1920015509;
        if ((var2 ^ var1) != 1920015509) {
            int var10000 = (-584858605 ^ var1) - 1246646580;
        }

        return this.id_3332;
    }

    public boolean id_5310() {
        try {
            int var1 = -1447476382;
            var1 = Integer.rotateLeft(var1 * -990654865, 12) ^ 439223370;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1292856736;
            if ((var2 ^ var1) != -1292856736) {
                int var10000 = (457822466 ^ var1) + -223096575;
            }

            if ((251 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_5296.id_5311(id_5312(this.id_3332));
        }
    }

    private static String id_5313(String var0, int var1, int var2, int var3) {
        int var6 = Cls_835.id_5304(1089263945);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 26);
        var6 = var1 ^ var6;
        int var7 = var6 ^ -1676079805;
        if ((var7 ^ var6) != -1676079805) {
            int var10000 = Integer.rotateRight(-587869174 ^ var6, 14) + -970830735;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1392638691 ^ var2 ^ var5 * -315077117 ^ id_5298, 19) ^ id_1633);
        }

        return new String(var4);
    }

    private static String[] id_2286(String var0) {
        int var5 = 1995216723;
        var5 = Integer.rotateLeft(var5 * 52618089, 13) ^ -839155705;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 335934614;
        if ((var6 ^ var5) != 335934614) {
            int var10000 = (1659462597 ^ var5) + -1306816449;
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

    public int id_5314() {
        int var1 = Cls_835.id_5304(731674191);
        int var2 = var1 ^ 1959210657;
        if ((var2 ^ var1) != 1959210657) {
            int var10000 = Integer.rotateRight(1599822062 ^ var1, 14) - -1871879155;
        }

        return this.id_5310() ? 1 : 0;
    }

    private static Cls_743 id_5312(Cls_575 var0) {
        int var1 = 1054803296;
        var1 = Integer.rotateLeft(var1 * 1505356607, 9) ^ -616194099;
        int var2 = var1 ^ 7830518;
        if ((var2 ^ var1) != 7830518) {
            int var10000 = (1051229846 ^ var1) - 658058144;
        }

        return var0.id_0343();
    }

    private static String[] au2p993xxsvayu(String var0) {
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
