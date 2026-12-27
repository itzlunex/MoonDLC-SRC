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

    private static boolean id_5409(PlayerEntity var0) {
        return var0.isAlive();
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

    private static UUID id_5411(PlayerEntity var0) {
        return var0.getUuid();
    }

    public static boolean id_5412(LivingEntity var0) {
        return var0 instanceof PlayerEntity var1 && id_3137(var1);
    }

    private boolean id_1569(PlayerEntity var1) {
        if (var1 != null && var1 != mc.player && id_5409(var1) && !var1.isSpectator()) {
            String var2 = var1.getName().getString();
            if (var2.contains("NPC") || id_5413(var2, "[ZNPC]") || id_5414(id_5415(Moondlc.getInstance()), var2)) {
                return false;
            }

            if (!id_5416(this.id_5402)) {
                return false;
            }

            ItemStack var3 = var1.getInventory().getArmorStack(0);
            ItemStack var4 = id_5417(var1.getInventory(), 1);
            ItemStack var5 = id_5418(var1.getInventory(), 2);
            ItemStack var6 = id_5419(id_2338(var1), 3);
            boolean var7 = !var3.isEmpty() && !id_5420(var4) && !var5.isEmpty() && !var6.isEmpty();
            boolean var8 = id_5421(var3) && id_5422(var4) && var5.isEnchantable() && var6.isEnchantable();
            boolean var9 = id_5423(this, var3) && this.id_5424(var4) && this.id_5424(var5) && this.id_5424(var6);
            boolean var10 = var1.getOffHandStack().isEmpty();
            boolean var11 = !var1.getMainHandStack().isEmpty();
            boolean var12 = !id_5425(var3) && !var4.isDamaged() && !var5.isDamaged() && !id_5426(var6);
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
                UUID var4 = id_5411(var3);
                var1.add(var4);
                if (id_5429(this, var3)) {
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
            id_5432();
        }

        return var1.isOf(Items.LEATHER_BOOTS)
            || var1.isOf(Items.LEATHER_LEGGINGS)
            || var1.isOf(Items.LEATHER_CHESTPLATE)
            || var1.isOf(Items.LEATHER_HELMET)
            || var1.isOf(Items.IRON_BOOTS)
            || id_5433(var1, Items.IRON_LEGGINGS)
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

    private static boolean id_5429(AntiBotModule var0, PlayerEntity var1) {
        return var0.id_1569(var1);
    }

    private static boolean id_5413(String var0, String var1) {
        return var0.startsWith(var1);
    }

    private static Cls_769 id_5415(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static boolean id_5414(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static boolean id_5416(Cls_214 var0) {
        return var0.id_0179();
    }

    public static boolean id_5436(Entity var0) {
        if (id_5437()) {
            throw null;
        } else {
            return var0 instanceof PlayerEntity var1 && id_5438(var1);
        }
    }

    public static boolean id_5439(int var0) {
        if (!Cls_834.id_0021()) {
            id_5440();
            throw null;
        } else {
            return id_5441().world == null ? false : MinecraftClient.getInstance().world.getEntityById(var0) instanceof PlayerEntity var2 && id_5442(var2);
        }
    }

    private static ItemStack id_5417(PlayerInventory var0, int var1) {
        return var0.getArmorStack(var1);
    }

    private static ItemStack id_5418(PlayerInventory var0, int var1) {
        return var0.getArmorStack(var1);
    }

    private static PlayerInventory id_2338(PlayerEntity var0) {
        return var0.getInventory();
    }

    private static String id_5443(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -374031216) + var5 ^ id_5406, 8) ^ var2 + id_5407);
        }

        return new String(var4);
    }

    public static boolean id_3137(PlayerEntity var0) {
        return var0 != null && id_5398.contains(var0.getUuid());
    }

    private static boolean id_5437() {
        return Cls_834.id_0025();
    }

    private static boolean id_5422(ItemStack var0) {
        return var0.isEnchantable();
    }

    private static boolean id_5442(PlayerEntity var0) {
        return id_3137(var0);
    }

    private static void id_5440() {
        Cls_834.id_0022();
    }

    private static boolean id_5426(ItemStack var0) {
        return var0.isDamaged();
    }

    private static void id_5432() {
        Cls_834.id_0022();
    }

    private static ItemStack id_5419(PlayerInventory var0, int var1) {
        return var0.getArmorStack(var1);
    }

    private static boolean id_5421(ItemStack var0) {
        return var0.isEnchantable();
    }

    private static MinecraftClient id_5441() {
        return MinecraftClient.getInstance();
    }

    private static boolean id_5438(PlayerEntity var0) {
        return id_3137(var0);
    }

    private static boolean id_5420(ItemStack var0) {
        return var0.isEmpty();
    }

    private static boolean id_5423(AntiBotModule var0, ItemStack var1) {
        return var0.id_5424(var1);
    }

    private static boolean id_5425(ItemStack var0) {
        return var0.isDamaged();
    }

    private static boolean id_5433(ItemStack var0, Item var1) {
        return var0.isOf(var1);
    }
}
