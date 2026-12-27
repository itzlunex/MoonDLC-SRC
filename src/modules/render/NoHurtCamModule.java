package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoHurtCam", category = ModuleCategory.Cls_213, desc = "Disables hurt camera shake effect")
public class NoHurtCamModule extends ModuleBase {
    private static NoHurtCamModule Cls_749;

    public NoHurtCamModule() {
        Cls_749 = this;
    }

    private static String[] f1alws266auqmz(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static NoHurtCamModule id_6160() {
        return Cls_749;
    }
}
