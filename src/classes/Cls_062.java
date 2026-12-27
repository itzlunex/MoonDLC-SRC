package us.m0vy.moondlc.m0vyguard;

public class Cls_062 extends RuntimeException {
    private final String id_1305;
    private static final int id_1306 = -216525867;
    private static final int id_1108 = -292298089;

    public Cls_062(String var1) {
        super("%s is not found!".formatted(var1));
        this.id_1305 = var1;
    }

    public String getModuleName() {
        return this.id_1305;
    }

    private static String[] ku0q3o9k2i9(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String byczf51d9js8m(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1381656042 ^ var2 - var5) + id_1108, 10) ^ id_1306 + var5 * -1172062861);
        }

        return new String(var4);
    }
}
