package us.m0vy.moondlc.m0vyguard;

public class Cls_640 {
    private final id_1775 Cls_704;
    private final String id_9674;
    private final String id_9675;
    private final float id_6943;
    private final String id_6269;
    private final double id_9676;
    private final double id_0996;
    private final String id_9677;
    private final long Cls_324;
    private static final int Cls_674 = 133731740;
    private static final int id_9033 = -890769429;

    public Cls_640(id_1775 var1, String var2, String var3, float var4, String var5, double var6, double var8, String var10) {
        this.Cls_704 = var1;
        this.id_9674 = var2;
        this.id_9675 = var3;
        this.id_6943 = Math.min(1.0F, Math.max(0.0F, var4));
        this.id_6269 = var5;
        this.id_9676 = var6;
        this.id_0996 = var8;
        this.id_9677 = var10;
        this.Cls_324 = System.currentTimeMillis();
    }

    public float id_5370() {
        return this.id_6943;
    }

    public String id_5363() {
        return this.id_9674;
    }

    public String id_5373(boolean var1) {
        int var2 = Math.round(this.id_6943 * 100.0F);
        String var3 = var2 >= 85
            ? "§4"
            : (var2 >= 60 ? Cls_441("放퀑", Integer.reverse(-1218195821) ^ -88720350, -136633431, -504390611) : "§e");
        StringBuilder var4 = new StringBuilder();
        var4.append("§8[§6PhysicsAuditor§8] ").append(this.Cls_704.getPrefix()).append(" §8| §f[").append(this.id_9674).append("] §7")
            .append(this.id_9675)
            .append(" ")
            .append(var3)
            .append("(")
            .append(var2)
            .append("% conf)§f: ")
            .append(this.id_6269);
        if (var1 && this.id_9677 != null && !this.id_9677.isEmpty()) {
            var4.append(
                    "\n  §8↳ "
                        .concat(
                            Cls_441(
                                "ꋀ啽\uefc5㪥䖣끇試id_9680Ô",
                                Integer.rotateLeft(-1807509082, 17),
                                -1510518489,
                                -504390611
                            )
                        )
                )
                .append(this.id_9677);
        }

        return var4.toString();
    }

    public String id_5011() {
        return this.id_9675;
    }

    public double id_9682() {
        return this.id_9676;
    }

    public String Cls_730() {
        return this.id_6269;
    }

    public id_1775 id_2593() {
        return this.Cls_704;
    }

    public String id_9684() {
        return this.id_9677;
    }

    public double id_7554() {
        return this.id_0996;
    }

    public long id_9685() {
        return this.Cls_324;
    }

    private static String Cls_441(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -360229921) + Cls_674 ^ Integer.reverse(var2 + var5 * -72210077), 18) - id_9033);
        }

        return new String(var4);
    }
}
