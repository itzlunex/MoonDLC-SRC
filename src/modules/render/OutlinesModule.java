package us.m0vy.moondlc.m0vyguard;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.DefaultFramebufferSet;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Outlines", category = ModuleCategory.Cls_213, desc = "Player outlines and shader glow ESP effects")
public class OutlinesModule extends ModuleBase {
    private static OutlinesModule id_5771;
    private static Identifier id_7335 = Identifier.of("entity_outline");
    private static final float id_7336 = 0.2F;
    private final Cls_575 id_7337 = new Cls_575(this, "Mode");
    private final Cls_743 id_4995 = new Cls_743(this.id_7337, "Outline");
    private final Cls_743 id_0770 = new Cls_743(this.id_7337, "Glow");
    private final Cls_214 id_7338 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_366 id_7339 = new Cls_366(this, "Max Distance")
        .id_0154(16.0F)
        .id_0155(256.0F)
        .id_0156(8.0F)
        .id_0157(128.0F);
    private final Cls_208 id_7340 = new Cls_208(this, "Outline Color", this::id_7341)
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_366 id_0430 = new Cls_366(this, "Glow Radius", this::id_0865)
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 id_7342 = new Cls_366(this, "Glow Intensity", this::id_7037)
        .id_0154(0.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.2F);
    private final Cls_366 Cls_784 = new Cls_366(this, "Outline Sharpness", this::id_6737)
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.1F);
    private final Cls_366 Cls_662 = new Cls_366(this, "Blur Radius", this::id_7343)
        .id_0154(1.0F)
        .id_0155(6.0F)
        .id_0156(1.0F)
        .id_0157(4.0F);
    private final Cls_366 id_7344 = new Cls_366(this, "Brightness", this::id_7345)
        .id_0154(0.5F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_366 id_7346 = new Cls_366(this, "Saturation", this::id_7336).id_0154(0.0F).id_0155(2.0F).id_0156(0.1F).id_0157(1.0F);
    private final Cls_214 id_7347 = new Cls_214(this, "Auto Color", this::id_3826).id_0305(true);
    private final Cls_214 id_7348 = new Cls_214(this, "Render Self", this::id_7349).id_0305(false);
    private final Cls_208 id_6483 = new Cls_208(this, "Color 1", this::id_3611).id_0303(Cls_349.id_2386("#8A98FFFF"));
    private final Cls_208 id_6372 = new Cls_208(this, "Color 2", this::id_7350).id_0303(Cls_349.id_2386("#FF6BACFF"));
    private final Cls_214 id_5898 = new Cls_214(this, "Rainbow", this::id_7351).id_0305(false);
    private final Cls_366 id_4609 = new Cls_366(this, "Rainbow Speed", this::Cls_796)
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_366 id_5512 = new Cls_366(this, "Rainbow Scale", this::id_7352)
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Cls_214 id_7353 = new Cls_214(this, "Outline", this::id_3428).id_0305(false);
    private final Cls_366 id_7354 = new Cls_366(this, "Outline Width", this::id_7355)
        .id_0154(0.5F)
        .id_0155(3.0F)
        .id_0156(0.5F)
        .id_0157(1.0F);
    private final Cls_208 id_7356 = new Cls_208(this, "Outline Color (Glow)", this::id_7357).id_0303(Cls_349.id_2386("#8A98FFFF"));
    private final Set id_7358 = new HashSet();
    private boolean id_7359;
    private final Cls_255<Cls_832> id_7360 = this::id_7361;
    private final Cls_255<Cls_657> id_7362 = this::id_1140;
    private final Cls_255<Cls_166> id_7363 = this::Cls_064;
    private static final int id_7364 = -1440514868;
    private static final int id_7365 = 726397884;

    public OutlinesModule() {
        id_5771 = this;
    }

    @Override
    public void nt() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_7358.clear();
        this.id_7359 = false;
        if (mc.world != null && mc.player != null) {
            if (this.id_7337.id_0343() == this.id_4995) {
                id_7366(this);
            } else {
                this.id_7367();
            }
        }
    }

    @Override
    public void nc() {
        this.id_7358.clear();
        this.id_7359 = false;
        if (mc.world != null) {
            if (mc.player != null) {
                this.id_7367();
            }
        }

        us.m0vy.moondlc.m0vyguard.id_1358.id_7368().id_7369();
    }

    private void id_7361(Cls_832 var1) {
        if (Cls_834.id_0021()) {
            if (this.id_7337.id_0343() != this.id_4995) {
                if (!this.id_7358.isEmpty()) {
                    this.id_7358.clear();
                    this.id_7367();
                }
            } else {
                this.id_6928();
                this.id_7370();
            }

            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private boolean id_3428() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7337.id_0343() != this.id_0770;
    }

    public Cls_214 id_7371() {
        return this.id_5898;
    }

    private void id_1140(Cls_657 var1) {
        if (this.id_7337.id_0343() == this.id_0770) {
            us.m0vy.moondlc.m0vyguard.id_1358.id_7368().Cls_343(this, var1.id_0335(), var1.id_0333());
        }
    }

    public static OutlinesModule id_7373() {
        return id_5771;
    }

    public boolean id_7374(Entity var1) {
        return id_7375(this) && id_2001(this.id_7337) == this.id_4995 && var1 != null && this.id_7358.contains(var1.getId());
    }

    private boolean id_0865() {
        return this.id_7337.id_0343() != this.id_4995;
    }

    private static void id_7376(PostEffectProcessor var0, String var1, float var2) {
        var0.setUniforms(var1, var2);
    }

    private boolean id_3611() {
        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179();
    }

    private boolean id_7336() {
        return this.id_7337.id_0343() != this.id_0770;
    }

    private boolean id_7037() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_7337.id_0343() != this.id_4995;
        }
    }

    private boolean id_7341() {
        int var5 = this.id_7337.id_0343() != this.id_4995 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 54694;
        }

        return var5 != 0;
    }

    private boolean id_7343() {
        int var4 = this.id_7337.id_0343() != this.id_0770 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 19210;
        }

        return var4 != 0;
    }

    private boolean id_3826() {
        return this.id_7337.id_0343() != this.id_0770;
    }

    private boolean id_7350() {
        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179();
    }

    private boolean id_7349() {
        return this.id_7337.id_0343() != this.id_0770;
    }

    private boolean id_6737() {
        return this.id_7337.id_0343() != this.id_4995;
    }

    private boolean id_7345() {
        int var5 = this.id_7337.id_0343() != this.id_0770 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 33869;
        }

        return var5 != 0;
    }

    private boolean id_7352() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179() || !this.id_5898.id_0179();
        }
    }

    private boolean id_7351() {
        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179();
    }

    private boolean id_7355() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_7337.id_0343() != this.id_0770 || !this.id_7353.id_0179();
        }
    }

    private boolean id_7357() {
        int var6 = this.id_7337.id_0343() == this.id_0770 && this.id_7353.id_0179() && !this.id_7347.id_0179() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 36805;
        }

        return var6 != 0;
    }

    private void Cls_064(Cls_166 var1) {
        if (this.id_7337.id_0343() == this.id_0770) {
            us.m0vy.moondlc.m0vyguard.id_1358.id_7368().id_2525(this);
        }
    }

    private boolean Cls_796() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7337.id_0343() != this.id_0770 || this.id_7347.id_0179() || !this.id_5898.id_0179();
    }

    public Cls_349 id_7380() {
        return this.id_7340.id_0337();
    }

    private void id_6928() {
        if (mc.world != null && mc.player != null) {
            HashSet var1 = new HashSet();
            boolean var2 = mc.options.getPerspective().isFirstPerson();
            double var3 = this.id_7339.id_0175() * this.id_7339.id_0175();

            for (PlayerEntity var6 : mc.world.getPlayers()) {
                if (this.id_7381(var6, var2, var3)) {
                    var1.add(var6.getId());
                }
            }

            this.id_7358.clear();
            this.id_7358.addAll(var1);
        } else {
            this.id_7358.clear();
        }
    }

    private void id_7370() {
        if (mc.world != null && mc.player != null && !this.id_7359) {
            this.id_7382(2.0F * this.id_0430.id_0175(), this.id_7342.id_0175() / 10.0F, this.Cls_784.id_0175());
        }
    }

    private void id_7382(float var1, float var2, float var3) {
        if (mc.world != null && mc.player != null && mc.getShaderLoader() != null) {
            try {
                PostEffectProcessor var4 = id_7383(mc.getShaderLoader(), id_7335, DefaultFramebufferSet.MAIN_AND_ENTITY_OUTLINE);
                if (var4 == null) {
                    return;
                }

                try {
                    id_2726(var4, "uRadius", Math.max(0.1F, var1));
                } catch (Exception var12) {
                }

                try {
                    id_7376(var4, "uIntensity", Math.max(0.0F, var2));
                } catch (Exception var11) {
                }

                try {
                    var4.setUniforms("uSharpness", Math.max(0.0F, var3));
                } catch (Exception var10) {
                }

                try {
                    id_7384(var4, "GlowIntensity", Math.max(0.0F, var2 * 10.0F));
                } catch (Exception var9) {
                }

                try {
                    var4.setUniforms("OriginalIntensity", id_7385(0.0F, var3));
                } catch (Exception var8) {
                }
            } catch (Exception var13) {
                System.err.println("[Outlines] Failed to load outline post effect: " + id_7386(var13));
                var13.printStackTrace();
                this.id_7359 = true;
            }
        }
    }

    private void id_7367() {
        this.id_7382(2.0F, 0.2F, 1.0F);
    }

    public Cls_743 id_6775() {
        return this.id_0770;
    }

    public Cls_575 id_7387() {
        return this.id_7337;
    }

    public Cls_743 id_7388() {
        return this.id_4995;
    }

    private boolean id_7381(PlayerEntity var1, boolean var2, double var3) {
        if (var1 == null || !id_4042(var1)) {
            return false;
        }

        if (var1 == mc.player && var2) {
            return false;
        }

        boolean var5 = id_7389(id_7390(Moondlc.getInstance()), id_4706(var1).getString());
        return var5 && !this.id_7338.id_0179() ? false : mc.player.squaredDistanceTo(var1) <= var3;
    }

    private static Cls_769 id_7390(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static Text id_4706(PlayerEntity var0) {
        return var0.getName();
    }

    private static boolean id_7389(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static PostEffectProcessor id_7383(ShaderLoader var0, Identifier var1, Set var2) {
        return var0.loadPostEffect(var1, var2);
    }

    public Cls_366 id_7391() {
        return this.id_5512;
    }

    public Cls_214 id_0925() {
        return this.id_7348;
    }

    public Cls_214 id_7392() {
        return this.id_7347;
    }

    public Cls_208 id_5782() {
        return this.id_6372;
    }

    public Cls_208 id_7393() {
        return this.id_6483;
    }

    private static String id_7394(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -698817455 ^ var2 ^ var5 * -1743502301 ^ id_7364, 9) ^ id_7365);
        }

        return new String(var4);
    }

    public Cls_214 id_7395() {
        return this.id_7353;
    }

    public Cls_366 id_7396() {
        return this.id_7339;
    }

    public Cls_208 id_7397() {
        return this.id_7356;
    }

    private static boolean id_7375(OutlinesModule var0) {
        return var0.id_0007();
    }

    private static Cls_743 id_2001(Cls_575 var0) {
        return var0.id_0343();
    }

    public Cls_366 id_7398() {
        return this.id_7354;
    }

    public Cls_366 id_7399() {
        return this.Cls_662;
    }

    private static boolean id_4042(PlayerEntity var0) {
        return var0.isAlive();
    }

    public Cls_366 id_7400() {
        return this.id_4609;
    }

    public Cls_366 id_7401() {
        return this.id_7346;
    }

    public Cls_366 id_3818() {
        return this.id_7344;
    }

    public Cls_214 id_7402() {
        return this.id_7338;
    }

    private static void id_7366(OutlinesModule var0) {
        var0.id_7370();
    }

    private static void id_2726(PostEffectProcessor var0, String var1, float var2) {
        var0.setUniforms(var1, var2);
    }

    private static void id_7384(PostEffectProcessor var0, String var1, float var2) {
        var0.setUniforms(var1, var2);
    }

    private static String[] j1i5b3h4xn(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_7385(float var0, float var1) {
        return Math.max(var0, var1);
    }

    private static String id_7386(Exception var0) {
        return var0.getMessage();
    }
}
