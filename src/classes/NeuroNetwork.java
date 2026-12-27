package us.m0vy.moondlc.m0vyguard;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.SplittableRandom;
import java.util.concurrent.CancellationException;

public final class NeuroNetwork {
    private final float[] values;
    private final float[] values2;
    private final float[] values3;
    private final float[] values4;
    private final float[] values5;
    private final float[] values6;
    private final int listCount;
    private final int a2;
    private final float b2;
    private final float id_3664;
    private final float id_3665;
    private final float id_3666;
    private static final int id_3667 = -111713497;
    private static final int id_3668 = 829638157;

    private NeuroNetwork(float[] values, float[] values2, float[] values3, float[] values4, float[] values5, float[] values6, int listCount, int a2, float b2, float var10, float var11) {
        this.values = values;
        this.values2 = values2;
        this.values3 = values3;
        this.values4 = values4;
        this.values5 = values5;
        this.values6 = values6;
        this.listCount = listCount;
        this.a2 = a2;
        this.b2 = b2;
        this.id_3664 = var10;
        this.id_3665 = var11;
        float var12 = 1.0F - (float)Math.exp(-listCount / 2000.0F);
        float var13 = clamp(
            1.0F - (float)Math.sqrt(Math.max(0.0F, b2)) * 1.8F,
            0.2F,
            1.0F
        );
        this.id_3666 = Math.min(0.92F, var12 * var13);
    }

    public int getListCount() {
        return this.listCount;
    }

    public static NeuroNetwork create(DataInput dataInputStream) throws IOException {
        int var1 = dataInputStream.readInt();
        int var2 = dataInputStream.readInt();
        if (var1 == 22 && var2 == (24)) {
            float[] values = computeValues(dataInputStream, 22);
            float[] values2 = id_3676(dataInputStream, 22);
            float[] values3 = Cls_548(dataInputStream, 528);
            float[] values4 = computeValues(dataInputStream, 24);
            float[] values5 = id_3347(dataInputStream, 48);
            float[] values6 = id_3677(dataInputStream, 2);
            int listCount = dataInputStream.readInt();
            int a = dataInputStream.readInt();
            float b = dataInputStream.readFloat();
            float var12 = dataInputStream.readFloat();
            float var13 = dataInputStream.readFloat();
            if (listCount >= 0
                && a >= 0
                && Float.isFinite(b)
                && !(b < 0.0F)
                && Float.isFinite(var12)
                && !(var12 <= 0.0F)
                && Float.isFinite(var13)
                && !(var13 <= 0.0F)) {
                return new NeuroNetwork(values, values2, values3, values4, values5, values6, listCount, a, b, var12, var13);
            } else {
                throw new IOException(
                    "Corrupt Neuro model metadata"
                );
            }
        } else {
            throw new IOException("Unsupported Neuro model architecture");
        }
    }

    public void id_3679(DataOutput dataOutputStream) throws IOException {
        dataOutputStream.writeInt(22);
        dataOutputStream.writeInt(24);
        writeFloats(dataOutputStream, this.values);
        writeFloats(dataOutputStream, this.values2);
        writeFloats(dataOutputStream, this.values3);
        id_3681(dataOutputStream, this.values4);
        id_3141(dataOutputStream, this.values5);
        writeFloats(dataOutputStream, this.values6);
        dataOutputStream.writeInt(this.listCount);
        dataOutputStream.writeInt(this.a2);
        dataOutputStream.writeFloat(this.b2);
        dataOutputStream.writeFloat(this.id_3664);
        dataOutputStream.writeFloat(this.id_3665);
    }

