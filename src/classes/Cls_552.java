package us.m0vy.moondlc.m0vyguard;

public final class Cls_552 {
    public final Cls_349 id_4617;
    public final Cls_349 id_4618;

    public Cls_552(Cls_349 primary, Cls_349 secondary) {
        this.id_4617 = primary;
        this.id_4618 = secondary;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_552 that)) return false;
        return java.util.Objects.equals(this.id_4617, that.id_4617) && java.util.Objects.equals(this.id_4618, that.id_4618);
    }

    @Override
    public final String toString() {
        return "Cls_552[" + "id_4617=" + this.id_4617 + ", " + "id_4618=" + this.id_4618 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4617, this.id_4618);
    }

    public Cls_349 primary() {
        return this.id_4617;
    }

    public Cls_349 secondary() {
        return this.id_4618;
    }

    private static String[] fdavt12up(String var0) {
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
