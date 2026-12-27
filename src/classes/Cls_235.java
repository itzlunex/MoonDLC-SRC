package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.LivingEntity;

public class Cls_235 extends Cls_395 {
    private final LivingEntity id_4728;
    private final DamageSource id_4793;

    public Cls_235(LivingEntity var1, DamageSource var2) {
        this.id_4728 = var1;
        this.id_4793 = var2;
    }

    private static String[] ab2p8xmyz49g5(String var0) {
        return var0.split("\b\u000e", -1);
    }

    public DamageSource id_4148() {
        return this.id_4793;
    }

    public LivingEntity id_4794() {
        return this.id_4728.getPrimeAdversary();
    }

    public LivingEntity id_4797() {
        return this.id_4728;
    }
}
