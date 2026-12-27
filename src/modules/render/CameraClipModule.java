package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Camera Clip", category = ModuleCategory.RENDER, desc = "Allows the third-person camera to clip through blocks")
public class CameraClipModule extends ModuleBase {
    private static CameraClipModule instance;
    private final SliderSetting distance = new SliderSetting(this, "Distance")
        .min(1.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(4.0F);
    private static final int id_5910 = -235118521;
    private static final int id_2573 = -583488344;

    public CameraClipModule() {
        instance = this;
    }

    public float getDistance() {
        return this.distance.getValue();
    }

    public static CameraClipModule getInstance() {
        return instance;
    }
}
