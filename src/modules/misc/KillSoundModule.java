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

@ModuleInfo(name = "KillSound", category = ModuleCategory.MISC, desc = "Plays sounds on kill")
public class KillSoundModule extends ModuleBase {
    private static String[] SOUND_FILES = new String[0];
    private final SliderSetting volume = new SliderSetting(this, "Volume")
        .min(1.0F)
        .max(300.0F)
        .step(1.0F)
        .defaultValue(100.0F);
    private final Random random = new Random();
    private final Map map = new HashMap();
    private LivingEntity entity;
    private long id_5114;
    private Clip clip;
    private long lastTime;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<EntityDeathEvent> entityDeathListener = this::onEntityDeath;
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_5000 = 970175059;
    private static final int id_1243 = 1181382343;

    @Override
    public void onDisable() {
        this.updateClip();
        this.map.clear();
        this.entity = null;
    }

    private void updateClip(byte[] allBytes, float var2) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new ByteArrayInputStream(allBytes));

            try {
                Clip clip = getClip();
                clip.open(audioInputStream);
                if (clip.isControlSupported(Type.MASTER_GAIN)) {
                    FloatControl control = (FloatControl)clip.getControl(Type.MASTER_GAIN);
                    float var6 = (float)(
                        20.0
                            * Math.log10(Math.max(0.01F, var2))
                    );
                    control.setValue(Math.max(control.getMinimum(), Math.min(var6, control.getMaximum())));
                }

                this.clip = clip;
                clip.addLineListener(varEv -> this.updateClip(clip, varEv));
                clip.start();
            } catch (Throwable throwable) {
                if (audioInputStream != null) {
                    try {
                        id_5471(audioInputStream);
                    } catch (Throwable throwable2) {
                        throwable.addSuppressed(throwable2);
                    }
                }

                throw throwable;
            }

            if (audioInputStream != null) {
                audioInputStream.close();
            }
        } catch (Exception exception) {
            System.err.println("KillSound play error: " + exception.getMessage());
        }
    }

    private static Clip getClip() {
        try {
            return AudioSystem.getClip();
        } catch (javax.sound.sampled.LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }

    private static void id_5471(AudioInputStream audioInputStream) {
        try {
            audioInputStream.close();
        } catch (java.io.IOException ignored) {
        }
    }

    private void id_1615(byte[] allBytes, float var2) {
        this.updateClip(allBytes, var2);
    }

    private void updateEntity(Entity target, long var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && target instanceof LivingEntity entity && entity != mc.player && entity instanceof PlayerEntity) {
            long now = System.currentTimeMillis();
            this.map.put(entity.getId(), now);
            this.entity = entity;
            this.id_5114 = now - (12000L - var2);
        }
    }

    private void onAttackEntity(AttackEntityEvent event) {
        this.updateEntity(event.getTarget(), 12000L);
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (mc.player != null && mc.world != null && mc.player.isAlive() && mc.player.deathTime <= 0) {
            if (event.getPacket() instanceof EntityStatusS2CPacket packet
                && packet.getStatus() == 3
                && packet.getEntity(mc.world) instanceof LivingEntity entity
                && this.id_6708(entity, entity.getAttacker())) {
                this.playKillSound();
                this.updateEntity(entity);
            }
        }
    }

    private void onEntityDeath(EntityDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (this.id_6708(entity, event.getDamageSource() != null ? event.getDamageSource().getAttacker() : null)) {
            this.playKillSound();
            this.updateEntity(entity);
        }
    }

    private void onTick(TickEvent event) {
        if (mc.player != null && mc.world != null && mc.player.isAlive() && mc.player.deathTime <= 0) {
            LivingEntity target = TargetUtil.getEntity();
            if (target != null) {
                this.updateEntity(target, 2500L);
            }

            if (mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
                this.updateEntity(entityHitResult.getEntity(), 2500L);
            }

            long now = System.currentTimeMillis();
            Iterator iterator = this.map.entrySet().iterator();

            while (iterator.hasNext()) {
                if (now - (Long)((Entry)iterator.next()).getValue() > 12000L) {
                    iterator.remove();
                }
            }

            if (this.entity != null && (this.entity.getHealth() <= 0.0F || !this.entity.isAlive())) {
                if (this.id_6708(this.entity, this.entity.getAttacker())) {
                    this.playKillSound();
                }

                this.updateEntity(this.entity);
            }
        } else {
            this.map.clear();
            this.entity = null;
        }
    }

    private boolean id_6708(LivingEntity entity, Entity attacker) {
        if (mc.player != null && entity != null && entity != mc.player && entity instanceof PlayerEntity) {
            long now = System.currentTimeMillis();
            Long map = (Long)this.map.get(entity.getId());
            if (map != null && now - map <= 12000L) {
                return true;
            } else if (this.entity != null && this.entity.getId() == entity.getId() && now - this.id_5114 <= 12000L) {
                return true;
            } else if (attacker != mc.player && entity.getPrimeAdversary() != mc.player) {
                LivingEntity entity2 = TargetUtil.getEntity();
                return entity2 != null
                    && entity2.getId() == entity.getId()
                    && mc.player.distanceTo(entity) < 12.0F;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    private void playKillSound() {
        long now = 0L;

        now = System.currentTimeMillis();
        if (now - this.lastTime < 300L) {
            return;
        }

        this.lastTime = now;
        this.updateClip();
        this.id_6704(SOUND_FILES[this.random.nextInt(SOUND_FILES.length)]);
    }

    private void updateEntity(LivingEntity entity) {
        if (entity != null) {
            this.map.remove(entity.getId());
            if (this.entity != null) {
                if (this.entity.getId() == entity.getId()) {
                    this.entity = null;
                }
            }
        }
    }

    private void id_6704(String text) {
        if (mc != null) {
            mc.execute(() -> this.Cls_134(text));
            return;
        }
    }

    private void Cls_134(String text) {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
            }

            Identifier soundsTexture = Identifier.of("moondlc", "sounds/" + text);
            Optional resource = mc.getResourceManager().getResource(soundsTexture);
            if (resource.isEmpty()) {
                System.err.println("KillSound resource not found: " + soundsTexture);
                return;
            }

            byte[] allBytes;
            try (InputStream inputStream = ((Resource)resource.get()).getInputStream()) {
                allBytes = inputStream.readAllBytes();
            }

            float var13 = Math.max(1.0F, this.volume.getValue()) / 100.0F;
            new Thread(() -> this.id_1615(allBytes, var13), "Moondlc-KillSound").start();
        } catch (Exception exception) {
            System.err.println("KillSound load error: " + exception.getMessage());
        }
    }

    private void updateClip(Clip clip, LineEvent varEv) {
        if (varEv.getType() == javax.sound.sampled.LineEvent.Type.STOP) {
            clip.close();
            if (this.clip == clip) {
                this.clip = null;
            }
        }
    }

    private void updateClip() {
        if (LauncherSession.isVerified()) {
            if (this.clip != null) {
                if (!this.clip.isRunning()) {
                    this.clip.close();
                    this.clip = null;
                } else {
                    this.clip.stop();
                    this.clip.close();
                    this.clip = null;
                }
            }

            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }
}
