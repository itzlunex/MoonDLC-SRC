package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "See Invisibles", category = ModuleCategory.Cls_213, desc = "Shows invisible entities")
public class SeeInvisiblesModule extends ModuleBase {
    private final Cls_366 id_1337 = new Cls_366(this, "Alpha")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.1F)
        .id_0157(0.3F);
    private final Cls_255<Cls_156> id_1338 = this::id_1339;
    private static final int id_1340 = -992402132;
    private static final int id_1341 = 504648557;

    private static String[] yde7h1rbp513(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static String id_1345(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 423447353 ^ var2 - var5) + id_1341, 9) ^ id_1340 + var5 * -935007267);
        }

        return new String(var4);
    }

    private void id_1339(Cls_156 var1) {
        Cls_349 var2 = Cls_349.id_1261(var1.id_1346());
        var1.id_1347(var2.id_0249(this.id_1337.id_0175() * 255.0F).Cls_623());
    }

    public float id_1348() {
        return this.id_1337.id_0175();
    }
}
