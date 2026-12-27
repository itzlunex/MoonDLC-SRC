package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "Totem Particle", category = ModuleCategory.id_2772, desc = "Custom burst when a totem pops")
public class TotemParticleModule extends ModuleBase {
    private final Cls_366 id_1654 = new Cls_366(this, "Count")
        .id_0154(3.0F)
        .id_0155(50.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_366 id_1655 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.6F)
        .id_0156(0.01F)
        .id_0157(0.24F);
    private final Cls_366 id_1656 = new Cls_366(this, "Lifetime")
        .id_0154(0.4F)
        .id_0155(3.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 Cls_008 = new Cls_366(this, "Spread")
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.18F);
    private final Cls_366 id_1657 = new Cls_366(this, "Gravity")
        .id_0154(0.0F)
        .id_0155(0.03F)
        .id_0156(0.001F)
        .id_0157(0.008F);
    private final Cls_575 Cls_617 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_1658 = new Cls_743(this.Cls_617, "Random");
    private final Cls_743 id_1659 = new Cls_743(this.Cls_617, "Theme");
    private final Cls_743 Cls_400 = new Cls_743(this.Cls_617, "Custom");
    private final Cls_208 id_1660 = new Cls_208(this, "Custom Color", this::id_1661)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_019 id_1662 = new Cls_019(this, "Particle Types").id_0528(true);
    private final Cls_658 id_1663 = new Cls_658(this.id_1662, "Glow").id_0577();
    private final Cls_658 id_1664 = new Cls_658(this.id_1662, "Star");
    private final Cls_658 id_1665 = new Cls_658(this.id_1662, "Spark");
    private final Cls_658 id_1666 = new Cls_658(this.id_1662, "Bloom");
    private final Cls_658 id_1667 = new Cls_658(this.id_1662, "Snowflake");
    private final Cls_658 Cls_800 = new Cls_658(this.id_1662, "Heart");
    private final Cls_658 id_1668 = new Cls_658(this.id_1662, "Rhombus");
    private final Identifier id_1669 = Identifier.of("moondlc", "images/particles/glow.png");
    private final Identifier id_1670 = Identifier.of("moondlc", "images/particles/star.png");
    private final Identifier id_1593 = Identifier.of("moondlc", "images/particles/spark.png");
    private final Identifier id_1304 = Identifier.of("moondlc", "images/particles/bloom.png");
    private final Identifier id_1671 = Identifier.of("moondlc", "images/particles/snowflake.png");
    private final Identifier id_1672 = Identifier.of("moondlc", "images/particles/heart.png");
    private final Identifier id_1673 = Identifier.of("moondlc", "images/particles/rhombus.png");
    private final List id_1674 = Collections.synchronizedList(new ArrayList());
    private final Cls_255<Cls_261> id_1675 = this::id_0735;
    private final Cls_255<Cls_024> id_1676 = this::id_1677;
    private final Cls_255<Cls_657> id_1678 = this::id_1679;
    private static final int Cls_487 = 447858285;
    private static final int id_1680 = -2088322284;

    @Override
    public void nt() {
        this.id_1674.clear();
    }

    @Override
    public void nc() {
        this.id_1674.clear();
    }

