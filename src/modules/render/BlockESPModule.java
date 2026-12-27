package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "Block ESP", category = ModuleCategory.RENDER, desc = "Highlights selected blocks in the world")
public class BlockESPModule extends ModuleBase {
    private final ColorSetting color = new ColorSetting(this, "Color")
        .defaultColor(new ClientColor(255.0F, 0.0F, 0.0F, 200.0F));
    private final SliderSetting range = new SliderSetting(this, "Range")
        .min(1.0F)
        .max(128.0F)
        .step(1.0F)
        .defaultValue(32.0F);
    private final BooleanSetting notify = new BooleanSetting(this, "Notify").defaultValue(false);
    private final TextSetting blocks = new TextSetting(this, "Blocks").withText("minecraft:diamond_ore,minecraft:ancient_debris");
    private final Map<BlockPos, Object> map = new ConcurrentHashMap<>();
    private final Set set = new HashSet();
    private long lastTime;
    private int id_1144;
    private boolean id_1145 = false;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_1148 = -854362124;
    private static final int id_1149 = 2057144918;

    @Override
    public void onEnable() {
        this.map.clear();
        this.set.clear();
        this.lastTime = 0L;
        this.id_1144 = 0;
    }

    @Override
    public void onDisable() {
        this.map.clear();
        this.set.clear();
    }

