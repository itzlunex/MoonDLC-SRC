package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public final class PositionChamsStyle {
    public final PositionRenderModule positionRenderModule;
    public final PositionGhost positionGhost;
    public final float id_6393;

    public PositionChamsStyle(PositionRenderModule positionRenderModule, PositionGhost positionGhost, float var3) {
        this.positionRenderModule = positionRenderModule;
        this.positionGhost = positionGhost;
        this.id_6393 = var3;
    }

    public boolean isSmoke() {
        return this.positionRenderModule.isSmoke();
    }

    public float getLiquidDistortion() {
        return this.positionRenderModule.liquidDistortion.getValue();
    }

    public float getGlassRefraction() {
        return this.positionRenderModule.glassRefraction.getValue();
    }

    public boolean id_9234() {
        return this.positionRenderModule.id_10118();
    }

    public RenderLayer computeRenderLayer(Identifier id, RenderLayer renderLayer) {
        if (id == null) {
            return renderLayer;
        } else {
            return this.positionRenderModule.throughWalls.isEnabled() ? ChamsLayers.getChamsThroughWalls(id) : ChamsLayers.getChamsNormal(id);
        }
    }

    public int getLayers() {
        return Math.max(1, Math.round(this.positionRenderModule.layers.getValue()));
    }

    public ClientColor getColor() {
        return this.positionRenderModule.solidColor.getColor();
    }

    public int getAlpha() {
        return MathHelper.clamp(Math.round(this.positionRenderModule.alpha.getValue() * this.id_6393), 0, 255);
    }

    public boolean isMirror() {
        return this.positionRenderModule.isMirror();
    }

    public float getLineWidth() {
        return this.positionRenderModule.lineWidth.getValue();
    }

    public ClientColor computeColor() {
        return this.positionRenderModule.computeColor(this.positionGhost);
    }

    public boolean isLiquid() {
        return this.positionRenderModule.isLiquid();
    }

    public int id_11426() {
        int var5 = MathHelper.clamp(Math.round(this.positionRenderModule.fillAlpha.getValue() * this.id_6393), 0, 255);
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= 31450;
        }

        return var5;
    }

    public boolean isThroughWalls() {
        return this.positionRenderModule.throughWalls.isEnabled();
    }

    public boolean isGlass() {
        return this.positionRenderModule.isGlass();
    }

    public boolean isDetailed() {
        return this.positionRenderModule.isDetailed();
    }

    public boolean isSolid() {
        return this.positionRenderModule.isSolid();
    }

    public boolean id_10112() {
        return this.positionRenderModule.isShaderStyle() || this.positionRenderModule.isSolid();
    }

    public float getGlassBlur() {
        return this.positionRenderModule.glassBlur.getValue();
    }

    public boolean isGlassChromatic() {
        return this.positionRenderModule.glassChromatic.isEnabled();
    }

    public int id_10132(int var1) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        int alpha = MathHelper.clamp(Math.round(this.positionRenderModule.alpha.getValue() * this.id_6393), 0, 255);
        if (this.positionRenderModule.style.getSelected() == this.positionRenderModule.texture) {
            return alpha << 24 | var1 & 16777215;
        }

        ClientColor color = this.positionRenderModule.isSolid() ? this.positionRenderModule.solidColor.getColor() : this.positionRenderModule.computeColor(this.positionGhost);
        return new ClientColor(color.getRed(), color.getGreen(), color.getBlue(), alpha).toArgb();
    }

    public float getGlassBrightness() {
        return this.positionRenderModule.glassBrightness.getValue();
    }

    public float getSmokeIntensity() {
        return this.positionRenderModule.smokeIntensity.getValue();
    }

    public float getSmokeSpeed() {
        return this.positionRenderModule.smokeSpeed.getValue();
    }

    public ClientColor id_9600() {
        return this.positionRenderModule.smokeColor.getColor();
    }

    public float getColorOpacity() {
        return this.positionRenderModule.colorOpacity.getValue();
    }

    public float getLiquidSpeed() {
        return this.positionRenderModule.liquidSpeed.getValue();
    }

    public float getTintStrength() {
        return this.positionRenderModule.tintStrength.getValue();
    }
}
