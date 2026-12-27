package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.util.Formatting;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.Team;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.DataComponentTypes;
import org.joml.Vector2f;
import us.movy.moondlc.mixin.client.accessor.IDrawContextAccessor;

public class Cls_392 implements Cls_595 {
    private static Map<Object, Object> id_5106 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set<String> id_6785 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final NametagsModule id_6786;
    private final List id_6787 = new ArrayList();
    private final List id_6788 = new ArrayList();
    private final List id_6789 = new ArrayList();
    private static final int id_6790 = 1006663791;
    private static final int id_6791 = -2074244034;

    public Cls_392(NametagsModule var1) {
        this.id_6786 = var1;
    }

    private static double id_6793(LivingEntity var0) {
        return -mc.player.distanceTo(var0);
    }

    private void id_3461(DrawContext var1, float var2, List<TntEntity> var3) {
        var3.sort(Comparator.comparingDouble(Cls_392::id_6794));

        for (TntEntity var5 : var3) {
            Cls_827 var6 = this.id_6795(var5, var2);
            if (var6 != null) {
                float var7 = this.id_6796(var5);
                float var8 = var6.top().x;
                float var9 = var6.top().y - 12.0F - 2.0F + this.id_6786.id_6797();
                int var10 = Math.max(0, var5.getFuse());
                String var11 = "TNT [" + var10 / 20.0F + "s]";
                float var12 = Cls_121.id_1879.id_1795(var11, 7.1F) + 8.0F;
                var1.getMatrices().push();
                var1.getMatrices().translate(var8, var9, 0.0F);
                var1.getMatrices().scale(var7, var7, 1.0F);
                this.id_6798(var1, -var12 / 2.0F, 0.0F, var12, 12.0F, false);
                Cls_121.id_1879.id_1789(var1.getMatrices(), var11, -var12 / 2.0F + 4.0F, 2.1F, 7.1F, this.id_6786.Cls_744(), 0.0F);
                var1.getMatrices().pop();
            }
        }
    }

    private static boolean id_6799() {
        return Cls_834.id_0021();
    }

    private List id_6802(PlayerEntity var1) {
        ArrayList var2 = new ArrayList();

        for (StatusEffectInstance var4 : var1.getStatusEffects()) {
            String var5 = I18n.translate(((StatusEffect)var4.getEffectType().value()).getTranslationKey(), new Object[0]);
            int var6 = var4.getAmplifier() + 1;
            int var7 = var4.getDuration() / 20;
            var2.add(var5 + " " + var6 + " | " + var7 / 60 + ":" + String.format("%02d", var7 % 60));
        }

        return var2;
    }

    private List Cls_018(PlayerEntity var1) {
        ArrayList var2 = new ArrayList();
        if (!this.id_6786.id_2108()) {
            return var2;
        }

        this.id_6803(var2, var1.getMainHandStack());
        this.id_6803(var2, var1.getOffHandStack());
        return var2;
    }

    private List id_6804(Cls_748 var1) {
        if (!id_6799()) {
            id_6805();
            throw null;
        }

        if (this.id_6786.id_6806() && var1.id_6807.size() == 1) {
            ItemStack var2 = ((ItemEntity)var1.id_6807.get(0)).getStack();
            ContainerComponent var3 = (ContainerComponent)var2.get(DataComponentTypes.CONTAINER);
            if (var3 == null) {
                return List.of();
            }

            List var4 = id_6808(var3).toList();
            return var4.isEmpty() ? Cls_527() : var4;
        } else {
            return id_6165();
        }
    }

    private void id_6809(DrawContext var1, List var2, float var3, float var4, boolean var5) {
        for (int var6 = 0; var6 < var2.size(); var6++) {
            ItemStack var7 = (ItemStack)var2.get(var6);
            float var8 = var3 + var6 * 16.3F;
            this.Cls_318(var1, var7, var8, var4, 0.8F);
            if (this.id_6786.id_3442()) {
                List var9 = this.id_6810(var7);
                if (!var9.isEmpty()) {
                    float var10 = var5 ? var4 - this.id_6811(var9.size()) - 1.0F : var4 + 12.8F + 1.0F;
                    this.id_6812(var1, var9, var8 + 6.4F, var10);
                }
            }
        }
    }

