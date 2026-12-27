package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoPush", category = ModuleCategory.id_2775, desc = "Prevents player from being pushed by blocks, entities, or fluids")
public class NoPushModule extends ModuleBase {
    private final Cls_019 id_11631 = new Cls_019(this, "Types");
    private final Cls_658 id_6330 = new Cls_658(this.id_11631, "Blocks").id_0577();
    private final Cls_658 id_3462 = new Cls_658(this.id_11631, "Entities").id_0577();
    private final Cls_658 id_9218 = new Cls_658(this.id_11631, "Fluids").id_0577();
    private static NoPushModule id_5614;
    private static final int id_11632 = 959337907;
    private static final int Cls_403 = -303901723;

    public NoPushModule() {
        id_5614 = this;
        this.id_1612(false);
    }

    public Cls_658 id_9962() {
        return this.id_6330;
    }

    private static String id_10347(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1239731459 ^ var2 ^ var5 * 522988521 ^ id_11632, 22) ^ Cls_403);
        }

        return new String(var4);
    }

    private static String[] id_11633(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] b98owwwd4np(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_658 id_1254() {
        return this.id_9218;
    }

    public static NoPushModule id_11634() {
        return id_5614;
    }

    public Cls_658 id_11635() {
        return this.id_3462;
    }
}