    private static int id_1683(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_1684(String var0, Object var1) {
        return var0.equals(var1);
    }

    private void id_1685(BufferBuilder var1, MatrixStack var2, Cls_497 var3, Vec3d var4, float var5, float var6, float var7, long var8) {
        float var10 = var3.Cls_289(var8);
        if (!(var10 <= 0.01F)) {
            Vec3d var11 = var3.id_0891(var7).subtract(var4);
            float var12 = 0.75F + var3.id_1686(var8) * 0.45F;
            float var13 = this.id_1655.id_0175() * var12;
            int var14 = this.Cls_086(var3);
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.92F, this.id_1083(var14, var10 * 0.08F));
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.62F, this.id_1083(var14, var10 * 0.88F));
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.18F, this.id_1083(16777215, var10 * 0.18F));
        }
    }

    private void id_1687(BufferBuilder var1, MatrixStack var2, Vec3d var3, float var4, float var5, float var6, int var7) {
        float var8 = (var7 >> 16 & 0xFF) / 255.0F;
        float var9 = (var7 >> 8 & 0xFF) / 255.0F;
        float var10 = (var7 & 0xFF) / 255.0F;
        float var11 = (var7 >> 24 & 0xFF) / 255.0F;
        var2.push();
        var2.translate(var3.x, var3.y, var3.z);
        var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var4));
        var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var5));
        Matrix4f var12 = var2.peek().getPositionMatrix();
        var1.vertex(var12, -var6, var6, 0.0F).texture(0.0F, 1.0F).color(var8, var9, var10, var11);
        var1.vertex(var12, var6, var6, 0.0F).texture(1.0F, 1.0F).color(var8, var9, var10, var11);
        var1.vertex(var12, var6, -var6, 0.0F).texture(1.0F, 0.0F).color(var8, var9, var10, var11);
        var1.vertex(var12, -var6, -var6, 0.0F).texture(0.0F, 0.0F).color(var8, var9, var10, var11);
        var2.pop();
    }

    private Color NoSlowModule() {
        ThreadLocalRandom var1 = ThreadLocalRandom.current();
        return Color.getHSBColor(
            var1.nextFloat(),
            (float)var1.nextDouble(
                0.6, 0.95
            ),
            1.0F
        );
    }

    private static double id_1688(ThreadLocalRandom var0, double var1, double var3) {
        return var0.nextDouble(var1, var3);
    }

    private static boolean id_1689(Cls_658 var0) {
        return var0.id_0525();
    }

    private boolean id_1661() {
        return !this.Cls_400.id_0328();
    }

    private void id_1692() {
        if (mc.world != null && mc.player != null) {
            long var1 = Math.max(1L, Math.round(this.id_1656.id_0175() * 1000.0F));
            Vec3d var3 = mc.player.getPos();
            synchronized (this.id_1674) {
                Iterator var5 = this.id_1674.iterator();

                while (var5.hasNext()) {
                    Cls_497 var6 = (Cls_497)var5.next();
                    if (var6.id_1693(this.id_1657.id_0175(), var1, var3)) {
                        var5.remove();
                    }
                }
            }
        } else {
            this.id_1674.clear();
        }
    }

    public void id_1694(Entity var1) {
        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        float var3 = this.Cls_008.id_0175();
        List var4 = id_1695(this);
        synchronized (this.id_1674) {
            for (int var6 = 0; var6 < (int)this.id_1654.id_0175(); var6++) {
                this.id_1674
                    .add(
                        new Cls_497(
                            new Vec3d(var1.getX(), var1.getY() + var2.nextDouble(0.0, var1.getHeight()), var1.getZ()),
                            new Vec3d(
                                var2.nextDouble(-var3, var3),
                                id_1688(
                                    var2,
                                    -var3 * 0.75,
                                    var3 * 0.1
                                ),
                                var2.nextDouble(-var3, var3)
                            ),
                            this.id_1674.size(),
                            this.NoSlowModule().getRGB(),
                            id_1697(this, (String)var4.get(var2.nextInt(var4.size())))
                        )
                    );
            }
        }
    }

    private void id_1677(Cls_024 var1) {
        this.id_1692();
    }

    private static List<Cls_497> id_1698(Identifier var0) {
        return new ArrayList();
    }

    private int Cls_086(Cls_497 var1) {
        int var2 = 0;

        if (id_1700(this.id_1659)) {
            var2 = id_1702(id_1703());
        } else if (this.Cls_400.id_0328()) {
            var2 = id_1699(this.id_1660).Cls_623();
        } else {
            var2 = var1.id_1701;
        }

        return var2;
    }

    private void id_0735(Cls_261 var1) {
        if (var1.id_1704() instanceof EntityStatusS2CPacket var2) {
            if (var2.getStatus() == (35)) {
                mc.execute(() -> this.id_1705(var2));
            }
        }
    }

    private void id_1679(Cls_657 var1) {
        this.id_1706(var1.id_0335(), var1.id_0333());
    }

    private void id_1706(MatrixStack var1, float var2) {
        if (mc.gameRenderer != null) {
            ArrayList<Cls_497> var3;
            synchronized (this.id_1674) {
                if (this.id_1674.isEmpty()) {
                    return;
                }

                var3 = new ArrayList<Cls_497>(this.id_1674);
            }

            Camera var17 = mc.gameRenderer.getCamera();
            Vec3d var5 = var17.getPos();
            float var6 = -var17.getYaw();
            float var7 = var17.getPitch();
            long var8 = Math.max(1L, Math.round(this.id_1656.id_0175() * 1000.0F));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            LinkedHashMap<Identifier, List<Cls_497>> var10 = new LinkedHashMap<>();

            for (Cls_497 var12 : var3) {
                var10.computeIfAbsent(var12.id_1707, TotemParticleModule::id_1698).add(var12);
            }

            for (Entry<Identifier, List<Cls_497>> var19 : var10.entrySet()) {
                RenderSystem.setShaderTexture(0, var19.getKey());
                BufferBuilder var13 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                for (Cls_497 var15 : var19.getValue()) {
                    this.id_1685(var13, var1, var15, var5, var6, var7, var2, var8);
                }

                BuiltBuffer var20 = var13.endNullable();
                if (var20 != null) {
                    BufferRenderer.drawWithGlobalProgram(var20);
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private int id_1083(int var1, float var2) {
        int var3 = MathHelper.clamp(Math.round(var2 * 255.0F), 0, 255);
        return var3 << 24 | var1 & 16777215;
    }

    private Identifier id_1708(String var1) {
        String var2 = var1;
        byte var3 = -1;
        switch (var2.hashCode()) {
            case -1450821812:
                if (var2.equals("Rhombus")) {
                    var3 = 5;
                }
                break;
            case 2587250:
                if (var2.equals("Star")) {
                    var3 = 0;
                }
                break;
            case 64280035:
                if (id_1684(var2, "Bloom")) {
                    var3 = 2;
                }
                break;
            case 69599270:
                if (var2.equals("Heart")) {
                    var3 = 4;
                }
                break;
            case 80085693:
                if (var2.equals("Spark")) {
                    var3 = 1;
                }
                break;
            case 1973786418:
                if (var2.equals("Snowflake")) {
                    var3 = 3;
                }
        }
        return switch (var3) {
            case 0 -> this.id_1670;
            case 1 -> this.id_1593;
            case 2 -> this.id_1304;
            case 3 -> this.id_1671;
            case 4 -> this.id_1672;
            case 5 -> this.id_1673;
            default -> this.id_1669;
        };
    }

    private List Cls_481() {
        ArrayList var1 = new ArrayList();
        if (this.id_1663.id_0525()) {
            var1.add("Glow");
        }

        if (this.id_1664.id_0525()) {
            var1.add(
                id_1709(
                    "봻\uf40d⼫昩",
                    -47952387,
                    id_1683(-1055332968, 14),
                    -1999654926
                )
            );
        }

        if (id_1689(this.id_1665)) {
            var1.add("Spark");
        }

        if (id_1710(this.id_1666)) {
            var1.add("Bloom");
        }

        if (this.id_1667.id_0525()) {
            var1.add("Snowflake");
        }

        if (id_1711(this.Cls_800)) {
            var1.add("Heart");
        }

        if (this.id_1668.id_0525()) {
            var1.add("Rhombus");
        }

        return var1.isEmpty() ? List.of("Glow") : var1;
    }

    private static boolean id_1700(Cls_743 var0) {
        return var0.id_0328();
    }

    private static String id_1709(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 505800071 ^ var2 ^ var5 * -316390215 ^ Cls_487, 22) ^ id_1680);
        }

        return new String(var4);
    }

    private static Cls_349 id_1699(Cls_208 var0) {
        return var0.id_0337();
    }

    private static String id_1712(String var0, int var1, int var2, int var3) {
        return id_1709(var0, var1, var2, var3);
    }

    private static String[] id_1691(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_349 id_1703() {
        return Cls_312.AutoToolModule();
    }

    private static boolean id_1711(Cls_658 var0) {
        return var0.id_0525();
    }

    private static String id_1713(String var0, int var1, int var2, int var3) {
        return id_1709(var0, var1, var2, var3);
    }

    private static Identifier id_1697(TotemParticleModule var0, String var1) {
        return var0.id_1708(var1);
    }

    private static boolean id_1710(Cls_658 var0) {
        return var0.id_0525();
    }

    private static int id_1702(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static String id_1714(String var0, int var1, int var2, int var3) {
        return id_1709(var0, var1, var2, var3);
    }

    private static List id_1695(TotemParticleModule var0) {
        return var0.Cls_481();
    }

    private void id_1705(EntityStatusS2CPacket var1) {
        if (mc.world != null) {
            Entity var2 = var1.getEntity(mc.world);
            if (var2 != null) {
                this.id_1694(var2);
            }
        }
    }

    private static String[] mvr6rflof1uu(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
