package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_3532;

@ModuleInfo(name = "Jump Effect", category = ModuleCategory.Cls_213, desc = "Wave highlight on blocks when you jump")
public class JumpEffectModule extends ModuleBase {
    private final Cls_366 id_11087 = new Cls_366(this, "Radius")
        .id_0154(2.0F)
        .id_0155(8.0F)
        .id_0156(1.0F)
        .id_0157(4.0F);
    private final Cls_366 id_4591 = new Cls_366(this, "Speed")
        .id_0154(300.0F)
        .id_0155(2000.0F)
        .id_0156(50.0F)
        .id_0157(800.0F);
    private final Cls_214 id_11698 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 Cls_237 = new Cls_208(this, "Color 1", this::id_6497)
        .id_0303(
            new Cls_349(
                100.0F,
                200.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_11699 = new Cls_208(this, "Color 2", this::id_11700)
        .id_0303(
            new Cls_349(
                255.0F,
                100.0F,
                200.0F,
                255.0F
            )
        );
    private final List<id_3023> Cls_623 = new ArrayList<>();
    private boolean id_1706 = true;
    private final Cls_255<Cls_024> id_11076 = this::id_10586;
    private final Cls_255<Cls_657> id_11701 = this::id_11702;
    private static final int Cls_246 = 201255710;
    private static final int id_10171 = -510084701;

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.Cls_623.clear();
        this.id_1706 = true;
    }

    private int id_1579(int var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else if (id_11703(this.id_11698)) {
            Cls_349 var12 = Cls_312.AutoToolModule();
            return id_8623(var12);
        } else {
            float var2 = (float)(
                (
                        Math.sin(
                                var1 * 0.02
                                    + System.currentTimeMillis() * 0.002
                            )
                            + 1.0
                    )
                    / 2.0
            );
            Cls_349 var3 = id_2005(this.Cls_237);
            Cls_349 var4 = this.id_11699.id_0337();
            float var5 = class_3532.method_16439(var2, var3.id_0349(), id_10533(var4));
            float var6 = Cls_160(var2, var3.id_0325(), id_11704(var4));
            float var7 = class_3532.method_16439(var2, var3.id_0352(), var4.id_0352());
            float var8 = class_3532.method_16439(var2, id_11705(var3), var4.id_0326());
            return new Cls_349(var5, var6, var7, var8).Cls_623();
        }
    }

    private boolean id_6497() {
        return this.id_11698.id_0179();
    }

    private static String[] npy8bytetc9rns(String var0) {
        return var0.split("\u0007\u0017", -1);
    }

    private boolean id_11700() {
        return this.id_11698.id_0179();
    }

    private void id_10586(Cls_024 var1) {
        boolean var2 = false;

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 == null) {
            return;
        }

        var2 = mc.field_1724.method_24828();
        if (this.id_1706) {
            if (!var2) {
                class_2338 var3 = mc.field_1724.method_24515().method_10074();
                this.Cls_623.add(new id_3023(this, var3, System.currentTimeMillis()));
            }
        }

        this.id_1706 = var2;
        this.Cls_623.removeIf(id_3023::id_11706);
    }

    private void id_11702(Cls_657 var1) {
        if (!this.Cls_623.isEmpty()) {
            for (id_3023 var3 : this.Cls_623) {
                var3.id_11707(var1);
            }
        }
    }

    private static float id_11704(Cls_349 var0) {
        return var0.id_0325();
    }

    private static float id_11705(Cls_349 var0) {
        return var0.id_0326();
    }

    private static float id_10533(Cls_349 var0) {
        return var0.id_0349();
    }

    private static float Cls_160(float var0, float var1, float var2) {
        return class_3532.method_16439(var0, var1, var2);
    }

    private static boolean id_11703(Cls_214 var0) {
        return var0.id_0179();
    }

    private static int id_8623(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static Cls_349 id_2005(Cls_208 var0) {
        return var0.id_0337();
    }

    private static String id_11708(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1663849665 ^ var2 - var5) + id_10171, 6) ^ Cls_246 + var5 * -437079533);
        }

        return new String(var4);
    }
}
