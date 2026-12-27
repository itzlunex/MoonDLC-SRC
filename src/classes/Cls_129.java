package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundCategory;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import us.movy.moondlc.Moondlc;

public class Cls_129 extends PositionedSoundInstance {
    private final String id_2668;

    public Cls_129(String var1, float var2) {
        super(
            Identifier.of(Moondlc.id_2669 + ":" + var1),
            SoundCategory.MASTER,
            var2,
            1.0F,
            SoundInstance.createRandom(),
            false,
            0,
            AttenuationType.NONE,
            0.0,
            0.0,
            0.0,
            true
        );
        this.id_2668 = var1;
    }

    public Cls_129(String var1, float var2, float var3) {
        super(
            Identifier.of(Moondlc.id_2669 + ":" + var1),
            SoundCategory.MASTER,
            var2,
            var3,
            SoundInstance.createRandom(),
            false,
            0,
            AttenuationType.NONE,
            0.0,
            0.0,
            0.0,
            true
        );
        this.id_2668 = var1;
    }

    public String getFileName() {
        return this.id_2668;
    }

    public void play(float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        lk4zqrh1oeqe().getSoundManager().play(new Cls_129(this.id_2668, var1));
    }

    public void play(float var1, float var2) {
        wxgca9dgt4().getSoundManager().play(new Cls_129(this.id_2668, var1, var2));
    }

    private static MinecraftClient lk4zqrh1oeqe() {
        return MinecraftClient.getInstance();
    }

    private static MinecraftClient wxgca9dgt4() {
        return MinecraftClient.getInstance();
    }
}
