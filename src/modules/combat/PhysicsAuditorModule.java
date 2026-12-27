package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "Physics Auditor", category = ModuleCategory.COMBAT, desc = "Enterprise-grade real-time Polar AntiCheat & ML behavioral auditor for Aura debugging")
public class PhysicsAuditorModule extends ModuleBase {
    public final BooleanSetting aimKinematicsJerkBZier = new BooleanSetting(this, "Aim Kinematics (Jerk/Bézier)").defaultValue(true);
    public final BooleanSetting postAttackPostDefault = new BooleanSetting(this, "Post-Attack (post(default))").defaultValue(true);
    public final BooleanSetting gcdSensitivity = new BooleanSetting(this, "GCD & Sensitivity").defaultValue(true);
    public final BooleanSetting mlEntropyLock = new BooleanSetting(this, "ML & Entropy / Lock").defaultValue(true);
    public final BooleanSetting combatReachRaycast = new BooleanSetting(this, "Combat / Reach / Raycast").defaultValue(true);
    public final BooleanSetting clickerDistribution = new BooleanSetting(this, "Clicker Distribution").defaultValue(true);
    public final BooleanSetting protocolOrder = new BooleanSetting(this, "Protocol & Order").defaultValue(true);
    public final BooleanSetting movementGravity = new BooleanSetting(this, "Movement & Gravity").defaultValue(true);
    public final ModeSetting strictnessProfile = new ModeSetting(this, "Strictness Profile");
    public final ModeOption polarEnterprise = new ModeOption(this.strictnessProfile, "Polar Enterprise").select();
    public final ModeOption strict = new ModeOption(this.strictnessProfile, "Strict");
    public final ModeOption standard = new ModeOption(this.strictnessProfile, "Standard");
    public final ModeOption lenient = new ModeOption(this.strictnessProfile, "Lenient");
    public final BooleanSetting chatAlerts = new BooleanSetting(this, "Chat Alerts").defaultValue(true);
    public final BooleanSetting soundAlert = new BooleanSetting(this, "Sound Alert").defaultValue(true);
    public final BooleanSetting telemetryHud = new BooleanSetting(this, "Telemetry HUD").defaultValue(true);
    public final BooleanSetting fixAdviceInChat = new BooleanSetting(this, "Fix Advice in Chat").defaultValue(true);
    public final SliderSetting vlBufferThreshold = new SliderSetting(this, "VL Buffer Threshold").min(1.0F).max(5.0F).step(1.0F).defaultValue(1.0F);
    private final AimSnapCheck aimSnapCheck = new AimSnapCheck();
    private final SensitivityGcdCheck sensitivityGcdCheck = new SensitivityGcdCheck();
    private final NeuralAimCheck neuralAimCheck = new NeuralAimCheck();
    private final PacketOrderCheck packetOrderCheck = new PacketOrderCheck();
    private final ClickPatternCheck clickPatternCheck = new ClickPatternCheck();
    private final MovementCheck movementCheck = new MovementCheck();
    private float yaw = 0.0F;
    private float pitch = 0.0F;
    private boolean id_5336 = false;
    private final Map<String, Float> map = new HashMap<>();
    private final Map map2 = new HashMap();
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_5342 = 234282884;
    private static final int id_5343 = -1237121080;

    @Override
    public void onEnable() {
        this.resetChecks();
        this.sendMessage("§aEnabled§f. Polar Enterprise ML, Kinematics, Protocol & Statistical Auditing active.");
    }

    @Override
    public void onDisable() {
        this.resetChecks();
    }

    private void onTick(TickEvent event) {
        ClientPlayerEntity player = mc.player;
        if (player != null && mc.world != null) {
            if (!this.id_5336) {
                this.yaw = player.getYaw();
                this.pitch = player.getPitch();
                this.id_5336 = true;
            }

            this.packetOrderCheck.id_5348(player);
            if (!this.map.isEmpty()) {
                this.map.entrySet().removeIf(PhysicsAuditorModule::id_5349);
            }
        }
    }