    private float id_6813(List<String> var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = 0.0F;

        for (String var4 : var1) {
            var2 = Math.max(var2, Cls_121.id_1890.id_1795(var4, 6.8F));
        }

        return var2;
    }

    private Cls_630 id_6814(PlayerEntity var1) {
        ArrayList var2 = new ArrayList();
        boolean var3 = id_1755(this.id_6786, var1);
        String var4 = id_6815(this, var1);
        if (this.id_6786.id_6816()) {
            var2.add(new id_6817(var4, Cls_121.id_1879, 7.1F, var3 ? id_6818() : id_6819()));
        }

        if (this.id_6786.id_6820()) {
            id_6821(this, var2, var1);
        }

        if (this.id_6786.id_1524()) {
            this.id_6822(var2);
            var2.add(
                new id_6817(
                    String.format("%.1fm", mc.player.distanceTo(var1)), Cls_121.id_1890, 6.8F, Cls_217.id_1880()
                )
            );
        }

        if (this.id_6786.id_5996()) {
            int var5 = id_6823(this, var1);
            if (var5 >= 0) {
                this.id_6822(var2);
                var2.add(new id_6817(var5 + " ms", Cls_121.id_1890, 6.8F, Cls_217.id_1880()));
            }
        }

        if (id_5405(this.id_6786)) {
            String var9 = this.id_5826(var1);
            if (!var9.isBlank()) {
                this.id_6822(var2);
                var2.add(new id_6817(var9, Cls_121.id_1890, 6.8F, this.id_6786.Cls_744()));
            }
        }

        if (var2.isEmpty()) {
            var2.add(new id_6817(var4, Cls_121.id_1879, 7.1F, id_6824()));
        }

        return new Cls_630(var2, this.id_6825(var2));
    }

    private static ProtectModule id_4927() {
        return ProtectModule.id_1095();
    }

    private String id_6826(String var1, int var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        String var3 = var1.toLowerCase();
        if (var3.contains("protection")) {
            return "Prot " + var2;
        }

        if (var3.contains("sharpness")) {
            return "Shr " + var2;
        }

        if (var3.contains("efficiency")) {
            return "Eff " + var2;
        }

        if (var3.contains("unbreaking")) {
            return "Unb " + var2;
        }

        if (var3.contains("power")) {
            return "Pow " + var2;
        }

        if (var3.contains("thorns")) {
            return "Thr " + var2;
        }

        if (var3.contains("mending")) {
            return "Mend " + var2;
        }

        if (var3.contains("fire aspect")) {
            return "Fire " + var2;
        }

        if (var3.contains("knockback")) {
            return "Kb " + var2;
        }

        String[] var4 = var1.split("\\s+");
        StringBuilder var5 = new StringBuilder();

        for (String var9 : var4) {
            if (!var9.isEmpty()) {
                var5.append(Character.toUpperCase(var9.charAt(0)));
            }

            if (var5.length() >= 3) {
                break;
            }
        }

        if (var5.isEmpty()) {
            var5.append(var1, 0, Math.min(3, var1.length()));
        }

        return var5 + " " + var2;
    }

    private Color Cls_338(LivingEntity var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var4 = 0;
        int var5 = 0;
        Color var6 = null;

        if (Cls_834.id_0021()) {
            var2 = Math.max(1.0F, var1.getMaxHealth());
            var3 = MathHelper.clamp(var1.getHealth() / var2, 0.0F, 1.0F);
            var4 = Math.round(255.0F * (1.0F - var3));
            var5 = Math.round(
                120.0F + 135.0F * var3
            );
            var6 = new Color(var4, var5, 72, 255);
            return var6;
        }

        Cls_834.id_0022();
        throw null;
    }

    private float id_6827(int var1) {
        return var1 * 12.8F + Math.max(0, var1 - 1) * 3.5F;
    }

    private static Color id_6638(Cls_392 var0, LivingEntity var1) {
        return var0.Cls_338(var1);
    }

    private static List id_6165() {
        return List.of();
    }

    private List id_6828(PlayerEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ArrayList var2 = new ArrayList();
        if (!this.id_6786.id_6829()) {
            return var2;
        }

        this.id_6803(var2, var1.getEquippedStack(EquipmentSlot.HEAD));
        this.id_6803(var2, var1.getEquippedStack(EquipmentSlot.CHEST));
        this.id_6803(var2, var1.getEquippedStack(EquipmentSlot.LEGS));
        this.id_6803(var2, var1.getEquippedStack(EquipmentSlot.FEET));
        return var2;
    }

