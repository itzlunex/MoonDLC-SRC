package us.m0vy.moondlc.m0vyguard;

import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1268;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_745;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;

@ModuleInfo(name = "Fake Player", category = ModuleCategory.id_2775, desc = "Spawns a fake player for testing")
public class FakePlayerModule extends ModuleBase {
    private static final int id_4800 = 100;
    private final Cls_214 id_4801 = new Cls_214(this, "Copy Inventory").id_0305(false);
    private final Cls_214 id_1455 = new Cls_214(this, "Record").id_0305(false);
    private final Cls_214 id_4802 = new Cls_214(this, "Play").id_0305(false);
    private final Cls_214 id_4803 = new Cls_214(this, "Auto Totem").id_0305(false);
    private final Cls_366 id_1594 = new Cls_366(this, "Totems", this::id_4804)
        .id_0154(0.0F)
        .id_0155(64.0F)
        .id_0156(1.0F)
        .id_0157(8.0F);
    public static class_745 id_4805;
    private final List id_4806 = new ArrayList();
    private int id_4807;
    private int id_4808;
    private int id_4809;
    private int id_4810;
    private final Cls_255<Cls_048> id_1095 = this::id_4427;
    private final Cls_255<Cls_024> Cls_548 = this::id_4811;
    private static final int id_4812 = 272153087;
    private static final int id_4197 = 217885394;

    @Override
    public void nt() {
        if (mc != null && mc.field_1687 != null && mc.field_1724 != null) {
            GameProfile var1 = new GameProfile(id_4814(), id_4815(mc.field_1724.method_7334()));
            id_4816(var1.getProperties(), mc.field_1724.method_7334().getProperties());
            id_4805 = new class_745(mc.field_1687, var1);
            id_4805.method_5878(mc.field_1724);
            id_4817(id_4805, mc.field_1724.method_6032());
            id_4805.method_6073(mc.field_1724.method_6067());
            id_4805.field_6235 = 0;
            id_4805.field_6254 = 10;
            id_4805.method_5665(id_4818(id_4805));
            id_4805.method_5880(true);
            if (id_4819(this.id_4801)) {
                id_4820(id_4805, class_1268.field_5808, id_4821(mc.field_1724.method_6047()));
                id_4822(id_4805, class_1268.field_5810, mc.field_1724.method_6079().method_7972());
                id_4805.method_31548().method_5447(36, id_2897(id_4823(id_4824(mc.field_1724), 36)));
                id_2674(id_4805).method_5447(37, id_4825(mc.field_1724.method_31548(), 37).method_7972());
                id_4826(id_4805.method_31548(), 38, id_4827(mc.field_1724.method_31548(), 38).method_7972());
                id_2983(id_4828(id_4805), 39, id_4829(mc.field_1724.method_31548().method_5438(id_4830(1805172167) ^ -474146319)));
            }

            mc.field_1687.method_53875(id_4805);
            this.id_4809 = this.id_4803.id_0179() ? Math.round(this.id_1594.id_0175()) : 0;
            this.id_4810 = 0;
            this.id_4831();
        } else {
            this.id_2790();
        }
    }

    @Override
    public void nc() {
        if (id_4805 != null) {
            id_4805.method_31745(class_5529.field_26998);
            id_4805.method_36209();
            id_4805 = null;
        }

        this.id_4806.clear();
        this.id_4808 = 0;
        this.id_4807 = 0;
        this.id_4809 = 0;
        this.id_4810 = 0;
    }

    private static boolean id_4816(PropertyMap var0, Multimap var1) {
        return var0.putAll(var1);
    }

    private static String[] rp8i9yl76gi(String var0) {
        return var0.split("\b\u001a", -1);
    }

    private static int id_4830(int var0) {
        return Integer.reverse(var0);
    }

    private static class_1799 id_4832(class_745 var0) {
        return var0.method_6079();
    }

    private static boolean id_4834(class_1657 var0) {
        return var0.method_6101();
    }

    private void id_4427(Cls_048 var1) {
        float var2 = 0.0F;

        if (mc.field_1724 != null) {
            if (id_4805 != null) {
                if (var1.id_0453() == id_4805) {
                    var2 = this.id_4835(mc.field_1724, false);
                    this.id_4836(var2, this.id_4837(mc.field_1724));
                    mc.field_1724.method_7350();
                    return;
                }
            }
        }
    }

