package us.m0vy.moondlc.m0vyguard;

public final class Cls_320 {
    public final int id_5764;
    public final int ElytraBoosterModule;

    public Cls_320(int inventorySlot, int hotbarSlot) {
        this.id_5764 = inventorySlot;
        this.ElytraBoosterModule = hotbarSlot;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_320 that)) return false;
        return java.util.Objects.equals(this.id_5764, that.id_5764) && java.util.Objects.equals(this.ElytraBoosterModule, that.ElytraBoosterModule);
    }

    @Override
    public final String toString() {
        return "Cls_320[" + "id_5764=" + this.id_5764 + ", " + "ElytraBoosterModule=" + this.ElytraBoosterModule + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_5764, this.ElytraBoosterModule);
    }

    public int inventorySlot() {
        return this.id_5764;
    }

    public int hotbarSlot() {
        return this.ElytraBoosterModule;
    }

    private static String[] tt6kbolsrt9kot(String var0) {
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
