package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10185;
import net.minecraft.class_744;

public final class Cls_297 {
    private boolean id_5198;
    private boolean id_4791;
    private boolean Cls_181;
    private boolean id_4886;
    public static final Cls_297 id_1174 = new Cls_297(false, false, false, false);
    public static final Cls_297 id_5533 = new Cls_297(true, false, false, false);
    public static final Cls_297 id_5534 = new Cls_297(false, true, false, false);
    public static final Cls_297 id_5535 = new Cls_297(false, false, true, false);
    public static final Cls_297 id_5536 = new Cls_297(false, false, false, true);
    private static final int id_5537 = 2110453501;
    private static final int id_1513 = -936477292;
    private static final int y9awlkxt = 1003617556;
    private static final int eiypatf = -1444217429;

    public Cls_297(float var1, float var2) {
        this(var1 > 0.0F, var1 < 0.0F, var2 > 0.0F, var2 < 0.0F);
    }

    public Cls_297(class_10185 var1) {
        this(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162());
    }

    public Cls_297(class_744 var1) {
        this(((Cls_692)var1).id_5538());
    }

    public Cls_297(boolean var1, boolean var2, boolean var3, boolean var4) {
        this.id_5198 = var1;
        this.id_4791 = var2;
        this.Cls_181 = var3;
        this.id_4886 = var4;
    }



    private static int id_3391() {
        int var0 = 2132964283;
        var0 = Integer.rotateLeft(var0 * 1398270587, 6) ^ 1775771929;
        int var1 = var0 ^ -1795833618;
        if ((var1 ^ var0) != -1795833618) {
            int var10000 = (-338185387 ^ var0) + -1166825432;
        }

        return Cls_834.id_0661();
    }

    public boolean id_5539(Object var1) {
        try {
            int var3 = -1716137335;
            var3 = Integer.rotateLeft(var3 * 1587321531, 3) ^ 1747057299;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ -1225011620;
            if ((var4 ^ var3) != -1225011620) {
                int var10000 = (793648341 ^ var3) + 696930900;
            }

            if ((648 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (this == var1) {
            int var9 = 1;
            if (Cls_834.id_0661() == 0) {
                var9 = 1 ^ '謠';
            }

            return var9 != 0;
        } else {
            return !(var1 instanceof Cls_297 var2) ? false : this.id_5198 == var2.id_5198 && this.id_4791 == var2.id_4791 && this.Cls_181 == var2.Cls_181 && this.id_4886 == var2.id_4886;
        }
    }

    public boolean id_5264() {
        int var1 = -226345914;
        var1 = Integer.rotateLeft(var1 * 179502301, 3) ^ -782534978;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1655386921;
        if ((var2 ^ var1) != -1655386921) {
            int var10000 = (1876357265 ^ var1) + -1522320492;
        }

        return this.Cls_181;
    }

    public int id_5540() {
        int var2 = 636397135;
        var2 = Integer.rotateLeft(var2 * 1811605187, 4) ^ -1265568104;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 25);
        int var3 = var2 ^ 845590063;
        if ((var3 ^ var2) != 845590063) {
            int var10000 = (394791008 ^ var2) - 2052294821;
        }

        int var1 = Boolean.hashCode(this.id_5198);
        var1 = (993405111 ^ 993405096) * var1 + Boolean.hashCode(this.id_4791);
        var1 = (1077704756 + -1077704725) * var1 + Boolean.hashCode(this.Cls_181);
        var1 = (-424120505 + 424120536) * var1 + Boolean.hashCode(this.id_4886);
        int var9 = var1;
        if (id_3391() == 0) {
            var9 = var1 ^ 8968;
        }

        return var9;
    }

    public void id_5541(boolean var1) {
        int var2 = id_4601.id_5542(2095765262);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 21);
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 25);
        int var3 = var2 ^ -2114271780;
        if ((var3 ^ var2) != -2114271780) {
            int var10000 = (Integer.rotateRight(-49278254 ^ var2, 18) + -1454381399) * -49278253;
        }

        this.Cls_181 = var1;
    }

