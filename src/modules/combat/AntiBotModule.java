package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.entity.Entity.RemovalReason;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Anti Bot", category = ModuleCategory.id_2772, desc = "Detects fake combat bots")
public class AntiBotModule extends ModuleBase {
    public static CopyOnWriteArrayList<PlayerEntity> id_5397 = new CopyOnWriteArrayList<>();
    private static Set<UUID> id_5398 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Map<UUID, Integer> id_5399 = new HashMap<>();
    private final Cls_214 id_5400 = new Cls_214(this, "Remove From World").id_0305(false);
    private final Cls_366 id_5401 = new Cls_366(this, "Confirm Ticks").id_0154(1.0F).id_0155(10.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_214 id_5402 = new Cls_214(this, "Armor Check").id_0305(true);
    private final Cls_255<Cls_261> id_5403 = this::id_5404;
    private final Cls_255<Cls_024> id_5405 = this::id_4729;
    private static final int id_5406 = -1787021017;
    private static final int id_5407 = -24447795;

    @Override
    public void nc() {
        this.id_2615();
    }

    private void id_4729(Cls_024 var1) {
        if (mc.player != null) {
            if (mc.world != null) {
                this.id_5410();
                this.id_5293();
                return;
            }
        }

        this.id_2615();
    }

    public void id_2615() {
        this.id_5399.clear();
        id_5398.clear();
        id_5397.clear();
    }

    public static boolean id_5412(LivingEntity var0) {
        return var0 instanceof PlayerEntity var1 && id_3137(var1);
    }

    private boolean id_1569(PlayerEntity var1) {
        if (var1 != null && var1 != mc.player && var1.isAlive() && !var1.isSpectator()) {
            String var2 = var1.getName().getString();
            if (var2.contains("NPC") || var2.startsWith("[ZNPC]") || Moondlc.getInstance().getFriendManager().id_0177(var2)) {
                return false;
            }

            if (!this.id_5402.id_0179()) {
                return false;
            }

            ItemStack var3 = var1.getInventory().getArmorStack(0);
            ItemStack var4 = var1.getInventory().getArmorStack(1);
            ItemStack var5 = var1.getInventory().getArmorStack(2);
            ItemStack var6 = var1.getInventory().getArmorStack(3);
            boolean var7 = !var3.isEmpty() && !var4.isEmpty() && !var5.isEmpty() && !var6.isEmpty();
            boolean var8 = var3.isEnchantable() && var4.isEnchantable() && var5.isEnchantable() && var6.isEnchantable();
            boolean var9 = this.id_5424(var3) && this.id_5424(var4) && this.id_5424(var5) && this.id_5424(var6);
            boolean var10 = var1.getOffHandStack().isEmpty();
            boolean var11 = !var1.getMainHandStack().isEmpty();
            boolean var12 = !var3.isDamaged() && !var4.isDamaged() && !var5.isDamaged() && !var6.isDamaged();
            boolean var13 = var1.getHungerManager().getFoodLevel() == (20);
            return var7 && var8 && var9 && var10 && var11 && var12 && var13;
        } else {
            return false;
        }
    }

    private void id_5293() {
        id_5397.removeIf(AntiBotModule::id_5427);

        for (UUID var2 : id_5398) {
            PlayerEntity var3 = mc.world.getPlayerByUuid(var2);
            if (var3 != null && !id_5397.contains(var3)) {
                id_5397.add(var3);
            }
        }
    }

    private static boolean id_5428(Set var0, UUID var1) {
        return !var0.contains(var1);
    }

    private void id_5404(Cls_261 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_1704() instanceof PlayerRemoveS2CPacket var2) {
            var2.profileIds().forEach(this::id_4934);
        }
    }

    private void id_5410() {
        HashSet<UUID> var1 = new HashSet<>();

        for (PlayerEntity var3 : mc.world.getPlayers()) {
            if (var3 != null && var3 != mc.player) {
                UUID var4 = var3.getUuid();
                var1.add(var4);
                if (this.id_1569(var3)) {
                    int var5 = this.id_5399.merge(var4, 1, Integer::sum);
                    if (var5 >= this.id_5401.id_0175()) {
                        id_5398.add(var4);
                        if (this.id_5400.id_0179()) {
                            var3.setRemoved(RemovalReason.DISCARDED);
                            var3.onRemoved();
                        }
                    }
                } else {
                    this.id_5399.remove(var4);
                    id_5398.remove(var4);
                }
            }
        }

        this.id_5399.keySet().removeIf(varU -> id_5430(var1, varU));
        id_5398.removeIf(varU -> id_5428(var1, varU));
    }

    private static boolean id_5427(PlayerEntity var0) {
        return mc.world.getPlayerByUuid(var0.getUuid()) == null || !id_5398.contains(var0.getUuid());
    }

    private static boolean id_5430(Set var0, UUID var1) {
        return !var0.contains(var1);
    }

    private boolean id_5424(ItemStack var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var1.isOf(Items.LEATHER_BOOTS)
            || var1.isOf(Items.LEATHER_LEGGINGS)
            || var1.isOf(Items.LEATHER_CHESTPLATE)
            || var1.isOf(Items.LEATHER_HELMET)
            || var1.isOf(Items.IRON_BOOTS)
            || var1.isOf(Items.IRON_LEGGINGS)
            || var1.isOf(Items.IRON_CHESTPLATE)
            || var1.isOf(Items.IRON_HELMET);
    }

    private static boolean id_5434(UUID var0, PlayerEntity var1) {
        return var1.getUuid().equals(var0);
    }

    private void id_4934(UUID var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_5399.remove(var1);
        id_5398.remove(var1);
        id_5397.removeIf(varP -> id_5434(var1, varP));
    }

    public static boolean id_5435(UUID var0) {
        return id_5398.contains(var0);
    }

    public static boolean id_5436(Entity var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var0 instanceof PlayerEntity var1 && id_3137(var1);
        }
    }

    public static boolean id_5439(int var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return MinecraftClient.getInstance().world == null ? false : MinecraftClient.getInstance().world.getEntityById(var0) instanceof PlayerEntity var2 && id_3137(var2);
        }
    }

    public static boolean id_3137(PlayerEntity var0) {
        return var0 != null && id_5398.contains(var0.getUuid());
    }
}
