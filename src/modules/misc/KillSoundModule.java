package us.m0vy.moondlc.m0vyguard;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Map.Entry;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.FloatControl.Type;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2663;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3966;

@ModuleInfo(name = "KillSound", category = ModuleCategory.id_2775, desc = "Plays sounds on kill")
public class KillSoundModule extends ModuleBase {
    private static String[] id_5033 = new String[0];
    private final Cls_366 id_1782 = new Cls_366(this, "Volume")
        .id_0154(1.0F)
        .id_0155(300.0F)
        .id_0156(1.0F)
        .id_0157(100.0F);
    private final Random Cls_731 = new Random();
    private final Map id_6685 = new HashMap();
    private class_1309 id_6686;
    private long id_5114;
    private Clip id_6687;
    private long id_6688;
    private final Cls_255<Cls_048> id_6689 = this::id_6690;
    private final Cls_255<Cls_235> id_6691 = this::id_6692;
    private final Cls_255<Cls_261> id_1438 = this::id_6693;
    private final Cls_255<Cls_024> id_3601 = this::id_6694;
    private static final int id_5000 = 970175059;
    private static final int id_1243 = 1181382343;

    @Override
    public void nc() {
        this.id_6698();
        this.id_6685.clear();
        this.id_6686 = null;
    }

    private static int id_6699(class_1309 var0) {
        return var0.method_5628();
    }

