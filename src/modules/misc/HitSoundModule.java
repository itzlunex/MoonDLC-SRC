package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1657;

@ModuleInfo(name = "Hit Sound", category = ModuleCategory.id_2775, desc = "Plays a sound when you hit an entity")
public class HitSoundModule extends ModuleBase {
    private final Cls_575 Cls_072 = new Cls_575(this, "Sound");
    private final Cls_743 id_0439 = new Cls_743(this.Cls_072, "Sword");
    private final Cls_743 id_0440 = new Cls_743(this.Cls_072, "Sound");
    private final Cls_743 id_0441 = new Cls_743(this.Cls_072, "Bubble");
    private final Cls_743 id_0442 = new Cls_743(this.Cls_072, "Metallic");
    private final Cls_743 id_0443 = new Cls_743(this.Cls_072, "Bell");
    private final Cls_743 id_0444 = new Cls_743(this.Cls_072, "Hit4");
    private final Cls_366 id_0445 = new Cls_366(this, "Volume")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1818278922 ^ -1853291530, 5)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-539231576 ^ -1652819288));
    private final Cls_214 id_0446 = new Cls_214(this, "Players").id_0305(true);
    private final Cls_214 id_0447 = new Cls_214(this, "Mobs").id_0305(true);
    private final Cls_214 id_0448 = new Cls_214(this, "Animals").id_0305(false);
    private final Cls_255<Cls_048> ProtectModule = this::id_0449;
    private static final int id_0450 = 191208260;
    private static final int id_0451 = -1710216978;
    private static final int Cls_760 = -205437319;
    private static final int id_0452 = 186348523;
    private static final int w6hfnlkw8 = 1279114613;
    private static final int s8a6nbtzd14 = 1163224211;



    private void id_0449(Cls_048 var1) {
        int var4 = -2004652748;
        var4 = Integer.rotateLeft(var4 * -1301932633, 10) ^ -245086297;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 23);
        int var5 = var4 ^ -161186698;
        if ((var5 ^ var4) != -161186698) {
            int var10000 = (2129072450 ^ var4) + -1142917744;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        class_1297 var2 = var1.id_0453();
        if (var2 != null && var2 instanceof class_1309) {
            if (!(var2 instanceof class_1657) || this.id_0446.id_0179()) {
                if (!(var2 instanceof class_1569) || this.id_0447.id_0179()) {
                    if (!(var2 instanceof class_1429) || this.id_0448.id_0179()) {
                        String var3;
                        if (this.id_0439.id_0328()) {
                            var3 = "sword.wav";
                        } else if (this.id_0440.id_0328()) {
                            var3 = "sound.wav";
                        } else if (this.id_0441.id_0328()) {
                            var3 = "bubble.wav";
                        } else if (this.id_0442.id_0328()) {
                            var3 = "metallic.wav";
                        } else if (this.id_0443.id_0328()) {
                            var3 = "bell.wav";
                        } else if (this.id_0444.id_0328()) {
                            var3 = "hit4.wav";
                        } else {
                            var3 = "sword.wav";
                        }

                        Cls_540.id_0454(var3, (int)this.id_0445.id_0175());
                    }
                }
            }
        }
    }

    private static String[] zynufpsbdvx(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    private static CallSite id_0455(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -620521184;
            var15 = Integer.rotateLeft(var15 * -580626353, 14) ^ -1541391563;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            var15 = Integer.rotateRight(var4 ^ var15, 12);
            int var16 = var15 ^ 1755307936;
            if ((var16 ^ var15) != 1755307936) {
                int var10000 = (-1281603968 ^ var15) + -337594316;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_760 ^ var1.hashCode()) + var5 + id_0452 + var8 ^ Cls_760, 28) + id_0452);
            }

            String[] var9 = id_0456(new String(var7));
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

    private static CallSite tgp6xoy3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ w6hfnlkw8 ^ var1.hashCode() ^ var5 + s8a6nbtzd14 ^ var8 * -961110559 ^ w6hfnlkw8, 11) ^ s8a6nbtzd14
                );
            }

            String[] var9 = zynufpsbdvx(new String(var7));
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

    private static String id_0457(String var0, int var1, int var2, int var3) {
        int var6 = -1817677119;
        var6 = Integer.rotateLeft(var6 * 358293845, 6) ^ 439459828;
        var6 = var1 ^ var6;
        var6 = Integer.rotateRight(var3 ^ var6, 14);
        int var7 = var6 ^ 1800725619;
        if ((var7 ^ var6) != 1800725619) {
            int var10000 = (-117664078 ^ var6) - -283285960;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2096599780) + id_0450 ^ Integer.reverse(var2 + var5 * 91869487), 9) - id_0451);
        }

        return new String(var4);
    }

    private static String[] id_0456(String var0) {
        int var5 = 1387716255;
        var5 = Integer.rotateLeft(var5 * 1299195673, 17) ^ -697675805;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 28);
        int var6 = var5 ^ 1920017003;
        if ((var6 ^ var5) != 1920017003) {
            int var10000 = (549977332 ^ var5) + 695210457;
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
}
