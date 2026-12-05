package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_017 extends Cls_575 {
    private static final int Cls_667 = 1841229735;
    private static final int id_0476 = -457290493;
    private static final int id_0477 = 209076010;
    private static final int id_0478 = -322725466;
    private static final int fm2icshgf0zl = -757539959;
    private static final int uh23fp8p = -393633908;

    public Cls_017(AuraModule var1, Cls_570 var2, String var3) {
        super(var2, var3);
    }



    @Override
    public void id_0470(JsonElement var1) {
        int var3 = -1001784566;
        var3 = Integer.rotateLeft(var3 * 2063571117, 6) ^ 921606393;
        int var4 = var3 ^ 1107057609;
        if ((var4 ^ var3) != 1107057609) {
            int var10000 = (-2051694397 ^ var3) + 515723236;
        }

        if (var1 != null && var1.isJsonPrimitive()) {
            String var2 = id_0479(var1);
            if (id_0480("Balanced", var2) || "Balant".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive(
                        id_0481(
                            "\ue521⁈沼ꯢ혮ᵮ塍",
                            Integer.reverse(630797608) ^ -1809125811,
                            id_0482(-1095076835 ^ -242805184, 3),
                            Integer.rotateLeft(2129791149 ^ -876602233, 15)
                        )
                    )
                );
                return;
            }

            if ("Legit".equalsIgnoreCase(var2)) {
                super.id_0470(
                    new JsonPrimitive(id_0483("瀉땯曆㻟䌊衈", Integer.reverse(2014656045) ^ 1065485123, id_0484(1005611062 ^ 1774446832, 26), -1542393718 ^ -1375360493))
                );
                return;
            }
        }

        super.id_0470(var1);
    }

    private static String[] id_0485(String var0) {
        int var1 = 768618180;
        var1 = Integer.rotateLeft(var1 * -1282450585, 15) ^ 741403682;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1773450947;
        if ((var2 ^ var1) != 1773450947) {
            int var10000 = (1147443207 ^ var1) + -583533663;
        }

        return var0.split("\u0004\u001f", -1);
    }

    private static String[] y82jxd95604h(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite zta8xgqka5rrvj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ fm2icshgf0zl ^ var1.hashCode()) + var5 + uh23fp8p + var8 ^ fm2icshgf0zl, 26) + uh23fp8p
                );
            }

            String[] var9 = y82jxd95604h(new String(var7));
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

    private static String id_0486(String var0, int var1, int var2, int var3) {
        int var4 = 2123169290;
        var4 = Integer.rotateLeft(var4 * 1263795451, 16) ^ 1626741606;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 24);
        int var5 = var4 ^ 926159128;
        if ((var5 ^ var4) != 926159128) {
            int var10000 = (1236856594 ^ var4) + 2136125748;
        }

        return id_0481(var0, var1, var2, var3);
    }

    private static CallSite id_0487(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -657655559;
            var15 = Integer.rotateLeft(var15 * 375432545, 11) ^ -907409768;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ -409729099;
            if ((var16 ^ var15) != -409729099) {
                int var10000 = (1062797132 ^ var15) - -647192604;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0477 ^ var1.hashCode() ^ var5 + id_0478 + var8 * 2061390135) + id_0477) ^ id_0478);
            }

            String[] var9 = id_0485(new String(var7));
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

    private static boolean id_0480(String var0, String var1) {
        int var2 = -1656076396;
        var2 = Integer.rotateLeft(var2 * -827613843, 9) ^ -1654460375;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -577681551;
        if ((var3 ^ var2) != -577681551) {
            int var10000 = (1088094437 ^ var2) - 1607589377;
        }

        return var0.equalsIgnoreCase(var1);
    }

    private static String id_0479(JsonElement var0) {
        int var1 = -230806382;
        var1 = Integer.rotateLeft(var1 * -2019099945, 20) ^ 1670832896;
        int var2 = var1 ^ -1246321756;
        if ((var2 ^ var1) != -1246321756) {
            int var10000 = (1200131894 ^ var1) + -826113310;
        }

        return var0.getAsString();
    }

    private static int id_0482(int var0, int var1) {
        int var2 = 1841254283;
        var2 = Integer.rotateLeft(var2 * -485020893, 16) ^ -1661048062;
        var2 = Integer.rotateRight(var0 ^ var2, 13);
        int var3 = var2 ^ 1562166473;
        if ((var3 ^ var2) != 1562166473) {
            int var10000 = (816024386 ^ var2) - 237188577;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_0481(String var0, int var1, int var2, int var3) {
        int var6 = -1568882157;
        var6 = Integer.rotateLeft(var6 * -751496963, 11) ^ -489117654;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 12);
        var6 = var3 ^ var6;
        int var7 = var6 ^ 412170387;
        if ((var7 ^ var6) != 412170387) {
            int var10000 = (-1158808960 ^ var6) + 220963995;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1011749785 ^ var2 - var5) + id_0476, 17) ^ Cls_667 + var5 * 138525497);
        }

        return new String(var4);
    }

    private static int id_0484(int var0, int var1) {
        int var2 = id_0488.id_0489(1566106397);
        var2 = Integer.rotateLeft(var0 ^ var2, 19);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -321750785;
        if ((var3 ^ var2) != -321750785) {
            int var10000 = Integer.rotateRight(-1316316190 ^ var2, 9) + -2077851751;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String id_0483(String var0, int var1, int var2, int var3) {
        int var4 = 1744319108;
        var4 = Integer.rotateLeft(var4 * 1582669381, 22) ^ -1775671458;
        var4 = Integer.rotateRight(var2 ^ var4, 18);
        int var5 = var4 ^ 588365841;
        if ((var5 ^ var4) != 588365841) {
            int var10000 = (1156182677 ^ var4) + 1149564074;
        }

        return id_0481(var0, var1, var2, var3);
    }
}
