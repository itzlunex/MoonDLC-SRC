package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Hit Color", category = ModuleCategory.MISC, desc = "Changes the hurt color overlay when entities are hit")
public class HitColorModule extends ModuleBase {
    private static HitColorModule instance;
    private final ColorSetting color = new ColorSetting(this, "Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                70.0F,
                70.0F,
                255.0F
            )
        );
    private final SliderSetting alpha = new SliderSetting(this, "Alpha")
        .min(0.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(145.0F);
    private final SliderSetting length = new SliderSetting(this, "Length")
        .min(1.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(10.0F);
    private final SliderSetting fade = new SliderSetting(this, "Fade")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.85F);
    private final SliderSetting brightness = new SliderSetting(this, "Brightness")
        .min(0.25F)
        .max(2.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final BooleanSetting pulse = new BooleanSetting(this, "Pulse").defaultValue(false);
    private final SliderSetting pulseSpeed = new SliderSetting(this, "Pulse Speed", this.pulse::isEnabled)
        .min(0.2F)
        .max(4.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    private final Map map = new WeakHashMap();
    private final Map map2 = new HashMap();
    private static final int id_5097 = -732089331;
    private static final int id_0193 = 524747992;

    public HitColorModule() {
        instance = this;
    }

    @Override
    public void onDisable() {
        this.map.clear();
        this.map2.clear();
    }

    private float id_9662(LivingEntityRenderState livingEntityRenderState) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            Integer var2 = livingEntityRenderState == null ? null : (Integer)this.map.get(livingEntityRenderState);
            HitColorEntry hitColorEntry = var2 == null ? null : (HitColorEntry)this.map2.get(var2);
            if (hitColorEntry == null) {
                return 0.0F;
            } else {
                long var4 = System.currentTimeMillis() - hitColorEntry.b;
                long durationMillis = this.getDurationMillis();
                if (var4 >= durationMillis) {
                    this.map2.remove(var2);
                    return 0.0F;
                } else {
                    return MathHelper.clamp(1.0F - (float)var4 / (float)durationMillis, 0.0F, 1.0F);
                }
            }
        }
    }

    public int id_9664(LivingEntityRenderState livingEntityRenderState, int var2) {
        float var3 = this.id_9662(livingEntityRenderState);
        ClientColor color = this.color.getColor();
        float var5 = 1.0F - this.fade.getValue() + this.fade.getValue() * var3;
        if (this.pulse.isEnabled()) {
            float var6 = (float)(
                Math.sin(
                            System.nanoTime()
                                / 1.0E9
                                * this.pulseSpeed.getValue()
                                * 3.141592653589793
                                * 2.0
                        )
                        * 0.5
                    + 0.5
            );
            var5 *= 0.72F + var6 * 0.28F;
        }

        int var13 = MathHelper.clamp(Math.round(this.alpha.getValue() * var5), 0, 255);
        float brightness = this.brightness.getValue();
        int var8 = MathHelper.clamp(Math.round(color.getRed() * brightness), 0, 255);
        int var9 = MathHelper.clamp(Math.round(color.getGreen() * brightness), 0, 255);
        int var10 = MathHelper.clamp(Math.round(color.getBlue() * brightness), 0, 255);
        return var13 << 24 | var8 << 16 | var9 << 8 | var10;
    }

    public void id_9667(LivingEntity entity, LivingEntityRenderState livingEntityRenderState) {
        if (entity != null && livingEntityRenderState != null) {
            int id = entity.getId();
            this.map.put(livingEntityRenderState, id);
            HitColorEntry map2 = (HitColorEntry)this.map2.get(id);
            long c = System.currentTimeMillis();
            if (entity.hurtTime <= 0) {
                if (map2 != null && c - map2.b > this.getDurationMillis()) {
                    this.map2.remove(id);
                }
            } else {
                boolean var7 = map2 == null || entity.hurtTime > map2.a || c - map2.b > this.getDurationMillis();
                long b = var7 ? c : map2.b;
                this.map2.put(id, new HitColorEntry(entity.hurtTime, b, c));
            }
        }
    }

    private long getDurationMillis() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return Math.max(
            50L, Math.round(this.length.getValue() * 50.0F)
        );
    }

    public boolean id_9670(LivingEntityRenderState livingEntityRenderState, int var2) {
        return this.id_9662(livingEntityRenderState) > 0.0F;
    }

    public static HitColorModule getInstance() {
        return instance;
    }
}
