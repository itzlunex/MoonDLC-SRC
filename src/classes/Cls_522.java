package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;

public final class Cls_522 {
    public final List id_7308;
    private final Cls_740 id_8553;
    private int[] id_8554;
    private int id_6423;
    private int id_8555;
    private int id_7898;
    private boolean id_5466;
    public final LineGlyphsModule id_3099;
    private static final int id_8556 = 1298497656;
    private static final int id_8557 = -256209966;
    private static final int g43hyyv4c23xb = 955216896;
    private static final int tx5jfxi = 317930368;

    public Cls_522(LineGlyphsModule var1, int[] var2, int var3) {
        this.id_3099 = var1;
        this.id_7308 = new ArrayList();
        this.id_8553 = new Cls_740(3081546190948391742L ^ 3081546190948391270L, 0.0F, Cls_546.id_5484);
        this.id_7308.add(var2);
        this.id_8554 = var1.id_7771();
        this.id_6423 = var3;
        this.id_8553.id_3293(0.0F);
    }



    private static boolean id_8558(Cls_740 var0) {
        int var1 = -1964244713;
        var1 = Integer.rotateLeft(var1 * -679413283, 26) ^ 755282829;
        int var2 = var1 ^ -1267911630;
        if ((var2 ^ var1) != -1267911630) {
            int var10000 = (1048655141 ^ var1) - 304409762;
        }

        return var0.id_8559();
    }

    public boolean id_7787() {
        try {
            int var1 = 1030968099;
            var1 = Integer.rotateLeft(var1 * 486756989, 10) ^ 1861896736;
            int var2 = var1 ^ -105947415;
            if ((var2 ^ var1) != -105947415) {
                int var10000 = (-992211510 ^ var1) + 1822364695;
            }

            if ((403 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_6423 == 0 && this.id_8553.id_0228() < Double.longBitsToDouble(1263573395203585998L ^ 3318422504695948213L) && id_8558(this.id_8553);
    }

    private static CallSite id_6624(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1227020817;
            var15 = Integer.rotateLeft(var15 * 1435805481, 17) ^ -771748427;
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ -1726442505;
            if ((var16 ^ var15) != -1726442505) {
                int var10000 = (-801486362 ^ var15) + -1407772464;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_8556 ^ var1.hashCode() ^ var5 + id_8557 ^ var8 * 533447651 ^ id_8556, 11) ^ id_8557);
            }

            String[] var9 = id_8560(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public List id_7788(float var1) {
        try {
            int var13 = 1043090684;
            var13 = Integer.rotateLeft(var13 * -191531531, 9) ^ 1258655824;
            var13 = Integer.rotateRight(System.identityHashCode(this) ^ var13, 2);
            int var14 = var13 ^ 1156139891;
            if ((var14 ^ var13) != 1156139891) {
                int var10000 = (2059732879 ^ var13) - -467595032;
            }

            if ((440 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var15) {
            throw null;
        }

        ArrayList var2 = new ArrayList();

        for (int var3 = 0; var3 < this.id_7308.size(); var3++) {
            int[] var4 = (int[])this.id_7308.get(var3);
            double var5 = var4[0];
            double var7 = var4[1];
            double var9 = var4[2];
            if (var3 == this.id_7308.size() - 1 && this.id_7308.size() >= 2) {
                int[] var11 = (int[])this.id_7308.get(var3 - 1);
                float var12 = this.id_7898 > 0 ? Math.max(0.0F, Math.min(1.0F, 1.0F - (float)this.id_8555 / this.id_7898)) : 1.0F;
                var12 = Math.max(var12, var1);
                var5 = Cls_169(this, var11[0], var5, var12);
                var7 = this.id_8561(var11[1], var7, var12);
                var9 = this.id_8561(var11[2], var9, var12);
            }

            var2.add(new class_243(var5, var7, var9));
        }

        return var2;
    }

    public float id_7780() {
        int var1 = -1943612402;
        var1 = Integer.rotateLeft(var1 * 1982284071, 8) ^ -2077239199;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 1857107458;
        if ((var2 ^ var1) != 1857107458) {
            int var10000 = (-493362676 ^ var1) + 750998335;
        }

        return this.id_8553.id_0228();
    }

    public void Cls_073() {
        this.id_8553.id_0255(this.id_5466 ? 0.0F : 1.0F);
        if (this.id_6423 == 0) {
            if (!this.id_5466) {
                this.id_5466 = true;
                this.id_8553.id_0252(400L);
                this.id_8553.id_0254(Cls_546.id_8001);
            }
        } else if (this.id_8555 > 0) {
            this.id_8555 = this.id_8555 - (this.id_3099.id_7761.id_0179() ? 1 : 2);
            if (this.id_8555 < 0) {
                this.id_8555 = 0;
            }
        } else {
            this.id_8554 = this.id_3099.id_7791(this.id_8554);
            this.id_7898 = this.id_8555 = this.id_3099.id_6598.nextInt(0, 3);
            this.id_7308.add(this.id_3099.id_1664((int[])this.id_7308.getLast(), this.id_8554, Math.max(1, this.id_8555)));
            this.id_6423--;
        }
    }

    private static String[] id_8560(String var0) {
        int var5 = -470358924;
        var5 = Integer.rotateLeft(var5 * 2063056225, 26) ^ 695293005;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 7);
        int var6 = var5 ^ -1375339490;
        if ((var6 ^ var5) != -1375339490) {
            int var10000 = (1307777130 ^ var5) + -1276144712;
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

    private static CallSite ssrwht4az(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ g43hyyv4c23xb ^ var1.hashCode() ^ var5 + tx5jfxi + var8 * -746536903) + g43hyyv4c23xb) ^ tx5jfxi
                );
            }

            String[] var9 = kt7wm1wrg4nc(new String(var7));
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

    private double id_8561(double var1, double var3, float var5) {
        try {
            int var6 = 132581749;
            var6 = Integer.rotateLeft(var6 * 1986794813, 20) ^ 86240739;
            var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 6);
            int var7 = var6 ^ 862082373;
            if ((var7 ^ var6) != 862082373) {
                int var10000 = (881155120 ^ var6) - 168500980;
            }

            if ((528 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + (var3 - var1) * var5;
        }
    }

    private static double Cls_169(Cls_522 var0, double var1, double var3, float var5) {
        int var6 = id_4974.Cls_103(1913614212);
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 22);
        int var7 = var6 ^ 1288809835;
        if ((var7 ^ var6) != 1288809835) {
            int var10000 = Integer.rotateRight(1054786287 ^ var6, 10) - -1588118996;
        }

        return var0.id_8561(var1, var3, var5);
    }

    private static String[] kt7wm1wrg4nc(String var0) {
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
