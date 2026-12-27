package us.m0vy.moondlc.m0vyguard;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.SplittableRandom;
import java.util.concurrent.CancellationException;

public final class Cls_191 {
    private final float[] id_3657;
    private final float[] id_3658;
    private final float[] id_3659;
    private final float[] CustomFogModule;
    private final float[] id_3660;
    private final float[] id_0748;
    private final int id_3661;
    private final int id_3662;
    private final float id_3663;
    private final float id_3664;
    private final float id_3665;
    private final float id_3666;
    private static final int id_3667 = -111713497;
    private static final int id_3668 = 829638157;

    private Cls_191(float[] var1, float[] var2, float[] var3, float[] var4, float[] var5, float[] var6, int var7, int var8, float var9, float var10, float var11) {
        this.id_3657 = var1;
        this.id_3658 = var2;
        this.id_3659 = var3;
        this.CustomFogModule = var4;
        this.id_3660 = var5;
        this.id_0748 = var6;
        this.id_3661 = var7;
        this.id_3662 = var8;
        this.id_3663 = var9;
        this.id_3664 = var10;
        this.id_3665 = var11;
        float var12 = 1.0F - (float)Math.exp(-var7 / 2000.0F);
        float var13 = Cls_033(
            1.0F - (float)Math.sqrt(Math.max(0.0F, var9)) * 1.8F,
            0.2F,
            1.0F
        );
        this.id_3666 = Math.min(0.92F, var12 * var13);
    }

    public int id_3670() {
        return this.id_3661;
    }

    private static String id_3672(String var0, int var1, int var2, int var3) {
        return Cls_145(var0, var1, var2, var3);
    }

