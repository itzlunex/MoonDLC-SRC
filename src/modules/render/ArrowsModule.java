package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Arrows", category = ModuleCategory.RENDER, desc = "Arrows pointing to players")
public class ArrowsModule extends ModuleBase {
    private static ArrowsModule instance;
    private final SliderSetting radius = new SliderSetting(this, "Radius")
        .min(50.0F)
        .max(160.0F)
        .step(1.0F)
        .defaultValue(70.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(10.0F)
        .max(34.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final BooleanSetting dynamic = new BooleanSetting(this, "Dynamic").defaultValue(true);
    private final BooleanSetting nameEnabled = new BooleanSetting(this, "Name").defaultValue(false);
    private final BooleanSetting distance = new BooleanSetting(this, "Distance").defaultValue(false);
    private final ColorSetting neutralColor = new ColorSetting(this, "Neutral color")
        .defaultColor(
            new ClientColor(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final ColorSetting friendColor = new ColorSetting(this, "Friend color")
        .defaultColor(
            new ClientColor(
                94.0F,
                255.0F,
                69.0F,
                255.0F
            )
        );
    private final ColorSetting targetColor = new ColorSetting(this, "Target color")
        .defaultColor(
            new ClientColor(
                255.0F,
                82.0F,
                82.0F,
                255.0F
            )
        );
    private float radius2 = this.radius.getValue();
    private final Map<Object, Float> map = new HashMap<>();
    private static Identifier arrowGpsTexture = Moondlc.id("textures/images/pointers/arrow_gps.png");
    private static Identifier triangleTexture = Moondlc.id("textures/images/pointers/triangle.png");
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_1280 = -1402892554;
    private static final int id_1281 = 1411271707;

    public ArrowsModule() {
        instance = this;
    }

    private float id_1284(UUID uuid, float var2) {
        float var3 = (float)this.map.getOrDefault(uuid, var2);
        float var4 = MathHelper.wrapDegrees(var2 - var3);
        float var5 = 0.08F;
        float var6 = var3 + var4 * var5;
        this.map.put(uuid, (Float)var6);
        return var6;
    }

    public static ArrowsModule getInstance() {
        return instance;
    }

    private void drawCenteredText(ClientDrawContext context, PlayerEntity entity, double x2, double z, ClientColor color2) {
        int scaledWidth = mc.getWindow().getScaledWidth();
        int scaledHeight = mc.getWindow().getScaledHeight();
        MatrixStack matrices = context.getMatrices();
        float x = scaledWidth / 2.0F;
        float y = scaledHeight / 2.0F;
        float var13 = MathHelper.wrapDegrees(this.Cls_225(new Vector2f((float)x2, (float)z)) - mc.player.getYaw());
        float deg = this.id_1284(entity.getUuid(), var13);
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(deg));
        matrices.translate(-x, -y, 0.0F);
        boolean friend = Moondlc.getInstance().getFriendManager().isFriend(entity.getName().getString());
        LivingEntity entity2 = TargetUtil.getEntity();
        boolean var17 = entity2 == entity;
        ClientColor color = friend ? this.friendColor.getColor() : (var17 ? this.targetColor.getColor() : color2);
        this.drawTexture(context, x, y - this.radius2, this.size.getValue(), color, false);
        matrices.pop();
        String text = this.nameEnabled.isEnabled() ? entity.getName().getString() : "";
        String text2 = this.distance.isEnabled() ? String.format("%.1fm", mc.player.distanceTo(entity)) : "";
        if (!text.isEmpty() || !text2.isEmpty()) {
            float var21 = (float)Math.toRadians(deg);
            float var22 = x + (float)Math.sin(var21) * (this.radius2 + 14.0F);
            float var23 = y - (float)Math.cos(var21) * (this.radius2 + 14.0F);
            if (!text.isEmpty() && !text2.isEmpty()) {
                context.drawCenteredText(MsdfFonts.REGULAR.withSize(5.5F), text, var22, var23 - 5.5F, color);
                context.drawCenteredText(MsdfFonts.REGULAR.withSize(5.5F), text2, var22, var23 + 1.5F, color);
            } else {
                String text3 = !text.isEmpty() ? text : text2;
                context.drawCenteredText(MsdfFonts.REGULAR.withSize(5.5F), text3, var22, var23 - 2.5F, color);
            }
        }
    }

    private float Cls_225(Vector2f vector2f) {
        double var2 = 0.0;
        double var4 = 0.0;
        float var6 = 0.0F;

        if (mc.player != null) {
            var2 = vector2f.x - mc.player.getX();
            var4 = vector2f.y - mc.player.getZ();
            var6 = (float)(-(Math.atan2(var2, var4) * 57.29577951308232));
        } else {
            var6 = 0.0F;
        }

        return var6;
    }

    private void onRender2D(Render2DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            float radius = this.radius.getValue();
            if (this.dynamic.isEnabled()) {
                if (mc.currentScreen != null) {
                    radius += 110.0F;
                } else if (mc.player.isSprinting()) {
                    radius += 30.0F;
                } else if (mc.player.getVelocity().horizontalLengthSquared() > 0.001) {
                    radius += 15.0F;
                }
            }

            int scaledWidth = mc.getWindow().getScaledWidth();
            int scaledHeight = mc.getWindow().getScaledHeight();
            float var5 = Math.min(scaledWidth, scaledHeight) / 2.0F - this.size.getValue() / 2.0F - 10.0F;
            radius = Math.min(radius, var5);
            this.radius2 = this.radius2 + (radius - this.radius2) * 0.1F;

            for (PlayerEntity entity : mc.world.getPlayers()) {
                if (!entity.equals(mc.player)) {
                    this.drawCenteredText(event.getContext(), entity, entity.getX(), entity.getZ(), this.neutralColor.getColor());
                }
            }
        }
    }

    public void drawTexture(ClientDrawContext context, float x2, float y, float size, ClientColor color, boolean var6) {
        float width = size + 8.0F;
        Identifier texture = var6 ? triangleTexture : arrowGpsTexture;
        RenderUtil.drawTexture(context.getMatrices(), texture, x2 - width / 2.0F, y, width, width, color);
    }
}
