package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "FreeLook", category = ModuleCategory.id_2775, desc = "Look around freely without changing player rotation")
public class FreeLookModule extends ModuleBase {
    private static FreeLookModule id_5183;
    private final Cls_575 id_4944 = new Cls_575(this, "Perspective");
    private final Cls_743 id_5184 = new Cls_743(this.id_4944, "Back");
    private final Cls_743 id_5185 = new Cls_743(this.id_4944, "Front");
    private final Cls_366 id_5186 = new Cls_366(this, "SenseBoost")
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_214 id_2472 = new Cls_214(this, "SpeedModule Pitch Limit").id_0305(false);
    private float id_4198 = 0.0F;
    private float Cls_352 = 0.0F;
    private Perspective id_0643;
    private final Cls_255<Cls_024> id_5187 = this::id_5188;
    private static final int id_5189 = 313103667;
    private static final int id_5190 = 935586335;

    public FreeLookModule() {
        id_5183 = this;
    }

    @Override
    public void nt() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.player != null) {
            this.id_4198 = mc.player.getYaw();
            this.Cls_352 = mc.player.getPitch();
            this.id_0643 = mc.options.getPerspective();
            this.id_5193();
        }
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_0643 != null) {
            mc.options.setPerspective(this.id_0643);
            this.id_0643 = null;
        }
    }

    public float id_5195() {
        return this.id_4198;
    }

    public void id_2106(double var1, double var3) {
        float var5 = this.id_5186.id_0175();
        this.id_4198 += (float)var1 * 0.15F * var5;
        this.Cls_352 += (float)var3 * 0.15F * var5;
        this.id_5196();
    }

    public static FreeLookModule id_5197() {
        return id_5183;
    }

    private void id_5188(Cls_024 var1) {
        if (Cls_834.id_0021()) {
            if (mc.player != null) {
                this.id_5193();
                this.id_5196();
                return;
            }

            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public boolean id_2277() {
        return this.id_5185.id_0328();
    }

    private void id_5196() {
        if (!this.id_2472.id_0179()) {
            this.Cls_352 = MathHelper.clamp(
                this.Cls_352, -90.0F, 90.0F
            );
        }
    }

    private void id_5193() {
        if (mc.options != null) {
            mc.options.setPerspective(this.id_5185.id_0328() ? Perspective.THIRD_PERSON_FRONT : Perspective.THIRD_PERSON_BACK);
        }
    }

    public float id_5201() {
        return this.Cls_352;
    }
}
