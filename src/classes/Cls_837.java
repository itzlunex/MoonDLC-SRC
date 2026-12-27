package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;

public final class Cls_837 {
    @SerializedName("distanceRange")
    private float range;
    private float width;
    private float height;

    public float range() {
        return this.range;
    }

    public float width() {
        return this.width;
    }

    public float height() {
        return this.height;
    }

    private static String[] fc7rg58m(String var0) {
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
