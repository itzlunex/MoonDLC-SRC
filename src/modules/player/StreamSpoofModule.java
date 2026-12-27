package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Stream Spoof", category = ModuleCategory.id_2774, desc = "Hides the Minecraft window from supported capture APIs")
public class StreamSpoofModule extends ModuleBase {
    private final Cls_575 id_6341 = new Cls_575(this, "Capture Mode");
    private final Cls_743 id_6342 = new Cls_743(this.id_6341, "Blackout").id_1416();
    private final Cls_743 id_0897 = new Cls_743(this.id_6341, "Exclude");
    private final Cls_743 id_0070 = new Cls_743(this.id_6341, "Clean Game");
    private boolean id_6343;
    private String id_4625 = "";
    private final Cls_255<Cls_024> id_6344 = this::id_6345;
    private static final int id_6346 = 1072857178;
    private static final int id_6347 = 2037826474;

    @Override
    public void nt() {
        id_4454(this);
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_028.id_0881();
        this.id_6343 = false;
        this.id_4625 = "";
    }

    private static void id_4454(StreamSpoofModule var0) {
        var0.id_1805();
    }

    private static String[] id_6352(String var0) {
        return var0.split("\u0007\u0014", -1);
    }

    public boolean id_6353() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_0007() && this.id_6341.id_0172(this.id_0070);
        }
    }

    private void id_1805() {
        if (this.id_6341.id_0172(this.id_0070)) {
            Cls_028.id_0881();
            this.id_6343 = Cls_038();
            this.id_4625 = this.id_6341.id_0343().getName();
        } else {
            this.id_6343 = this.id_6341.id_0172(this.id_6342) ? id_6350.id_6354() : id_6350.id_6355();
            this.id_4625 = this.id_6341.id_0343().getName();
        }
    }

    private static String id_6356(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2010798199) + id_6346 ^ Integer.reverse(var2 + var5 * 1846842539), 15) - id_6347);
        }

        return new String(var4);
    }

    private static boolean Cls_038() {
        return id_6350.id_6355();
    }

    private void id_6345(Cls_024 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        String var2 = this.id_6341.id_0343().getName();
        if (!this.id_6343 || !this.id_4625.equals(var2)) {
            this.id_1805();
        }
    }
}
