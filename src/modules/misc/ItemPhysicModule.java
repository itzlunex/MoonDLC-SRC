package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Item Physic", category = ModuleCategory.id_2775, desc = "Items lie on the ground with physics")
public class ItemPhysicModule extends ModuleBase {
    private static ItemPhysicModule id_4922;
    public final Cls_575 id_4923 = new Cls_575(this, "Physics");
    private final Cls_743 id_4924 = new Cls_743(this.id_4923, "Normal");
    private final Cls_743 Cls_590 = new Cls_743(this.id_4923, "2D");
    private static final int id_4925 = 633859156;
    private static final int id_4926 = -1453446277;

    public ItemPhysicModule() {
        id_4922 = this;
    }

    private static String[] pfm85slasre46p(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_3796() {
        return id_4930(this.Cls_590);
    }

    public static ItemPhysicModule id_4931() {
        return id_4922;
    }

    private static boolean id_4930(Cls_743 var0) {
        return var0.id_0328();
    }

    private static String id_4933(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1232341119 ^ var2 - var5) + id_4926, 16) ^ id_4925 + var5 * -1590819469);
        }

        return new String(var4);
    }

    private static String[] id_4929(String var0) {
        return var0.split("\u0005\u0018", -1);
    }
}