    private static String[] id_5543(String var0) {
        int var5 = -1280630431;
        var5 = Integer.rotateLeft(var5 * 630379911, 17) ^ 1252767138;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 4);
        int var6 = var5 ^ 381149553;
        if ((var6 ^ var5) != 381149553) {
            int var10000 = (-1524842480 ^ var5) + -171807907;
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

    private static CallSite qytvz6q94x02us(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ y9awlkxt ^ var1.hashCode()) + var5 + eiypatf + var8 ^ y9awlkxt, 9) + eiypatf);
            }

            String[] var9 = glgmu7157a0sj6(new String(var7));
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

    private static String[] glgmu7157a0sj6(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean FragEffectsModule() {
        int var1 = id_4601.id_5542(625143304);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2072036846;
        if ((var2 ^ var1) != -2072036846) {
            int var10000 = (Integer.rotateRight(-1589783526 ^ var1, 7) + -1965404575) * -1589783525;
        }

        return this.id_4886;
    }

    public void id_5544(boolean var1) {
        int var2 = 1369721724;
        var2 = Integer.rotateLeft(var2 * -490318493, 16) ^ -1848979277;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 1130814543;
        if ((var3 ^ var2) != 1130814543) {
            int var10000 = (314742579 ^ var2) + -1524958388;
        }

        this.id_5198 = var1;
    }

    private static CallSite id_5545(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 777313429;
            var15 = Integer.rotateLeft(var15 * 1695023805, 11) ^ 1656891141;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 25);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 10);
            int var16 = var15 ^ 737338726;
            if ((var16 ^ var15) != 737338726) {
                int var10000 = (94779891 ^ var15) + -1261516795;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5537 ^ var1.hashCode() ^ var5 + id_1513 ^ var8 * 571806767 ^ id_5537, 26) ^ id_1513);
            }

            String[] var9 = id_5543(new String(var7));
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

    public boolean id_3899() {
        int var1 = 463746541;
        var1 = Integer.rotateLeft(var1 * 1096822629, 13) ^ -1578160231;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -952312606;
        if ((var2 ^ var1) != -952312606) {
            int var10000 = (-593958641 ^ var1) + 1473261630;
        }

        if (!id_1573()) {
            Cls_834.id_0022();
        }

        return this.id_5198 || this.id_4791 || this.Cls_181 || this.id_4886;
    }

    private static boolean id_1573() {
        int var0 = -1217167954;
        var0 = Integer.rotateLeft(var0 * -2140480927, 15) ^ -1445929854;
        int var1 = var0 ^ 1340391876;
        if ((var1 ^ var0) != 1340391876) {
            int var10000 = (-124273558 ^ var0) + 147324564;
        }

        return Cls_834.id_0021();
    }

    public void id_5470(boolean var1) {
        int var2 = 1215727502;
        var2 = Integer.rotateLeft(var2 * 566410517, 24) ^ -498923275;
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -1756541717;
        if ((var3 ^ var2) != -1756541717) {
            int var10000 = (-549729435 ^ var2) + 9825337;
        }

        this.id_4886 = var1;
    }

    public boolean id_5546() {
        int var1 = -767183143;
        var1 = Integer.rotateLeft(var1 * -1579575327, 14) ^ -1928205041;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 686022087;
        if ((var2 ^ var1) != 686022087) {
            int var10000 = (-89756898 ^ var1) + 190716159;
        }

        return this.id_4791;
    }

    public void id_5547(boolean var1) {
        int var2 = id_4601.id_5542(-1640401988);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 245226736;
        if ((var3 ^ var2) != 245226736) {
            int var10000 = Integer.rotateLeft(-1868255412 ^ var2, 5) - -2008098449;
        }

        this.id_4791 = var1;
    }

    public boolean id_5548() {
        int var1 = id_4601.id_5542(942934351);
        int var2 = var1 ^ 1966997850;
        if ((var2 ^ var1) != 1966997850) {
            int var10000 = (Integer.rotateLeft(1292503061 ^ var1, 12) - 1486133702) * 1292503061;
            var10000 = (int)(-8090534039173928113L ^ var1 ^ -5683398581282098528L);
        }

        return this.id_5198;
    }
}
