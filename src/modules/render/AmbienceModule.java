package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

@ModuleInfo(name = "Ambience", category = ModuleCategory.RENDER, desc = "Custom world time, weather and fog")
public class AmbienceModule extends ModuleBase {
    private static AmbienceModule instance;
    public final ModeSetting time = new ModeSetting(this, "Time");
    public final ModeSetting weather = new ModeSetting(this, "Weather");
    private static final int id_10304 = -739243463;
    private static final int id_10305 = 814690548;

    public AmbienceModule() {
        instance = this;

        for (TimeOfDay timeOfDay : TimeOfDay.values()) {
            new ModeOption(this.time, timeOfDay.getName());
        }

        for (WeatherType weatherType : WeatherType.values()) {
            new ModeOption(this.weather, weatherType.getName());
        }

        this.time.select((ModeOption)this.time.getOptions().get(1));
        this.weather.select((ModeOption)this.weather.getOptions().get(1));
    }

    public float Cls_452() {
        return 0.0F;
    }

    public long id_7649(long returnValue) {
        long returnValue2 = 0L;

        block1: {
            if (mc.world != null) {
                if (this.isEnabled()) {
                    if (this.time.isSelected("Dawn")) {
                        returnValue2 = 23041L;
                        break block1;
                    }

                    if (!this.time.isSelected("Day")) {
                        if (this.time.isSelected("Noon")) {
                            returnValue2 = 6000L;
                            break block1;
                        }

                        if (this.time.isSelected("Dusk")) {
                            returnValue2 = 12610L;
                            break block1;
                        }

                        if (!this.time.isSelected("Night")) {
                            if (this.time.isSelected("Mid Night")) {
                                returnValue2 = 18000L;
                                break block1;
                            }

                            returnValue2 = returnValue;
                            break block1;
                        }

                        returnValue2 = 13000L;
                        break block1;
                    }

                    returnValue2 = 1000L;
                    break block1;
                }
            }

            returnValue2 = returnValue;
        }

        return returnValue2;
    }

    public boolean id_10309() {
        return false;
    }

    public boolean id_8572() {
        return false;
    }

    public ClientColor getBlack() {
        return ClientColor.BLACK;
    }

    public Identifier getIdentifier() {
        return null;
    }

    public boolean id_2529() {
        return false;
    }

    public float id_10310() {
        return 1.0F;
    }

    public boolean id_3033() {
        return false;
    }

    public boolean id_10311() {
        return false;
    }

    public AmbientSkyShader getAmbientSkyShader() {
        return null;
    }

    public ClientColor getColor() {
        return ClientColor.BLACK;
    }

    public static AmbienceModule getInstance() {
        return instance;
    }

    public boolean id_7114() {
        return false;
    }

    public ClientColor id_9049() {
        return ClientColor.BLACK;
    }
}