    private void Cls_318(DrawContext var1, ItemStack var2, float var3, float var4, float var5) {
        var1.getMatrices().push();
        var1.getMatrices().translate(var3, var4, 0.0F);
        var1.getMatrices().scale(var5, var5, 1.0F);
        var1.drawItem(var2, 0, 0);
        var1.drawStackOverlay(mc.textRenderer, var2, 0, 0);
        ((IDrawContextAccessor)var1).callDrawItemBar(var2, 0, 0);
        ((IDrawContextAccessor)var1).callDrawCooldownProgress(var2, 0, 0);
        var1.getMatrices().pop();
    }

    public void id_6830(DrawContext var1, float var2) {
        if (mc.world != null && mc.player != null) {
            boolean var3 = this.id_6786.id_6831.id_0524("TNT");
            boolean var4 = this.id_6786.id_6832();
            this.id_6833(var3, var4);
            Cls_602.id_1060();

            try {
                this.id_6834(var1, var2, this.id_6787);
                if (var3) {
                    this.id_3461(var1, var2, this.id_6788);
                }

                if (var4) {
                    this.id_6835(var1, this.id_6789);
                }
            } finally {
                Cls_602.id_1061();
            }
        }
    }

    private void id_6836(DrawContext var1, List<id_6817> var2, float var3, float var4) {
        float var5 = var3;

        for (id_6817 var7 : var2) {
            var7.id_6837.id_1789(var1.getMatrices(), var7.id_6838, var5, var4, var7.id_6839, var7.id_3490, 0.0F);
            var5 += var7.id_6837.id_1795(var7.id_6838, var7.id_6839);
        }
    }

    private void id_6812(DrawContext var1, List var2, float var3, float var4) {
        this.id_6785(var1, var2, var3, var4, true);
    }

    private static int id_6840(ItemStack var0) {
        return var0.getCount();
    }

    private boolean id_6841(String var1) {
        for (String var3 : id_6785) {
            if (var1.contains(var3)) {
                return true;
            }
        }

        return false;
    }

    private static void id_5108(Cls_392 var0, List var1) {
        var0.id_6822(var1);
    }

    private static String id_6815(Cls_392 var0, PlayerEntity var1) {
        return var0.id_6842(var1);
    }

    private static float Cls_202(LivingEntity var0) {
        return var0.getAbsorptionAmount();
    }

    private static boolean id_5405(NametagsModule var0) {
        return var0.id_6843();
    }

    private static boolean id_3617(String var0) {
        return var0.isBlank();
    }

    private Cls_748 id_1071(List<ItemEntity> var1) {
        double var2 = 0.0;
        double var4 = 0.0;
        double var6 = 0.0;

        for (ItemEntity var9 : var1) {
            var2 += var9.getX();
            var4 += var9.getY() + var9.getBoundingBox().getLengthY() + 0.5;
            var6 += var9.getZ();
        }

        int var12 = var1.size();
        Vec3d var13 = new Vec3d(var2 / var12, var4 / var12, var6 / var12);
        double var10 = mc.player != null ? mc.player.getPos().distanceTo(var13) : 0.0;
        return new Cls_748(var1, var13, var10);
    }

    private void id_6844(DrawContext var1, List<String> var2, float var3, float var4) {
        float var5 = var4;

        for (String var7 : var2) {
            float var8 = Cls_121.id_1890.id_1795(var7, 5.4F);
            Cls_121.id_1890.id_1789(var1.getMatrices(), var7, var3 - var8, var5, 5.4F, Cls_217.id_1880(), 0.0F);
            var5 += 6.2000003F;
        }
    }

    private void id_6785(DrawContext var1, List<String> var2, float var3, float var4, boolean var5) {
        float var6 = var4;

        for (String var8 : var2) {
            float var9 = Cls_121.id_1890.id_1795(var8, 5.4F);
            float var10 = var5 ? var3 - var9 / 2.0F : var3;
            Cls_121.id_1890.id_1789(var1.getMatrices(), var8, var10, var6, 5.4F, Cls_217.id_1880(), 0.0F);
            var6 += 6.2000003F;
        }
    }

