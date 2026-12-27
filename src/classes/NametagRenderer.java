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

public class NametagRenderer implements ClientHolder {
    private static Map<Object, Object> map = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set<String> newKeySet = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final NametagsModule nametagsModule;
    private final List list = new ArrayList();
    private final List list2 = new ArrayList();
    private final List list3 = new ArrayList();
    private static final int id_6790 = 1006663791;
    private static final int id_6791 = -2074244034;

    public NametagRenderer(NametagsModule nametagsModule) {
        this.nametagsModule = nametagsModule;
    }

    private static double getSortKey(LivingEntity entity) {
        return -mc.player.distanceTo(entity);
    }

    private void drawTntEntities(DrawContext context, float delta, List<TntEntity> list2) {
        list2.sort(Comparator.comparingDouble(NametagRenderer::getSortKey));

        for (TntEntity entity : list2) {
            NametagBounds nametagBounds = this.findNametagBounds(entity, delta);
            if (nametagBounds != null) {
                float x2 = this.getScaleFor(entity);
                float x = nametagBounds.top().x;
                float y = nametagBounds.top().y - 12.0F - 2.0F + this.nametagsModule.getYOffset();
                int fuse = Math.max(0, entity.getFuse());
                String text = "TNT [" + fuse / 20.0F + "s]";
                float width = Fonts.PRODUCT_SANS_BOLD.getWidth(text, 7.1F) + 8.0F;
                context.getMatrices().push();
                context.getMatrices().translate(x, y, 0.0F);
                context.getMatrices().scale(x2, x2, 1.0F);
                this.drawRoundedRect(context, -width / 2.0F, 0.0F, width, 12.0F, false);
                Fonts.PRODUCT_SANS_BOLD.draw(context.getMatrices(), text, -width / 2.0F + 4.0F, 2.1F, 7.1F, this.nametagsModule.createColor(), 0.0F);
                context.getMatrices().pop();
            }
        }
    }

    private List id_6802(PlayerEntity player) {
        ArrayList list = new ArrayList();

        for (StatusEffectInstance statusEffectInstance : player.getStatusEffects()) {
            String text = I18n.translate(((StatusEffect)statusEffectInstance.getEffectType().value()).getTranslationKey(), new Object[0]);
            int var6 = statusEffectInstance.getAmplifier() + 1;
            int var7 = statusEffectInstance.getDuration() / 20;
            list.add(text + " " + var6 + " | " + var7 / 60 + ":" + String.format("%02d", var7 % 60));
        }

        return list;
    }

    private List Cls_018(PlayerEntity entity) {
        ArrayList list = new ArrayList();
        if (!this.nametagsModule.isHandItems()) {
            return list;
        }

        this.addIfPresent(list, entity.getMainHandStack());
        this.addIfPresent(list, entity.getOffHandStack());
        return list;
    }

