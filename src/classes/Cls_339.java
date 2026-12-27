package us.m0vy.moondlc.m0vyguard;

import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import us.movy.moondlc.Moondlc;

public class Cls_339 implements Cls_412 {
    private boolean id_6056 = false;
    private boolean id_6057 = false;
    private boolean id_6058 = false;
    private boolean id_6059 = false;
    private boolean id_6060 = false;
    private boolean Cls_713 = false;
    private boolean id_6061 = false;
    private float id_6062 = -1.0F;
    private Comparator<Entity> id_6063 = (a, b) -> 0;

    public boolean id_4588(Entity var1) {
        if (!id_0617()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.player == null || mc.world == null || var1 == null) {
            return false;
        }

        if (var1 instanceof LivingEntity && var1 != mc.player) {
            if (var1 instanceof LivingEntity var2 && id_6067(var2)) {
                return false;
            } else {
                if (!this.id_6068(var1)) {
                    return false;
                }

                if (var1 instanceof ArmorStandEntity) {
                    return this.id_6061;
                }

                if (!this.id_6059 && var1.isInvisible()) {
                    return false;
                }

                if (var1 instanceof PlayerEntity var3) {
                    boolean var4 = id_6069(id_6070(id_4713()), id_6071(var3).getString());
                    if (!this.Cls_713 && var4) {
                        return false;
                    } else {
                        boolean var5 = this.id_3026(var3);
                        if (!this.id_6056 && !this.id_6060) {
                            return false;
                        } else if (this.id_6056 && this.id_6060) {
                            return true;
                        } else {
                            return this.id_6060 ? var5 : !var5;
                        }
                    }
                } else if (var1 instanceof AnimalEntity) {
                    return this.id_6057;
                } else {
                    return var1 instanceof MobEntity ? this.id_6058 : false;
                }
            }
        } else {
            return false;
        }
    }

    public boolean id_6072() {
        return this.id_6056;
    }

    public boolean id_6073() {
        return this.id_6058;
    }

    public boolean id_4303() {
        return this.id_6059;
    }

    public boolean id_6074() {
        return this.id_6060;
    }

    public boolean id_6075() {
        return this.Cls_713;
    }

    public boolean id_6076() {
        return this.id_6061;
    }

    public float id_6077() {
        return this.id_6062;
    }

    private boolean id_3026(PlayerEntity var1) {
        for (ItemStack var3 : var1.getAllArmorItems()) {
            if (var3 != null && !id_6078(var3)) {
                return false;
            }
        }

        return true;
    }

    public boolean id_6079() {
        return this.id_6057;
    }

    public boolean id_6068(Entity var1) {
        return this.id_6077() <= 0.0F ? true : var1.distanceTo(mc.player) <= this.id_6077();
    }

    private static boolean id_0617() {
        return Cls_834.id_0021();
    }

    private static Cls_769 id_6070(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static String[] g621gjhe3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Text id_6071(PlayerEntity var0) {
        return var0.getName();
    }

    public Comparator id_5013() {
        return this.id_6063;
    }

    private static String[] id_6081(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6069(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_6078(ItemStack var0) {
        return var0.isEmpty();
    }

    private static Moondlc id_4713() {
        return Moondlc.getInstance();
    }

    private static boolean id_6067(LivingEntity var0) {
        return var0.isDead();
    }
}