    private List id_6845(LivingEntity var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        ArrayList var2 = new ArrayList();
        String var3 = this.id_6846(Formatting.strip(var1.getDisplayName().getString()));
        if ((var3 == null || id_3617(var3)) && this.id_6786.id_6816()) {
            var3 = id_6847(var1).getString();
        }

        if (Cls_029(this.id_6786) && var3 != null && !var3.isBlank()) {
            var2.add(new id_6817(var3, Cls_121.id_1879, 7.1F, Cls_217.id_1880()));
        }

        if (id_6848(this.id_6786)) {
            if (!var2.isEmpty()) {
                var2.add(new id_6817(" [", Cls_121.id_1890, 6.8F, id_6849()));
            } else {
                var2.add(
                    new id_6817(
                        id_6850("㨉", id_6851(1362723959) ^ 784750195, -497753101, 1185953689),
                        Cls_121.id_1890,
                        6.8F,
                        Cls_217.id_1872()
                    )
                );
            }

            var2.add(
                new id_6817(
                    String.valueOf(Math.max(0, id_6852(var1.getHealth()))),
                    Cls_121.id_1879,
                    6.8F,
                    this.Cls_338(var1)
                )
            );
            if (this.id_6786.id_0476() && var1.getAbsorptionAmount() > 0.0F) {
                var2.add(
                    new id_6817(
                        "+" + Math.round(Cls_202(var1)),
                        Cls_121.id_1890,
                        6.8F,
                        new Color(255, 199, 68, 255)
                    )
                );
            }

            var2.add(new id_6817("]", Cls_121.id_1890, 6.8F, id_6853()));
        }

        return var2;
    }

    private void id_6835(DrawContext var1, List var2) {
        List<Cls_748> var3 = this.id_6854(var2);
        var3.sort(Comparator.comparingDouble(Cls_392::id_6855));

        for (Cls_748 var5 : var3) {
            Vector2f var6 = Cls_602.FlameHandsModule(var5.id_6856);
            if (var6.x != 3.4028235E38F && var6.y != 3.4028235E38F) {
                float var7 = MathHelper.clamp(1.0F - (float)var5.id_6857 / 20.0F, 0.5F, 1.0F) * this.id_6786.id_6858();
                List<String> var8 = this.id_6859(var5);
                if (!var8.isEmpty()) {
                    float var9 = this.id_6813(var8) + 8.0F;
                    float var10 = 8.0F + var8.size() * 8.0F;
                    List var11 = this.id_6804(var5);
                    var1.getMatrices().push();
                    var1.getMatrices().translate(var6.x, var6.y + this.id_6786.id_6797(), 0.0F);
                    var1.getMatrices().scale(var7, var7, 1.0F);
                    float var12 = 0.0F;
                    if (!var11.isEmpty()) {
                        var12 = 52.0F;
                        this.id_6860(var1, var11, -62.5F, -var12);
                    }

                    if (this.id_6786.Cls_402()) {
                        this.id_6861(var1, -var9 / 2.0F, 0.0F, var9, var10);
                    }

                    float var13 = 4.0F;

                    for (String var15 : var8) {
                        float var16 = Cls_121.id_1890.id_1795(var15, 6.8F);
                        Cls_121.id_1890.id_1789(var1.getMatrices(), var15, -var16 / 2.0F, var13, 6.8F, Cls_217.id_1880(), 0.0F);
                        var13 += 8.0F;
                    }

                    var1.getMatrices().pop();
                }
            }
        }
    }

    private static double id_6855(Cls_748 var0) {
        return -var0.id_6857;
    }

    private void id_6861(DrawContext var1, float var2, float var3, float var4, float var5) {
        if (this.id_6786.id_6862.id_0195()) {
            Cls_058.id_1193.id_6863(var1.getMatrices(), var2, var3, var4, var5, 4.0F, new Color(0, 0, 0, 130), 0.85F);
        }

        Cls_058.id_1192.id_1790(var1.getMatrices(), var2, var3, var4, var5, 4.0F, this.id_6786.id_6864());
    }

