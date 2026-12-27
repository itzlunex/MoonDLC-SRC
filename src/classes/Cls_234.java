package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;

public final class Cls_234 {
    @SerializedName("unicode1")
    private int leftChar;
    @SerializedName("unicode2")
    private int rightChar;
    private float advance;

    public float advance() {
        return this.advance;
    }

    private static String[] eoeytti98(String var0) {
        return var0.split("\u0007\u0016", -1);
    }

    public int rightChar() {
        return this.rightChar;
    }

    public int leftChar() {
        return this.leftChar;
    }
}
