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

public class TargetFilter implements ClientAccess {
    private boolean id_6056 = false;
    private boolean id_6057 = false;
    private boolean id_6058 = false;
    private boolean id_6059 = false;
    private boolean id_6060 = false;
    private boolean Cls_713 = false;
    private boolean id_6061 = false;
    private float id_6062 = -1.0F;
    private Comparator<Entity> comparator = (a, b) -> 0;

    public boolean id_4588(Entity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (mc.player == null || mc.world == null || entity == null) {
            return false;
        }

        if (entity instanceof LivingEntity && entity != mc.player) {
            if (entity instanceof LivingEntity entity2 && entity2.isDead()) {
                return false;
            } else {
                if (!this.id_6068(entity)) {
                    return false;
                }

                if (entity instanceof ArmorStandEntity) {
                    return this.id_6061;
                }

                if (!this.id_6059 && entity.isInvisible()) {
                    return false;
                }

                if (entity instanceof PlayerEntity player) {
                    boolean friend = Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString());
                    if (!this.Cls_713 && friend) {
                        return false;
                    } else {
                        boolean var5 = this.id_3026(player);
                        if (!this.id_6056 && !this.id_6060) {
                            return false;
                        } else if (this.id_6056 && this.id_6060) {
                            return true;
                        } else {
                            return this.id_6060 ? var5 : !var5;
                        }
                    }
                } else if (entity instanceof AnimalEntity) {
                    return this.id_6057;
                } else {
                    return entity instanceof MobEntity ? this.id_6058 : false;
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

    private boolean id_3026(PlayerEntity player) {
        for (ItemStack stack : player.getAllArmorItems()) {
            if (stack != null && !stack.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public boolean id_6079() {
        return this.id_6057;
    }

    public boolean id_6068(Entity entity) {
        return this.id_6077() <= 0.0F ? true : entity.distanceTo(mc.player) <= this.id_6077();
    }

    public Comparator getComparator() {
        return this.comparator;
    }
}
