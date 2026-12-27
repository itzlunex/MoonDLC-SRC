package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Slot Locker", category = ModuleCategory.id_2774, desc = "Prevents dropping items from protected hotbar slots")
public class SlotLockerModule extends ModuleBase {
    private final Cls_019 id_7416 = new Cls_019(this, "Protected Hotbar Slots").id_0528(true);
    private final Cls_658 id_7417 = new Cls_658(this.id_7416, "Slot 1");
    private final Cls_658 id_7418 = new Cls_658(this.id_7416, "Slot 2");
    private final Cls_658 id_7419 = new Cls_658(this.id_7416, "Slot 3");
    private final Cls_658 id_2794 = new Cls_658(this.id_7416, "Slot 4");
    private final Cls_658 id_7420 = new Cls_658(this.id_7416, "Slot 5");
    private final Cls_658 id_6041 = new Cls_658(this.id_7416, "Slot 6");
    private final Cls_658 id_7421 = new Cls_658(this.id_7416, "Slot 7");
    private final Cls_658 id_7422 = new Cls_658(this.id_7416, "Slot 8");
    private final Cls_658 id_7423 = new Cls_658(this.id_7416, "Slot 9");
    private final Cls_658[] id_3749;
    private static SlotLockerModule id_5670;
    private static final int id_7424 = 2022779027;
    private static final int id_1007 = -1475679206;

    public SlotLockerModule() {
        Cls_658[] var10001 = new Cls_658[9];
        var10001[0] = this.id_7417;
        var10001[1] = this.id_7418;
        var10001[2] = this.id_7419;
        var10001[3] = this.id_2794;
        var10001[4] = this.id_7420;
        var10001[5] = this.id_6041;
        var10001[6] = this.id_7421;
        var10001[7] = this.id_7422;
        var10001[8] = this.id_7423;
        this.id_3749 = var10001;
        id_5670 = this;
    }

    public boolean id_7425(int var1) {
        return this.id_0007() && var1 >= 0 && var1 < this.id_3749.length && this.id_3749[var1].id_0525();
    }

    private static String id_7429(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 652538686) + var5 ^ id_7424, 25) ^ var2 + id_1007);
        }

        return new String(var4);
    }

    public static SlotLockerModule id_7430() {
        return id_5670;
    }

    private static String[] id_7428(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
