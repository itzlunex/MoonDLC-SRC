package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Camera Clip", category = ModuleCategory.Cls_213, desc = "Allows the third-person camera to clip through blocks")
public class CameraClipModule extends ModuleBase {
    private static CameraClipModule id_5908;
    private final Cls_366 id_5909 = new Cls_366(this, "Distance")
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(4.0F);
    private static final int id_5910 = -235118521;
    private static final int id_2573 = -583488344;

    public CameraClipModule() {
        id_5908 = this;
    }

    public float id_5916() {
        return this.id_5909.id_0175();
    }

    public static CameraClipModule id_5918() {
        return id_5908;
    }
}
