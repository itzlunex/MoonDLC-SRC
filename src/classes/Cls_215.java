package us.m0vy.moondlc.m0vyguard;

public final class Cls_215 {
    public final String id_4417;
    public final String id_4418;
    public final String id_4419;

    public Cls_215(String orig, String big, String small) {
        this.id_4417 = orig;
        this.id_4418 = big;
        this.id_4419 = small;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_215 that)) return false;
        return java.util.Objects.equals(this.id_4417, that.id_4417) && java.util.Objects.equals(this.id_4418, that.id_4418) && java.util.Objects.equals(this.id_4419, that.id_4419);
    }

    @Override
    public final String toString() {
        return "Cls_215[" + "id_4417=" + this.id_4417 + ", " + "id_4418=" + this.id_4418 + ", " + "id_4419=" + this.id_4419 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4417, this.id_4418, this.id_4419);
    }

    public String big() {
        return this.id_4418;
    }

    public String orig() {
        return this.id_4417;
    }

    public String small() {
        return this.id_4419;
    }

    private static String[] supxi55q4282po(String var0) {
        return var0.split("\u0002\u000f", -1);
    }
}
