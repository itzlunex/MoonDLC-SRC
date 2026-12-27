package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public final class TotemChamsStyle {
    public final TotemAnimationModule totemAnimationModule;
    public final TotemGhost totemGhost;
    public final float id_8299;

    public TotemChamsStyle(TotemAnimationModule totemAnimationModule, TotemGhost totemGhost, float var3) {
        this.totemAnimationModule = totemAnimationModule;
        this.totemGhost = totemGhost;
        this.id_8299 = var3;
    }

    public float getSmokeIntensity() {
        return this.totemAnimationModule.smokeIntensity.getValue();
    }

    public float getLiquidDistortion() {
        return this.totemAnimationModule.liquidDistortion.getValue();
    }

    public boolean id_8305() {
        return this.totemAnimationModule.id_8306();
    }

    public int id_8307(int var1) {
        int alpha = MathHelper.clamp(Math.round(this.totemAnimationModule.alpha.getValue() * this.id_8299), 0, 255);
        if (this.totemAnimationModule.style.getSelected() == this.totemAnimationModule.texture) {
            return alpha << 24 | var1 & 16777215;
        }

        ClientColor color = this.totemAnimationModule.isSolid() ? this.totemAnimationModule.solidColor.getColor() : this.totemAnimationModule.computeColor(this.totemGhost);
        return new ClientColor(color.getRed(), color.getGreen(), color.getBlue(), alpha).toArgb();
    }

    public boolean isSmoke() {
        return this.totemAnimationModule.isSmoke();
    }

    public float getGlassBrightness() {
        return this.totemAnimationModule.glassBrightness.getValue();
    }

    public boolean isGlass() {
        return this.totemAnimationModule.isGlass();
    }

    public boolean isDetailed() {
        return this.totemAnimationModule.isDetailed();
    }

    public boolean isThroughWalls() {
        return this.totemAnimationModule.throughWalls.isEnabled();
    }

    public boolean id_8320() {
        return this.totemAnimationModule.isShaderStyle() || this.totemAnimationModule.isSolid();
    }

    public boolean isMirror() {
        return this.totemAnimationModule.isMirror();
    }

    public boolean isLiquid() {
        return this.totemAnimationModule.isLiquid();
    }

    public RenderLayer computeRenderLayer(Identifier id, RenderLayer renderLayer) {
        if (id == null) {
            return renderLayer;
        } else {
            return this.totemAnimationModule.throughWalls.isEnabled() ? ChamsLayers.getChamsThroughWalls(id) : ChamsLayers.getChamsNormal(id);
        }
    }

    public boolean isSolid() {
        return this.totemAnimationModule.isSolid();
    }

    public int id_0787() {
        return MathHelper.clamp(Math.round(this.totemAnimationModule.fillAlpha.getValue() * this.id_8299), 0, 255);
    }

    public ClientColor getColor() {
        return this.totemAnimationModule.solidColor.getColor();
    }

    public float getGlassBlur() {
        return this.totemAnimationModule.glassBlur.getValue();
    }

    public ClientColor id_0818() {
        return this.totemAnimationModule.smokeColor.getColor();
    }

    public float getGlassRefraction() {
        return this.totemAnimationModule.glassRefraction.getValue();
    }

    public boolean isGlassChromatic() {
        return this.totemAnimationModule.glassChromatic.isEnabled();
    }

    public int getAlpha() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return MathHelper.clamp(Math.round(this.totemAnimationModule.alpha.getValue() * this.id_8299), 0, 255);
    }

    public int getLayers() {
        return Math.max(1, Math.round(this.totemAnimationModule.layers.getValue()));
    }

    public float getTintStrength() {
        return this.totemAnimationModule.tintStrength.getValue();
    }

    public ClientColor computeColor() {
        return this.totemAnimationModule.computeColor(this.totemGhost);
    }

    public float getColorOpacity() {
        return this.totemAnimationModule.colorOpacity.getValue();
    }

    public float getLiquidSpeed() {
        return this.totemAnimationModule.liquidSpeed.getValue();
    }

    public float getLineWidth() {
        return this.totemAnimationModule.lineWidth.getValue();
    }

    public float getSmokeSpeed() {
        return this.totemAnimationModule.smokeSpeed.getValue();
    }
}
