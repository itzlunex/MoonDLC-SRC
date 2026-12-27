package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.GameMode;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public class StaffWidget extends AbstractWidget {
    private final FrameRateGate frameRateGate = new FrameRateGate(false);
    private final Map<String, Float> map = new HashMap<>();
    private List list = new ArrayList();
    private float current2 = -1.0F;
    private float current3 = -1.0F;
    private float current4 = 1.0F;
    private final ModeWidgetSetting emotka = new ModeWidgetSetting("Emotka", List.of("Right", "Left"), "Right");
    private final ModeWidgetSetting playerHeads = new ModeWidgetSetting("Player Heads", List.of("Enabled", "Disabled"), "Enabled");
    private final ModeWidgetSetting showOffline = new ModeWidgetSetting("Show Offline", List.of("Enabled", "Disabled"), "Disabled");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Staffs";
    }

    public StaffWidget() {
        super(230.0F, 210.0F);
        this.widgetSize.onChange(varF -> this.id_7664((Float)varF));
        this.addSetting(this.emotka);
        this.addSetting(this.playerHeads);
        this.addSetting(this.showOffline);
        this.addSetting(this.widgetSize);
    }

    private void id_7664(Float varF) {
        this.getDraggable().setScale(varF);
        DraggableManager.getInstance().save();
    }

    private boolean id_7365(List<StaffEntry> staffEntries, float deltaTime, Entry<String, Float> varE) {
        return staffEntries.stream().noneMatch(varC -> id_10337(varE, varC)) && this.smoothTo(varE.getValue(), 0.0F, deltaTime, 10.0F) < 0.02F;
    }

    @Override
    public void render(MatrixStack matrices) {
        float deltaTime = this.getDeltaTime();
        List<StaffEntry> staffEntries = this.findStaffEntries(deltaTime);
        boolean var4 = staffEntries.isEmpty() && !this.isChatOpen();
        float x = this.computeCurrent(!var4, deltaTime);
        if (!var4 || this.isShown()) {
            if (this.current2 < 0.0F) {
                this.current2 = 80.0F;
            }

            this.current2 = this.smoothTo(this.current2, 84.0F, deltaTime, 12.0F);
            float width2 = this.roundToHalf(this.current2);
            float x3 = this.roundToHalf(this.getDraggable().getX());
            float y = this.roundToHalf(this.getDraggable().getY());
            float var9 = 0.0F;

            for (StaffEntry staffEntry : staffEntries) {
                var9 += 9.5F * this.map.getOrDefault(staffEntry.rawName(), 0.0F);
            }

            float target = 17.0F + var9 + 10.0F - 3.0F;
            if (this.current3 < 0.0F) {
                this.current3 = target;
            }

            this.current3 = this.smoothTo(this.current3, target, deltaTime, 24.0F);
            matrices.push();
            matrices.translate(x3 + width2 / 2.0F, y + this.current3 / 2.0F, 0.0F);
            matrices.scale(x, x, 1.0F);
            matrices.translate(-(x3 + width2 / 2.0F), -(y + this.current3 / 2.0F), 0.0F);
            MaskStack.drawGlass(matrices, x3, y, width2, this.current3, x);
            MaskStack.drawRoundedRect(matrices, x3, y, width2, 16.0F, MaskStack.vector4f, 0.35F, x);
            MaskStack.drawRoundedRect(matrices, x3 + 1.0F, y + 16.0F, width2 - 2.0F, x);
            this.current4 = this.smoothTo(this.current4, this.emotka.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
            MaskStack.render(matrices, x3, y, width2, "StaffList", "S", Fonts.ICOMOON, x, this.current4);
            boolean enabled = this.playerHeads.isSelected("Enabled");
            float var12 = 0.0F;

            for (StaffEntry staffEntry : staffEntries) {
                float alpha = this.map.getOrDefault(staffEntry.rawName(), 0.0F) * x;
                if (!(alpha < 0.05F)) {
                    float var16 = y + 19.6F + var12;
                    float x2 = x3 + 5.0F;
                    if (enabled && mc.getNetworkHandler() != null) {
                        PlayerListEntry playerListEntry = mc.getNetworkHandler().getPlayerListEntry(staffEntry.rawName());
                        if (playerListEntry != null) {
                            Identifier texture = playerListEntry.getSkinTextures().texture();
                            float width = 7.5F;
                            float x22 = x2;
                            float y2 = var16 + 0.8F;
                            float v = 0.125F;
                            float u = 0.625F;
                            Color color = new Color(255, 255, 255, Math.round(255.0F * alpha));
                            RenderHelpers.textureQuadRenderer.render(matrices, x22, y2, width, width, 1.5F, color, v, v, v, v, texture);
                            RenderHelpers.textureQuadRenderer.render(matrices, x22, y2, width, width, 1.5F, color, u, v, v, v, texture);
                            x2 += width + 3.0F;
                        }
                    }

                    String text2 = this.trimToWidth(this.getSfSemiboldFont(), staffEntry.name(), 6.5F, width2 - (x2 - x3) - 34.0F);
                    String text = staffEntry.status().getLabel();
                    this.getSfSemiboldFont().draw(matrices, text2, x2, var16 + 1.2F, 6.5F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                    Color color = this.computeColor(staffEntry.status(), alpha);
                    float width = this.getSfSemiboldFont().getWidth(text, 6.5F);
                    this.getSfSemiboldFont().draw(matrices, text, x3 + width2 - 5.0F - width, var16 + 1.2F, 6.5F, color, 0.0F);
                    var12 += 9.5F * this.map.getOrDefault(staffEntry.rawName(), 0.0F);
                }
            }

            matrices.pop();
            this.getDraggable().setWidth(width2);
            this.getDraggable().setHeight(this.current3);
        }
    }

    private List<StaffEntry> getStaffEntries() {
        if (mc.player != null && mc.player.networkHandler != null) {
            this.frameRateGate.id_7335(15, this::id_10339);
            return this.list;
        } else {
            return List.of();
        }
    }

    private static int id_10340(StaffEntry staffEntry, StaffEntry staffEntry2) {
        int var2 = Integer.compare(staffEntry.status().ordinal(), staffEntry2.status().ordinal());
        return var2 != 0 ? var2 : String.CASE_INSENSITIVE_ORDER.compare(staffEntry.rawName(), staffEntry2.rawName());
    }

    private static boolean id_10337(Entry varE, StaffEntry varC) {
        return varC.rawName().equals(varE.getKey());
    }

    private static boolean Cls_490(String rawName, AbstractClientPlayerEntity varP) {
        return varP.getGameProfile().getName().equals(rawName);
    }

    private void id_10339() {
        ArrayList<StaffEntry> staffEntries = new ArrayList<>();
        HashSet set = new HashSet();

        for (PlayerListEntry playerListEntry : mc.player.networkHandler.getPlayerList()) {
            String rawName = playerListEntry.getProfile().getName();
            if (EntityUtil.id_3208(rawName)) {
                Team scoreboardTeam = playerListEntry.getScoreboardTeam();
                String text = scoreboardTeam != null ? RankPrefixFormatter.replaceAll(scoreboardTeam.getPrefix().getString()) : "";
                if (StaffStorage.getInstance().contains(rawName) || this.id_9858(text.toLowerCase())) {
                    set.add(rawName);
                    StaffStatus status = StaffStatus.ONLINE;
                    if (playerListEntry.getGameMode() == GameMode.SPECTATOR) {
                        status = StaffStatus.GM3;
                    } else if (mc.world != null && mc.world.getPlayers().stream().anyMatch(varP -> Cls_490(rawName, varP))) {
                        status = StaffStatus.NEAR;
                    }

                    staffEntries.add(new StaffEntry(text + rawName, rawName, status));
                }
            }
        }

        if (this.showOffline.isSelected("Enabled")) {
            for (String name : (java.util.Collection<String>)StaffStorage.getInstance().createList()) {
                if (!set.contains(name)) {
                    staffEntries.add(new StaffEntry(name, name, StaffStatus.OFFLINE));
                }
            }
        }

        staffEntries.sort(StaffWidget::id_10340);
        this.list = staffEntries;
    }

    private Color computeColor(StaffStatus status, float alpha) {
        return switch (status.ordinal()) {
            case 0, 1 -> new Color(94, 255, 69, Math.round(255.0F * alpha));
            case 2, 3 -> new Color(255, 82, 82, Math.round(255.0F * alpha));
            case 4 -> new Color(130, 130, 130, Math.round(255.0F * alpha));
            default -> throw new MatchException(null, null);
        };
    }

    private boolean id_9858(String text) {
        String text2 = text.toLowerCase();
        return text2.contains("helper")
            || text2.contains("moder")
            || text2.contains("admin")
            || text2.contains("owner")
            || text2.contains("curator")
            || text2.contains("куратор")
            || text2.contains("модер")
            || text2.contains("админ")
            || text2.contains("хелпер")
            || text2.contains("стажер")
            || text2.contains("staff")
            || text2.contains("developer");
    }

    private List<StaffEntry> findStaffEntries(float deltaTime) {
        List<StaffEntry> staffEntries = this.getStaffEntries();

        for (StaffEntry staffEntry : staffEntries) {
            this.map.put(staffEntry.rawName(), this.smoothTo(this.map.getOrDefault(staffEntry.rawName(), 0.0F), 1.0F, deltaTime, 18.0F));
        }

        this.map.entrySet().removeIf(varE -> this.id_7365(staffEntries, deltaTime, varE));

        for (Entry<String, Float> entry : new ArrayList<>(this.map.entrySet())) {
            boolean var5 = staffEntries.stream().anyMatch(varC -> id_10341(entry, varC));
            if (!var5) {
                this.map.put(entry.getKey(), this.smoothTo(entry.getValue(), 0.0F, deltaTime, 10.0F));
            }
        }

        return staffEntries;
    }

    private static boolean id_10341(Entry entry, StaffEntry varC) {
        return varC.rawName().equals(entry.getKey());
    }
}
