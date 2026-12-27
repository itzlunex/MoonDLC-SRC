package us.m0vy.moondlc.m0vyguard;

public final class GlassSettings {
    private GlassSettings() {
    }

    public static boolean isLiquidGlassEnabled() {
        return HUDModule.isLiquidGlassEnabled();
    }

    public static float id_9765() {
        return 25.0F;
    }

    public static boolean isGlassDisabled() {
        return !HUDModule.isLiquidGlassEnabled();
    }

    public static boolean isGlassEnabled() {
        return HUDModule.isLiquidGlassEnabled();
    }

    public static float getGlassFactor() {
        return HUDModule.isLiquidGlassEnabled() ? 1.0F : 0.0F;
    }

    public static float id_9767() {
        return 0.08F;
    }

    public static float id_9768() {
        return HUDModule.getInstance() != null
            ? HUDModule.getInstance().glassy.getCurrentValue() * 100.0F
            : 20.0F;
    }

    public static float getFlatFactor() {
        return HUDModule.isLiquidGlassEnabled() ? 0.0F : 1.0F;
    }

    public static float id_9769() {
        return 7.0F;
    }

    public static float id_0985() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return HUDModule.getInstance() != null ? HUDModule.getInstance().passes.getCurrentValue() : 0.5F;
        }
    }
}