    private List<Cls_748> id_6854(List<ItemEntity> var1) {
        if (!this.id_6786.id_6865()) {
            ArrayList var11 = new ArrayList();

            for (ItemEntity var13 : var1) {
                var11.add(this.id_1071(List.of(var13)));
            }

            return var11;
        } else {
            ArrayList var2 = new ArrayList();
            HashSet var3 = new HashSet();

            for (ItemEntity var5 : var1) {
                if (var3.add(var5.getId())) {
                    ArrayList var6 = new ArrayList();
                    ArrayDeque var7 = new ArrayDeque();
                    var7.add(var5);
                    var6.add(var5);

                    while (!var7.isEmpty()) {
                        ItemEntity var8 = (ItemEntity)var7.poll();

                        for (ItemEntity var10 : var1) {
                            if (!var3.contains(var10.getId()) && var8.squaredDistanceTo(var10) <= 1.0) {
                                var3.add(var10.getId());
                                var6.add(var10);
                                var7.add(var10);
                            }
                        }
                    }

                    var2.add(this.id_1071(var6));
                }
            }

            return var2;
        }
    }

    private void id_6866(DrawContext var1, PlayerEntity var2, float var3, float var4) {
        float var5 = var4;

        for (StatusEffectInstance var7 : var2.getStatusEffects()) {
            String var8 = I18n.translate(((StatusEffect)var7.getEffectType().value()).getTranslationKey(), new Object[0]);
            int var9 = var7.getAmplifier() + 1;
            int var10 = var7.getDuration() / 20;
            String var11 = var8 + " " + var9 + " | " + var10 / 60 + ":" + String.format("%02d", var10 % 60);
            float var12 = Cls_121.id_1890.id_1795(var11, 6.1F);
            Cls_121.id_1890.id_1789(var1.getMatrices(), var11, var3 - var12 / 2.0F, var5, 6.1F, Cls_217.id_1880(), 0.0F);
            var5 += 7.5F;
        }
    }

    private void id_6834(DrawContext var1, float var2, List<LivingEntity> var3) {
        var3.sort(Comparator.comparingDouble(Cls_392::id_6793));

        for (LivingEntity var5 : var3) {
            Cls_827 var6 = this.id_6795(var5, var2);
            if (var6 != null) {
                if (var5 instanceof PlayerEntity var7) {
                    this.id_6867(var1, var7, var6);
                } else {
                    this.id_6868(var1, var5, var6);
                }
            }
        }
    }

    private void id_6833(boolean var1, boolean var2) {
        this.id_6787.clear();
        this.id_6788.clear();
        this.id_6789.clear();

        for (Entity var4 : mc.world.getEntities()) {
            if (var4 instanceof LivingEntity var5 && this.id_6786.id_6869(var5)) {
                this.id_6787.add(var5);
            }

            if (var1 && var4 instanceof TntEntity var6 && this.id_6786.id_6870(var6)) {
                this.id_6788.add(var6);
            }

            if (var2 && var4 instanceof ItemEntity var7 && var7.isAlive()) {
                this.id_6789.add(var7);
            }
        }
    }

    private Cls_827 id_6795(Entity var1, float var2) {
        double var3 = MathHelper.lerp(var2, var1.prevX, var1.getX());
        double var5 = MathHelper.lerp(var2, var1.prevY, var1.getY());
        double var7 = MathHelper.lerp(var2, var1.prevZ, var1.getZ());
        double var9 = var3 - var1.getX();
        double var11 = var5 - var1.getY();
        double var13 = var7 - var1.getZ();
        Box var15 = var1.getBoundingBox().offset(var9, var11, var13).expand(0.04);
        float var16 = 3.4028235E38F;
        float var17 = 3.4028235E38F;
        float var18 = -3.4028235E38F;
        float var19 = -3.4028235E38F;
        int var20 = 0;
        double[] var21 = new double[]{var15.minX, var15.maxX};
        double[] var22 = new double[]{var15.minY, var15.maxY};
        double[] var23 = new double[]{var15.minZ, var15.maxZ};

        for (double var27 : var21) {
            for (double var32 : var22) {
                for (double var37 : var23) {
                    Vector2f var39 = Cls_602.id_1059(var27, var32, var37);
                    if (var39.x != 3.4028235E38F
                        && var39.y != 3.4028235E38F) {
                        var16 = Math.min(var16, var39.x);
                        var17 = Math.min(var17, var39.y);
                        var18 = Math.max(var18, var39.x);
                        var19 = Math.max(var19, var39.y);
                        var20++;
                    }
                }
            }
        }

        if (var20 == 0) {
            return null;
        }

        Vector2f var42 = new Vector2f((var16 + var18) * 0.5F, var17);
        Vector2f var43 = new Vector2f((var16 + var18) * 0.5F, var19);
        return new Cls_827(var42, var43, var16, var17, var18, var19);
    }

