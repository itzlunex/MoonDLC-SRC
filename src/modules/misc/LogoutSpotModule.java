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

@ModuleInfo(name = "Logout Spot", category = ModuleCategory.id_2775, desc = "Displays a ghost where players logged out")
public class LogoutSpotModule extends ModuleBase {
    private final Cls_366 id_5006 = new Cls_366(this, "Duration")
        .id_0154(10.0F)
        .id_0155(300.0F)
        .id_0156(5.0F)
        .id_0157(90.0F);
    private final Cls_214 Cls_357 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_214 id_3331 = new Cls_214(this, "Through Walls").id_0305(true);
    private final Cls_208 PearlParticlesModule = new Cls_208(this, "Player Color")
        .id_0303(
            new Cls_349(
                255.0F,
                82.0F,
                82.0F,
                175.0F
            )
        );
    private final Cls_208 id_5007 = new Cls_208(this, "Friend Color")
        .id_0303(
            new Cls_349(
                84.0F,
                255.0F,
                126.0F,
                175.0F
            )
        );
    private final Map<UUID, Cls_051> id_4661 = new ConcurrentHashMap<>();
    private final Map id_2299 = new ConcurrentHashMap();
    private final Cls_255<Cls_261> id_5008 = this::id_3155;
    private final Cls_255<Cls_832> id_1628 = this::id_5009;
    private final Cls_255<Cls_657> Cls_687 = this::id_5010;
    private static final int id_5011 = 830811478;
    private static final int id_5012 = 297578839;

    @Override
    public void nc() {
        this.id_4661.clear();
        this.id_2299.clear();
    }

    private void id_5014(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
        var1.vertex(var2, var3, var4, var5).color(var9);
        var1.vertex(var2, var6, var7, var8).color(var9);
    }

