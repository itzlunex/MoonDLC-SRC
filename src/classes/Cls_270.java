package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.PlayerInput;

public class Cls_270 {
    private final PlayerInput id_5284;
    private boolean id_5285;
    private boolean id_3756;
    private Cls_297 id_5286;

    public Cls_270(PlayerInput var1, boolean var2, boolean var3, Cls_297 var4) {
        this.id_5284 = var1;
        this.id_5285 = var2;
        this.id_3756 = var3;
        this.id_5286 = var4;
    }

    public boolean id_5287() {
        return this.id_3756;
    }

    public void id_1468(boolean var1) {
        this.id_3756 = var1;
    }

    public Cls_297 id_5288() {
        return this.id_5286;
    }

    public void id_5289(boolean var1) {
        this.id_5285 = var1;
    }

    public boolean id_5290() {
        return this.id_5285;
    }

    public PlayerInput id_5291() {
        return this.id_5284;
    }

    private static String[] t8lcieltx(String var0) {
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