    private void id_6868(DrawContext var1, LivingEntity var2, Cls_827 var3) {
        float var4 = this.id_6796(var2);
        float var5 = var3.top().x;
        float var6 = var3.top().y - 12.0F - 2.0F + this.id_6786.id_6797();
        List var7 = this.id_6845(var2);
        if (!var7.isEmpty()) {
            float var8 = this.id_6825(var7) + 8.0F;
            var1.getMatrices().push();
            var1.getMatrices().translate(var5, var6, 0.0F);
            var1.getMatrices().scale(var4, var4, 1.0F);
            this.id_6798(var1, -var8 / 2.0F, 0.0F, var8, 12.0F, false);
            this.id_6836(var1, var7, -var8 / 2.0F + 4.0F, 2.1F);
            var1.getMatrices().pop();
        }
    }

    private void id_6860(DrawContext var1, List var2, float var3, float var4) {
        this.id_6861(var1, var3, var4, 125.0F, 47.0F);
        float var5 = var3 + 4.0F;
        float var6 = var4 + 4.0F;
        float var7 = 117.0F;
        float var8 = 39.0F;
        Cls_058.id_1192.id_1790(var1.getMatrices(), var5, var6, var7, var8, 2.5F, new Color(0, 0, 0, 75));
        Color var9 = new Color(0, 0, 0, 45);

        for (int var10 = 1; var10 < 9; var10++) {
            float var11 = var5 + var10 * 13.0F;
            Cls_058.id_1192.id_1790(var1.getMatrices(), var11, var6, 0.75F, var8, 0.0F, var9);
        }

        for (int var16 = 1; var16 < 3; var16++) {
            float var18 = var6 + var16 * 13.0F;
            Cls_058.id_1192.id_1790(var1.getMatrices(), var5, var18, var7, 0.75F, 0.0F, var9);
        }

        for (int var17 = 0; var17 < Math.min(var2.size(), 27); var17++) {
            ItemStack var19 = (ItemStack)var2.get(var17);
            if (!var19.isEmpty()) {
                int var12 = var17 % 9;
                int var13 = var17 / 9;
                float var14 = var5 + var12 * 13.0F;
                float var15 = var6 + var13 * 13.0F;
                this.Cls_318(var1, var19, var14 + 2.5F, var15 + 2.5F, 0.5F);
            }
        }
    }

    private float id_6825(List<id_6817> var1) {
        float var2 = 0.0F;

        for (id_6817 var4 : var1) {
            var2 += var4.id_6837.id_1795(var4.id_6838, var4.id_6839);
        }

        return var2;
    }

    private void id_6867(DrawContext var1, PlayerEntity var2, Cls_827 var3) {
        float var4 = this.id_6796(var2);
        float var5 = var3.top().x;
        float var6 = var3.top().y - 12.0F - 2.0F + this.id_6786.id_6797();
        Cls_630 var7 = this.id_6814(var2);
        float var8 = var7.width() + 8.0F;
        var1.getMatrices().push();
        var1.getMatrices().translate(var5, var6, 0.0F);
        var1.getMatrices().scale(var4, var4, 1.0F);
        List var9 = this.id_6828(var2);
        if (!var9.isEmpty()) {
            float var10 = this.id_6827(var9.size());
            this.id_6809(var1, var9, -var10 / 2.0F, -14.8F, true);
        }

        this.id_6798(var1, -var8 / 2.0F, 0.0F, var8, 12.0F, this.id_6786.id_6871(var2));
        this.id_6836(var1, var7.segments(), -var8 / 2.0F + 4.0F, 2.1F);
        float var13 = 14.0F;
        List var11 = this.Cls_018(var2);
        if (!var11.isEmpty()) {
            float var12 = this.id_6827(var11.size());
            this.id_6809(var1, var11, -var12 / 2.0F, var13, false);
            var13 += 14.8F;
        }

        if (this.id_6786.id_6872()) {
            this.id_6866(var1, var2, 0.0F, var13);
        }

        var1.getMatrices().pop();
    }

