package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2960;

public class Cls_342 {
    private final Cls_756 id_5361;
    private final Cls_447 id_5606;
    private int id_2695 = 0;
    private boolean id_6087 = true;
    private boolean id_3960 = false;
    private boolean id_6088 = false;

    public Cls_342(class_2960 var1) {
        if (!var1.method_12832().startsWith("textures/")) {
            var1 = class_2960.method_60655(var1.method_12836(), "textures/" + var1.method_12832());
        }

        this.id_5361 = Cls_298.id_5565(var1);
        this.id_5606 = new Cls_447();
    }

    public class_2960 id_2672() {
        return this.id_5361 != null ? this.id_5361.id_5562 : null;
    }

    public void id_2536() {
        if (this.id_5361 != null && this.id_6087 && !this.id_3960) {
            long var1 = this.id_5361.id_6089.id_6090();
            if (this.id_5606.Cls_363(var1)) {
                this.id_6091();
                this.id_5606.id_0237();
            }
        }
    }

    private static String[] r5qs96aakp3q(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_6092() {
        this.id_6087 = false;
        this.id_2695 = 0;
        this.id_3960 = false;
        this.id_6088 = false;
        this.id_5606.id_0237();
    }

    public Cls_828 id_6093() {
        return this.id_5361 != null ? this.id_5361.id_6089 : null;
    }

    public boolean Cls_611() {
        return this.id_6087;
    }

    public void id_6094() {
        this.id_2695 = 0;
        this.id_6087 = true;
        this.id_3960 = false;
        this.id_6088 = true;
        this.id_5606.id_0237();
    }

    public void id_2282(int var1) {
        if (this.id_5361 != null && var1 >= 0 && var1 < this.id_5361.id_5563) {
            this.id_2695 = var1;
            this.id_3960 = false;
        }
    }

    private void id_6091() {
        if (this.id_5361 == null) {
            return;
        }
        this.id_2695++;
        if (this.id_2695 >= this.id_5361.id_5563) {
            if (this.id_6088) {
                this.id_2695 = this.id_5361.id_5563 - 1;
                this.id_3960 = true;
                this.id_6088 = false;
            } else if (this.id_5361.id_6089.id_6095()) {
                this.id_2695 = 0;
            } else {
                this.id_2695 = this.id_5361.id_5563 - 1;
                this.id_3960 = true;
            }
        }
    }

    public void id_6096() {
        this.id_6087 = false;
    }

    public boolean id_6097() {
        return this.id_3960;
    }

    public int id_6098() {
        return this.id_2695;
    }

    public void id_6099() {
        this.id_6087 = true;
        this.id_3960 = false;
        this.id_6088 = false;
    }

    public Cls_397 id_6100() {
        if (this.id_5361 == null) {
            return null;
        }
        if (this.id_6087 && !this.id_3960) {
            this.id_2536();
            return this.id_5361.id_0576(this.id_2695);
        } else {
            return this.id_5361.id_0576(this.id_2695);
        }
    }
}