    private void drawBox(MatrixStack matrices, Box box, ClientColor color) {
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        float red = color.getRed() / 255.0F;
        float green = color.getGreen() / 255.0F;
        float blue = color.getBlue() / 255.0F;
        float alpha = color.getAlpha() / 255.0F;
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        this.addQuad(
            buffer,
            positionMatrix,
            box.minX,
            box.minY,
            box.minZ,
            box.maxX,
            box.minY,
            box.minZ,
            box.maxX,
            box.maxY,
            box.minZ,
            box.minX,
            box.maxY,
            box.minZ,
            red,
            green,
            blue,
            alpha
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box.minX,
            box.minY,
            box.maxZ,
            box.maxX,
            box.minY,
            box.maxZ,
            box.maxX,
            box.maxY,
            box.maxZ,
            box.minX,
            box.maxY,
            box.maxZ,
            red,
            green,
            blue,
            alpha
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box.minX,
            box.minY,
            box.minZ,
            box.minX,
            box.minY,
            box.maxZ,
            box.minX,
            box.maxY,
            box.maxZ,
            box.minX,
            box.maxY,
            box.minZ,
            red,
            green,
            blue,
            alpha
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box.maxX,
            box.minY,
            box.minZ,
            box.maxX,
            box.minY,
            box.maxZ,
            box.maxX,
            box.maxY,
            box.maxZ,
            box.maxX,
            box.maxY,
            box.minZ,
            red,
            green,
            blue,
            alpha
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box.minX,
            box.minY,
            box.minZ,
            box.maxX,
            box.minY,
            box.minZ,
            box.maxX,
            box.minY,
            box.maxZ,
            box.minX,
            box.minY,
            box.maxZ,
            red,
            green,
            blue,
            alpha
        );
        this.addQuad(
            buffer,
            positionMatrix,
            box.minX,
            box.maxY,
            box.minZ,
            box.maxX,
            box.maxY,
            box.minZ,
            box.maxX,
            box.maxY,
            box.maxZ,
            box.minX,
            box.maxY,
            box.maxZ,
            red,
            green,
            blue,
            alpha
        );
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private void addQuad(
        BufferBuilder buffer,
        Matrix4f matrix,
        double x,
        double y,
        double z,
        double x2,
        double y2,
        double z2,
        double x3,
        double y3,
        double z3,
        double x4,
        double y4,
        double z4,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        buffer.vertex(matrix, (float)x, (float)y, (float)z).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x2, (float)y2, (float)z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x3, (float)y3, (float)z3).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x4, (float)y4, (float)z4).color(red, green, blue, alpha);
    }

    private void id_1158(BlockPos blockPos, Set set, Map map) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int chunkX = (blockPos.getX() >> 4) + i;
                int chunkZ = (blockPos.getZ() >> 4) + j;
                if (mc.world.isChunkLoaded(chunkX, chunkZ)) {
                    WorldChunk worldChunk = mc.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
                    if (worldChunk != null) {
                        int var9 = worldChunk.getPos().x << 4;
                        int var10 = worldChunk.getPos().z << 4;

                        for (int k = 0; k < 16; k++) {
                            for (int l = 0; l < 16; l++) {
                                int m2 = Math.max(mc.world.getBottomY(), blockPos.getY() - 24);
                                int var14 = Math.min(
                                    mc.world.getTopY(Type.WORLD_SURFACE, var9 + k, var10 + l),
                                    blockPos.getY() + 24
                                );

                                for (int m = m2; m <= var14; m++) {
                                    this.AutoRespawnModule(
                                        new BlockPos(var9 + k, m, var10 + l),
                                        256.0,
                                        set,
                                        map
                                    );
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void addLine(MatrixStack matrices, Box box, ClientColor color) {
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        float red = color.getRed() / 255.0F;
        float green = color.getGreen() / 255.0F;
        float blue = color.getBlue() / 255.0F;
        float alpha = color.getAlpha() / 255.0F;
        RenderSystem.lineWidth(1.5F);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        this.addLine(buffer, positionMatrix, box.minX, box.minY, box.minZ, box.maxX, box.minY, box.minZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.maxX, box.minY, box.minZ, box.maxX, box.minY, box.maxZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.maxX, box.minY, box.maxZ, box.minX, box.minY, box.maxZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.minX, box.minY, box.maxZ, box.minX, box.minY, box.minZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.minX, box.maxY, box.minZ, box.maxX, box.maxY, box.minZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.maxX, box.maxY, box.minZ, box.maxX, box.maxY, box.maxZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.maxX, box.maxY, box.maxZ, box.minX, box.maxY, box.maxZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.minX, box.maxY, box.maxZ, box.minX, box.maxY, box.minZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.minX, box.minY, box.minZ, box.minX, box.maxY, box.minZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.maxX, box.minY, box.minZ, box.maxX, box.maxY, box.minZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.minX, box.minY, box.maxZ, box.minX, box.maxY, box.maxZ, red, green, blue, alpha);
        this.addLine(buffer, positionMatrix, box.maxX, box.minY, box.maxZ, box.maxX, box.maxY, box.maxZ, red, green, blue, alpha);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.lineWidth(1.0F);
    }

    private void id_1164(BlockPos blockPos, Set set, Map map) {
        byte var4 = 2;
        int var5 = 48;
        double var6 = this.range.getValue() * this.range.getValue();

        for (int i = -var4; i <= var4; i++) {
            for (int j = -var4; j <= var4; j++) {
                int chunkX = (blockPos.getX() >> 4) + i;
                int chunkZ = (blockPos.getZ() >> 4) + j;
                if (mc.world.isChunkLoaded(chunkX, chunkZ)) {
                    WorldChunk worldChunk = mc.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
                    if (worldChunk != null) {
                        int var13 = worldChunk.getPos().x << 4;
                        int var14 = worldChunk.getPos().z << 4;

                        for (int k = 0; k < 16; k++) {
                            for (int l = 0; l < 16; l++) {
                                int m2 = Math.max(mc.world.getBottomY(), blockPos.getY() - var5);
                                int var18 = Math.min(
                                    mc.world.getTopY(Type.WORLD_SURFACE, var13 + k, var14 + l), blockPos.getY() + var5
                                );

                                for (int m = m2; m <= var18; m++) {
                                    this.AutoRespawnModule(new BlockPos(var13 + k, m, var14 + l), var6, set, map);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void onRender3D(Render3DEvent event) {
        if (mc.world != null && mc.player != null) {
            String blocks = this.blocks.getText();
            if (blocks != null && !blocks.trim().isEmpty()) {
                HashSet set = new HashSet();

                for (String text : blocks.split(",")) {
                    set.add(text.trim().toLowerCase());
                }

                BlockPos blockPos = mc.player.getBlockPos();
                long now = System.currentTimeMillis();
                if (now - this.lastTime >= 2000L && !this.id_1145) {
                    this.id_1145 = true;
                    this.lastTime = now;
                    this.id_1144 = 0;
                    CompletableFuture.runAsync(() -> this.id_1171(blockPos, set));
                }

                if (this.id_1144 % 5 == 0 && !this.id_1145) {
                    CompletableFuture.runAsync(() -> this.id_1172(blockPos, set));
                }

                if (this.id_1144 % 60 == 0) {
                    this.map.entrySet().removeIf(varE -> this.id_1173(set, varE));
                }

                this.id_1144++;
                ClientColor color = this.color.getColor();
                Vec3d pos = mc.gameRenderer.getCamera().getPos();
                MatrixStack matrices = event.getMatrices();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

                for (BlockPos pos2 : this.map.keySet()) {
                    Box box = new Box(pos2).offset(-pos.x, -pos.y, -pos.z);
                    this.addLine(matrices, box, color);
                    this.drawBox(matrices, box, color.withAlpha(60.0F));
                }

                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            } else {
                this.map.clear();
            }
        } else {
            this.map.clear();
        }
    }

    private void addLine(
        BufferBuilder buffer,
        Matrix4f matrix,
        double x,
        double y,
        double z,
        double x2,
        double y2,
        double z2,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        buffer.vertex(matrix, (float)x, (float)y, (float)z).color(red, green, blue, alpha);
        buffer.vertex(matrix, (float)x2, (float)y2, (float)z2).color(red, green, blue, alpha);
    }

    private static void sendMessage(String path, BlockPos pos2) {
        mc.player
            .sendMessage(
                Text.literal("§8[§bBlockESP§8] §f" + path + " at " + pos2.getX() + ", " + pos2.getY() + ", " + pos2.getZ()),
                false
            );
    }

    private void id_1171(BlockPos blockPos, Set set) {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
            }

            HashMap map = new HashMap();
            this.id_1164(blockPos, set, map);
            mc.execute(() -> this.id_1178(map));
        } catch (Exception exception) {
            this.id_1145 = false;
        }
    }

    private void id_1178(Map map) {
        this.map.clear();
        this.map.putAll(map);
        this.id_1145 = false;
    }

    private boolean id_1173(Set set, Entry varE) {
        BlockPos key = (BlockPos)varE.getKey();
        String id = Registries.BLOCK.getId(mc.world.getBlockState(key).getBlock()).toString();
        boolean var5 = !set.contains(id);
        if (var5) {
            this.set.remove(key);
        }

        return var5;
    }

    private void id_1172(BlockPos blockPos, Set set) {
        if (LauncherSession.isVerified()) {
            HashMap map = new HashMap();
            this.id_1158(blockPos, set, map);
            mc.execute(() -> this.putAll(map));
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private void AutoRespawnModule(BlockPos pos, double var2, Set set, Map map) {
        if (!(
            mc.player
                    .squaredDistanceTo(
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5
                    )
                > var2
        )) {
            BlockState blockState = mc.world.getBlockState(pos);
            Block block = blockState.getBlock();
            String id = Registries.BLOCK.getId(block).toString().toLowerCase();
            String path = Registries.BLOCK.getId(block).getPath().toLowerCase();
            if (set.contains(id) || set.contains(path)) {
                BlockPos pos2 = pos.toImmutable();
                map.put(pos2, blockState);
                if (this.notify.isEnabled() && this.set.add(pos2) && mc.player != null) {
                    mc.execute(() -> BlockESPModule.sendMessage(path, pos2));
                }
            }
        }
    }

    private void putAll(Map map) {
        this.map.putAll(map);
    }
}
