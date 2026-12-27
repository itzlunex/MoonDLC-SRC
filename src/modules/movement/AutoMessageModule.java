package us.m0vy.moondlc.m0vyguard;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;

@ModuleInfo(name = "Auto Message", category = ModuleCategory.MOVEMENT, desc = "Sends configurable messages for kills, deaths and timer spam")
public class AutoMessageModule extends ModuleBase {
    private final BooleanSetting onKill = new BooleanSetting(this, "On Kill").defaultValue(true);
    private final TextSetting killMessage = new TextSetting(this, "Kill Message").withText("%player% deleted");
    private final BooleanSetting onDeath = new BooleanSetting(this, "On Death").defaultValue(false);
    private final TextSetting deathMessage = new TextSetting(this, "Death Message").withText("nice try %player%");
    private final BooleanSetting spammer = new BooleanSetting(this, "Spammer").defaultValue(false);
    private final SliderSetting spamDelay = new SliderSetting(this, "Spam Delay", this::id_6628)
        .min(1.0F)
        .max(60.0F)
        .step(0.5F)
        .defaultValue(8.0F);
    private final BooleanSetting antiSpam = new BooleanSetting(this, "Anti Spam").defaultValue(true);
    private final Map map = new ConcurrentHashMap();
    private final Random random = new Random();
    private long lastTime2;
    private long lastTime;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<EntityDeathEvent> entityDeathListener = this::onEntityDeath;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_6637 = -2005903156;
    private static final int id_3583 = -1429375589;

    @Override
    public void onDisable() {
        this.map.clear();
        this.lastTime2 = 0L;
        this.lastTime = 0L;
    }

    private boolean id_6628() {
        return !this.spammer.isEnabled();
    }

    private String id_6642() {
        Path resolve = this.resolve();
        this.createMessageFile(resolve);

        try {
            String text = Files.readString(resolve, StandardCharsets.UTF_8).replace("\r", " ").replace("\n", " ").trim();
            return text.isEmpty()
                ? "type your spammer message here"
                : text;
        } catch (IOException exception) {
            return "type your spammer message here";
        }
    }

    private void id_6650() {
        long now = System.currentTimeMillis();
        Iterator iterator = this.map.entrySet().iterator();

        while (iterator.hasNext()) {
            if (now - (Long)((Entry)iterator.next()).getValue() > 12000L) {
                iterator.remove();
            }
        }
    }

    private void onTick(TickEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.id_6650();
        if (this.spammer.isEnabled() && mc.player != null && mc.world != null) {
            long now = System.currentTimeMillis();
            long var4 = (long)(this.spamDelay.getValue() * 1000.0F);
            if (now - this.lastTime >= var4) {
                this.sendDeathMessage(this.id_6642(), mc.player.getName().getString());
                this.lastTime = now;
            }
        }
    }

    private void onEntityDeath(EntityDeathEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null) {
            if (event.getEntity() instanceof PlayerEntity player) {
                if (player == mc.player) {
                    if (this.onDeath.isEnabled()) {
                        String text = "";
                        if (event.getDamageSource().getAttacker() instanceof PlayerEntity player2) {
                            text = player2.getName().getString();
                        } else {
                            text = mc.player.getName().getString();
                        }

                        this.sendDeathMessage(this.deathMessage.getText(), text);
                    }
                } else if (this.onKill.isEnabled()) {
                    Long map = (Long)this.map.get(player.getUuid());
                    if (map != null && System.currentTimeMillis() - map <= 12000L) {
                        this.sendDeathMessage(this.killMessage.getText(), player.getName().getString());
                        this.map.remove(player.getUuid());
                    }
                }
            }
        }
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (event.getTarget() instanceof PlayerEntity player && mc.player != null && player != mc.player) {
            this.map.put(player.getUuid(), System.currentTimeMillis());
        }
    }

    private String getBuilder() {
        String text = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder builder = new StringBuilder(4);

        for (int i = 0; i < 4; i++) {
            builder.append(
                "abcdefghijklmnopqrstuvwxyz0123456789"
                    .charAt(
                        this.random
                            .nextInt(
                                "abcdefghijklmnopqrstuvwxyz0123456789"
                                    .length()
                            )
                    )
            );
        }

        return builder.toString();
    }

    private void sendDeathMessage(String deathMessage, String text) {
        if (mc.player != null && mc.getNetworkHandler() != null) {
            long now = System.currentTimeMillis();
            if (now - this.lastTime2 >= 900L) {
                String text2 = text == null ? "" : text;
                String content = deathMessage.replace("%player%", text2).trim();
                if (!content.isEmpty()) {
                    if (this.antiSpam.isEnabled()) {
                        content = content + " [" + this.getBuilder() + "]";
                    }

                    mc.player.networkHandler.sendChatMessage(content);
                    this.lastTime2 = now;
                }
            }
        }
    }

    private void createMessageFile(Path resolve) {
        try {
            if (LauncherSession.isTampered()) {
                throw null;
            }

            Files.createDirectories(resolve.getParent(), new FileAttribute[0]);
            if (!Files.exists(resolve)) {
                Files.writeString(
                    resolve,
                    "type your spammer message here",
                    StandardCharsets.UTF_8
                );
            }
        } catch (IOException exception) {
        }
    }

    private Path resolve() {
        return MinecraftClient.getInstance()
            .runDirectory
            .toPath()
            .resolve("Moondlc".toLowerCase())
            .resolve("spammer.txt");
    }
}