    private void id_1425(MatrixStack var1, Cls_051 var2, float var3) {
        Color var4 = new Color((var2.id_1081 ? this.id_5007.id_0337() : this.PearlParticlesModule.id_0337()).Cls_623(), true);
        float var5 = 0.82F + (float)(Math.sin((System.currentTimeMillis() - var2.id_1082) / 180.0) * 0.18000000715255737);
        double var6 = var2.NoInteractModule * 0.5;
        double var8 = var2.id_1080;
        Vec3d var10 = mc.gameRenderer.getCamera().getPos();
        double var11 = var2.id_1079.x - var10.x;
        double var13 = var2.id_1079.y - var10.y;
        double var15 = var2.id_1079.z - var10.z;
        Box var17 = new Box(var11 - var6, var13, var15 - var6, var11 + var6, var13 + var8, var15 + var6).expand(0.004 + var5 * 0.004);
        Color var18 = this.id_5015(var4, Math.min(92, Math.round(var4.getAlpha() * 0.23F * var5)));
        Color var19 = this.id_5015(var4, Math.min(255, Math.round(var4.getAlpha() * 0.88F)));
        if (this.id_3331.id_0179()) {
            RenderSystem.disableDepthTest();
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.id_5016(var1, var17, var18, var19);
        if (this.id_3331.id_0179()) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.disableBlend();
    }

    private void id_5016(MatrixStack var1, Box var2, Color var3, Color var4) {
        Matrix4f var5 = var1.peek().getPositionMatrix();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        float var7 = (float)var2.minX;
        float var8 = (float)var2.minY;
        float var9 = (float)var2.minZ;
        float var10 = (float)var2.maxX;
        float var11 = (float)var2.maxY;
        float var12 = (float)var2.maxZ;
        var6.vertex(var5, var7, var8, var12).color(var3.getRGB());
        var6.vertex(var5, var10, var8, var12).color(var3.getRGB());
        var6.vertex(var5, var10, var11, var12).color(var3.getRGB());
        var6.vertex(var5, var7, var11, var12).color(var3.getRGB());
        var6.vertex(var5, var7, var8, var9).color(var3.getRGB());
        var6.vertex(var5, var7, var11, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var11, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var8, var9).color(var3.getRGB());
        var6.vertex(var5, var7, var8, var9).color(var3.getRGB());
        var6.vertex(var5, var7, var8, var12).color(var3.getRGB());
        var6.vertex(var5, var7, var11, var12).color(var3.getRGB());
        var6.vertex(var5, var7, var11, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var8, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var11, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var11, var12).color(var3.getRGB());
        var6.vertex(var5, var10, var8, var12).color(var3.getRGB());
        var6.vertex(var5, var7, var11, var9).color(var3.getRGB());
        var6.vertex(var5, var7, var11, var12).color(var3.getRGB());
        var6.vertex(var5, var10, var11, var12).color(var3.getRGB());
        var6.vertex(var5, var10, var11, var9).color(var3.getRGB());
        var6.vertex(var5, var7, var8, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var8, var9).color(var3.getRGB());
        var6.vertex(var5, var10, var8, var12).color(var3.getRGB());
        var6.vertex(var5, var7, var8, var12).color(var3.getRGB());
        BufferRenderer.drawWithGlobalProgram(var6.end());
        RenderSystem.lineWidth(1.5F);
        BufferBuilder var13 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        int var14 = var4.getRGB();
        this.id_5014(var13, var5, var7, var8, var9, var10, var8, var9, var14);
        this.id_5014(var13, var5, var10, var8, var9, var10, var8, var12, var14);
        this.id_5014(var13, var5, var10, var8, var12, var7, var8, var12, var14);
        this.id_5014(var13, var5, var7, var8, var12, var7, var8, var9, var14);
        this.id_5014(var13, var5, var7, var11, var9, var10, var11, var9, var14);
        this.id_5014(var13, var5, var10, var11, var9, var10, var11, var12, var14);
        this.id_5014(var13, var5, var10, var11, var12, var7, var11, var12, var14);
        this.id_5014(var13, var5, var7, var11, var12, var7, var11, var9, var14);
        this.id_5014(var13, var5, var7, var8, var9, var7, var11, var9, var14);
        this.id_5014(var13, var5, var10, var8, var9, var10, var11, var9, var14);
        this.id_5014(var13, var5, var10, var8, var12, var10, var11, var12, var14);
        this.id_5014(var13, var5, var7, var8, var12, var7, var11, var12, var14);
        BufferRenderer.drawWithGlobalProgram(var13.end());
    }

    private void id_5009(Cls_832 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.world == null) {
            this.id_4661.clear();
        } else {
            long var2 = (long)(this.id_5006.id_0175() * 1000.0F);
            Iterator var4 = this.id_4661.entrySet().iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry)var4.next();
                Cls_051 var6 = (Cls_051)var5.getValue();
                if (System.currentTimeMillis() - var6.id_1082 > var2 || mc.world.getPlayerByUuid((UUID)var5.getKey()) != null) {
                    var4.remove();
                }
            }

            for (PlayerEntity var10 : mc.world.getPlayers()) {
                if (var10 != mc.player) {
                    this.id_2299.put(var10.getUuid(), this.id_5020(var10));
                }
            }
        }
    }

    private void id_3155(Cls_261 var1) {
        if (var1.id_1704() instanceof PlayerRemoveS2CPacket var2 && mc.world != null && mc.player != null) {
            for (UUID var4 : var2.profileIds()) {
                PlayerEntity var5 = mc.world.getPlayerByUuid(var4);
                Cls_661 var6 = var5 != null ? this.id_5020(var5) : (Cls_661)this.id_2299.get(var4);
                if (var6 != null && (mc.player == null || !var4.equals(mc.player.getUuid())) && (!var6.id_5021 || this.Cls_357.id_0179())) {
                    this.id_4661.put(var4, new Cls_051(var4, var6.id_5022, var6.id_5023, var6.id_2073, var6.id_5024, var6.id_5021, System.currentTimeMillis()));
                }
            }
        }
    }

    private void id_5010(Cls_657 var1) {
        if (!this.id_4661.isEmpty()) {
            for (Cls_051 var3 : this.id_4661.values()) {
                this.id_1425(var1.id_0335(), var3, var1.id_0333());
            }
        }
    }

    private Color id_5015(Color var1, int var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), Math.max(0, Math.min(255, var2)));
    }

    private Cls_661 id_5020(PlayerEntity var1) {
        return new Cls_661(
            var1.getUuid(),
            var1.getName().getString(),
            var1.getPos(),
            var1.getWidth(),
            var1.getHeight(),
            Moondlc.getInstance().getFriendManager().id_0177(var1.getName().getString())
        );
    }
}
