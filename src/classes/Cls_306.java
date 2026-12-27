package us.m0vy.moondlc.m0vyguard;

public final class Cls_306 {
    private float lineHeight;
    private float ascender;
    private float descender;

    private static String[] txcsqbnt4795v(String var0) {
        return var0.split("\u0002\u0014", -1);
    }

    public float descender() {
        return this.descender;
    }

    public float lineHeight() {
        return this.lineHeight;
    }

    public float ascender() {
        return this.ascender;
    }

    public float baselineHeight() {
        return this.lineHeight + this.descender;
    }
}