    private List id_6804(ItemStackGroup itemStackGroup) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.nametagsModule.isShulkerPreview() && itemStackGroup.items.size() == 1) {
            ItemStack stack = ((ItemEntity)itemStackGroup.items.get(0)).getStack();
            ContainerComponent stack2 = (ContainerComponent)stack.get(DataComponentTypes.CONTAINER);
            if (stack2 == null) {
                return List.of();
            }

            List stack22 = stack2.stream().toList();
            return stack22.isEmpty() ? List.of() : stack22;
        } else {
            return List.of();
        }
    }

    private void drawList(DrawContext context, List list, float var3, float y, boolean var5) {
        for (int i = 0; i < list.size(); i++) {
            ItemStack item = (ItemStack)list.get(i);
            float x = var3 + i * 16.3F;
            this.drawStack(context, item, x, y, 0.8F);
            if (this.nametagsModule.isEnchants()) {
                List list2 = this.getEnchantments(item);
                if (!list2.isEmpty()) {
                    float y2 = var5 ? y - this.id_6811(list2.size()) - 1.0F : y + 12.8F + 1.0F;
                    this.drawList(context, list2, x + 6.4F, y2);
                }
            }
        }
    }

    private float id_6813(List<String> strings) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        float var2 = 0.0F;

        for (String text : strings) {
            var2 = Math.max(var2, Fonts.PRODUCT_SANS_MEDIUM.getWidth(text, 6.8F));
        }

        return var2;
    }

    private NametagLine computeNametagLine(PlayerEntity entity) {
        ArrayList segments = new ArrayList();
        boolean friend = this.nametagsModule.isFriend(entity);
        String text = this.id_6842(entity);
        if (this.nametagsModule.isName()) {
            segments.add(new NametagText(text, Fonts.PRODUCT_SANS_BOLD, 7.1F, friend ? ThemeColorUtil.id_4527() : ThemeColorUtil.getSecondaryColor()));
        }

        if (this.nametagsModule.isHealth()) {
            this.id_6875(segments, entity);
        }

        if (this.nametagsModule.isDistance()) {
            this.addSeparator(segments);
            segments.add(
                new NametagText(
                    String.format("%.1fm", mc.player.distanceTo(entity)), Fonts.PRODUCT_SANS_MEDIUM, 6.8F, ThemeColorUtil.getSecondaryColor()
                )
            );
        }

        if (this.nametagsModule.isPing()) {
            int var5 = this.id_6879(entity);
            if (var5 >= 0) {
                this.addSeparator(segments);
                segments.add(new NametagText(var5 + " ms", Fonts.PRODUCT_SANS_MEDIUM, 6.8F, ThemeColorUtil.getSecondaryColor()));
            }
        }

        if (this.nametagsModule.isSpecialItem()) {
            String text2 = this.id_5826(entity);
            if (!text2.isBlank()) {
                this.addSeparator(segments);
                segments.add(new NametagText(text2, Fonts.PRODUCT_SANS_MEDIUM, 6.8F, this.nametagsModule.createColor()));
            }
        }

        if (segments.isEmpty()) {
            segments.add(new NametagText(text, Fonts.PRODUCT_SANS_BOLD, 7.1F, ThemeColorUtil.getSecondaryColor()));
        }

        return new NametagLine(segments, this.getSegmentsWidth(segments));
    }

    private String id_6826(String text, int level) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        String text2 = text.toLowerCase();
        if (text2.contains("protection")) {
            return "Prot " + level;
        }

        if (text2.contains("sharpness")) {
            return "Shr " + level;
        }

        if (text2.contains("efficiency")) {
            return "Eff " + level;
        }

        if (text2.contains("unbreaking")) {
            return "Unb " + level;
        }

        if (text2.contains("power")) {
            return "Pow " + level;
        }

        if (text2.contains("thorns")) {
            return "Thr " + level;
        }

        if (text2.contains("mending")) {
            return "Mend " + level;
        }

        if (text2.contains("fire aspect")) {
            return "Fire " + level;
        }

        if (text2.contains("knockback")) {
            return "Kb " + level;
        }

        String[] parts = text.split("\\s+");
        StringBuilder builder = new StringBuilder();

        for (String text3 : parts) {
            if (!text3.isEmpty()) {
                builder.append(Character.toUpperCase(text3.charAt(0)));
            }

            if (builder.length() >= 3) {
                break;
            }
        }

        if (builder.isEmpty()) {
            builder.append(text, 0, Math.min(3, text.length()));
        }

        return builder + " " + level;
    }

    private Color computeColor(LivingEntity entity) {
        float maxHealth = 0.0F;
        float var3 = 0.0F;
        int var4 = 0;
        int var5 = 0;
        Color color = null;

        if (LauncherSession.isVerified()) {
            maxHealth = Math.max(1.0F, entity.getMaxHealth());
            var3 = MathHelper.clamp(entity.getHealth() / maxHealth, 0.0F, 1.0F);
            var4 = Math.round(255.0F * (1.0F - var3));
            var5 = Math.round(
                120.0F + 135.0F * var3
            );
            color = new Color(var4, var5, 72, 255);
            return color;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private float getRowsHeight(int listCount) {
        return listCount * 12.8F + Math.max(0, listCount - 1) * 3.5F;
    }

    private List id_6828(PlayerEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ArrayList list = new ArrayList();
        if (!this.nametagsModule.id_6829()) {
            return list;
        }

        this.addIfPresent(list, entity.getEquippedStack(EquipmentSlot.HEAD));
        this.addIfPresent(list, entity.getEquippedStack(EquipmentSlot.CHEST));
        this.addIfPresent(list, entity.getEquippedStack(EquipmentSlot.LEGS));
        this.addIfPresent(list, entity.getEquippedStack(EquipmentSlot.FEET));
        return list;
    }

    private void drawStack(DrawContext context, ItemStack item, float x, float y, float x2) {
        context.getMatrices().push();
        context.getMatrices().translate(x, y, 0.0F);
        context.getMatrices().scale(x2, x2, 1.0F);
        context.drawItem(item, 0, 0);
        context.drawStackOverlay(mc.textRenderer, item, 0, 0);
        ((IDrawContextAccessor)context).callDrawItemBar(item, 0, 0);
        ((IDrawContextAccessor)context).callDrawCooldownProgress(item, 0, 0);
        context.getMatrices().pop();
    }

    public void drawTntEntities(DrawContext context, float delta) {
        if (mc.world != null && mc.player != null) {
            boolean tnt = this.nametagsModule.renderFor.isSelected("TNT");
            boolean items = this.nametagsModule.isItems();
            this.id_6833(tnt, items);
            ScreenProjector.begin();

            try {
                this.drawEntities(context, delta, this.list);
                if (tnt) {
                    this.drawTntEntities(context, delta, this.list2);
                }

                if (items) {
                    this.drawList(context, this.list3);
                }
            } finally {
                ScreenProjector.end();
            }
        }
    }

    private void drawNametagTexts(DrawContext context, List<NametagText> segments, float x2, float y) {
        float x = x2;

        for (NametagText nametagText : segments) {
            nametagText.font.draw(context.getMatrices(), nametagText.text, x, y, nametagText.size, nametagText.color, 0.0F);
            x += nametagText.font.getWidth(nametagText.text, nametagText.size);
        }
    }

    private void drawList(DrawContext context, List list, float var3, float y) {
        this.drawStrings(context, list, var3, y, true);
    }

    private boolean id_6841(String text) {
        for (String text2 : newKeySet) {
            if (text.contains(text2)) {
                return true;
            }
        }

        return false;
    }

    private ItemStackGroup findItemStackGroup(List<ItemEntity> items) {
        double var2 = 0.0;
        double var4 = 0.0;
        double var6 = 0.0;

        for (ItemEntity itemEntity : items) {
            var2 += itemEntity.getX();
            var4 += itemEntity.getY() + itemEntity.getBoundingBox().getLengthY() + 0.5;
            var6 += itemEntity.getZ();
        }

        int itemCount = items.size();
        Vec3d anchor = new Vec3d(var2 / itemCount, var4 / itemCount, var6 / itemCount);
        double distance = mc.player != null ? mc.player.getPos().distanceTo(anchor) : 0.0;
        return new ItemStackGroup(items, anchor, distance);
    }

    private void drawStrings(DrawContext context, List<String> strings, float var3, float y2) {
        float y = y2;

        for (String text : strings) {
            float width = Fonts.PRODUCT_SANS_MEDIUM.getWidth(text, 5.4F);
            Fonts.PRODUCT_SANS_MEDIUM.draw(context.getMatrices(), text, var3 - width, y, 5.4F, ThemeColorUtil.getSecondaryColor(), 0.0F);
            y += 6.2000003F;
        }
    }

    private void drawStrings(DrawContext context, List<String> strings, float var3, float y2, boolean var5) {
        float y = y2;

        for (String text : strings) {
            float width = Fonts.PRODUCT_SANS_MEDIUM.getWidth(text, 5.4F);
            float x = var5 ? var3 - width / 2.0F : var3;
            Fonts.PRODUCT_SANS_MEDIUM.draw(context.getMatrices(), text, x, y, 5.4F, ThemeColorUtil.getSecondaryColor(), 0.0F);
            y += 6.2000003F;
        }
    }

    private List id_6845(LivingEntity entity) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        ArrayList list = new ArrayList();
        String text = this.replaceNames(Formatting.strip(entity.getDisplayName().getString()));
        if ((text == null || text.isBlank()) && this.nametagsModule.isName()) {
            text = entity.getName().getString();
        }

        if (this.nametagsModule.isName() && text != null && !text.isBlank()) {
            list.add(new NametagText(text, Fonts.PRODUCT_SANS_BOLD, 7.1F, ThemeColorUtil.getSecondaryColor()));
        }

        if (this.nametagsModule.isHealth()) {
            if (!list.isEmpty()) {
                list.add(new NametagText(" [", Fonts.PRODUCT_SANS_MEDIUM, 6.8F, ThemeColorUtil.getColor()));
            } else {
                list.add(
                    new NametagText(
                        "[",
                        Fonts.PRODUCT_SANS_MEDIUM,
                        6.8F,
                        ThemeColorUtil.getColor()
                    )
                );
            }

            list.add(
                new NametagText(
                    String.valueOf(Math.max(0, Math.round(entity.getHealth()))),
                    Fonts.PRODUCT_SANS_BOLD,
                    6.8F,
                    this.computeColor(entity)
                )
            );
            if (this.nametagsModule.isAbsorption() && entity.getAbsorptionAmount() > 0.0F) {
                list.add(
                    new NametagText(
                        "+" + Math.round(entity.getAbsorptionAmount()),
                        Fonts.PRODUCT_SANS_MEDIUM,
                        6.8F,
                        new Color(255, 199, 68, 255)
                    )
                );
            }

            list.add(new NametagText("]", Fonts.PRODUCT_SANS_MEDIUM, 6.8F, ThemeColorUtil.getColor()));
        }

        return list;
    }

    private void drawList(DrawContext context, List list3) {
        List<ItemStackGroup> itemStackGroups = this.computeItemStackGroups(list3);
        itemStackGroups.sort(Comparator.comparingDouble(NametagRenderer::id_6855));

        for (ItemStackGroup itemStackGroup : itemStackGroups) {
            Vector2f vector2f = ScreenProjector.computeVector2f(itemStackGroup.anchor);
            if (vector2f.x != 3.4028235E38F && vector2f.y != 3.4028235E38F) {
                float x = MathHelper.clamp(1.0F - (float)itemStackGroup.distance / 20.0F, 0.5F, 1.0F) * this.nametagsModule.getScale();
                List<String> strings = this.findStrings(itemStackGroup);
                if (!strings.isEmpty()) {
                    float width2 = this.id_6813(strings) + 8.0F;
                    float height = 8.0F + strings.size() * 8.0F;
                    List list = this.id_6804(itemStackGroup);
                    context.getMatrices().push();
                    context.getMatrices().translate(vector2f.x, vector2f.y + this.nametagsModule.getYOffset(), 0.0F);
                    context.getMatrices().scale(x, x, 1.0F);
                    float var12 = 0.0F;
                    if (!list.isEmpty()) {
                        var12 = 52.0F;
                        this.id_6860(context, list, -62.5F, -var12);
                    }

                    if (this.nametagsModule.isItemBackgrounds()) {
                        this.drawRoundedRect(context, -width2 / 2.0F, 0.0F, width2, height);
                    }

                    float y = 4.0F;

                    for (String text : strings) {
                        float width = Fonts.PRODUCT_SANS_MEDIUM.getWidth(text, 6.8F);
                        Fonts.PRODUCT_SANS_MEDIUM.draw(context.getMatrices(), text, -width / 2.0F, y, 6.8F, ThemeColorUtil.getSecondaryColor(), 0.0F);
                        y += 8.0F;
                    }

                    context.getMatrices().pop();
                }
            }
        }
    }

    private static double id_6855(ItemStackGroup itemStackGroup) {
        return -itemStackGroup.distance;
    }

    private void drawRoundedRect(DrawContext context, float x, float y, float width, float height) {
        if (this.nametagsModule.blur.getValue()) {
            RenderHelpers.blurRectRenderer.addQuad(context.getMatrices(), x, y, width, height, 4.0F, new Color(0, 0, 0, 130), 0.85F);
        }

        RenderHelpers.ARC_RENDERER.drawRoundedRect(context.getMatrices(), x, y, width, height, 4.0F, this.nametagsModule.getColor());
    }

    private List<ItemStackGroup> computeItemStackGroups(List<ItemEntity> list3) {
        if (!this.nametagsModule.isItemGrouping()) {
            ArrayList list = new ArrayList();

            for (ItemEntity itemEntity : list3) {
                list.add(this.findItemStackGroup(List.of(itemEntity)));
            }

            return list;
        } else {
            ArrayList list = new ArrayList();
            HashSet set = new HashSet();

            for (ItemEntity itemEntity : list3) {
                if (set.add(itemEntity.getId())) {
                    ArrayList list2 = new ArrayList();
                    ArrayDeque queue = new ArrayDeque();
                    queue.add(itemEntity);
                    list2.add(itemEntity);

                    while (!queue.isEmpty()) {
                        ItemEntity itemEntity2 = (ItemEntity)queue.poll();

                        for (ItemEntity entity : list3) {
                            if (!set.contains(entity.getId()) && itemEntity2.squaredDistanceTo(entity) <= 1.0) {
                                set.add(entity.getId());
                                list2.add(entity);
                                queue.add(entity);
                            }
                        }
                    }

                    list.add(this.findItemStackGroup(list2));
                }
            }

            return list;
        }
    }

    private void drawPlayer(DrawContext context, PlayerEntity entity, float var3, float y2) {
        float y = y2;

        for (StatusEffectInstance statusEffectInstance : entity.getStatusEffects()) {
            String text2 = I18n.translate(((StatusEffect)statusEffectInstance.getEffectType().value()).getTranslationKey(), new Object[0]);
            int var9 = statusEffectInstance.getAmplifier() + 1;
            int var10 = statusEffectInstance.getDuration() / 20;
            String text = text2 + " " + var9 + " | " + var10 / 60 + ":" + String.format("%02d", var10 % 60);
            float width = Fonts.PRODUCT_SANS_MEDIUM.getWidth(text, 6.1F);
            Fonts.PRODUCT_SANS_MEDIUM.draw(context.getMatrices(), text, var3 - width / 2.0F, y, 6.1F, ThemeColorUtil.getSecondaryColor(), 0.0F);
            y += 7.5F;
        }
    }

    private void drawEntities(DrawContext context, float delta, List<LivingEntity> list) {
        list.sort(Comparator.comparingDouble(NametagRenderer::getSortKey));

        for (LivingEntity entity2 : list) {
            NametagBounds nametagBounds = this.findNametagBounds(entity2, delta);
            if (nametagBounds != null) {
                if (entity2 instanceof PlayerEntity entity) {
                    this.drawPlayer(context, entity, nametagBounds);
                } else {
                    this.drawNametagTexts(context, entity2, nametagBounds);
                }
            }
        }
    }

    private void id_6833(boolean tnt, boolean items) {
        this.list.clear();
        this.list2.clear();
        this.list3.clear();

        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof LivingEntity entity2 && this.nametagsModule.id_6869(entity2)) {
                this.list.add(entity2);
            }

            if (tnt && entity instanceof TntEntity tntEntity && this.nametagsModule.id_6870(tntEntity)) {
                this.list2.add(tntEntity);
            }

            if (items && entity instanceof ItemEntity itemEntity && itemEntity.isAlive()) {
                this.list3.add(itemEntity);
            }
        }
    }

    private NametagBounds findNametagBounds(Entity entity, float delta) {
        double var3 = MathHelper.lerp(delta, entity.prevX, entity.getX());
        double var5 = MathHelper.lerp(delta, entity.prevY, entity.getY());
        double var7 = MathHelper.lerp(delta, entity.prevZ, entity.getZ());
        double x = var3 - entity.getX();
        double y = var5 - entity.getY();
        double z = var7 - entity.getZ();
        Box box = entity.getBoundingBox().offset(x, y, z).expand(0.04);
        float minX = 3.4028235E38F;
        float minY = 3.4028235E38F;
        float maxX = -3.4028235E38F;
        float maxY = -3.4028235E38F;
        int var20 = 0;
        double[] values = new double[]{box.minX, box.maxX};
        double[] values2 = new double[]{box.minY, box.maxY};
        double[] values3 = new double[]{box.minZ, box.maxZ};

        for (double x2 : values) {
            for (double y2 : values2) {
                for (double z2 : values3) {
                    Vector2f vector2f = ScreenProjector.computeVector2f(x2, y2, z2);
                    if (vector2f.x != 3.4028235E38F
                        && vector2f.y != 3.4028235E38F) {
                        minX = Math.min(minX, vector2f.x);
                        minY = Math.min(minY, vector2f.y);
                        maxX = Math.max(maxX, vector2f.x);
                        maxY = Math.max(maxY, vector2f.y);
                        var20++;
                    }
                }
            }
        }

        if (var20 == 0) {
            return null;
        }

        Vector2f top = new Vector2f((minX + maxX) * 0.5F, minY);
        Vector2f bottom = new Vector2f((minX + maxX) * 0.5F, maxY);
        return new NametagBounds(top, bottom, minX, minY, maxX, maxY);
    }

    private void drawNametagTexts(DrawContext context, LivingEntity entity, NametagBounds nametagBounds) {
        float x2 = this.getScaleFor(entity);
        float x = nametagBounds.top().x;
        float y = nametagBounds.top().y - 12.0F - 2.0F + this.nametagsModule.getYOffset();
        List segments = this.id_6845(entity);
        if (!segments.isEmpty()) {
            float width = this.getSegmentsWidth(segments) + 8.0F;
            context.getMatrices().push();
            context.getMatrices().translate(x, y, 0.0F);
            context.getMatrices().scale(x2, x2, 1.0F);
            this.drawRoundedRect(context, -width / 2.0F, 0.0F, width, 12.0F, false);
            this.drawNametagTexts(context, segments, -width / 2.0F + 4.0F, 2.1F);
            context.getMatrices().pop();
        }
    }

    private void id_6860(DrawContext context, List list, float x3, float y3) {
        this.drawRoundedRect(context, x3, y3, 125.0F, 47.0F);
        float x = x3 + 4.0F;
        float y = y3 + 4.0F;
        float width = 117.0F;
        float height = 39.0F;
        RenderHelpers.ARC_RENDERER.drawRoundedRect(context.getMatrices(), x, y, width, height, 2.5F, new Color(0, 0, 0, 75));
        Color color = new Color(0, 0, 0, 45);

        for (int i = 1; i < 9; i++) {
            float x2 = x + i * 13.0F;
            RenderHelpers.ARC_RENDERER.drawRoundedRect(context.getMatrices(), x2, y, 0.75F, height, 0.0F, color);
        }

        for (int i = 1; i < 3; i++) {
            float y2 = y + i * 13.0F;
            RenderHelpers.ARC_RENDERER.drawRoundedRect(context.getMatrices(), x, y2, width, 0.75F, 0.0F, color);
        }

        for (int i = 0; i < Math.min(list.size(), 27); i++) {
            ItemStack item = (ItemStack)list.get(i);
            if (!item.isEmpty()) {
                int var12 = i % 9;
                int var13 = i / 9;
                float var14 = x + var12 * 13.0F;
                float var15 = y + var13 * 13.0F;
                this.drawStack(context, item, var14 + 2.5F, var15 + 2.5F, 0.5F);
            }
        }
    }

    private float getSegmentsWidth(List<NametagText> segments) {
        float var2 = 0.0F;

        for (NametagText nametagText : segments) {
            var2 += nametagText.font.getWidth(nametagText.text, nametagText.size);
        }

        return var2;
    }

    private void drawPlayer(DrawContext context, PlayerEntity entity, NametagBounds nametagBounds) {
        float x2 = this.getScaleFor(entity);
        float x = nametagBounds.top().x;
        float y = nametagBounds.top().y - 12.0F - 2.0F + this.nametagsModule.getYOffset();
        NametagLine nametagLine = this.computeNametagLine(entity);
        float width = nametagLine.width() + 8.0F;
        context.getMatrices().push();
        context.getMatrices().translate(x, y, 0.0F);
        context.getMatrices().scale(x2, x2, 1.0F);
        List list = this.id_6828(entity);
        if (!list.isEmpty()) {
            float rowsHeight = this.getRowsHeight(list.size());
            this.drawList(context, list, -rowsHeight / 2.0F, -14.8F, true);
        }

        this.drawRoundedRect(context, -width / 2.0F, 0.0F, width, 12.0F, this.nametagsModule.isFriend(entity));
        this.drawNametagTexts(context, nametagLine.segments(), -width / 2.0F + 4.0F, 2.1F);
        float y2 = 14.0F;
        List list2 = this.Cls_018(entity);
        if (!list2.isEmpty()) {
            float rowsHeight = this.getRowsHeight(list2.size());
            this.drawList(context, list2, -rowsHeight / 2.0F, y2, false);
            y2 += 14.8F;
        }

        if (this.nametagsModule.isEffects()) {
            this.drawPlayer(context, entity, 0.0F, y2);
        }

        context.getMatrices().pop();
    }

    private float getScaleFor(Entity entity) {
        float var2 = mc.player.distanceTo(entity);
        return MathHelper.clamp(
                1.0F - var2 / 20.0F,
                0.5F,
                1.0F
            )
            * this.nametagsModule.getScale();
    }

    private List<String> findStrings(ItemStackGroup itemStackGroup) {
        ArrayList list = new ArrayList();
        if (itemStackGroup.items.size() == 1) {
            ItemStack stack = ((ItemEntity)itemStackGroup.items.get(0)).getStack();
            list.add(this.computeItem(stack));
            return list;
        }

        for (ItemEntity itemEntity : itemStackGroup.items) {
            list.add(this.computeItem(itemEntity.getStack()));
        }

        return list;
    }

    private void drawRoundedRect(DrawContext context, float x, float y, float width, float height, boolean friend) {
        Color color = friend ? this.nametagsModule.id_6873() : this.nametagsModule.getColor();
        if (this.nametagsModule.blur.getValue()) {
            RenderHelpers.blurRectRenderer.addQuad(context.getMatrices(), x, y, width, height, 4.0F, new Color(0, 0, 0, Math.min(145, color.getAlpha())), 0.85F);
        }

        RenderHelpers.ARC_RENDERER.drawRoundedRect(context.getMatrices(), x, y, width, height, 4.0F, color);
    }

    private String computeItem(ItemStack stack) {
        String item = Formatting.strip(stack.getName().getString());
        if (item == null || item.isBlank()) {
            item = stack.getItem().toString();
        }

        if (stack.getCount() > 1) {
            item = item + " x" + stack.getCount();
        }

        return item;
    }

    private void id_6875(List segments, PlayerEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (!segments.isEmpty()) {
            this.addSeparator(segments);
        }

        segments.add(new NametagText(String.valueOf(Math.max(0, Math.round(entity.getHealth()))), Fonts.PRODUCT_SANS_BOLD, 6.8F, this.computeColor(entity)));
        segments.add(
            new NametagText(
                " hp",
                Fonts.PRODUCT_SANS_MEDIUM,
                6.8F,
                ThemeColorUtil.getColor()
            )
        );
        if (this.nametagsModule.isAbsorption()) {
            if (entity.getAbsorptionAmount() > 0.0F) {
                segments.add(
                    new NametagText(
                        " +" + Math.round(entity.getAbsorptionAmount()),
                        Fonts.PRODUCT_SANS_MEDIUM,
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

    private void addSeparator(List segments) {
        if (!segments.isEmpty()) {
            segments.add(new NametagText(" | ", Fonts.PRODUCT_SANS_MEDIUM, 6.8F, ThemeColorUtil.getColor()));
        }
    }

    private String id_6842(PlayerEntity entity) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ProtectModule protectModule = ProtectModule.getInstance();
        Team scoreboardTeam = entity.getScoreboardTeam();
        String text = scoreboardTeam != null ? Formatting.strip(scoreboardTeam.getPrefix().getString()) : "";
        String text2 = scoreboardTeam != null ? Formatting.strip(scoreboardTeam.getSuffix().getString()) : "";
        String text3 = this.nametagsModule.isFriend(entity) ? protectModule.protectFriendName(entity.getGameProfile().getName()) : entity.getGameProfile().getName();
        StringBuilder builder = new StringBuilder();
        if (text != null && !text.isBlank()) {
            builder.append(text.trim()).append((char)32);
        }

        builder.append(text3);
        if (text2 != null && !text2.isBlank()) {
            builder.append((char)32).append(text2.trim());
        }

        return this.replaceNames(builder.toString());
    }

    private String id_5826(PlayerEntity entity) {
        ItemStack offHandStack = entity.getOffHandStack();
        if (offHandStack.isEmpty()) {
            return "";
        }

        if (!offHandStack.isOf(Items.TOTEM_OF_UNDYING) && !offHandStack.isOf(Items.PLAYER_HEAD)) {
            return "";
        }

        Text customName = offHandStack.getCustomName();
        if (customName == null) {
            return "";
        }

        String text = Formatting.strip(customName.getString());
        return text == null ? "" : text;
    }

    private void addIfPresent(List list, ItemStack equippedStack) {
        if (equippedStack != null) {
            if (!equippedStack.isEmpty()) {
                list.add(equippedStack);
            }
        }
    }

    private void Cls_645(DrawContext context, List list, float x, float var4) {
        for (int i = 0; i < list.size(); i++) {
            ItemStack item = (ItemStack)list.get(i);
            float y = var4 + i * 16.3F;
            this.drawStack(context, item, x, y, 0.8F);
            if (this.nametagsModule.isEnchants()) {
                List list2 = this.getEnchantments(item);
                if (!list2.isEmpty()) {
                    this.drawStrings(context, list2, x + 12.8F + 6.0F, y + 1.0F, false);
                }
            }
        }
    }

    private List getEnchantments(ItemStack item) {
        ItemEnchantmentsComponent item2 = (ItemEnchantmentsComponent)item.get(DataComponentTypes.ENCHANTMENTS);
        if (item2 != null && !item2.isEmpty()) {
            ArrayList list = new ArrayList();

            for (RegistryEntry enchantment : item2.getEnchantments()) {
                int level = item2.getLevel(enchantment);
                String text = ((Enchantment)enchantment.value()).description().getString();
                if (this.id_6841(text)) {
                    list.add(this.id_6826(text, level));
                }
            }

            return list;
        } else {
            return List.of();
        }
    }

    private float id_6811(int list2Count) {
        return list2Count * 6.2000003F;
    }

    private int id_6879(PlayerEntity entity) {
        if (mc.getNetworkHandler() == null) {
            return -1;
        }

        PlayerListEntry playerListEntry = mc.getNetworkHandler().getPlayerListEntry(entity.getUuid());
        return playerListEntry != null ? playerListEntry.getLatency() : -1;
    }

    private float id_6880(int var1) {
        return var1 * 12.8F + Math.max(0, var1 - 1) * 3.5F;
    }

    private String replaceNames(String string2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (string2 == null) {
            return "";
        }

        String string = string2;

        for (Entry entry : map.entrySet()) {
            if (string.contains((CharSequence)entry.getKey())) {
                string = string.replace((CharSequence)entry.getKey(), (CharSequence)entry.getValue());
            }
        }

        String text = Formatting.strip(string);
        return text == null ? string : text;
    }

    private static double getSortKey(TntEntity entity) {
        return -mc.player.distanceTo(entity);
    }
}
