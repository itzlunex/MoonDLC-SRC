package us.m0vy.moondlc.m0vyguard;

public final class Cls_377 {
    private final Runnable id_6465;

    public Cls_377(Runnable action) {
        this.id_6465 = action;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_377 that)) return false;
        return java.util.Objects.equals(this.id_6465, that.id_6465);
    }

    @Override
    public final String toString() {
        return "Cls_377[" + "id_6465=" + this.id_6465 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_6465);
    }

    public Runnable action() {
        return this.id_6465;
    }

    public void unsubscribe() {
        this.id_6465.run();
    }

    private static String[] xl8344ciwckyvi(String var0) {
        return var0.split("\u0002\u0019", -1);
    }
}
