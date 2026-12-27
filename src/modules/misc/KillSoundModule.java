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
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.resource.Resource;
import net.minecraft.util.hit.EntityHitResult;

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
    private LivingEntity id_6686;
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

    private static int id_6699(LivingEntity var0) {
        return var0.getId();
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

    private static int id_4751(LivingEntity var0) {
        return var0.getId();
    }

    private static int id_6701(LivingEntity var0) {
        return var0.getId();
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

    private static LivingEntity id_3348(LivingEntity var0) {
        return var0.getPrimeAdversary();
    }

    private static String[] f92qu6ip3wdr6(String var0) {
        return var0.split("\u0004\u001c", -1);
    }

    private void id_6706(Entity var1, long var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && var1 instanceof LivingEntity var4 && var4 != mc.player && var4 instanceof PlayerEntity) {
            long var5 = System.currentTimeMillis();
            this.id_6685.put(var4.getId(), var5);
            this.id_6686 = var4;
            this.id_5114 = var5 - ((12000L) - var2);
        }
    }

    private void id_6690(Cls_048 var1) {
        this.id_6706(var1.id_0453(), 12000L);
    }

    private void id_6693(Cls_261 var1) {
        if (mc.player != null && mc.world != null && mc.player.isAlive() && mc.player.deathTime <= 0) {
            if (var1.id_1704() instanceof EntityStatusS2CPacket var2
                && var2.getStatus() == 3
                && var2.getEntity(mc.world) instanceof LivingEntity var4
                && this.id_6708(var4, var4.getAttacker())) {
                this.IgnoreEntityModule();
                this.id_6709(var4);
            }
        }
    }

    private void id_6692(Cls_235 var1) {
        LivingEntity var2 = var1.id_4797();
        if (this.id_6708(var2, var1.id_4148() != null ? var1.id_4148().getAttacker() : null)) {
            this.IgnoreEntityModule();
            this.id_6709(var2);
        }
    }

    private void id_6694(Cls_024 var1) {
        if (mc.player != null && mc.world != null && mc.player.isAlive() && mc.player.deathTime <= 0) {
            LivingEntity var2 = Cls_052.id_1118();
            if (var2 != null) {
                this.id_6706(var2, 2500L);
            }

            if (mc.crosshairTarget instanceof EntityHitResult var3) {
                this.id_6706(var3.getEntity(), 2500L);
            }

            long var8 = System.currentTimeMillis();
            Iterator var5 = this.id_6685.entrySet().iterator();

            while (var5.hasNext()) {
                if (var8 - (Long)((Entry)var5.next()).getValue() > (12000L)) {
                    var5.remove();
                }
            }

            if (this.id_6686 != null && (this.id_6686.getHealth() <= 0.0F || !this.id_6686.isAlive())) {
                if (this.id_6708(this.id_6686, this.id_6686.getAttacker())) {
                    this.IgnoreEntityModule();
                }

                this.id_6709(this.id_6686);
            }
        } else {
            this.id_6685.clear();
            this.id_6686 = null;
        }
    }

    private boolean id_6708(LivingEntity var1, Entity var2) {
        if (mc.player != null && var1 != null && var1 != mc.player && var1 instanceof PlayerEntity) {
            long var3 = System.currentTimeMillis();
            Long var5 = (Long)this.id_6685.get(id_4751(var1));
            if (var5 != null && var3 - var5 <= (12000L)) {
                return true;
            } else if (this.id_6686 != null && this.id_6686.getId() == id_6701(var1) && var3 - this.id_5114 <= (12000L)) {
                return true;
            } else if (var2 != mc.player && id_3348(var1) != mc.player) {
                LivingEntity var6 = Cls_052.id_1118();
                return var6 != null
                    && var6.getId() == var1.getId()
                    && mc.player.distanceTo(var1) < 12.0F;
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

    private void id_6709(LivingEntity var1) {
        if (var1 != null) {
            this.id_6685.remove(var1.getId());
            if (this.id_6686 != null) {
                if (this.id_6686.getId() == id_6699(var1)) {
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

            Identifier var2 = Identifier.of("moondlc", "sounds/" + var1);
            Optional var3 = mc.getResourceManager().getResource(var2);
            if (var3.isEmpty()) {
                System.err.println("KillSound resource not found: " + var2);
                return;
            }

            byte[] var4;
            try (InputStream var5 = ((Resource)var3.get()).getInputStream()) {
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