    private float id_6796(Entity var1) {
        float var2 = mc.player.distanceTo(var1);
        return MathHelper.clamp(
                1.0F - var2 / 20.0F,
                0.5F,
                1.0F
            )
            * this.id_6786.id_6858();
    }

    private List<String> id_6859(Cls_748 var1) {
        ArrayList var2 = new ArrayList();
        if (var1.id_6807.size() == 1) {
            ItemStack var5 = ((ItemEntity)var1.id_6807.get(0)).getStack();
            var2.add(this.id_3522(var5));
            return var2;
        }

        for (ItemEntity var4 : var1.id_6807) {
            var2.add(this.id_3522(var4.getStack()));
        }

        return var2;
    }

    private void id_6798(DrawContext var1, float var2, float var3, float var4, float var5, boolean var6) {
        Color var7 = var6 ? this.id_6786.id_6873() : this.id_6786.id_6864();
        if (this.id_6786.id_6862.id_0195()) {
            Cls_058.id_1193.id_6863(var1.getMatrices(), var2, var3, var4, var5, 4.0F, new Color(0, 0, 0, Math.min(145, var7.getAlpha())), 0.85F);
        }

        Cls_058.id_1192.id_1790(var1.getMatrices(), var2, var3, var4, var5, 4.0F, var7);
    }

    private String id_3522(ItemStack var1) {
        String var2 = Formatting.strip(var1.getName().getString());
        if (var2 == null || var2.isBlank()) {
            var2 = var1.getItem().toString();
        }

        if (id_6840(var1) > 1) {
            var2 = var2 + " x" + var1.getCount();
        }

        return var2;
    }

    private void id_6875(List var1, PlayerEntity var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (!var1.isEmpty()) {
            id_5108(this, var1);
        }

        var1.add(new id_6817(id_6876(Math.max(0, Math.round(var2.getHealth()))), Cls_121.id_1879, 6.8F, id_6638(this, var2)));
        var1.add(
            new id_6817(
                id_3643(
                    "꽼\ue2b1㐧",
                    2047230487,
                    -1870499045,
                    id_6878(-834552887) ^ 1231157658
                ),
                Cls_121.id_1890,
                6.8F,
                Cls_217.id_1872()
            )
        );
        if (this.id_6786.id_0476()) {
            if (var2.getAbsorptionAmount() > 0.0F) {
                var1.add(
                    new id_6817(
                        " +" + Math.round(id_4871(var2)),
                        Cls_121.id_1890,
                        6.8F,
                        new Color(
                            255,
                            199,
                            68,
                            255
                        )
                    )
                );
            }
        }
    }

    private void id_6822(List var1) {
        if (!var1.isEmpty()) {
            var1.add(new id_6817(" | ", Cls_121.id_1890, 6.8F, Cls_217.id_1872()));
        }
    }

    private String id_6842(PlayerEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ProtectModule var2 = id_4927();
        Team var3 = var1.getScoreboardTeam();
        String var4 = var3 != null ? Formatting.strip(var3.getPrefix().getString()) : "";
        String var5 = var3 != null ? Formatting.strip(var3.getSuffix().getString()) : "";
        String var6 = this.id_6786.id_6871(var1) ? var2.id_1100(var1.getGameProfile().getName()) : var1.getGameProfile().getName();
        StringBuilder var7 = new StringBuilder();
        if (var4 != null && !var4.isBlank()) {
            var7.append(var4.trim()).append((char)(32));
        }

        var7.append(var6);
        if (var5 != null && !var5.isBlank()) {
            var7.append((char)(32)).append(var5.trim());
        }

        return this.id_6846(var7.toString());
    }

    private String id_5826(PlayerEntity var1) {
        ItemStack var2 = var1.getOffHandStack();
        if (var2.isEmpty()) {
            return "";
        }

        if (!var2.isOf(Items.TOTEM_OF_UNDYING) && !var2.isOf(Items.PLAYER_HEAD)) {
            return "";
        }

        Text var3 = var2.getCustomName();
        if (var3 == null) {
            return "";
        }

        String var4 = Formatting.strip(var3.getString());
        return var4 == null ? "" : var4;
    }

    private void id_6803(List var1, ItemStack var2) {
        if (var2 != null) {
            if (!var2.isEmpty()) {
                var1.add(var2);
            }
        }
    }