    private void onPacketSend(PacketSendEvent event) {
        ClientPlayerEntity player = mc.player;
        if (player != null && mc.world != null && this.id_5336) {
            Packet packet = event.getPacket();
            String text = this.strictnessProfile.getSelected() != null ? this.strictnessProfile.getSelected().getName() : "Polar Enterprise";
            if (packet instanceof PlayerMoveC2SPacket packet2) {
                if (packet2.changesLook()) {
                    float yaw = packet2.getYaw(this.yaw);
                    float pitch = packet2.getPitch(this.pitch);
                    float var8 = MathHelper.wrapDegrees(yaw - this.yaw);
                    float var9 = pitch - this.pitch;
                    if (this.aimKinematicsJerkBZier.isEnabled() || this.postAttackPostDefault.isEnabled()) {
                        List list = this.aimSnapCheck.id_5350(player, var8, var9, text, false);
                        this.accumulateViolations(list);
                    }

                    if (this.gcdSensitivity.isEnabled()) {
                        List list = this.sensitivityGcdCheck.id_0009(mc, var8, var9, text);
                        this.accumulateViolations(list);
                    }

                    if (this.mlEntropyLock.isEnabled()) {
                        LivingEntity entity = this.getEntity();
                        List list = this.neuralAimCheck.id_3315(player, entity, yaw, pitch, var8, var9, text);
                        this.accumulateViolations(list);
                    }

                    this.yaw = yaw;
                    this.pitch = pitch;
                }

                if (this.movementGravity.isEnabled()) {
                    List list = this.movementCheck.id_5352(mc, player, packet2, text);
                    this.accumulateViolations(list);
                }
            }

            if (packet instanceof PlayerInteractEntityC2SPacket) {
                this.aimSnapCheck.id_5353(this.yaw, this.pitch);
                this.neuralAimCheck.id_3314(this.yaw);
                if (this.clickerDistribution.isEnabled()) {
                    List list = this.clickPatternCheck.id_5214(text);
                    this.accumulateViolations(list);
                }
            }

            if (this.combatReachRaycast.isEnabled() || this.protocolOrder.isEnabled()) {
                List list = this.packetOrderCheck.id_5354(mc, packet, text);
                this.accumulateViolations(list);
            }
        }
    }

