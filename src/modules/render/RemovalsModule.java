package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Removals", category = ModuleCategory.RENDER, desc = "Removes bad visual and sound effects")
public class RemovalsModule extends ModuleBase {
    private static RemovalsModule instance;
    private final MultiSelectSetting effects = new MultiSelectSetting(this, "effects");
    private final MultiSelectOption hurtCam = new MultiSelectOption(this.effects, "hurtCam").select();
    private final MultiSelectOption scoreboard = new MultiSelectOption(this.effects, "scoreboard");
    private final MultiSelectOption bossBar = new MultiSelectOption(this.effects, "bossBar");
    private final MultiSelectOption portal = new MultiSelectOption(this.effects, "portal");
    private final MultiSelectOption fire = new MultiSelectOption(this.effects, "fire");
    private final MultiSelectOption clip = new MultiSelectOption(this.effects, "clip");
    private final MultiSelectOption water = new MultiSelectOption(this.effects, "water");
    private final MultiSelectOption nausea = new MultiSelectOption(this.effects, "nausea");
    private final MultiSelectOption blindness = new MultiSelectOption(this.effects, "blindness");
    private final MultiSelectOption darkness = new MultiSelectOption(this.effects, "darkness");
    private final MultiSelectOption pumpkin = new MultiSelectOption(this.effects, "pumpkin");
    private final MultiSelectOption fov = new MultiSelectOption(this.effects, "fov");
    private final MultiSelectOption breakParticles = new MultiSelectOption(this.effects, "breakParticles");
    private final MultiSelectOption weather = new MultiSelectOption(this.effects, "weather");
    private final MultiSelectOption glowing = new MultiSelectOption(this.effects, "glowing");
    private final MultiSelectOption lava = new MultiSelectOption(this.effects, "lava");
    private final MultiSelectSetting sounds = new MultiSelectSetting(this, "sounds");
    private final MultiSelectOption beacon = new MultiSelectOption(this.sounds, "beacon");
    private final MultiSelectOption weatherSound = new MultiSelectOption(this.sounds, "weatherSound");
    private final MultiSelectOption phantoms = new MultiSelectOption(this.sounds, "phantoms");
    private final MultiSelectOption waterSound = new MultiSelectOption(this.sounds, "waterSound");
    private final MultiSelectOption lavaSound = new MultiSelectOption(this.sounds, "lavaSound");
    private static final int id_6723 = -231942159;
    private static final int id_9775 = -85023323;

    public RemovalsModule() {
        instance = this;
        this.id_1612(false);
    }

    public MultiSelectOption getHurtCam() {
        return this.hurtCam;
    }

    public static RemovalsModule getInstance() {
        return instance;
    }

    public boolean id_9777() {
        return this.isEnabled() && this.glowing.isSelected();
    }

    public MultiSelectOption getPumpkin() {
        return this.pumpkin;
    }

    public boolean id_9780() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.isEnabled() && this.scoreboard.isSelected();
        }
    }

    public MultiSelectOption getPortal() {
        return this.portal;
    }

    public boolean Cls_239() {
        return this.isEnabled() && this.water.isSelected();
    }

    public MultiSelectOption getPhantoms() {
        return this.phantoms;
    }

    public MultiSelectOption getBeacon() {
        return this.beacon;
    }

    public MultiSelectOption getWaterSound() {
        return this.waterSound;
    }

    public MultiSelectOption getBlindness() {
        return this.blindness;
    }

    public MultiSelectOption getLavaSound() {
        return this.lavaSound;
    }

    public MultiSelectOption getWater() {
        return this.water;
    }

    public MultiSelectOption getWeather() {
        return this.weather;
    }

    public MultiSelectOption getScoreboard() {
        return this.scoreboard;
    }

    public MultiSelectOption getClip() {
        return this.clip;
    }

    public MultiSelectOption getWeatherSound() {
        return this.weatherSound;
    }

    public MultiSelectOption getBreakParticles() {
        return this.breakParticles;
    }

    public MultiSelectOption getMultiSelectOption() {
        return this.weather;
    }

    public MultiSelectOption id_2633() {
        return this.hurtCam;
    }

    public MultiSelectOption getBossBar() {
        return this.bossBar;
    }

    public MultiSelectOption getNausea() {
        return this.nausea;
    }

    public MultiSelectOption getFov() {
        return this.fov;
    }

    public MultiSelectOption id_9794() {
        return this.clip;
    }

    public boolean id_0713() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.isEnabled() && this.hurtCam.isSelected();
        }
    }

    public boolean id_9797() {
        int var6 = this.isEnabled() && this.clip.isSelected() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 24827;
        }

        return var6 != 0;
    }

    public boolean id_9798() {
        return this.isEnabled() && this.fire.isSelected();
    }

    public MultiSelectOption id_9799() {
        return this.weather;
    }

    public MultiSelectOption id_7213() {
        return this.breakParticles;
    }

    public MultiSelectOption getFire() {
        return this.fire;
    }

    public boolean id_9801() {
        return this.isEnabled() && (this.nausea.isSelected() || this.blindness.isSelected() || this.darkness.isSelected());
    }

    public boolean id_9803() {
        return this.isEnabled() && this.bossBar.isSelected();
    }
}
