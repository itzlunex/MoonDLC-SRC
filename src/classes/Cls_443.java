package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_443 extends Cls_414 {
    private final Cls_214 id_6521;
    private static final int id_7474 = -93262360;
    private static final int id_7475 = 1869220882;
    private static final int oy465lw3ryfwf = 821887165;
    private static final int cbf7nb50wpon = -1775788821;

    public Cls_443(Cls_214 var1, Cls_015 var2) {
        super(var1.getName(), var1.id_0179(), var2::visible);
        this.id_6521 = var1;
    }



    @Override
    public boolean id_6175() {
        int var1 = 293248831;
        var1 = Integer.rotateLeft(var1 * -1498213255, 17) ^ -1134810892;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -200859845;
        if ((var2 ^ var1) != -200859845) {
            int var10000 = (-444760060 ^ var1) - -1911535378;
        }

        return this.id_6521.id_0179();
    }

    private static CallSite n7eclrsg2oh54o(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ oy465lw3ryfwf ^ var1.hashCode() ^ var5 + cbf7nb50wpon + var8 * -997946279) + oy465lw3ryfwf)
                        ^ cbf7nb50wpon
                );
            }

            String[] var9 = ts75csupzawhd(new String(var7));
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

    private static String[] ts75csupzawhd(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_7058(boolean var1) {
        int var2 = 1252801636;
        var2 = Integer.rotateLeft(var2 * 1160818149, 11) ^ -553084679;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 1410931298;
        if ((var3 ^ var2) != 1410931298) {
            int var10000 = (515188230 ^ var2) + 1153851532;
        }

        id_7476(this.id_6521, (boolean)var1);
        super.id_7058((boolean)var1);
    }

    private static CallSite id_2995(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1885304169;
            var15 = Integer.rotateLeft(var15 * -106848977, 7) ^ 1251876458;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 10);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -2091632980;
            if ((var16 ^ var15) != -2091632980) {
                int var10000 = (-217365563 ^ var15) - -1326660381;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_7474 ^ var1.hashCode()) + var5 + id_7475 + var8 ^ id_7474, 28) + id_7475);
            }

            String[] var9 = id_1276(new String(var7));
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

    private static void id_7476(Cls_214 var0, boolean var1) {
        int var2 = 692979980;
        var2 = Integer.rotateLeft(var2 * -758220251, 6) ^ -972401837;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 18);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 1967949644;
        if ((var3 ^ var2) != 1967949644) {
            int var10000 = (1543671360 ^ var2) + 588883845;
        }

        var0.id_4415((boolean)var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
        int var2 = -152340273;
        var2 = Integer.rotateLeft(var2 * -1084073927, 9) ^ -1406232193;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 5);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 23);
        int var3 = var2 ^ 759789637;
        if ((var3 ^ var2) != 759789637) {
            int var10000 = (-610140022 ^ var2) + -334046757;
        }
    }

    @Override
    public void id_1218(JsonObject var1) {
        int var2 = Cls_031.id_0900(541445788);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 125381327;
        if ((var3 ^ var2) != 125381327) {
            int var10000 = (Integer.rotateRight(658302035 ^ var2, 7) + -994228920) * 658302035;
        }
    }

    @Override
    public void id_1574() {
        int var1 = Cls_031.id_0900(369841327);
        int var2 = var1 ^ 481940162;
        if ((var2 ^ var1) != 481940162) {
            int var10000 = Integer.rotateLeft(179471981 ^ var1, 4) - 1341908590;
            var10000 = (int)(-4035180941393204401L ^ var1 ^ -5922089361532764719L);
        }

        this.id_7058(!this.id_6175());
    }

    private static String[] id_1276(String var0) {
        int var1 = Cls_031.id_0900(-1016648300);
        int var2 = var1 ^ 411567852;
        if ((var2 ^ var1) != 411567852) {
            int var10000 = (Integer.rotateLeft(-605082760 ^ var1, 14) + -1504451901) * -605082759;
        }

        return var0.split("\b\u001f", -1);
    }

    public void id_7477() {
        int var1 = -1113037189;
        var1 = Integer.rotateLeft(var1 * 2097420011, 22) ^ -1071998949;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1757505823;
        if ((var2 ^ var1) != 1757505823) {
            int var10000 = (-714535068 ^ var1) + 1014812505;
        }

        super.id_7058(this.id_6521.id_0179());
    }
}