    private void Cls_553(byte[] var1, float var2) {
        try {
            AudioInputStream var3 = AudioSystem.getAudioInputStream(new ByteArrayInputStream(var1));

            try {
                Clip var4 = id_5573();
                var4.open(var3);
                if (var4.isControlSupported(Type.MASTER_GAIN)) {
                    FloatControl var5 = (FloatControl)var4.getControl(Type.MASTER_GAIN);
                    float var6 = (float)(
                        20.0
                            * Math.log10(Math.max(0.01F, var2))
                    );
                    var5.setValue(Math.max(var5.getMinimum(), id_1548(var6, var5.getMaximum())));
                }

                this.id_6687 = var4;
                var4.addLineListener(varEv -> this.id_6611(var4, varEv));
                var4.start();
            } catch (Throwable var10) {
                if (var3 != null) {
                    try {
                        id_5471(var3);
                    } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                    }
                }

                throw var10;
            }

            if (var3 != null) {
                var3.close();
            }
        } catch (Exception var11) {
            System.err.println("KillSound play error: " + var11.getMessage());
        }
    }

    private static float id_1548(float var0, float var1) {
        return Math.min(var0, var1);
    }

    private static Clip id_5573() {
        try {
            return AudioSystem.getClip();
        } catch (javax.sound.sampled.LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }

    private static int id_4751(class_1309 var0) {
        return var0.method_5628();
    }

    private static int id_6701(class_1309 var0) {
        return var0.method_5628();
    }

    private static void id_5471(AudioInputStream var0) {
        try {
            var0.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private static String[] id_6702(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_1615(byte[] var1, float var2) {
        this.Cls_553(var1, var2);
    }

    private static void id_6703(KillSoundModule var0, String var1) {
        var0.id_6704(var1);
    }

    private static String id_6705(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 482123889) + var2 ^ var5 * 830513151) ^ id_5000) + id_1243);
        }

        return new String(var4);
    }

    private static class_1309 id_3348(class_1309 var0) {
        return var0.method_6124();
    }

    private static String[] f92qu6ip3wdr6(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    private void id_6706(class_1297 var1, long var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && var1 instanceof class_1309 var4 && var4 != mc.field_1724 && var4 instanceof class_1657) {
            long var5 = System.currentTimeMillis();
            this.id_6685.put(var4.method_5628(), var5);
            this.id_6686 = var4;
            this.id_5114 = var5 - ((12000L) - var2);
        }
    }

    private void id_6690(Cls_048 var1) {
        this.id_6706(var1.id_0453(), 12000L);
    }

    private void id_6693(Cls_261 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1724.method_5805() && mc.field_1724.field_6213 <= 0) {
            if (var1.id_1704() instanceof class_2663 var2
                && var2.method_11470() == 3
                && var2.method_11469(mc.field_1687) instanceof class_1309 var4
                && this.id_6708(var4, var4.method_6065())) {
                this.IgnoreEntityModule();
                this.id_6709(var4);
            }
        }
    }

    private void id_6692(Cls_235 var1) {
        class_1309 var2 = var1.id_4797();
        if (this.id_6708(var2, var1.id_4148() != null ? var1.id_4148().method_5529() : null)) {
            this.IgnoreEntityModule();
            this.id_6709(var2);
        }
    }

    private void id_6694(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1724.method_5805() && mc.field_1724.field_6213 <= 0) {
            class_1309 var2 = Cls_052.id_1118();
            if (var2 != null) {
                this.id_6706(var2, 2500L);
            }

            if (mc.field_1765 instanceof class_3966 var3) {
                this.id_6706(var3.method_17782(), 2500L);
            }

            long var8 = System.currentTimeMillis();
            Iterator var5 = this.id_6685.entrySet().iterator();

            while (var5.hasNext()) {
                if (var8 - (Long)((Entry)var5.next()).getValue() > (12000L)) {
                    var5.remove();
                }
            }

            if (this.id_6686 != null && (this.id_6686.method_6032() <= 0.0F || !this.id_6686.method_5805())) {
                if (this.id_6708(this.id_6686, this.id_6686.method_6065())) {
                    this.IgnoreEntityModule();
                }

                this.id_6709(this.id_6686);
            }
        } else {
            this.id_6685.clear();
            this.id_6686 = null;
        }
    }

    private boolean id_6708(class_1309 var1, class_1297 var2) {
        if (mc.field_1724 != null && var1 != null && var1 != mc.field_1724 && var1 instanceof class_1657) {
            long var3 = System.currentTimeMillis();
            Long var5 = (Long)this.id_6685.get(id_4751(var1));
            if (var5 != null && var3 - var5 <= (12000L)) {
                return true;
            } else if (this.id_6686 != null && this.id_6686.method_5628() == id_6701(var1) && var3 - this.id_5114 <= (12000L)) {
                return true;
            } else if (var2 != mc.field_1724 && id_3348(var1) != mc.field_1724) {
                class_1309 var6 = Cls_052.id_1118();
                return var6 != null
                    && var6.method_5628() == var1.method_5628()
                    && mc.field_1724.method_5739(var1) < 12.0F;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    private void IgnoreEntityModule() {
        long var1 = 0L;

        var1 = System.currentTimeMillis();
        if (var1 - this.id_6688 < (300L)) {
            return;
        }

        this.id_6688 = var1;
        this.id_6698();
        id_6703(this, id_5033[this.Cls_731.nextInt(id_5033.length)]);
    }

    private void id_6709(class_1309 var1) {
        if (var1 != null) {
            this.id_6685.remove(var1.method_5628());
            if (this.id_6686 != null) {
                if (this.id_6686.method_5628() == id_6699(var1)) {
                    this.id_6686 = null;
                }
            }
        }
    }

    private void id_6704(String var1) {
        if (mc != null) {
            mc.execute(() -> this.Cls_134(var1));
            return;
        }
    }

    private void Cls_134(String var1) {
        try {
            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            class_2960 var2 = class_2960.method_60655("moondlc", "sounds/" + var1);
            Optional var3 = mc.method_1478().method_14486(var2);
            if (var3.isEmpty()) {
                System.err.println("KillSound resource not found: " + var2);
                return;
            }

            byte[] var4;
            try (InputStream var5 = ((class_3298)var3.get()).method_14482()) {
                var4 = var5.readAllBytes();
            }

            float var13 = Math.max(1.0F, this.id_1782.id_0175()) / 100.0F;
            new Thread(() -> this.id_1615(var4, var13), "Moondlc-KillSound").start();
        } catch (Exception var12) {
            System.err.println("KillSound load error: " + var12.getMessage());
        }
    }

    private void id_6611(Clip var1, LineEvent var2) {
        if (var2.getType() == javax.sound.sampled.LineEvent.Type.STOP) {
            var1.close();
            if (this.id_6687 == var1) {
                this.id_6687 = null;
            }
        }
    }

    private void id_6698() {
        if (Cls_834.id_0021()) {
            if (this.id_6687 != null) {
                if (!this.id_6687.isRunning()) {
                    this.id_6687.close();
                    this.id_6687 = null;
                } else {
                    this.id_6687.stop();
                    this.id_6687.close();
                    this.id_6687 = null;
                }
            }

            return;
        }

        Cls_834.id_0022();
        throw null;
    }
}