    private void id_4811(Cls_024 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && id_4805 != null) {
            if (this.id_1455.id_0179()) {
                this.id_4806
                    .add(
                        new id_0301(
                            mc.field_1724.method_23317(),
                            mc.field_1724.method_23318(),
                            mc.field_1724.method_23321(),
                            mc.field_1724.method_36454(),
                            mc.field_1724.method_36455()
                        )
                    );
            } else {
                if (this.id_4802.id_0179() && !this.id_4806.isEmpty()) {
                    this.id_4807++;
                    if (this.id_4807 >= this.id_4806.size()) {
                        this.id_4807 = 0;
                        return;
                    }

                    id_0301 var2 = (id_0301)this.id_4806.get(this.id_4807);
                    id_4805.method_36456(var2.yaw());
                    id_4805.method_36457(var2.pitch());
                    id_4805.method_5636(var2.yaw());
                    id_4805.method_5814(var2.x(), var2.y(), var2.z());
                } else {
                    this.id_4807 = 0;
                }

                this.id_4831();
                if (id_4805.method_29504()) {
                    this.id_4808++;
                    if (this.id_4808 > (10)) {
                        this.id_2790();
                    }
                } else {
                    this.id_4808 = 0;
                }
            }
        }
    }

    private static class_1293 id_4800(class_745 var0, class_6880 var1) {
        return var0.method_6112(var1);
    }

    private boolean id_4804() {
        return !this.id_4803.id_0179();
    }

    private float id_4835(class_1657 var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        var3 = var1.method_7261(0.5F);
        var4 = Math.max(1.0F, (float)var1.method_45325(class_5134.field_23721));
        var5 = var4 * (0.2F + var3 * var3 * 0.8F);
        if (var2) {
            if (var3 > 0.85F) {
                var5 *= 1.5F;
            }
        }

        return Math.max(0.1F, id_4840(this, var5));
    }

    private boolean id_4837(class_1657 var1) {
        return var1.field_6017 > 0.0F
            && !id_4841(var1)
            && !id_4834(var1)
            && !var1.method_5799()
            && !id_4842(var1)
            && !var1.method_5771()
            && !id_2912(var1, class_1294.field_5919)
            && !var1.method_5765()
            && !id_4843(var1)
            && !var1.method_31549().field_7479;
    }

    private void id_4836(float var1, boolean var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;

        if (id_4805 != null) {
            id_4805.field_6235 = 10;
            id_4805.field_6254 = id_4844(-669583873) ^ -5281775;
            id_4805.field_6008 = 10;
            this.id_4845((boolean)var2);
            id_4846(this);
            var3 = id_4805.method_6067();
            var4 = Math.min(var3, var1);
            id_4805.method_6073(Math.max(0.0F, var3 - var4));
            var1 -= var4;
            var5 = id_4847(id_4805) - var1;
            if (var5 <= 0.0F) {
                if (this.id_4803.id_0179()) {
                    if (!(this.id_4809 <= 0)) {
                        this.id_4848();
                        return;
                    }
                }
            }

            id_4805.method_6033(Math.max(0.0F, var5));
            return;
        }
    }

    private float id_4849(float var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (id_4805 == null) {
            return var1;
        }

        float var2 = id_4805.method_6096();
        float var3 = (float)id_4805.method_45325(class_5134.field_23725);
        float var4 = 2.0F + var3 / 4.0F;
        float var5 = class_3532.method_15363(
            var2 - var1 / var4,
            var2 * 0.2F,
            20.0F
        );
        var1 *= 1.0F - var5 / 25.0F;
        class_1293 var6 = id_4800(id_4805, class_1294.field_5907);
        if (var6 != null) {
            var1 *= Math.max(0.0F, 1.0F - (var6.method_5578() + 1) * 0.2F);
        }

        return var1;
    }

    private void id_4848() {
        if (id_4805 != null) {
            if (mc.field_1687 != null) {
                if (!id_4850(id_4832(id_4805), class_1802.field_8288)) {
                    id_4805.method_6122(class_1268.field_5810, new class_1799(class_1802.field_8288));
                }

                this.id_4809 = Math.max(0, this.id_4809 - 1);
                id_4805.method_6122(class_1268.field_5810, class_1799.field_8037);
                id_4805.method_6012();
                id_4805.method_6033(1.0F);
                id_4805.method_6073(8.0F);
                id_4805.method_5711((byte)(35));
                mc.field_1687
                    .method_43128(
                        mc.field_1724,
                        id_4805.method_23317(),
                        id_4805.method_23318(),
                        id_4805.method_23321(),
                        class_3417.field_14931,
                        class_3419.field_15248,
                        1.0F,
                        1.0F
                    );
                id_4805.method_6092(new class_1293(class_1294.field_5924, 900, 1));
                id_4805.method_6092(new class_1293(class_1294.field_5898, 100, 1));
                id_4805.method_6092(new class_1293(class_1294.field_5918, 800, 0));
                this.id_4808 = 0;
                this.id_4810 = 1;
                return;
            }
        }
    }

    private static UUID id_4814() {
        return UUID.randomUUID();
    }

    private static boolean id_4819(Cls_214 var0) {
        return var0.id_0179();
    }

    private static class_1661 id_4824(class_746 var0) {
        return var0.method_31548();
    }

    private static String id_4815(GameProfile var0) {
        return var0.getName();
    }

    private static class_1799 id_2897(class_1799 var0) {
        return var0.method_7972();
    }

    private static class_1799 id_4821(class_1799 var0) {
        return var0.method_7972();
    }

    private static class_1799 id_4825(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static class_1799 id_4827(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static void id_4826(class_1661 var0, int var1, class_1799 var2) {
        var0.method_5447(var1, var2);
    }

    private static class_1661 id_4828(class_745 var0) {
        return var0.method_31548();
    }

    private static boolean id_4842(class_1657 var0) {
        return var0.method_5869();
    }

    private static void id_4822(class_745 var0, class_1268 var1, class_1799 var2) {
        var0.method_6122(var1, var2);
    }

    private static class_1799 id_4823(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static float id_4847(class_745 var0) {
        return var0.method_6032();
    }

    private static String id_4851(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -939621959 ^ var2 ^ var5 * -1603986555 ^ id_4812, 16) ^ id_4197);
        }

        return new String(var4);
    }

    private static boolean id_4843(class_1657 var0) {
        return var0.method_5624();
    }

    private static boolean id_4850(class_1799 var0, class_1792 var1) {
        return var0.method_31574(var1);
    }

    private static class_2561 id_4818(class_745 var0) {
        return var0.method_5477();
    }

    private static String[] id_4839(String var0) {
        return var0.split("\u0002\u0019", -1);
    }

    private static class_1661 id_2674(class_745 var0) {
        return var0.method_31548();
    }

    private static float id_4840(FakePlayerModule var0, float var1) {
        return var0.id_4849(var1);
    }

    private static class_1799 id_4829(class_1799 var0) {
        return var0.method_7972();
    }

    private static boolean id_2912(class_1657 var0, class_6880 var1) {
        return var0.method_6059(var1);
    }

    private static int id_4844(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_4846(FakePlayerModule var0) {
        var0.id_4852();
    }

    private static void id_2983(class_1661 var0, int var1, class_1799 var2) {
        var0.method_5447(var1, var2);
    }

    private static boolean id_4841(class_1657 var0) {
        return var0.method_24828();
    }

    private static void id_4817(class_745 var0, float var1) {
        var0.method_6033(var1);
    }

    private static void id_4820(class_745 var0, class_1268 var1, class_1799 var2) {
        var0.method_6122(var1, var2);
    }

    private void id_4831() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (id_4805 != null && this.id_4803.id_0179() && !id_4805.method_6079().method_31574(class_1802.field_8288) && this.id_4809 > 0) {
            if (this.id_4810 > 0) {
                this.id_4810--;
            } else {
                id_4805.method_6122(class_1268.field_5810, new class_1799(class_1802.field_8288));
            }
        }
    }

    private void id_4852() {
        if (id_4805 != null && mc.field_1724 != null) {
            class_243 var1 = id_4805.method_19538().method_1020(mc.field_1724.method_19538());
            if (var1.method_1027() < 1.0E-4) {
                var1 = mc.field_1724.method_5828(1.0F);
            }

            class_243 var2 = new class_243(var1.field_1352, 0.0, var1.field_1350);
            if (!(var2.method_1027() < 1.0E-4)) {
                class_243 var3 = var2.method_1029().method_1021(0.34);
                id_4805.method_18800(var3.field_1352, 0.18, var3.field_1350);
                id_4805.field_6037 = true;
            }
        }
    }

    private void id_4845(boolean var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1687 != null && mc.field_1724 != null && id_4805 != null) {
            mc.field_1687
                .method_43128(
                    mc.field_1724,
                    id_4805.method_23317(),
                    id_4805.method_23318(),
                    id_4805.method_23321(),
                    var1 ? class_3417.field_15016 : class_3417.field_15115,
                    class_3419.field_15248,
                    var1 ? 1.0F : 0.75F,
                    var1 ? 1.0F : 1.12F
                );
            if (var1) {
                mc.field_1724.method_7277(id_4805);
            }
        }
    }
}
