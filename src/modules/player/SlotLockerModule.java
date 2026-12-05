package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Slot Locker", category = ModuleCategory.id_2774, desc = "Prevents dropping items from protected hotbar slots")
public class SlotLockerModule extends ModuleBase {
    private final Cls_019 id_7416 = new Cls_019(this, "Protected Hotbar Slots").id_0528(true);
    private final Cls_658 id_7417 = new Cls_658(this.id_7416, "Slot 1");
    private final Cls_658 id_7418 = new Cls_658(this.id_7416, "Slot 2");
    private final Cls_658 id_7419 = new Cls_658(this.id_7416, "Slot 3");
    private final Cls_658 id_2794 = new Cls_658(this.id_7416, "Slot 4");
    private final Cls_658 id_7420 = new Cls_658(this.id_7416, "Slot 5");
    private final Cls_658 id_6041 = new Cls_658(this.id_7416, "Slot 6");
    private final Cls_658 id_7421 = new Cls_658(this.id_7416, "Slot 7");
    private final Cls_658 id_7422 = new Cls_658(this.id_7416, "Slot 8");
    private final Cls_658 id_7423 = new Cls_658(this.id_7416, "Slot 9");
    private final Cls_658[] id_3749;
    private static SlotLockerModule id_5670;
    private static final int id_7424 = 2022779027;
    private static final int id_1007 = -1475679206;
    private static final int Cls_193 = 1766629954;
    private static final int id_4883 = -1073321926;
    private static final int je7j7rtz93q = 21203939;
    private static final int gzuargcn7 = 1263607072;

    public SlotLockerModule() {
        Cls_658[] var10001 = new Cls_658[Integer.rotateLeft(-215327781 ^ -215327925, 28)];
        var10001[0] = this.id_7417;
        var10001[1] = this.id_7418;
        var10001[2] = this.id_7419;
        var10001[3] = this.id_2794;
        var10001[4] = this.id_7420;
        var10001[5] = this.id_6041;
        var10001[Integer.rotateLeft(251957099 ^ 264540011, 11)] = this.id_7421;
        var10001[1735958099 + -1735958092] = this.id_7422;
        var10001[1245058333 + -1245058325] = this.id_7423;
        this.id_3749 = var10001;
        id_5670 = this;
    }



    public boolean id_7425(int var1) {
        int var2 = Cls_516.id_7426(-1526863597);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 7);
        var2 = Integer.rotateLeft(var1 ^ var2, 15);
        int var3 = var2 ^ 975571806;
        if ((var3 ^ var2) != 975571806) {
            int var10000 = Integer.rotateLeft(-1629756851 ^ var2, 6) - 1090389646;
            var10000 = (int)(6658937568632302415L ^ var2 ^ 7318493542936548611L);
        }

        return this.id_0007() && var1 >= 0 && var1 < this.id_3749.length && this.id_3749[var1].id_0525();
    }

    private static CallSite id_7427(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -574450753;
            var15 = Integer.rotateLeft(var15 * 61113397, 17) ^ -1263478153;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ 967263669;
            if ((var16 ^ var15) != 967263669) {
                int var10000 = (-463088118 ^ var15) + 2103617141;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_193 ^ var1.hashCode() ^ var5 + id_4883 + var8 * 285503807) + Cls_193) ^ id_4883);
            }

            String[] var9 = id_7428(new String(var7));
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

    private static String id_7429(String var0, int var1, int var2, int var3) {
        int var6 = Cls_516.id_7426(-656792378);
        var6 = Integer.rotateLeft(var2 ^ var6, 7);
        int var7 = var6 ^ -542749184;
        if ((var7 ^ var6) != -542749184) {
            int var10000 = Integer.rotateRight(125594310 ^ var6, 3) - -328299211;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 652538686) + var5 ^ id_7424, 25) ^ var2 + id_1007);
        }

        return new String(var4);
    }

    public static SlotLockerModule id_7430() {
        int var0 = Cls_516.id_7426(1083984610);
        int var1 = var0 ^ 524732496;
        if ((var1 ^ var0) != 524732496) {
            int var10000 = (Integer.rotateRight(1608155826 ^ var0, 14) + -1613532471) * 1608155827;
        }

        return id_5670;
    }

    private static String[] rag7toi59e(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] id_7428(String var0) {
        int var5 = Cls_516.id_7426(-107239499);
        int var6 = var5 ^ 48403034;
        if ((var6 ^ var5) != 48403034) {
            int var10000 = Integer.rotateRight(-75942417 ^ var5, 18) - 2013996844;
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

    private static CallSite p3q8cvj5in6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ je7j7rtz93q ^ var1.hashCode()) + var5 + gzuargcn7 + var8 ^ je7j7rtz93q, 6) + gzuargcn7
                );
            }

            String[] var9 = rag7toi59e(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
