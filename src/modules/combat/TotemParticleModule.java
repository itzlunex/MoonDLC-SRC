package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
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
    private final class_2960 id_1669 = class_2960.method_60655("moondlc", "images/particles/glow.png");
    private final class_2960 id_1670 = class_2960.method_60655("moondlc", "images/particles/star.png");
    private final class_2960 id_1593 = class_2960.method_60655("moondlc", "images/particles/spark.png");
    private final class_2960 id_1304 = class_2960.method_60655("moondlc", "images/particles/bloom.png");
    private final class_2960 id_1671 = class_2960.method_60655("moondlc", "images/particles/snowflake.png");
    private final class_2960 id_1672 = class_2960.method_60655("moondlc", "images/particles/heart.png");
    private final class_2960 id_1673 = class_2960.method_60655("moondlc", "images/particles/rhombus.png");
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

    private void id_1685(class_287 var1, class_4587 var2, Cls_497 var3, class_243 var4, float var5, float var6, float var7, long var8) {
        float var10 = var3.Cls_289(var8);
        if (!(var10 <= 0.01F)) {
            class_243 var11 = var3.id_0891(var7).method_1020(var4);
            float var12 = 0.75F + var3.id_1686(var8) * 0.45F;
            float var13 = this.id_1655.id_0175() * var12;
            int var14 = this.Cls_086(var3);
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.92F, this.id_1083(var14, var10 * 0.08F));
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.62F, this.id_1083(var14, var10 * 0.88F));
            this.id_1687(var1, var2, var11, var5, var6, var13 * 0.18F, this.id_1083(16777215, var10 * 0.18F));
        }
    }

    private void id_1687(class_287 var1, class_4587 var2, class_243 var3, float var4, float var5, float var6, int var7) {
        float var8 = (var7 >> 16 & 0xFF) / 255.0F;
        float var9 = (var7 >> 8 & 0xFF) / 255.0F;
        float var10 = (var7 & 0xFF) / 255.0F;
        float var11 = (var7 >> 24 & 0xFF) / 255.0F;
        var2.method_22903();
        var2.method_22904(var3.field_1352, var3.field_1351, var3.field_1350);
        var2.method_22907(class_7833.field_40716.rotationDegrees(var4));
        var2.method_22907(class_7833.field_40714.rotationDegrees(var5));
        Matrix4f var12 = var2.method_23760().method_23761();
        var1.method_22918(var12, -var6, var6, 0.0F).method_22913(0.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var1.method_22918(var12, var6, var6, 0.0F).method_22913(1.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var1.method_22918(var12, var6, -var6, 0.0F).method_22913(1.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var1.method_22918(var12, -var6, -var6, 0.0F).method_22913(0.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var2.method_22909();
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
        if (mc.field_1687 != null && mc.field_1724 != null) {
            long var1 = Math.max(1L, Math.round(this.id_1656.id_0175() * 1000.0F));
            class_243 var3 = mc.field_1724.method_19538();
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

    public void id_1694(class_1297 var1) {
        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        float var3 = this.Cls_008.id_0175();
        List var4 = id_1695(this);
        synchronized (this.id_1674) {
            for (int var6 = 0; var6 < (int)this.id_1654.id_0175(); var6++) {
                this.id_1674
                    .add(
                        new Cls_497(
                            new class_243(var1.method_23317(), var1.method_23318() + var2.nextDouble(0.0, var1.method_17682()), var1.method_23321()),
                            new class_243(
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

    private static List<Cls_497> id_1698(class_2960 var0) {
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
        if (var1.id_1704() instanceof class_2663 var2) {
            if (var2.method_11470() == (35)) {
                mc.execute(() -> this.id_1705(var2));
            }
        }
    }

    private void id_1679(Cls_657 var1) {
        this.id_1706(var1.id_0335(), var1.id_0333());
    }

    private void id_1706(class_4587 var1, float var2) {
        if (mc.field_1773 != null) {
            ArrayList<Cls_497> var3;
            synchronized (this.id_1674) {
                if (this.id_1674.isEmpty()) {
                    return;
                }

                var3 = new ArrayList<Cls_497>(this.id_1674);
            }

            class_4184 var17 = mc.field_1773.method_19418();
            class_243 var5 = var17.method_19326();
            float var6 = -var17.method_19330();
            float var7 = var17.method_19329();
            long var8 = Math.max(1L, Math.round(this.id_1656.id_0175() * 1000.0F));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53880);
            LinkedHashMap<class_2960, List<Cls_497>> var10 = new LinkedHashMap<>();

            for (Cls_497 var12 : var3) {
                var10.computeIfAbsent(var12.id_1707, TotemParticleModule::id_1698).add(var12);
            }

            for (Entry<class_2960, List<Cls_497>> var19 : var10.entrySet()) {
                RenderSystem.setShaderTexture(0, var19.getKey());
                class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                for (Cls_497 var15 : var19.getValue()) {
                    this.id_1685(var13, var1, var15, var5, var6, var7, var2, var8);
                }

                class_9801 var20 = var13.method_60794();
                if (var20 != null) {
                    class_286.method_43433(var20);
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
        int var3 = class_3532.method_15340(Math.round(var2 * 255.0F), 0, 255);
        return var3 << 24 | var1 & 16777215;
    }

    private class_2960 id_1708(String var1) {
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

    private static class_2960 id_1697(TotemParticleModule var0, String var1) {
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

    private void id_1705(class_2663 var1) {
        if (mc.field_1687 != null) {
            class_1297 var2 = var1.method_11469(mc.field_1687);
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
