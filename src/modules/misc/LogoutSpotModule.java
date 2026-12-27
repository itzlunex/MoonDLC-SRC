package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Logout Spot", category = ModuleCategory.MISC, desc = "Displays a ghost where players logged out")
public class LogoutSpotModule extends ModuleBase {
    private final SliderSetting duration = new SliderSetting(this, "Duration")
        .min(10.0F)
        .max(300.0F)
        .step(5.0F)
        .defaultValue(90.0F);
    private final BooleanSetting showFriends = new BooleanSetting(this, "Show Friends").defaultValue(true);
    private final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(true);
    private final ColorSetting playerColor = new ColorSetting(this, "Player Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                82.0F,
                82.0F,
                175.0F
            )
        );
    private final ColorSetting friendColor = new ColorSetting(this, "Friend Color")
        .defaultColor(
            new ClientColor(
                84.0F,
                255.0F,
                126.0F,
                175.0F
            )
        );
    private final Map<UUID, LogoutPlayerRecord> logoutPlayerRecordMap = new ConcurrentHashMap<>();
    private final Map map = new ConcurrentHashMap();
    private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;
    private final EventListener<WorldChangeEvent> worldChangeListener = this::onWorldChange;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_5011 = 830811478;
    private static final int id_5012 = 297578839;

    @Override
    public void onDisable() {
        this.logoutPlayerRecordMap.clear();
        this.map.clear();
    }

    private void addLine(BufferBuilder buffer, Matrix4f matrix, float x, float y, float z, float x2, float y2, float z2, int argb) {
        buffer.vertex(matrix, x, y, z).color(argb);
        buffer.vertex(matrix, x2, y2, z2).color(argb);
    }

    private void drawLogoutPlayerRecord(MatrixStack matrices, LogoutPlayerRecord logoutPlayerRecord, float tickDelta) {
        Color color = new Color((logoutPlayerRecord.friend ? this.friendColor.getColor() : this.playerColor.getColor()).toArgb(), true);
        float var5 = 0.82F + (float)(Math.sin((System.currentTimeMillis() - logoutPlayerRecord.logoutTime) / 180.0) * 0.18000000715255737);
        double var6 = logoutPlayerRecord.width * 0.5;
        double height = logoutPlayerRecord.height;
        Vec3d pos = mc.gameRenderer.getCamera().getPos();
        double var11 = logoutPlayerRecord.position.x - pos.x;
        double y = logoutPlayerRecord.position.y - pos.y;
        double var15 = logoutPlayerRecord.position.z - pos.z;
        Box box = new Box(var11 - var6, y, var15 - var6, var11 + var6, y + height, var15 + var6).expand(0.004 + var5 * 0.004);
        Color color2 = this.createColor(color, Math.min(92, Math.round(color.getAlpha() * 0.23F * var5)));
        Color color3 = this.createColor(color, Math.min(255, Math.round(color.getAlpha() * 0.88F)));
        if (this.throughWalls.isEnabled()) {
            RenderSystem.disableDepthTest();
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.addLine(matrices, box, color2, color3);
        if (this.throughWalls.isEnabled()) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.disableBlend();
    }

    private void addLine(MatrixStack matrices, Box box, Color color2, Color color3) {
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        float x = (float)box.minX;
        float y = (float)box.minY;
        float z = (float)box.minZ;
        float x2 = (float)box.maxX;
        float y2 = (float)box.maxY;
        float z2 = (float)box.maxZ;
        buffer.vertex(matrix, x, y, z2).color(color2.getRGB());
        buffer.vertex(matrix, x2, y, z2).color(color2.getRGB());
        buffer.vertex(matrix, x2, y2, z2).color(color2.getRGB());
        buffer.vertex(matrix, x, y2, z2).color(color2.getRGB());
        buffer.vertex(matrix, x, y, z).color(color2.getRGB());
        buffer.vertex(matrix, x, y2, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y2, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y, z).color(color2.getRGB());
        buffer.vertex(matrix, x, y, z).color(color2.getRGB());
        buffer.vertex(matrix, x, y, z2).color(color2.getRGB());
        buffer.vertex(matrix, x, y2, z2).color(color2.getRGB());
        buffer.vertex(matrix, x, y2, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y2, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y2, z2).color(color2.getRGB());
        buffer.vertex(matrix, x2, y, z2).color(color2.getRGB());
        buffer.vertex(matrix, x, y2, z).color(color2.getRGB());
        buffer.vertex(matrix, x, y2, z2).color(color2.getRGB());
        buffer.vertex(matrix, x2, y2, z2).color(color2.getRGB());
        buffer.vertex(matrix, x2, y2, z).color(color2.getRGB());
        buffer.vertex(matrix, x, y, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y, z).color(color2.getRGB());
        buffer.vertex(matrix, x2, y, z2).color(color2.getRGB());
        buffer.vertex(matrix, x, y, z2).color(color2.getRGB());
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.lineWidth(1.5F);
        BufferBuilder buffer2 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        int rgb = color3.getRGB();
        this.addLine(buffer2, matrix, x, y, z, x2, y, z, rgb);
        this.addLine(buffer2, matrix, x2, y, z, x2, y, z2, rgb);
        this.addLine(buffer2, matrix, x2, y, z2, x, y, z2, rgb);
        this.addLine(buffer2, matrix, x, y, z2, x, y, z, rgb);
        this.addLine(buffer2, matrix, x, y2, z, x2, y2, z, rgb);
        this.addLine(buffer2, matrix, x2, y2, z, x2, y2, z2, rgb);
        this.addLine(buffer2, matrix, x2, y2, z2, x, y2, z2, rgb);
        this.addLine(buffer2, matrix, x, y2, z2, x, y2, z, rgb);
        this.addLine(buffer2, matrix, x, y, z, x, y2, z, rgb);
        this.addLine(buffer2, matrix, x2, y, z, x2, y2, z, rgb);
        this.addLine(buffer2, matrix, x2, y, z2, x2, y2, z2, rgb);
        this.addLine(buffer2, matrix, x, y, z2, x, y2, z2, rgb);
        BufferRenderer.drawWithGlobalProgram(buffer2.end());
    }

    private void onWorldChange(WorldChangeEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.world == null) {
            this.logoutPlayerRecordMap.clear();
        } else {
            long var2 = (long)(this.duration.getValue() * 1000.0F);
            Iterator iterator = this.logoutPlayerRecordMap.entrySet().iterator();

            while (iterator.hasNext()) {
                Entry entry = (Entry)iterator.next();
                LogoutPlayerRecord logoutPlayerRecord = (LogoutPlayerRecord)entry.getValue();
                if (System.currentTimeMillis() - logoutPlayerRecord.logoutTime > var2 || mc.world.getPlayerByUuid((UUID)entry.getKey()) != null) {
                    iterator.remove();
                }
            }

            for (PlayerEntity playerByUuid : mc.world.getPlayers()) {
                if (playerByUuid != mc.player) {
                    this.map.put(playerByUuid.getUuid(), this.createLogoutPlayerSnapshot(playerByUuid));
                }
            }
        }
    }

    private void onPacketReceive(PacketReceiveEvent event) {
        if (event.getPacket() instanceof PlayerRemoveS2CPacket packet && mc.world != null && mc.player != null) {
            for (UUID uuid : packet.profileIds()) {
                PlayerEntity playerByUuid = mc.world.getPlayerByUuid(uuid);
                LogoutPlayerSnapshot logoutPlayerSnapshot = playerByUuid != null ? this.createLogoutPlayerSnapshot(playerByUuid) : (LogoutPlayerSnapshot)this.map.get(uuid);
                if (logoutPlayerSnapshot != null && (mc.player == null || !uuid.equals(mc.player.getUuid())) && (!logoutPlayerSnapshot.friend || this.showFriends.isEnabled())) {
                    this.logoutPlayerRecordMap.put(uuid, new LogoutPlayerRecord(uuid, logoutPlayerSnapshot.name, logoutPlayerSnapshot.position, logoutPlayerSnapshot.width, logoutPlayerSnapshot.height, logoutPlayerSnapshot.friend, System.currentTimeMillis()));
                }
            }
        }
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.logoutPlayerRecordMap.isEmpty()) {
            for (LogoutPlayerRecord logoutPlayerRecord : this.logoutPlayerRecordMap.values()) {
                this.drawLogoutPlayerRecord(event.getMatrices(), logoutPlayerRecord, event.getTickDelta());
            }
        }
    }

    private Color createColor(Color color, int var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, var2)));
    }

    private LogoutPlayerSnapshot createLogoutPlayerSnapshot(PlayerEntity playerByUuid) {
        return new LogoutPlayerSnapshot(
            playerByUuid.getUuid(),
            playerByUuid.getName().getString(),
            playerByUuid.getPos(),
            playerByUuid.getWidth(),
            playerByUuid.getHeight(),
            Moondlc.getInstance().getFriendManager().isFriend(playerByUuid.getName().getString())
        );
    }
}
