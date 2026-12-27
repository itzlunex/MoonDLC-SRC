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

    private static String[] u6ksvtmc7qfe(String var0) {
        return var0.split("\u0003\u0014", -1);
    }

    private static float id_5913(Cls_366 var0) {
        return var0.id_0175();
    }

    public float id_5916() {
        return id_5913(this.id_5909);
    }

    public static CameraClipModule id_5918() {
        return id_5908;
    }

    private static String id_5919(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1611148277) + id_5910 ^ Integer.reverse(var2 + var5 * 1579767343), 16) - id_2573);
        }

        return new String(var4);
    }
}
