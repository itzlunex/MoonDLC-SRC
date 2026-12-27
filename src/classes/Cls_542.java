package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class Cls_542 extends Cls_395 {
    private final PlayerEntity id_8774;
    private final ItemStack id_8775;

    public Cls_542(PlayerEntity var1, ItemStack var2) {
        this.id_8774 = var1;
        this.id_8775 = var2;
    }

    public PlayerEntity id_3435() {
        return this.id_8774;
    }

    public ItemStack id_7155() {
        return this.id_8775;
    }

    private static String[] y9tmklh3h92td(String var0) {
        return var0.split("\u0003\u001e", -1);
    }
}
