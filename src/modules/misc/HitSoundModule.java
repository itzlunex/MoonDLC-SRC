package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;

@ModuleInfo(name = "Hit Sound", category = ModuleCategory.MISC, desc = "Plays a sound when you hit an entity")
public class HitSoundModule extends ModuleBase {
    private final ModeSetting sound = new ModeSetting(this, "Sound");
    private final ModeOption sword = new ModeOption(this.sound, "Sword");
    private final ModeOption soundOption = new ModeOption(this.sound, "Sound");
    private final ModeOption bubble = new ModeOption(this.sound, "Bubble");
    private final ModeOption metallic = new ModeOption(this.sound, "Metallic");
    private final ModeOption bell = new ModeOption(this.sound, "Bell");
    private final ModeOption hit4 = new ModeOption(this.sound, "Hit4");
    private final SliderSetting volume = new SliderSetting(this, "Volume")
        .min(1.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(80.0F);
    private final BooleanSetting players = new BooleanSetting(this, "Players").defaultValue(true);
    private final BooleanSetting mobs = new BooleanSetting(this, "Mobs").defaultValue(true);
    private final BooleanSetting animals = new BooleanSetting(this, "Animals").defaultValue(false);
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private static final int id_0450 = 191208260;
    private static final int id_0451 = -1710216978;

    private void onAttackEntity(AttackEntityEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        Entity target = event.getTarget();
        if (target != null && target instanceof LivingEntity) {
            if (!(target instanceof PlayerEntity) || this.players.isEnabled()) {
                if (!(target instanceof Monster) || this.mobs.isEnabled()) {
                    if (!(target instanceof AnimalEntity) || this.animals.isEnabled()) {
                        String text;
                        if (this.sword.isSelected()) {
                            text = "sword.wav";
                        } else if (this.soundOption.isSelected()) {
                            text = "sound.wav";
                        } else if (this.bubble.isSelected()) {
                            text = "bubble.wav";
                        } else if (this.metallic.isSelected()) {
                            text = "metallic.wav";
                        } else if (this.bell.isSelected()) {
                            text = "bell.wav";
                        } else if (this.hit4.isSelected()) {
                            text = "hit4.wav";
                        } else {
                            text = "sword.wav";
                        }

                        SoundPlayer.id_0454(text, (int)this.volume.getValue());
                    }
                }
            }
        }
    }
}