    public static Cls_191 id_3673(DataInput var0) throws IOException {
        int var1 = var0.readInt();
        int var2 = var0.readInt();
        if (var1 == 22 && var2 == (id_3674(-183399621) ^ -590247753)) {
            float[] var3 = id_3675(var0, 22);
            float[] var4 = id_3676(var0, 22);
            float[] var5 = Cls_548(var0, 528);
            float[] var6 = id_3675(var0, 24);
            float[] var7 = id_3347(var0, 48);
            float[] var8 = id_3677(var0, 2);
            int var9 = var0.readInt();
            int var10 = var0.readInt();
            float var11 = var0.readFloat();
            float var12 = var0.readFloat();
            float var13 = var0.readFloat();
            if (var9 >= 0
                && var10 >= 0
                && Float.isFinite(var11)
                && !(var11 < 0.0F)
                && Float.isFinite(var12)
                && !(var12 <= 0.0F)
                && Float.isFinite(var13)
                && !(var13 <= 0.0F)) {
                return new Cls_191(var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
            } else {
                throw new IOException(
                    Cls_145(
                            "頦堊᠗\ud817預堕᠑\ud845頫堀᠐\ud817頊塅",
                            -2056465939,
                            id_3678(-2033564804, 12),
                            1126409699
                        )
                        .concat("model metadata")
                );
            }
        } else {
            throw new IOException("Unsupported Neuro model architecture");
        }
    }

    public void id_3679(DataOutput var1) throws IOException {
        var1.writeInt(22);
        var1.writeInt(24);
        id_3680(var1, this.id_3657);
        id_3680(var1, this.id_3658);
        id_3680(var1, this.id_3659);
        id_3681(var1, this.CustomFogModule);
        id_3141(var1, this.id_3660);
        id_3680(var1, this.id_0748);
        var1.writeInt(this.id_3661);
        var1.writeInt(this.id_3662);
        var1.writeFloat(this.id_3663);
        var1.writeFloat(this.id_3664);
        var1.writeFloat(this.id_3665);
    }

    private static float[] id_3682(Cls_505 var0) {
        return var0.id_3683();
    }

    private static float[] Cls_548(DataInput var0, int var1) {
        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    public float id_1081() {
        return this.id_3665;
    }

    private static void id_3684(int[] var0, int var1, SplittableRandom var2) {
        if (!Cls_834.id_0021()) {
            id_3685();
        }

        for (int var3 = var1 - 1; var3 > 0; var3--) {
            int var4 = var2.nextInt(var3 + 1);
            int var5 = var0[var3];
            var0[var3] = var0[var4];
            var0[var4] = var5;
        }
    }

    private static void id_3681(DataOutput var0, float[] var1) {
        try { id_3680(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static String[] ljh82ul8l73t81(String var0) {
        return var0.split("\u0001\u000f", -1);
    }

    private static void id_3680(DataOutput var0, float[] var1) throws IOException {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0.writeInt(var1.length);

        for (float var5 : var1) {
            var0.writeFloat(var5);
        }
    }

    private static float id_3686(
        List var0,
        int[] var1,
        int var2,
        int var3,
        float[] var4,
        float[] var5,
        float[] var6,
        float[] var7,
        float[] var8,
        float[] var9,
        float[] var10,
        float[] var11
    ) {
        return id_3550(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
    }

    private static float[] id_3347(DataInput var0, int var1) {
        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static String Cls_145(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1734992059) + var5 ^ id_3667, 18) ^ var2 + id_3668);
        }

        return new String(var4);
    }

    public float id_3687() {
        return this.id_3666;
    }

    private static float Cls_033(float var0, float var1, float var2) {
        return Math.max(var1, Math.min(var2, var0));
    }

    private static int id_3688(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3689(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_3690(String var0, int var1, int var2, int var3) {
        return Cls_145(var0, var1, var2, var3);
    }

    private static int id_3678(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_3692(float[] var0, float[] var1, id_3693 var2, int var3, float var4, long var5, float var7) {
        id_3694(var0, var1, var2, var3, var4, var5, var7);
    }

    private static void id_3685() {
        Cls_834.id_0022();
    }

    private static void id_2721(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, var1, var2, var3, var4);
    }

    private static float[] id_3677(DataInput var0, int var1) {
        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static int id_2298(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_3674(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_3695(int[] var0, int var1, SplittableRandom var2) {
        id_3684(var0, var1, var2);
    }

    private static String id_3696(String var0, String var1) {
        return var0.concat(var1);
    }

    private static void id_3697(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, var1, var2, var3, var4);
    }

    private static float id_3698(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static void id_3699(float[] var0, float[] var1, id_3693 var2, int var3, float var4, long var5, float var7) {
        id_3694(var0, var1, var2, var3, var4, var5, var7);
    }

    private static float[] id_3676(DataInput var0, int var1) {
        try { return id_3675(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static String id_3701(String var0, int var1, int var2, int var3) {
        return Cls_145(var0, var1, var2, var3);
    }

    private static int id_3702(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_3703(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_3704() {
        id_3705();
    }

    private static int Cls_036(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_3706(int var0, int var1) {
        return Math.min(var0, var1);
    }

    private static boolean id_3707(float var0) {
        return Float.isFinite(var0);
    }

    private static void id_3141(DataOutput var0, float[] var1) {
        try { id_3680(var0, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    public void id_3709(float[] var1, float[] var2, float[] var3) {
        int var4 = 0;
        float var5 = 0.0F;
        int var6 = 0;
        int var7 = 0;
        float var8 = 0.0F;

        if (var1.length == 22) {
            if (var2.length >= 24) {
                if (!(var3.length < 2)) {
                    var4 = 0;
                    while (!(var4 >= id_3702(100663296, 10))) {
                        var5 = this.CustomFogModule[var4];
                        var6 = var4 * id_2298(1476395008, 6);
                        var7 = 0;
                        while (!(var7 >= 22)) {
                            var8 = (var1[var7] - this.id_3657[var7]) * this.id_3658[var7];
                            var5 += this.id_3659[var6 + var7] * var8;
                            var7++;
                        }
                        var2[var4] = (float)Math.tanh(var5);
                        var4++;
                    }
                    var4 = 0;
                    while (var4 < 2) {
                        var5 = this.id_0748[var4];
                        var6 = var4 * (24);
                        var7 = 0;
                        while (!(var7 >= (24))) {
                            var5 += this.id_3660[var6 + var7] * var2[var7];
                            var7++;
                        }
                        var3[var4] = (float)Math.tanh(var5);
                        var4++;
                    }
                    return;
                }
            }
        }

        throw new IllegalArgumentException("Invalid Neuro inference buffer size");
    }

    public static Cls_191 id_3710(List var0, id_1256 var1) {
        if (var0.size() < (96)) {
            throw new IllegalArgumentException(
                id_3689("Not enough", Cls_145("ཪ伄輯켿༸伥轪켹༫伧輺켦༯伹", id_3703(844677638) ^ 180755987, 571419354, 168667314))
            );
        }

        SplittableRandom var2 = new SplittableRandom(86059691167564L ^ var0.size());
        int[] var3 = id_3711(var0.size(), var2);
        int var4 = Math.min(var3.length, 30000);
        int var5 = Math.max(
            16, Math.min(3000, var4 / (10))
        );
        int var6 = var4 - var5;
        if (var6 < 48) {
            var5 = Math.max(8, var4 / (20));
            var6 = var4 - var5;
        }

        float[] var7 = id_1369(var0, var3, var4);
        float[] var8 = id_3712(var0, var3, var4, var7);
        float[] var9 = new float[528];
        float[] var10 = new float[24];
        float[] var11 = new float[48];
        float[] var12 = new float[2];
        id_3713(var9, var2, (float)Math.sqrt(0.13043478260869565));
        id_3713(var11, var2, (float)Math.sqrt(0.23076923076923078));
        id_3693 var13 = new id_3693(var9.length);
        id_3693 var14 = new id_3693(var10.length);
        id_3693 var15 = new id_3693(var11.length);
        id_3693 var16 = new id_3693(var12.length);
        float[] var17 = new float[var9.length];
        float[] var18 = new float[var10.length];
        float[] var19 = new float[var11.length];
        float[] var20 = new float[var12.length];
        float[] var21 = new float[24];
        float[] var22 = new float[2];
        float[] var23 = new float[24];
        float[] var24 = (float[])var9.clone();
        float[] var25 = (float[])var10.clone();
        float[] var26 = (float[])var11.clone();
        float[] var27 = (float[])var12.clone();
        float var28 = id_3698(2139095040);
        int var29 = 0;
        int var30 = 0;
        long var31 = 0L;

        for (int var33 = 1; var33 <= (50); var33++) {
            id_3704();
            id_3695(var3, var6, var2);
            float var34 = 0.0035F
                * (float)Math.pow(0.975, var33 - 1);

            for (byte var35 = 0; var35 < var6; var35 += 64) {
                id_3705();
                int var36 = id_3706(var6, var35 + 1891804985 + -1891804921);
                int var37 = var36 - var35;
                Arrays.fill(var17, 0.0F);
                Arrays.fill(var18, 0.0F);
                Arrays.fill(var19, 0.0F);
                Arrays.fill(var20, 0.0F);

                for (int var38 = var35; var38 < var36; var38++) {
                    Cls_505 var39 = (Cls_505)var0.get(var3[var38]);
                    id_3714(id_3682(var39), var7, var8, var9, var10, var11, var12, var21, var22);
                    float var40 = var39.id_3715();
                    float var41 = var39.id_3716();
                    float var42 = 2.0F * (var22[0] - var40) * (1.0F - var22[0] * var22[0]);
                    float var43 = 2.0F * (var22[1] - var41) * (1.0F - var22[1] * var22[1]);

                    for (int var44 = 0; var44 < (id_3688(-286357728) ^ 81885039); var44++) {
                        var19[var44] += var42 * var21[var44];
                        var19[24 + var44] = var19[24 + var44] + var43 * var21[var44];
                        float var45 = var42 * var11[var44] + var43 * var11[24 + var44];
                        var23[var44] = var45 * (1.0F - var21[var44] * var21[var44]);
                    }

                    var20[0] += var42;
                    var20[1] += var43;
                    float[] var54 = var39.id_3683();

                    for (int var55 = 0; var55 < 24; var55++) {
                        float var46 = var23[var55];
                        var18[var55] += var46;
                        int var47 = var55 * (22);

                        for (int var48 = 0; var48 < (22); var48++) {
                            float var49 = (var54[var48] - var7[var48]) * var8[var48];
                            var17[var47 + var48] = var17[var47 + var48] + var46 * var49;
                        }
                    }
                }

                id_3694(var9, var17, var13, var37, var34, ++var31, 1.0E-5F);
                id_3694(var10, var18, var14, var37, var34, var31, 0.0F);
                id_3692(var11, var19, var15, var37, var34, var31, 1.0E-5F);
                id_3699(var12, var20, var16, var37, var34, var31, 0.0F);
            }

            float var53 = id_3686(var0, var3, var6, var5, var7, var8, var9, var10, var11, var12, var21, var22);
            var1.onProgress(var33, var53);
            if (var53 + 1.0E-5F < var28) {
                var28 = var53;
                var29 = var33;
                id_3697(var9, 0, var24, 0, var9.length);
                id_2721(var10, 0, var25, 0, var10.length);
                System.arraycopy(var11, 0, var26, 0, var11.length);
                System.arraycopy(var12, 0, var27, 0, var12.length);
                var30 = 0;
            } else if (++var30 >= (7)) {
                break;
            }
        }

        float[] var52 = id_3717(var0, var3, var4);
        return new Cls_191(var7, var8, var24, var25, var26, var27, var0.size(), var29, var28, var52[0], var52[1]);
    }

    private static void id_3714(float[] var0, float[] var1, float[] var2, float[] var3, float[] var4, float[] var5, float[] var6, float[] var7, float[] var8) {
        int var9 = 0;
        float var10 = 0.0F;
        int var11 = 0;
        int var12 = 0;

        var9 = 0;
        while (var9 < 24) {
            var10 = var4[var9];
            var11 = var9 * (22);
            var12 = 0;
            while (var12 < 22) {
                var10 += var3[var11 + var12] * (var0[var12] - var1[var12]) * var2[var12];
                var12++;
            }
            var7[var9] = (float)Math.tanh(var10);
            var9++;
        }
        var9 = 0;
        while (!(var9 >= 2)) {
            var10 = var6[var9];
            var11 = var9 * (24);
            var12 = 0;
            while (!(var12 >= (24))) {
                var10 += var5[var11 + var12] * var7[var12];
                var12++;
            }
            var8[var9] = (float)Math.tanh(var10);
            var9++;
        }
    }

    private static float[] id_3717(List var0, int[] var1, int var2) {
        double var3 = 0.0;
        double var5 = 0.0;
        int var7 = 0;

        for (int var8 = 0; var8 < var2; var8++) {
            Cls_505 var9 = (Cls_505)var0.get(var1[var8]);
            float var10 = Math.abs(var9.id_3715() * 90.0F);
            float var11 = Math.abs(var9.id_3716() * 45.0F);
            if (var10 > 0.05F || var11 > 0.05F) {
                var3 += var10;
                var5 += var11;
                var7++;
            }
        }

        return var7 == 0
            ? new float[]{30.0F, 18.0F}
            : new float[]{Cls_033((float)(var3 / var7) * 2.5F, 8.0F, 90.0F), Cls_033((float)(var5 / var7) * 2.5F, 5.0F, 60.0F)};
    }

    private static int[] id_3711(int var0, SplittableRandom var1) {
        int[] var2 = new int[var0];
        int var3 = 0;

        while (var3 < var0) {
            var2[var3] = var3++;
        }

        id_3684(var2, var0, var1);
        return var2;
    }

    private static void id_3694(float[] var0, float[] var1, id_3693 var2, int var3, float var4, long var5, float var7) {
        double var8 = 1.0 - Math.pow(0.9, var5);
        double var10 = 1.0 - Math.pow(0.999, var5);
        float var12 = 1.0F / var3;

        for (int var13 = 0; var13 < var0.length; var13++) {
            float var14 = var1[var13] * var12 + var7 * var0[var13];
            var2.id_3718[var13] = 0.9F * var2.id_3718[var13] + 0.1F * var14;
            var2.id_2889[var13] = 0.999F * var2.id_2889[var13] + 0.001F * var14 * var14;
            double var15 = var2.id_3718[var13] / var8;
            double var17 = var2.id_2889[var13] / var10;
            var0[var13] -= var4 * (float)(var15 / (Math.sqrt(var17) + 1.0E-8));
        }
    }

    private static float id_3550(
        List var0,
        int[] var1,
        int var2,
        int var3,
        float[] var4,
        float[] var5,
        float[] var6,
        float[] var7,
        float[] var8,
        float[] var9,
        float[] var10,
        float[] var11
    ) {
        double var12 = 0.0;
        int var14 = var2 + var3;

        for (int var15 = var2; var15 < var14; var15++) {
            Cls_505 var16 = (Cls_505)var0.get(var1[var15]);
            id_3714(var16.id_3683(), var4, var5, var6, var7, var8, var9, var10, var11);
            float var17 = var11[0] - var16.id_3715();
            float var18 = var11[1] - var16.id_3716();
            var12 += var17 * var17 + var18 * var18;
        }

        return (float)(var12 / (var3 * 2));
    }

    private static float[] id_1369(List var0, int[] var1, int var2) {
        double[] var3 = new double[22];

        for (int var4 = 0; var4 < var2; var4++) {
            float[] var5 = ((Cls_505)var0.get(var1[var4])).id_3683();

            for (int var6 = 0; var6 < 22; var6++) {
                var3[var6] += var5[var6];
            }
        }

        float[] var7 = new float[22];

        for (int var8 = 0; var8 < 22; var8++) {
            var7[var8] = (float)(var3[var8] / var2);
        }

        return var7;
    }

    private static float[] id_3712(List var0, int[] var1, int var2, float[] var3) {
        double[] var4 = new double[22];

        for (int var5 = 0; var5 < var2; var5++) {
            float[] var6 = ((Cls_505)var0.get(var1[var5])).id_3683();

            for (int var7 = 0; var7 < 22; var7++) {
                double var8 = var6[var7] - var3[var7];
                var4[var7] += var8 * var8;
            }
        }

        float[] var10 = new float[22];

        for (int var11 = 0; var11 < 22; var11++) {
            double var12 = Math.sqrt(var4[var11] / Math.max(1, var2 - 1));
            var10[var11] = var12 < 1.0E-4 ? 1.0F : (float)(1.0 / var12);
        }

        return var10;
    }

    private static void id_3713(float[] var0, SplittableRandom var1, float var2) {
        int var3 = 0;

        var3 = 0;
        while (!(var3 >= var0.length)) {
            var0[var3] = (float)var1.nextDouble(-var2, var2);
            var3++;
        }
    }

    private static void id_3705() {
        if (!Thread.currentThread().isInterrupted()) {
            return;
        }

        throw new CancellationException("Neuro training cancelled");
    }

    public float id_3720() {
        return this.id_3664;
    }

    public float id_3721() {
        return this.id_3663;
    }

    public int id_3722() {
        return this.id_3662;
    }

    private static float[] id_3675(DataInput var0, int var1) throws IOException {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var2 = var0.readInt();
        if (var2 != var1) {
            throw new IOException(id_3696("Corrupt Neur", Cls_145("쁲耽䁪x쁴聺䁵i쀽聼䁯o쁼聤", Cls_036(-86733162) ^ 1649042088, -1118449502, -808518436)));
        }

        float[] var3 = new float[var2];

        for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = var0.readFloat();
            if (!id_3707(var3[var4])) {
                throw new IOException("Non-finite value in Neuro model");
            }
        }

        return var3;
    }
}
