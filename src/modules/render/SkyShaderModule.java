package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKey;
import com.mojang.blaze3d.systems.ProjectionType;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.Camera;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

@ModuleInfo(name = "SkyShader", category = ModuleCategory.Cls_213, desc = "Draws shaders in the sky")
public class SkyShaderModule extends ModuleBase {
    private static SkyShaderModule id_2498;
    private final Cls_575 id_2499 = new Cls_575(this, "Mode");
    private final Cls_743 id_2500 = new Cls_743(this.id_2499, "Water");
    private final Cls_743 id_2501 = new Cls_743(this.id_2499, "Caustic");
    private final Cls_743 id_0080 = new Cls_743(this.id_2499, "Nebula");
    private final Cls_743 id_0905 = new Cls_743(this.id_2499, "Aurora");
    private final Cls_743 id_2502 = new Cls_743(this.id_2499, "Starfall");
    private final Cls_743 id_2503 = new Cls_743(this.id_2499, "BlackHole");
    private final Cls_743 id_2504 = new Cls_743(this.id_2499, "Plasma");
    private final Cls_743 id_2505 = new Cls_743(this.id_2499, "Voronoi");
    private final Cls_743 Cls_376 = new Cls_743(this.id_2499, "Stars");
    private final Cls_743 id_2506 = new Cls_743(this.id_2499, "Core Caustic");
    private final Cls_743 id_2507 = new Cls_743(this.id_2499, "Core Nebula");
    private final Cls_743 Cls_360 = new Cls_743(this.id_2499, "Radiant");
    private final Cls_743 id_1394 = new Cls_743(this.id_2499, "Sunset");
    private final Cls_366 id_2508 = new Cls_366(this, "Speed")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 id_2509 = new Cls_366(this, "Scale")
        .id_0154(1.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(5.0F);
    private final Cls_366 id_2510 = new Cls_366(this, "Intensity")
        .id_0154(0.001F)
        .id_0155(0.05F)
        .id_0156(0.001F)
        .id_0157(0.01F);
    private final Cls_366 id_1799 = new Cls_366(this, "Alpha")
        .id_0154(0.3F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_214 id_2511 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_2512 = new Cls_208(this, "Custom Color", this::id_2513)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    public static Cls_733 id_2514 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/water"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2515 = id_2514.id_10025;
    public static Cls_733 id_2516 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/caustic"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2517 = id_2516.id_10025;
    public static Cls_733 id_2518 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/nebula"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2519 = id_2518.id_10025;
    public static Cls_733 id_2520 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/aurora"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2521 = id_2520.id_10025;
    public static Cls_733 id_2522 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/starfall"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2523 = id_2522.id_10025;
    public static Cls_733 id_2524 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/blackhole"), VertexFormats.POSITION);
    private static ShaderProgramKey id_0163 = id_2524.id_10025;
    public static Cls_733 Cls_602 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/plasma"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2525 = Cls_602.id_10025;
    public static Cls_733 id_2526 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/voronoi"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2527 = id_2526.id_10025;
    public static Cls_733 id_2528 = new Cls_733(us.movy.moondlc.Moondlc.id("post/sky/stars"), VertexFormats.POSITION);
    private static ShaderProgramKey id_2529 = id_2528.id_10025;
    private static Cls_733 id_2530 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_caustic/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey id_2475 = id_2530.id_10025;
    private static Cls_733 id_0083 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_nebula/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey id_2531 = id_0083.id_10025;
    private static Cls_733 id_0743 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_radiant/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey id_0343 = id_0743.id_10025;
    private static Cls_733 id_2532 = new Cls_733(us.movy.moondlc.Moondlc.id("sky_sunset/data"), VertexFormats.POSITION_TEXTURE_COLOR);
    private static ShaderProgramKey Cls_724 = id_2532.id_10025;
    private long id_2533 = -1L;
    private static final int id_2534 = 2079226292;
    private static final int id_2535 = 1132132367;

    private final Cls_255<Cls_657> onRender3D = e -> this.id_2562();

    public SkyShaderModule() {
        id_2498 = this;
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_2533 = -1L;
    }

    private static Cls_743 id_2537(Cls_575 var0) {
        return var0.id_0343();
    }

    private static String id_2538(String var0, int var1, int var2, int var3) {
        return id_2539(var0, var1, var2, var3);
    }

    private static boolean id_2540(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static void id_2545(ShaderProgram var0, String var1, float var2) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var0.getUniform(var1) != null) {
            var0.getUniform(var1).set(var2);
        }
    }

    private static void id_2546(ShaderProgram var0, String var1, float var2, float var3, float var4) {
        if (var0.getUniform(var1) != null) {
            id_2547(var0, var1).set(var2, var3, var4);
        }
    }

    private void id_2548(ShaderProgramKey var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        Matrix4f var8 = new Matrix4f(RenderSystem.getProjectionMatrix());
        Matrix4fStack var9 = RenderSystem.getModelViewStack();
        var9.pushMatrix();
        var9.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f(), ProjectionType.ORTHOGRAPHIC);

        try {
            ShaderProgram var10 = RenderSystem.setShader(var1);
            if (var10 != null) {
                if (var10.getUniform("uTime") != null) var10.getUniform("uTime").set(var2);
                if (var10.getUniform("uResolution") != null) var10.getUniform("uResolution").set(var3, var4);
                if (var10.getUniform("uColor") != null) var10.getUniform("uColor").set(var5, var6, var7);
                if (var10.getUniform("uAlpha") != null) var10.getUniform("uAlpha").set(this.id_1799.id_0175());
                if (var10.getUniform("uSpeed") != null) var10.getUniform("uSpeed").set(this.id_2508.id_0175());
                if (var10.getUniform("uScale") != null) var10.getUniform("uScale").set(this.id_2509.id_0175());
                if (var10.getUniform("uIntensity") != null) var10.getUniform("uIntensity").set(this.id_2510.id_0175());
                Camera var11 = mc.gameRenderer.getCamera();
                if (var10.getUniform("uCameraDir") != null) var10.getUniform("uCameraDir").set((float)Math.toRadians(-var11.getYaw()), (float)Math.toRadians(var11.getPitch()));
                if (var10.getUniform("uFov") != null) var10.getUniform("uFov").set((float)((Integer)mc.options.getFov().getValue()).intValue());
                id_2549();
                Matrix4f var12 = new Matrix4f();
                BufferBuilder var13 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION);
                var13.vertex(var12, -1.0F, -1.0F, 1.0F);
                var13.vertex(var12, 1.0F, -1.0F, 1.0F);
                var13.vertex(var12, 1.0F, 1.0F, 1.0F);
                var13.vertex(var12, -1.0F, 1.0F, 1.0F);
                BufferRenderer.drawWithGlobalProgram(var13.end());
                return;
            }
        } finally {
            id_2550(var8);
            var9.popMatrix();
        }
    }

    private static String id_2551(Cls_743 var0) {
        return var0.getName();
    }

    private boolean id_2512() {
        return this.id_2499.id_0343() == this.id_2506 || id_2537(this.id_2499) == this.id_2507 || id_2552(this.id_2499) == this.Cls_360 || this.id_2499.id_0343() == this.id_1394;
    }

    public static SkyShaderModule id_2553() {
        return id_2498;
    }

    private boolean id_2513() {
        int var5 = !this.id_2511.id_0179() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 53307;
        }

        return var5 != 0;
    }

    private ShaderProgramKey id_2554() {
        ShaderProgramKey var1 = null;

        if (id_2556(this.id_2499) != this.id_2506) {
            if (this.id_2499.id_0343() == this.id_2507) {
                var1 = id_2531;
            } else if (id_2555(this.id_2499) != this.id_1394) {
                var1 = id_0343;
            } else {
                var1 = Cls_724;
            }
        } else {
            var1 = id_2475;
        }

        return var1;
    }

    private ShaderProgramKey id_2557() {
        if (id_1281(this.id_2499) == null) {
            return id_2515;
        }

        String var1 = id_2551(this.id_2499.id_0343());
        int var2 = -1;
        switch (var1.hashCode()) {
            case -2073142414:
                if (id_2540(var1, "Caustic")) {
                    var2 = 0;
                }
                break;
            case -1992528846:
                if (var1.equals("Voronoi")) {
                    var2 = 6;
                }
                break;
            case -1965582497:
                if (var1.equals("Nebula")) {
                    var2 = 1;
                }
                break;
            case -1901891230:
                if (var1.equals("Plasma")) {
                    var2 = 5;
                }
                break;
            case -959053505:
                if (id_2558(var1, "BlackHole")) {
                    var2 = 4;
                }
                break;
            case 80204865:
                if (var1.equals(id_2539("괠붬谬鍀\ue3d4", id_2559(312585484) ^ -1570999729, -448548845, -1665532415))) {
                    var2 = 7;
                }
                break;
            case 1381026029:
                if (var1.equals(id_0911("뎫ꌧ銧跋id_2560\uece6\udc16쾁", id_2561(1635364790, 3), 135341101, -1665532415))) {
                    var2 = 3;
                }
                break;
            case 1972453248:
                if (var1.equals("Aurora")) {
                    var2 = 2;
                }
        }
        return switch (var2) {
            case 0 -> id_2517;
            case 1 -> id_2519;
            case 2 -> id_2521;
            case 3 -> id_2523;
            case 4 -> id_0163;
            case 5 -> id_2525;
            case 6 -> id_2527;
            case 7 -> id_2529;
            default -> id_2515;
        };
    }

    public void id_2562() {
        if (mc.player != null && mc.world != null) {
            if (this.id_2533 < 0L) {
                this.id_2533 = System.currentTimeMillis();
            }

            float var1 = (float)(System.currentTimeMillis() - this.id_2533) / 1000.0F;
            float var2 = mc.getWindow().getFramebufferWidth();
            float var3 = mc.getWindow().getFramebufferHeight();
            Cls_349 var4 = this.id_2511.id_0179() ? Cls_312.AutoToolModule() : this.id_2512.id_0337();
            float var5 = var4.id_0349() / 255.0F;
            float var6 = var4.id_0325() / 255.0F;
            float var7 = var4.id_0352() / 255.0F;
            if (this.id_2512()) {
                this.id_2563(this.id_2554(), var1, var5, var6, var7);
            } else {
                this.id_2548(this.id_2557(), var1, var2, var3, var5, var6, var7);
            }
        }
    }

    private void id_2563(ShaderProgramKey var1, float var2, float var3, float var4, float var5) {
        Matrix4f var6 = new Matrix4f(RenderSystem.getProjectionMatrix());
        Matrix4fStack var7 = RenderSystem.getModelViewStack();
        var7.pushMatrix();
        var7.identity();
        RenderSystem.setProjectionMatrix(new Matrix4f(), ProjectionType.ORTHOGRAPHIC);

        try {
            ShaderProgram var8 = RenderSystem.setShader(var1);
            if (var8 != null) {
                Camera var9 = mc.gameRenderer.getCamera();
                id_2545(var8, "Time", var2 * this.id_2508.id_0175());
                id_2546(var8, "Accent", var3, var4, var5);
                id_2545(var8, "CameraYaw", (float)Math.toRadians(-var9.getYaw()));
                id_2545(var8, "CameraPitch", (float)Math.toRadians(var9.getPitch()));
                if (var8.getUniform("ColorModulator") != null) {
                    var8.getUniform("ColorModulator").set(1.0F, 1.0F, 1.0F, this.id_1799.id_0175());
                }

                id_2549();
                Matrix4f var10 = new Matrix4f();
                BufferBuilder var11 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                var11.vertex(var10, -1.0F, -1.0F, 1.0F).texture(0.0F, 0.0F).color(-1);
                var11.vertex(var10, 1.0F, -1.0F, 1.0F).texture(1.0F, 0.0F).color(-1);
                var11.vertex(var10, 1.0F, 1.0F, 1.0F).texture(1.0F, 1.0F).color(-1);
                var11.vertex(var10, -1.0F, 1.0F, 1.0F).texture(0.0F, 1.0F).color(-1);
                BufferRenderer.drawWithGlobalProgram(var11.end());
                return;
            }
        } finally {
            id_2550(var6);
            var7.popMatrix();
        }
    }

    private static void id_2549() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
    }

    private static void id_2550(Matrix4f var0) {
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.depthFunc(515);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setProjectionMatrix(var0, ProjectionType.PERSPECTIVE);
    }

    private static String[] g7ackolgy(String var0) {
        return var0.split("\u0006\u001b", -1);
    }

    private static Cls_743 id_2552(Cls_575 var0) {
        return var0.id_0343();
    }

    private static String id_0911(String var0, int var1, int var2, int var3) {
        return id_2539(var0, var1, var2, var3);
    }

    private static String[] id_2544(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_2561(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static Cls_743 id_1281(Cls_575 var0) {
        return var0.id_0343();
    }

    private static String id_2564(String var0, int var1, int var2, int var3) {
        return id_2539(var0, var1, var2, var3);
    }

    private static int id_2559(int var0) {
        return Integer.reverse(var0);
    }

    private static Cls_743 id_2555(Cls_575 var0) {
        return var0.id_0343();
    }

    private static Cls_743 id_2556(Cls_575 var0) {
        return var0.id_0343();
    }

    private static boolean id_2558(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static GlUniform id_2547(ShaderProgram var0, String var1) {
        return var0.getUniform(var1);
    }

    private static String id_2539(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 348888198 ^ var2 - var5) + id_2535, 10) ^ id_2534 + var5 * 1866395499);
        }

        return new String(var4);
    }
}
