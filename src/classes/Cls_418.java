package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_418 {
    public final String id_7150;
    public final Color id_2650;
    public final Color id_7151;
    public final Color id_7152;
    public final float id_7153;
    public final float id_7154;
    public final float id_7155;
    public final float id_7156;
    public final float id_7157;
    public final float id_0114;
    public final float id_7158;
    public final boolean id_7159;
    public final float Cls_664;
    private static final int pn90we4mkqc = 265784038;
    private static final int lv8vutlg8b4i = -1657692779;

    public Cls_418(
        String blendMode,
        Color primaryOverride,
        Color secondaryOverride,
        Color tintOverride,
        float distortionMultiplier,
        float brightnessMultiplier,
        float blurMultiplier,
        float edgeRadiusMultiplier,
        float gradientSpeedMultiplier,
        float fresnelPowerMultiplier,
        float fresnelHighlightMultiplier,
        boolean forceDualPass,
        float tintBoost
    ) {
        this.id_7150 = blendMode;
        this.id_2650 = primaryOverride;
        this.id_7151 = secondaryOverride;
        this.id_7152 = tintOverride;
        this.id_7153 = distortionMultiplier;
        this.id_7154 = brightnessMultiplier;
        this.id_7155 = blurMultiplier;
        this.id_7156 = edgeRadiusMultiplier;
        this.id_7157 = gradientSpeedMultiplier;
        this.id_0114 = fresnelPowerMultiplier;
        this.id_7158 = fresnelHighlightMultiplier;
        this.id_7159 = forceDualPass;
        this.Cls_664 = tintBoost;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = -112017890;
        var2 = Integer.rotateLeft(var2 * -1276402731, 4) ^ -1047006226;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 27);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ -526569172;
        if ((var3 ^ var2) != -526569172) {
            int var10000 = (433033010 ^ var2) - 1291497535;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_418 that)) return false;
        return java.util.Objects.equals(this.id_7150, that.id_7150) && java.util.Objects.equals(this.id_2650, that.id_2650) && java.util.Objects.equals(this.id_7151, that.id_7151) && java.util.Objects.equals(this.id_7152, that.id_7152) && java.util.Objects.equals(this.id_7153, that.id_7153) && java.util.Objects.equals(this.id_7154, that.id_7154) && java.util.Objects.equals(this.id_7155, that.id_7155) && java.util.Objects.equals(this.id_7156, that.id_7156) && java.util.Objects.equals(this.id_7157, that.id_7157) && java.util.Objects.equals(this.id_0114, that.id_0114) && java.util.Objects.equals(this.id_7158, that.id_7158) && java.util.Objects.equals(this.id_7159, that.id_7159) && java.util.Objects.equals(this.Cls_664, that.Cls_664);
    }

    @Override
    public final String toString() {
        int var1 = id_7160.id_7161(538188940);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 1463425877;
        if ((var2 ^ var1) != 1463425877) {
            int var10000 = (Integer.rotateLeft(1999505369 ^ var1, 17) + 1928368770) * 1999505369;
            var10000 = (int)(-5360222659091829937L ^ var1 ^ -5856787166935857432L);
        }

        return "Cls_418[" + "id_7150=" + this.id_7150 + ", " + "id_2650=" + this.id_2650 + ", " + "id_7151=" + this.id_7151 + ", " + "id_7152=" + this.id_7152 + ", " + "id_7153=" + this.id_7153 + ", " + "id_7154=" + this.id_7154 + ", " + "id_7155=" + this.id_7155 + ", " + "id_7156=" + this.id_7156 + ", " + "id_7157=" + this.id_7157 + ", " + "id_0114=" + this.id_0114 + ", " + "id_7158=" + this.id_7158 + ", " + "id_7159=" + this.id_7159 + ", " + "Cls_664=" + this.Cls_664 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1338288416;
        var1 = Integer.rotateLeft(var1 * -5966747, 15) ^ -1412770899;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -473950118;
        if ((var2 ^ var1) != -473950118) {
            int var10000 = (1408978618 ^ var1) - -2071588151;
        }

        return java.util.Objects.hash(this.id_7150, this.id_2650, this.id_7151, this.id_7152, this.id_7153, this.id_7154, this.id_7155, this.id_7156, this.id_7157, this.id_0114, this.id_7158, this.id_7159, this.Cls_664);
    }

    public String blendMode() {
        int var1 = id_7160.id_7161(601552524);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 1624906448;
        if ((var2 ^ var1) != 1624906448) {
            int var10000 = (Integer.rotateLeft(1124133980 ^ var1, 11) - 561659487) * 1124133981;
        }

        return this.id_7150;
    }

    public float blurMultiplier() {
        int var1 = -1058365809;
        var1 = Integer.rotateLeft(var1 * 1183889691, 15) ^ 351287621;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1338132891;
        if ((var2 ^ var1) != 1338132891) {
            int var10000 = (-1893148908 ^ var1) - -1328288058;
        }

        return this.id_7155;
    }

    public float fresnelPowerMultiplier() {
        int var1 = 1673743778;
        var1 = Integer.rotateLeft(var1 * 140251037, 22) ^ -30169022;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -1576511033;
        if ((var2 ^ var1) != -1576511033) {
            int var10000 = (-1043655579 ^ var1) - 2089024271;
        }

        return this.id_0114;
    }

    public float edgeRadiusMultiplier() {
        int var1 = 1730446250;
        var1 = Integer.rotateLeft(var1 * -1020990403, 6) ^ 788502663;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -48258604;
        if ((var2 ^ var1) != -48258604) {
            int var10000 = (-1707400578 ^ var1) - -354104523;
        }

        return this.id_7156;
    }

    public float fresnelHighlightMultiplier() {
        int var1 = 1023847896;
        var1 = Integer.rotateLeft(var1 * 1152178733, 3) ^ 1161159221;
        int var2 = var1 ^ 98757943;
        if ((var2 ^ var1) != 98757943) {
            int var10000 = (954482927 ^ var1) + 699842826;
        }

        return this.id_7158;
    }

    public float brightnessMultiplier() {
        int var1 = id_7160.id_7161(1680844149);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 513932078;
        if ((var2 ^ var1) != 513932078) {
            int var10000 = (Integer.rotateRight(2056150619 ^ var1, 18) + -610595776) * 2056150619;
        }

        return this.id_7154;
    }

    public float distortionMultiplier() {
        int var1 = -1966710295;
        var1 = Integer.rotateLeft(var1 * -1934500103, 23) ^ -1369686979;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 2002618862;
        if ((var2 ^ var1) != 2002618862) {
            int var10000 = (-40114169 ^ var1) - -581155244;
        }

        return this.id_7153;
    }

    public float gradientSpeedMultiplier() {
        int var1 = 1207290924;
        var1 = Integer.rotateLeft(var1 * 584975835, 11) ^ 1580789488;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ -142580851;
        if ((var2 ^ var1) != -142580851) {
            int var10000 = (-1334464607 ^ var1) + 640979661;
        }

        return this.id_7157;
    }

    public float tintBoost() {
        int var1 = 2093932991;
        var1 = Integer.rotateLeft(var1 * -1853070909, 27) ^ -1234046590;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1940516830;
        if ((var2 ^ var1) != -1940516830) {
            int var10000 = (-258412131 ^ var1) + -757468136;
        }

        return this.Cls_664;
    }

    public Color tintOverride() {
        int var1 = 1087252680;
        var1 = Integer.rotateLeft(var1 * 1744763905, 7) ^ 1825763092;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2124845417;
        if ((var2 ^ var1) != 2124845417) {
            int var10000 = (1047050657 ^ var1) + 1842605337;
        }

        return this.id_7152;
    }

    private static CallSite wic0yevfr6z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ pn90we4mkqc ^ var1.hashCode() ^ var5 + lv8vutlg8b4i + var8 * -1982796627) + pn90we4mkqc)
                        ^ lv8vutlg8b4i
                );
            }

            String[] var9 = cgjrtme9(new String(var7));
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

    public Color secondaryOverride() {
        int var1 = -1631665542;
        var1 = Integer.rotateLeft(var1 * 801351557, 18) ^ -1024374522;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 9785998;
        if ((var2 ^ var1) != 9785998) {
            int var10000 = (-1641312012 ^ var1) + -2016626193;
        }

        return this.id_7151;
    }

    public Color primaryOverride() {
        int var1 = id_7160.id_7161(913479359);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ 569360445;
        if ((var2 ^ var1) != 569360445) {
            int var10000 = Integer.rotateRight(396187266 ^ var1, 5) + -529852167;
        }

        return this.id_2650;
    }

    public boolean forceDualPass() {
        int var1 = 1073277719;
        var1 = Integer.rotateLeft(var1 * 1962034937, 8) ^ 1867448180;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 462395734;
        if ((var2 ^ var1) != 462395734) {
            int var10000 = (611807809 ^ var1) + -2001492795;
        }

        return this.id_7159;
    }

    private static String[] cgjrtme9(String var0) {
        return var0.split("\b\u0015", -1);
    }
}
