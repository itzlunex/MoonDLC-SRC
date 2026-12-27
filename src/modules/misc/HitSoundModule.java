package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;

@ModuleInfo(name = "Hit Sound", category = ModuleCategory.id_2775, desc = "Plays a sound when you hit an entity")
public class HitSoundModule extends ModuleBase {
    private final Cls_575 Cls_072 = new Cls_575(this, "Sound");
    private final Cls_743 id_0439 = new Cls_743(this.Cls_072, "Sword");
    private final Cls_743 id_0440 = new Cls_743(this.Cls_072, "Sound");
    private final Cls_743 id_0441 = new Cls_743(this.Cls_072, "Bubble");
    private final Cls_743 id_0442 = new Cls_743(this.Cls_072, "Metallic");
    private final Cls_743 id_0443 = new Cls_743(this.Cls_072, "Bell");
    private final Cls_743 id_0444 = new Cls_743(this.Cls_072, "Hit4");
    private final Cls_366 id_0445 = new Cls_366(this, "Volume")
        .id_0154(1.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(80.0F);
    private final Cls_214 id_0446 = new Cls_214(this, "Players").id_0305(true);
    private final Cls_214 id_0447 = new Cls_214(this, "Mobs").id_0305(true);
    private final Cls_214 id_0448 = new Cls_214(this, "Animals").id_0305(false);
    private final Cls_255<Cls_048> ProtectModule = this::id_0449;
    private static final int id_0450 = 191208260;
    private static final int id_0451 = -1710216978;

    private void id_0449(Cls_048 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Entity var2 = var1.id_0453();
        if (var2 != null && var2 instanceof LivingEntity) {
            if (!(var2 instanceof PlayerEntity) || this.id_0446.id_0179()) {
                if (!(var2 instanceof Monster) || this.id_0447.id_0179()) {
                    if (!(var2 instanceof AnimalEntity) || this.id_0448.id_0179()) {
                        String var3;
                        if (this.id_0439.id_0328()) {
                            var3 = "sword.wav";
                        } else if (this.id_0440.id_0328()) {
                            var3 = "sound.wav";
                        } else if (this.id_0441.id_0328()) {
                            var3 = "bubble.wav";
                        } else if (this.id_0442.id_0328()) {
                            var3 = "metallic.wav";
                        } else if (this.id_0443.id_0328()) {
                            var3 = "bell.wav";
                        } else if (this.id_0444.id_0328()) {
                            var3 = "hit4.wav";
                        } else {
                            var3 = "sword.wav";
                        }

                        Cls_540.id_0454(var3, (int)this.id_0445.id_0175());
                    }
                }
            }
        }
    }

    private static String[] zynufpsbdvx(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    private static String id_0457(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2096599780) + id_0450 ^ Integer.reverse(var2 + var5 * 91869487), 9) - id_0451);
        }

        return new String(var4);
    }

    private static String[] id_0456(String var0) {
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
