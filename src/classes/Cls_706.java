package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_241;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_7833;
import org.joml.Vector2i;

public class Cls_706 implements Cls_595 {
    private static final Cls_706 id_8856 = null;
    private Vector2i id_1637 = null;
    private Vector2i id_10144 = null;
    private final Cls_054 id_10464 = new Cls_054();
    private final Cls_054 id_10465 = new Cls_054();
    private static final int id_10466 = -1463951799;
    private static final int Cls_663 = -1492585965;
    private static final int sr9dwa4n = -298617407;
    private static final int q3h457k2fv = -1722366942;



    private static String[] id_3480(String var0) {
        int var5 = 1261372721;
        var5 = Integer.rotateLeft(var5 * 350748673, 4) ^ -1890141936;
        int var6 = var5 ^ 252029645;
        if ((var6 ^ var5) != 252029645) {
            int var10000 = (1143648252 ^ var5) + -862954399;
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

    public void id_0852(Vector2i var1) {
        int var2 = 2071206146;
        var2 = Integer.rotateLeft(var2 * -100557, 25) ^ 819765932;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 17);
        int var3 = var2 ^ 139498165;
        if ((var3 ^ var2) != 139498165) {
            int var10000 = (1931774903 ^ var2) + -443611965;
        }

        this.id_1637 = var1;
    }

    private static double id_6634(double var0) {
        int var2 = id_0668.id_10335(1597977941);
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ -1679798905;
        if ((var3 ^ var2) != -1679798905) {
            int var10000 = (Integer.rotateRight(-991987502 ^ var2, 11) + -613597015) * -991987501;
        }

        return Math.toDegrees(var0);
    }

    public Cls_054 id_10467() {
        int var1 = id_0668.id_10335(197204947);
        int var2 = var1 ^ 1275738091;
        if ((var2 ^ var1) != 1275738091) {
            int var10000 = (Integer.rotateLeft(1204497464 ^ var1, 11) + -1242039805) * 1204497465;
        }

        return this.id_10465;
    }

    private static CallSite id_10468(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1733311337;
            var15 = Integer.rotateLeft(var15 * 2025022157, 8) ^ 1598687794;
            var15 = var5 ^ var15;
            int var16 = var15 ^ -1816446440;
            if ((var16 ^ var15) != -1816446440) {
                int var10000 = (185925263 ^ var15) - -2129671078;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_10466 ^ var1.hashCode() ^ var5 + Cls_663 ^ var8 * -1537180777 ^ id_10466, 18) ^ Cls_663);
            }