    private void Cls_645(DrawContext var1, List var2, float var3, float var4) {
        for (int var5 = 0; var5 < var2.size(); var5++) {
            ItemStack var6 = (ItemStack)var2.get(var5);
            float var7 = var4 + var5 * 16.3F;
            this.Cls_318(var1, var6, var3, var7, 0.8F);
            if (this.id_6786.id_3442()) {
                List var8 = this.id_6810(var6);
                if (!var8.isEmpty()) {
                    this.id_6785(var1, var8, var3 + 12.8F + 6.0F, var7 + 1.0F, false);
                }
            }
        }
    }

    private List id_6810(ItemStack var1) {
        ItemEnchantmentsComponent var2 = (ItemEnchantmentsComponent)var1.get(DataComponentTypes.ENCHANTMENTS);
        if (var2 != null && !var2.isEmpty()) {
            ArrayList var3 = new ArrayList();

            for (RegistryEntry var5 : var2.getEnchantments()) {
                int var6 = var2.getLevel(var5);
                String var7 = ((Enchantment)var5.value()).description().getString();
                if (this.id_6841(var7)) {
                    var3.add(this.id_6826(var7, var6));
                }
            }

            return var3;
        } else {
            return List.of();
        }
    }

    private float id_6811(int var1) {
        return var1 * 6.2000003F;
    }

    private int id_6879(PlayerEntity var1) {
        if (mc.getNetworkHandler() == null) {
            return -1;
        }

        PlayerListEntry var2 = mc.getNetworkHandler().getPlayerListEntry(var1.getUuid());
        return var2 != null ? var2.getLatency() : -1;
    }

    private float id_6880(int var1) {
        return var1 * 12.8F + Math.max(0, var1 - 1) * 3.5F;
    }

    private String id_6846(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (var1 == null) {
            return "";
        }

        String var2 = var1;

        for (Entry var4 : id_5106.entrySet()) {
            if (var2.contains((CharSequence)var4.getKey())) {
                var2 = var2.replace((CharSequence)var4.getKey(), (CharSequence)var4.getValue());
            }
        }

        String var8 = Formatting.strip(var2);
        return var8 == null ? var2 : var8;
    }

    private static Color id_6849() {
        return Cls_217.id_1872();
    }

    private static int id_6823(Cls_392 var0, PlayerEntity var1) {
        return var0.id_6879(var1);
    }

    private static Color id_6818() {
        return Cls_217.id_4527();
    }

    private static void id_6821(Cls_392 var0, List var1, PlayerEntity var2) {
        var0.id_6875(var1, var2);
    }

    private static Color id_6824() {
        return Cls_217.id_1880();
    }

    private static int id_6852(float var0) {
        return Math.round(var0);
    }

    private static boolean id_6848(NametagsModule var0) {
        return var0.id_6820();
    }

    private static String id_6850(String var0, int var1, int var2, int var3) {
        return id_3643(var0, var1, var2, var3);
    }

    private static int id_6851(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_6805() {
        Cls_834.id_0022();
    }

    private static Text id_6847(LivingEntity var0) {
        return var0.getName();
    }

    private static int id_6878(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_3643(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -2119005222 ^ var2 ^ var5 * 907521369 ^ id_6790, 14) ^ id_6791);
        }

        return new String(var4);
    }

    private static Stream id_6808(ContainerComponent var0) {
        return var0.stream();
    }

    private static List Cls_527() {
        return List.of();
    }

    private static Color id_6819() {
        return Cls_217.id_1880();
    }

    private static String id_6881(String var0, int var1, int var2, int var3) {
        return id_3643(var0, var1, var2, var3);
    }

    private static String id_6876(int var0) {
        return String.valueOf(var0);
    }

    private static String[] id_6874(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_1755(NametagsModule var0, PlayerEntity var1) {
        return var0.id_6871(var1);
    }

    private static float id_4871(PlayerEntity var0) {
        return var0.getAbsorptionAmount();
    }

    private static Color id_6853() {
        return Cls_217.id_1872();
    }

    private static boolean Cls_029(NametagsModule var0) {
        return var0.id_6816();
    }

    private static double id_6794(TntEntity var0) {
        return -mc.player.distanceTo(var0);
    }
}