    private void onRender2D(Render2DEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.telemetryHud.isEnabled() && mc.player != null && mc.textRenderer != null) {
            ClientDrawContext context = event.getContext();
            int x = 6;
            int y = 50;
            int var5 = 210;
            int var6 = 138;
            context.fill(x, y, x + var5, y + var6, -804121574);
            context.fill(x, y, x + var5, y + 1, -11905688);
            context.fill(x, y, x + 1, y + var6, -11905688);
            context.fill(x + var5 - 1, y, x + var5, y + var6, -11905688);
            context.fill(x, y + var6 - 1, x + var5, y + var6, -11905688);
            context.drawText(
                mc.textRenderer,
                "§6[Polar ML Auditor] §7Telemetry",
                x + 6,
                y + 5,
                16777215,
                true
            );
            context.drawText(
                mc.textRenderer,
                "§8Profile: §f" + (this.strictnessProfile.getSelected() != null ? this.strictnessProfile.getSelected().getName() : "Polar"),
                x + 120,
                y + 5,
                16777215,
                true
            );
            context.fill(
                x + 4, y + 16, x + var5 - 4, y + -801809706 + 801809723, -13813944
            );
            int y2 = y + 556415562 + -556415541;
            int var8 = 11;
            float y3 = this.aimSnapCheck.y;
            String text = y3 > 120.0F
                ? "§c"
                : (y3 > 80.0F ? "§e" : "§a");
            context.drawText(mc.textRenderer, "Angular Jerk (j):", x + 6, y2, 13421772, true);
            context.drawText(
                mc.textRenderer, String.format("%s%.1f°/t²", text, y3), x + 130, y2, 16777215, true
            );
            y2 += var8;
            float y22 = this.aimSnapCheck.y2;
            String text2 = y22 > 0.99F
                ? "§c"
                : (y22 > 0.97F ? "§e" : "§a");
            context.drawText(
                mc.textRenderer,
                "Bézier Linearity (R²):",
                x + 6,
                y2,
                13421772,
                true
            );
            context.drawText(
                mc.textRenderer, String.format("%s%.4f", text2, y22), x + 130, y2, 16777215, true
            );
            y2 += var8;
            float y222 = this.aimSnapCheck.y22;
            String text3 = y222 < 0.15F
                ? "§c"
                : (y222 < 0.35F ? "§e" : "§a");
            context.drawText(
                mc.textRenderer, "Post-Attack Ratio (R):", x + 6, y2, 13421772, true
            );
            context.drawText(
                mc.textRenderer, String.format("%s%.3f", text3, y222), x + 130, y2, 16777215, true
            );
            y2 += var8;
            float var15 = this.sensitivityGcdCheck.y * 100.0F;
            String text4 = var15 > 10.0F
                ? "§c"
                : (var15 > 5.0F ? "§e" : "§a");
            context.drawText(mc.textRenderer, "GCD Error (%):", x + 6, y2, 13421772, true);
            context.drawText(mc.textRenderer, String.format("%s%.1f%%", text4, var15), x + 130, y2, 16777215, true);
            y2 += var8;
            float y23 = this.neuralAimCheck.y2;
            String text5 = y23 > 2.8F ? "§c" : (y23 > 2.5F ? "§e" : "§a");
            context.drawText(mc.textRenderer, "Noise Entropy (H):", x + 6, y2, 13421772, true);
            context.drawText(mc.textRenderer, String.format("%s%.2f", text5, y23), x + 130, y2, 16777215, true);
            y2 += var8;
            float y32 = this.neuralAimCheck.y3;
            String text6 = y32 < 0.025F
                ? "§c"
                : (y32 < 0.06F ? "§e" : "§a");
            context.drawText(mc.textRenderer, "Target Lock Var (σ²):", x + 6, y2, 13421772, true);
            context.drawText(
                mc.textRenderer,
                String.format("%s%.4f", text6, y32),
                x + 130,
                y2,
                16777215,
                true
            );
            y2 += var8;
            double var21 = this.clickPatternCheck.id_5202;
            double var23 = this.clickPatternCheck.id_2070;
            String text7 = var21 < -1.0 ? "§c" : (var21 < 0.0 ? "§e" : "§a");
            context.drawText(
                mc.textRenderer, "Kurtosis / Skew:", x + 590895201 + -590895195, y2, 13421772, true
            );
            context.drawText(
                mc.textRenderer, String.format("%s%.2f §7/ §f%.2f", text7, var21, var23), x + 130, y2, 16777215, true
            );
            y2 += var8;
            long y4 = this.packetOrderCheck.y;
            String text8 = y4 > 0L && y4 < 30L
                ? "§c"
                : (y4 < 55L && y4 > 0L ? "§e" : "§a");
            context.drawText(mc.textRenderer, "Bot-8 Delay (ms):", x + 6, y2, 13421772, true);
            context.drawText(mc.textRenderer, String.format("%s%dms", text8, y4), x + 1242248632 + -1242248502, y2, 16777215, true);
            y2 += var8;
            double y232 = this.packetOrderCheck.y23;
            String text9 = y232 > 45.0
                ? "§c"
                : (y232 > 15.0 ? "§e" : "§a");
            context.drawText(mc.textRenderer, "Silent Move Angle:", x + 6, y2, 13421772, true);
            context.drawText(
                mc.textRenderer,
                String.format("%s%.1f°", text9, y232),
                x + 130,
                y2,
                16777215,
                true
            );
        }
    }

    private void resetChecks() {
        if (!LauncherSession.isTampered()) {
            this.id_5336 = false;
            this.aimSnapCheck.reset();
            this.sensitivityGcdCheck.reset();
            this.neuralAimCheck.reset();
            this.packetOrderCheck.reset();
            this.clickPatternCheck.reset();
            this.movementCheck.reset();
            this.map.clear();
            this.map2.clear();
            return;
        }

        throw null;
    }

    private LivingEntity getEntity() {
        AuraModule auraModule = AuraModule.getInstance();
        return auraModule != null && auraModule.isEnabled() ? auraModule.getTarget() : null;
    }

    private void accumulateViolations(List<AuditorViolation> auditorViolations) {
        if (auditorViolations != null && !auditorViolations.isEmpty()) {
            float vlBufferThreshold = this.vlBufferThreshold.getCurrentValue();

            for (AuditorViolation auditorViolation : auditorViolations) {
                String text = auditorViolation.getText();
                float var6 = this.map.getOrDefault(text, 0.0F) + auditorViolation.id_5370();
                this.map.put(text, var6);
                if (var6 >= vlBufferThreshold) {
                    this.alertViolation(auditorViolation, var6);
                }
            }
        }
    }

    private void sendMessage(String text) {
        if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§8[§6PhysicsAuditor§8] §f" + text), false);
        }
    }

    private void alertViolation(AuditorViolation auditorViolation, float var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        long now = System.currentTimeMillis();
        String text = auditorViolation.getText() + "_" + auditorViolation.getViolationSeverity();
        Long map2 = (Long)this.map2.get(text);
        if (map2 == null || now - map2 >= 1400L) {
            this.map2.put(text, now);
            if (this.chatAlerts.isEnabled() && mc.player != null) {
                String string = auditorViolation.computeBuilder(this.fixAdviceInChat.isEnabled());
                mc.player.sendMessage(Text.literal(string), false);
            }

            if (this.soundAlert.isEnabled() && mc.player != null && mc.world != null) {
                mc.world
                    .playSound(
                        mc.player,
                        mc.player.getX(),
                        mc.player.getY(),
                        mc.player.getZ(),
                        (SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(),
                        SoundCategory.PLAYERS,
                        0.7F,
                        1.85F
                    );
            }
        }
    }

    private static boolean id_5349(Entry entry) {
        float var1 = (Float)entry.getValue() - 0.05F;
        if (var1 <= 0.0F) {
            return true;
        }

        entry.setValue(var1);
        return false;
    }
}