    private static float[] Cls_548(DataInput dataInputStream, int var1) {
        try { return computeValues(dataInputStream, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    public float id_1081() {
        return this.id_3665;
    }

    private static void shuffle(int[] values, int i3, SplittableRandom splittableRandom) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        for (int i = i3 - 1; i > 0; i--) {
            int var4 = splittableRandom.nextInt(i + 1);
            int value = values[i];
            values[i] = values[var4];
            values[var4] = value;
        }
    }

    private static void id_3681(DataOutput dataOutputStream, float[] values) {
        try { writeFloats(dataOutputStream, values); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static void writeFloats(DataOutput dataOutputStream, float[] values) throws IOException {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        dataOutputStream.writeInt(values.length);

        for (float value : values) {
            dataOutputStream.writeFloat(value);
        }
    }

    private static float[] id_3347(DataInput dataInputStream, int var1) {
        try { return computeValues(dataInputStream, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    public float id_3687() {
        return this.id_3666;
    }

    private static float clamp(float var0, float var1, float var2) {
        return Math.max(var1, Math.min(var2, var0));
    }

    private static float[] id_3677(DataInput dataInputStream, int var1) {
        try { return computeValues(dataInputStream, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static float[] id_3676(DataInput dataInputStream, int var1) {
        try { return computeValues(dataInputStream, var1); } catch (IOException e) { throw new RuntimeException(e); }
    }

    private static void id_3141(DataOutput dataOutputStream, float[] values) {
        try { writeFloats(dataOutputStream, values); } catch (IOException e) { throw new RuntimeException(e); }
    }

    public void id_3709(float[] values, float[] values2, float[] values3) {
        int var4 = 0;
        float var5 = 0.0F;
        int var6 = 0;
        int var7 = 0;
        float var8 = 0.0F;

        if (values.length == 22) {
            if (values2.length >= 24) {
                if (!(values3.length < 2)) {
                    var4 = 0;
                    while (!(var4 >= 24)) {
                        var5 = this.values4[var4];
                        var6 = var4 * 22;
                        var7 = 0;
                        while (!(var7 >= 22)) {
                            var8 = (values[var7] - this.values[var7]) * this.values2[var7];
                            var5 += this.values3[var6 + var7] * var8;
                            var7++;
                        }
                        values2[var4] = (float)Math.tanh(var5);
                        var4++;
                    }
                    var4 = 0;
                    while (var4 < 2) {
                        var5 = this.values6[var4];
                        var6 = var4 * 24;
                        var7 = 0;
                        while (!(var7 >= 24)) {
                            var5 += this.values5[var6 + var7] * values2[var7];
                            var7++;
                        }
                        values3[var4] = (float)Math.tanh(var5);
                        var4++;
                    }
                    return;
                }
            }
        }

        throw new IllegalArgumentException("Invalid Neuro inference buffer size");
    }

    public static NeuroNetwork create(List list, TrainingProgressListener trainingProgressListener) {
        if (list.size() < 96) {
            throw new IllegalArgumentException(
                "Not enough Neuro samples"
            );
        }

        SplittableRandom splittableRandom = new SplittableRandom(86059691167564L ^ list.size());
        int[] values = computeValues(list.size(), splittableRandom);
        int valueCount = Math.min(values.length, 30000);
        int var5 = Math.max(
            16, Math.min(3000, valueCount / 10)
        );
        int i3 = valueCount - var5;
        if (i3 < 48) {
            var5 = Math.max(8, valueCount / 20);
            i3 = valueCount - var5;
        }

        float[] values2 = id_1369(list, values, valueCount);
        float[] values3 = id_3712(list, values, valueCount, values2);
        float[] values4 = new float[528];
        float[] values5 = new float[24];
        float[] values6 = new float[48];
        float[] values7 = new float[2];
        fillRandom(values4, splittableRandom, (float)Math.sqrt(0.13043478260869565));
        fillRandom(values6, splittableRandom, (float)Math.sqrt(0.23076923076923078));
        NetworkGradients networkGradients = new NetworkGradients(values4.length);
        NetworkGradients networkGradients2 = new NetworkGradients(values5.length);
        NetworkGradients networkGradients3 = new NetworkGradients(values6.length);
        NetworkGradients networkGradients4 = new NetworkGradients(values7.length);
        float[] values8 = new float[values4.length];
        float[] values9 = new float[values5.length];
        float[] values10 = new float[values6.length];
        float[] values11 = new float[values7.length];
        float[] values12 = new float[24];
        float[] values13 = new float[2];
        float[] values14 = new float[24];
        float[] values15 = (float[])values4.clone();
        float[] values16 = (float[])values5.clone();
        float[] values17 = (float[])values6.clone();
        float[] values18 = (float[])values7.clone();
        float b2 = Float.intBitsToFloat(2139095040);
        int a2 = 0;
        int var30 = 0;
        long var31 = 0L;

        for (int a = 1; a <= 50; a++) {
            checkCancelled();
            shuffle(values, i3, splittableRandom);
            float var34 = 0.0035F
                * (float)Math.pow(0.975, a - 1);

            for (byte i2 = 0; i2 < i3; i2 += 64) {
                checkCancelled();
                int var36 = Math.min(i3, i2 + 1891804985 + -1891804921);
                int var37 = var36 - i2;
                Arrays.fill(values8, 0.0F);
                Arrays.fill(values9, 0.0F);
                Arrays.fill(values10, 0.0F);
                Arrays.fill(values11, 0.0F);

                for (int i = i2; i < var36; i++) {
                    NeuroSample neuroSample = (NeuroSample)list.get(values[i]);
                    id_3714(neuroSample.getValues(), values2, values3, values4, values5, values6, values7, values12, values13);
                    float yawDelta = neuroSample.getYawDelta();
                    float pitchDelta = neuroSample.getPitchDelta();
                    float var42 = 2.0F * (values13[0] - yawDelta) * (1.0F - values13[0] * values13[0]);
                    float var43 = 2.0F * (values13[1] - pitchDelta) * (1.0F - values13[1] * values13[1]);

                    for (int j = 0; j < (24); j++) {
                        values10[j] += var42 * values12[j];
                        values10[24 + j] = values10[24 + j] + var43 * values12[j];
                        float var45 = var42 * values6[j] + var43 * values6[24 + j];
                        values14[j] = var45 * (1.0F - values12[j] * values12[j]);
                    }

                    values11[0] += var42;
                    values11[1] += var43;
                    float[] values19 = neuroSample.getValues();

                    for (int j = 0; j < 24; j++) {
                        float var46 = values14[j];
                        values9[j] += var46;
                        int var47 = j * 22;

                        for (int k = 0; k < 22; k++) {
                            float var49 = (values19[k] - values2[k]) * values3[k];
                            values8[var47 + k] = values8[var47 + k] + var46 * var49;
                        }
                    }
                }

                applyGradients(values4, values8, networkGradients, var37, var34, ++var31, 1.0E-5F);
                applyGradients(values5, values9, networkGradients2, var37, var34, var31, 0.0F);
                applyGradients(values6, values10, networkGradients3, var37, var34, var31, 1.0E-5F);
                applyGradients(values7, values11, networkGradients4, var37, var34, var31, 0.0F);
            }

            float b = id_3550(list, values, i3, var5, values2, values3, values4, values5, values6, values7, values12, values13);
            trainingProgressListener.onProgress(a, b);
            if (b + 1.0E-5F < b2) {
                b2 = b;
                a2 = a;
                System.arraycopy(values4, 0, values15, 0, values4.length);
                System.arraycopy(values5, 0, values16, 0, values5.length);
                System.arraycopy(values6, 0, values17, 0, values6.length);
                System.arraycopy(values7, 0, values18, 0, values7.length);
                var30 = 0;
            } else if (++var30 >= 7) {
                break;
            }
        }

        float[] values19 = id_3717(list, values, valueCount);
        return new NeuroNetwork(values2, values3, values15, values16, values17, values18, list.size(), a2, b2, values19[0], values19[1]);
    }

    private static void id_3714(float[] values, float[] values2, float[] values3, float[] values4, float[] values5, float[] values6, float[] values7, float[] values8, float[] values9) {
        int var9 = 0;
        float var10 = 0.0F;
        int var11 = 0;
        int var12 = 0;

        var9 = 0;
        while (var9 < 24) {
            var10 = values5[var9];
            var11 = var9 * 22;
            var12 = 0;
            while (var12 < 22) {
                var10 += values4[var11 + var12] * (values[var12] - values2[var12]) * values3[var12];
                var12++;
            }
            values8[var9] = (float)Math.tanh(var10);
            var9++;
        }
        var9 = 0;
        while (!(var9 >= 2)) {
            var10 = values7[var9];
            var11 = var9 * 24;
            var12 = 0;
            while (!(var12 >= 24)) {
                var10 += values6[var11 + var12] * values8[var12];
                var12++;
            }
            values9[var9] = (float)Math.tanh(var10);
            var9++;
        }
    }

    private static float[] id_3717(List list, int[] values, int valueCount) {
        double var3 = 0.0;
        double var5 = 0.0;
        int var7 = 0;

        for (int i = 0; i < valueCount; i++) {
            NeuroSample neuroSample = (NeuroSample)list.get(values[i]);
            float var10 = Math.abs(neuroSample.getYawDelta() * 90.0F);
            float var11 = Math.abs(neuroSample.getPitchDelta() * 45.0F);
            if (var10 > 0.05F || var11 > 0.05F) {
                var3 += var10;
                var5 += var11;
                var7++;
            }
        }

        return var7 == 0
            ? new float[]{30.0F, 18.0F}
            : new float[]{clamp((float)(var3 / var7) * 2.5F, 8.0F, 90.0F), clamp((float)(var5 / var7) * 2.5F, 5.0F, 60.0F)};
    }

    private static int[] computeValues(int i, SplittableRandom splittableRandom) {
        int[] values = new int[i];
        int var3 = 0;

        while (var3 < i) {
            values[var3] = var3++;
        }

        shuffle(values, i, splittableRandom);
        return values;
    }

    private static void applyGradients(float[] values, float[] values2, NetworkGradients networkGradients, int var3, float var4, long var5, float var7) {
        double var8 = 1.0 - Math.pow(0.9, var5);
        double var10 = 1.0 - Math.pow(0.999, var5);
        float var12 = 1.0F / var3;

        for (int i = 0; i < values.length; i++) {
            float var14 = values2[i] * var12 + var7 * values[i];
            networkGradients.id_3718[i] = 0.9F * networkGradients.id_3718[i] + 0.1F * var14;
            networkGradients.id_2889[i] = 0.999F * networkGradients.id_2889[i] + 0.001F * var14 * var14;
            double var15 = networkGradients.id_3718[i] / var8;
            double var17 = networkGradients.id_2889[i] / var10;
            values[i] -= var4 * (float)(var15 / (Math.sqrt(var17) + 1.0E-8));
        }
    }

    private static float id_3550(
        List list,
        int[] values,
        int i2,
        int var3,
        float[] values2,
        float[] values3,
        float[] values4,
        float[] values5,
        float[] values6,
        float[] values7,
        float[] values8,
        float[] values9
    ) {
        double var12 = 0.0;
        int var14 = i2 + var3;

        for (int i = i2; i < var14; i++) {
            NeuroSample neuroSample = (NeuroSample)list.get(values[i]);
            id_3714(neuroSample.getValues(), values2, values3, values4, values5, values6, values7, values8, values9);
            float var17 = values9[0] - neuroSample.getYawDelta();
            float var18 = values9[1] - neuroSample.getPitchDelta();
            var12 += var17 * var17 + var18 * var18;
        }

        return (float)(var12 / (var3 * 2));
    }

    private static float[] id_1369(List list, int[] values, int valueCount) {
        double[] values2 = new double[22];

        for (int i = 0; i < valueCount; i++) {
            float[] values3 = ((NeuroSample)list.get(values[i])).getValues();

            for (int j = 0; j < 22; j++) {
                values2[j] += values3[j];
            }
        }

        float[] values3 = new float[22];

        for (int i = 0; i < 22; i++) {
            values3[i] = (float)(values2[i] / valueCount);
        }

        return values3;
    }

    private static float[] id_3712(List list, int[] values, int valueCount, float[] values2) {
        double[] values3 = new double[22];

        for (int i = 0; i < valueCount; i++) {
            float[] values4 = ((NeuroSample)list.get(values[i])).getValues();

            for (int j = 0; j < 22; j++) {
                double var8 = values4[j] - values2[j];
                values3[j] += var8 * var8;
            }
        }

        float[] values4 = new float[22];

        for (int i = 0; i < 22; i++) {
            double var12 = Math.sqrt(values3[i] / Math.max(1, valueCount - 1));
            values4[i] = var12 < 1.0E-4 ? 1.0F : (float)(1.0 / var12);
        }

        return values4;
    }

    private static void fillRandom(float[] values, SplittableRandom splittableRandom, float var2) {
        int var3 = 0;

        var3 = 0;
        while (!(var3 >= values.length)) {
            values[var3] = (float)splittableRandom.nextDouble(-var2, var2);
            var3++;
        }
    }

    private static void checkCancelled() {
        if (!Thread.currentThread().isInterrupted()) {
            return;
        }

        throw new CancellationException("Neuro training cancelled");
    }

    public float id_3720() {
        return this.id_3664;
    }

    public float getB2() {
        return this.b2;
    }

    public int getA2() {
        return this.a2;
    }

    private static float[] computeValues(DataInput dataInputStream, int var1) throws IOException {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        int var2 = dataInputStream.readInt();
        if (var2 != var1) {
            throw new IOException("Corrupt Neuro weight array");
        }

        float[] values = new float[var2];

        for (int i = 0; i < var2; i++) {
            values[i] = dataInputStream.readFloat();
            if (!Float.isFinite(values[i])) {
                throw new IOException("Non-finite value in Neuro model");
            }
        }

        return values;
    }
}
