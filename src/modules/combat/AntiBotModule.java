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

@ModuleInfo(name = "Anti Bot", category = ModuleCategory.COMBAT, desc = "Detects fake combat bots")
public class AntiBotModule extends ModuleBase {
    public static CopyOnWriteArrayList<PlayerEntity> players = new CopyOnWriteArrayList<>();
    private static Set<UUID> newKeySet = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Map<UUID, Integer> map = new HashMap<>();
    private final BooleanSetting removeFromWorld = new BooleanSetting(this, "Remove From World").defaultValue(false);
    private final SliderSetting confirmTicks = new SliderSetting(this, "Confirm Ticks").min(1.0F).max(10.0F).step(1.0F).defaultValue(2.0F);
    private final BooleanSetting armorCheck = new BooleanSetting(this, "Armor Check").defaultValue(true);
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_5406 = -1787021017;
    private static final int id_5407 = -24447795;

    @Override
    public void onDisable() {
        this.reset();
    }

    private void onTick(TickEvent event) {
        if (mc.player != null) {
            if (mc.world != null) {
                this.id_5410();
                this.id_5293();
                return;
            }
        }

        this.reset();
    }

    public void reset() {
        this.map.clear();
        newKeySet.clear();
        players.clear();
    }

    public static boolean id_5412(LivingEntity entity2) {
        return entity2 instanceof PlayerEntity entity && isBot(entity);
    }

    private boolean id_1569(PlayerEntity player) {
        if (player != null && player != mc.player && player.isAlive() && !player.isSpectator()) {
            String name = player.getName().getString();
            if (name.contains("NPC") || name.startsWith("[ZNPC]") || Moondlc.getInstance().getFriendManager().isFriend(name)) {
                return false;
            }

            if (!this.armorCheck.isEnabled()) {
                return false;
            }

            ItemStack armorStack = player.getInventory().getArmorStack(0);
            ItemStack armorStack2 = player.getInventory().getArmorStack(1);
            ItemStack armorStack3 = player.getInventory().getArmorStack(2);
            ItemStack armorStack4 = player.getInventory().getArmorStack(3);
            boolean var7 = !armorStack.isEmpty() && !armorStack2.isEmpty() && !armorStack3.isEmpty() && !armorStack4.isEmpty();
            boolean var8 = armorStack.isEnchantable() && armorStack2.isEnchantable() && armorStack3.isEnchantable() && armorStack4.isEnchantable();
            boolean var9 = this.isOf(armorStack) && this.isOf(armorStack2) && this.isOf(armorStack3) && this.isOf(armorStack4);
            boolean var10 = player.getOffHandStack().isEmpty();
            boolean var11 = !player.getMainHandStack().isEmpty();
            boolean var12 = !armorStack.isDamaged() && !armorStack2.isDamaged() && !armorStack3.isDamaged() && !armorStack4.isDamaged();
            boolean var13 = player.getHungerManager().getFoodLevel() == 20;
            return var7 && var8 && var9 && var10 && var11 && var12 && var13;
        } else {
            return false;
        }
    }

    private void id_5293() {
        players.removeIf(AntiBotModule::id_5427);

        for (UUID uuid : newKeySet) {
            PlayerEntity playerByUuid = mc.world.getPlayerByUuid(uuid);
            if (playerByUuid != null && !players.contains(playerByUuid)) {
                players.add(playerByUuid);
            }
        }
    }

    private static boolean id_5428(Set uuids, UUID varU) {
        return !uuids.contains(varU);
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (event.getPacket() instanceof PlayerRemoveS2CPacket packet) {
            packet.profileIds().forEach(this::id_4934);
        }
    }

    private void id_5410() {
        HashSet<UUID> uuids = new HashSet<>();

        for (PlayerEntity player : mc.world.getPlayers()) {
            if (player != null && player != mc.player) {
                UUID uuid = player.getUuid();
                uuids.add(uuid);
                if (this.id_1569(player)) {
                    int var5 = this.map.merge(uuid, 1, Integer::sum);
                    if (var5 >= this.confirmTicks.getValue()) {
                        newKeySet.add(uuid);
                        if (this.removeFromWorld.isEnabled()) {
                            player.setRemoved(RemovalReason.DISCARDED);
                            player.onRemoved();
                        }
                    }
                } else {
                    this.map.remove(uuid);
                    newKeySet.remove(uuid);
                }
            }
        }

        this.map.keySet().removeIf(varU -> id_5430(uuids, varU));
        newKeySet.removeIf(varU -> id_5428(uuids, varU));
    }

    private static boolean id_5427(PlayerEntity player) {
        return mc.world.getPlayerByUuid(player.getUuid()) == null || !newKeySet.contains(player.getUuid());
    }

    private static boolean id_5430(Set uuids, UUID varU) {
        return !uuids.contains(varU);
    }

    private boolean isOf(ItemStack armorStack) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return armorStack.isOf(Items.LEATHER_BOOTS)
            || armorStack.isOf(Items.LEATHER_LEGGINGS)
            || armorStack.isOf(Items.LEATHER_CHESTPLATE)
            || armorStack.isOf(Items.LEATHER_HELMET)
            || armorStack.isOf(Items.IRON_BOOTS)
            || armorStack.isOf(Items.IRON_LEGGINGS)
            || armorStack.isOf(Items.IRON_CHESTPLATE)
            || armorStack.isOf(Items.IRON_HELMET);
    }

    private static boolean id_5434(UUID uuid, PlayerEntity varP) {
        return varP.getUuid().equals(uuid);
    }

    private void id_4934(UUID uuid) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.map.remove(uuid);
        newKeySet.remove(uuid);
        players.removeIf(varP -> id_5434(uuid, varP));
    }

    public static boolean id_5435(UUID uuid) {
        return newKeySet.contains(uuid);
    }

    public static boolean id_5436(Entity entity2) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return entity2 instanceof PlayerEntity entity && isBot(entity);
        }
    }

    public static boolean isBot(int var0) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return MinecraftClient.getInstance().world == null ? false : MinecraftClient.getInstance().world.getEntityById(var0) instanceof PlayerEntity entity && isBot(entity);
        }
    }

    public static boolean isBot(PlayerEntity entity) {
        return entity != null && newKeySet.contains(entity.getUuid());
    }
}
