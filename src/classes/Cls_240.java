package us.m0vy.moondlc.m0vyguard;

public enum Cls_240 {
    id_0652,
    id_0651,
    id_0653;

    private static final Cls_240[] Cls_221 = $values();

    private static Cls_240[] $values() {
        return new Cls_240[]{id_0652, id_0651, id_0653};
    }

    private static String[] se8m32zcnyaxjf(String var0) {
        return var0.split("\u0001\u001e", -1);
    }

    private static String[] iy7dm0enqwvee(String var0) {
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
