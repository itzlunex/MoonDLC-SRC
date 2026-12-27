package us.m0vy.moondlc.m0vyguard;

public final class Cls_582 {
    public static Cls_129 id_7604 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_0350 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_3001 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_1290 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_0263 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_7623 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_7294 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_8602 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_1508 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_3603 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_3963 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_4257 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_5425 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_9288 = new Cls_129("ui", 1.0F);
    private static final int id_8953 = -1653081492;
    private static final int id_9289 = -1406372634;

    private Cls_582() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static String id_9291(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -887903222) + id_8953 ^ Integer.reverse(var2 + var5 * -1568890049), 7) - id_9289);
        }

        return new String(var4);
    }

    private static String[] aeu8w3sq(String var0) {
        return var0.split("\u0005\u0015", -1);
    }
}