            String[] var9 = id_3480(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public static Cls_706 id_0845() {
        int var0 = 867649445;
        var0 = Integer.rotateLeft(var0 * -1506713479, 8) ^ 87884335;
        int var1 = var0 ^ 630285587;
        if ((var1 ^ var0) != 630285587) {
            int var10000 = (371598006 ^ var0) - 1941580565;
        }

        return id_8856;
    }

    public Vector2i id_0846() {
        int var1 = 1686567516;
        var1 = Integer.rotateLeft(var1 * -404147751, 27) ^ 1184201777;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -813855333;
        if ((var2 ^ var1) != -813855333) {
            int var10000 = (-1409583161 ^ var1) - 1857697593;
        }

        return this.id_1637;
    }

    public void id_5206(class_332 var1) {
        if (this.id_1637 != null) {
            this.id_10144 = this.id_1637;
        }

        if (var1 != null) {
            float var2 = Cls_280.id_5448().id_5449();
            boolean var3 = this.id_1637 == null;
            boolean var4 = this.id_10144 == null;
            float var5 = !var4 ? this.id_10469(this.id_10144) : this.id_10469(new Vector2i(0, 0));
            float var6 = 10.0F;
            float var7 = 3.0F;
            this.id_10464.id_1128();
            this.id_10465.id_1128();
            this.id_10464.Cls_652(var5 <= var7 ? 0.0 : (var5 >= var6 ? 1.0 : (var5 - var7) / (var6 - var7)), 500L, Cls_381.id_2087);
            this.id_10465.Cls_652(var3 ? 0.0 : 1.0, 500L, Cls_381.id_2087);
            if (!(this.id_10464.id_1127() < 0.1) && !(this.id_10465.id_1127() < 0.1)) {
                float var8 = (float)this.id_10465.id_1127();
                double var9 = this.id_10464.id_1127() * var8;
                float var11 = mc.method_22683().method_4486() / 2.0F;
                float var12 = mc.method_22683().method_4502() / 6.0F;
                float var13 = var3 ? 0.0F : this.id_10144.x;
                float var14 = var3 ? 0.0F : this.id_10144.y;
                float var15 = this.id_3151(new class_241(var13, var14)) - mc.field_1724.method_36454();
                float var16 = 12.0F * var2;
                var1.method_51448().method_22903();
                var1.method_51448().method_46416(var11, var12, 0.0F);
                var1.method_51448().method_22907(class_7833.field_40718.rotationDegrees(var15));
                var1.method_51448().method_46416(-var11, -var12, 0.0F);
                Color var17 = Cls_117.id_2408(Cls_217.id_1860((int)var9), (int)(255.0 * var9));
                Cls_349 var18 = new Cls_349(var17.getRed(), var17.getGreen(), var17.getBlue(), var17.getAlpha());
                ArrowsModule.id_1287().id_1293(Cls_721.of(var1), var11, var12 - var16 * 1.75F, 22.0F * var2, var18, true);
                var1.method_51448().method_22909();
                float var19 = var12 + var16 * (2.0F - var8);
                Cls_121.id_1879.id_2495(var1.method_51448(), String.format("%.1f", var5) + "m", var11, var19, 8.0F * var2, Cls_217.id_1891((int)(255.0 * var9)));
            }
        }
    }

    private float id_3151(class_241 var1) {
        try {
            int var6 = -1920214331;
            var6 = Integer.rotateLeft(var6 * -1775769413, 16) ^ -1490373509;
            var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
            int var7 = var6 ^ -1778477764;
            if ((var7 ^ var6) != -1778477764) {
                int var10000 = (410341369 ^ var6) - -202829400;
            }

            if ((637 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!id_1200()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 == null) {
            return 0.0F;
        }

        double var2 = var1.field_1343 - mc.field_1724.method_19538().field_1352;
        double var4 = var1.field_1342 - mc.field_1724.method_19538().field_1350;
        return (float)(-id_6634(Math.atan2(var2, var4)));
    }

    private float id_10469(Vector2i var1) {
        int var6 = -632740702;
        var6 = Integer.rotateLeft(var6 * 1353923189, 20) ^ 1511026277;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ -2051957498;
        if ((var7 ^ var6) != -2051957498) {
            int var10000 = (1610135972 ^ var6) - -127886296;
        }

        double var2 = mc.field_1724.method_19538().field_1352 - var1.x;
        double var4 = mc.field_1724.method_19538().field_1350 - var1.y;
        return class_3532.method_15355((float)(var2 * var2 + var4 * var4));
    }

    public Cls_054 id_10470() {
        int var1 = 2122963748;
        var1 = Integer.rotateLeft(var1 * 700081251, 4) ^ 483327828;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1011472817;
        if ((var2 ^ var1) != -1011472817) {
            int var10000 = (-1119879829 ^ var1) - 20114722;
        }

        return this.id_10464;
    }

    public void id_10471(Vector2i var1) {
        int var2 = id_0668.id_10335(2116340289);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 4);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 18);
        int var3 = var2 ^ 2126994424;
        if ((var3 ^ var2) != 2126994424) {
            int var10000 = (Integer.rotateLeft(14913977 ^ var2, 3) + 535577762) * 14913977;
            var10000 = (int)(-4444701520401470641L ^ var2 ^ -9045335703114208909L);
        }

        this.id_10144 = var1;
    }

    public Vector2i id_1618() {
        int var1 = 221173734;
        var1 = Integer.rotateLeft(var1 * -1957644101, 17) ^ 1156800211;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2018852079;
        if ((var2 ^ var1) != 2018852079) {
            int var10000 = (1971055369 ^ var1) - 1295732066;
        }

        return this.id_10144;
    }

    private static boolean id_1200() {
        int var0 = id_0668.id_10335(1104043867);
        int var1 = var0 ^ 563778582;
        if ((var1 ^ var0) != 563778582) {
            int var10000 = Integer.rotateLeft(1616169805 ^ var0, 15) - -1365099122;
            var10000 = (int)(-6708563062542767281L ^ var0 ^ 4003844217191852061L);
        }

        return Cls_834.id_0021();
    }

    private static CallSite a2mu52jio(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ sr9dwa4n ^ var1.hashCode()) + var5 + q3h457k2fv + var8 ^ sr9dwa4n, 8) + q3h457k2fv);
            }

            String[] var9 = rltvbkcf8t2ny(new String(var7));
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

    private static String[] rltvbkcf8t2ny(String var0) {
        return var0.split("\u0002\u0016", -1);
    }
}
