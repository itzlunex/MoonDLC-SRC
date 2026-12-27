package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.player.PlayerEntity;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Nametags", category = ModuleCategory.RENDER, desc = "Shows custom nametags for players and world entities")
public class NametagsModule extends ModuleBase {
    private static NametagsModule instance;
    public final MultiSelectSetting renderFor = new MultiSelectSetting(this, "Render For");
    public final MultiSelectOption players = new MultiSelectOption(this.renderFor, "Players").select();
    public final MultiSelectOption friends = new MultiSelectOption(this.renderFor, "Friends").select();
    public final MultiSelectOption mobs = new MultiSelectOption(this.renderFor, "Mobs");
    public final MultiSelectOption animals = new MultiSelectOption(this.renderFor, "Animals");
    public final MultiSelectOption tnt = new MultiSelectOption(this.renderFor, "TNT");
    public final MultiSelectSetting infoToRender = new MultiSelectSetting(this, "Info To Render");
    public final MultiSelectOption nameOption = new MultiSelectOption(this.infoToRender, "Name").select();
    public final MultiSelectOption health = new MultiSelectOption(this.infoToRender, "Health").select();
    public final MultiSelectOption absorption = new MultiSelectOption(this.infoToRender, "Absorption").select();
    public final MultiSelectOption distance = new MultiSelectOption(this.infoToRender, "Distance");
    public final MultiSelectOption ping = new MultiSelectOption(this.infoToRender, "Ping");
    public final MultiSelectOption armor = new MultiSelectOption(this.infoToRender, "Armor").select();
    public final MultiSelectOption handItems = new MultiSelectOption(this.infoToRender, "Hand Items").select();
    public final MultiSelectOption enchants = new MultiSelectOption(this.infoToRender, "Enchants").select();
    public final MultiSelectOption effects = new MultiSelectOption(this.infoToRender, "Effects");
    public final MultiSelectOption specialItem = new MultiSelectOption(this.infoToRender, "Special Item").select();
    public final SliderSetting scale = new SliderSetting(this, "Scale")
        .min(0.55F)
        .max(1.75F)
        .step(0.05F)
        .defaultValue(1.0F);
    public final SliderSetting yOffset = new SliderSetting(this, "Y Offset")
        .min(-30.0F)
        .max(40.0F)
        .step(0.5F)
        .defaultValue(0.0F);
    public final BooleanSetting blur = new BooleanSetting(this, "Blur").defaultValue(false);
    public final BooleanSetting itemBackgrounds = new BooleanSetting(this, "Item Backgrounds", NametagsModule::id_3184).defaultValue(true);
    public final BooleanSetting itemGrouping = new BooleanSetting(this, "Item Grouping", NametagsModule::id_0458).defaultValue(true);
    public final BooleanSetting shulkerPreview = new BooleanSetting(this, "Shulker Preview", NametagsModule::id_10433).defaultValue(true);
    public final ColorSetting fillColor = new ColorSetting(this, "Fill Color")
        .defaultColor(
            new ClientColor(
                10.0F,
                17.0F,
                15.0F,
                188.0F
            )
        );
    public final ColorSetting accentColor = new ColorSetting(this, "Accent Color")
        .defaultColor(
            new ClientColor(
                154.0F,
                236.0F,
                83.0F,
                225.0F
            )
        );
    public final ColorSetting friendFill = new ColorSetting(this, "Friend Fill")
        .defaultColor(
            new ClientColor(
                10.0F,
                28.0F,
                18.0F,
                188.0F
            )
        );
    private final NametagRenderer nametagRenderer = new NametagRenderer(this);
    private final EventListener<HandledScreenRenderEvent> handledScreenRenderListener = this::onHandledScreenRender;
    private static final int id_10437 = -1290843375;
    private static final int id_9855 = -1806105188;

    public NametagsModule() {
        instance = this;
    }

    public boolean isEnchants() {
        return this.infoToRender.isSelected("Enchants");
    }

    public float getYOffset() {
        return this.yOffset.getValue();
    }

    public Color createColor() {
        return new Color(this.accentColor.getColor().toArgb(), true);
    }

    public boolean isHandItems() {
        return this.infoToRender.isSelected("Hand Items");
    }

    public boolean id_9458(PlayerEntity entity) {
        if (entity != null && entity != mc.player && entity.isAlive()) {
            if (((AntiBotModule)Moondlc.getInstance().getModuleManager().getModule(AntiBotModule.class)).isEnabled() && AntiBotModule.isBot(entity)) {
                return false;
            }

            boolean friend = this.isFriend(entity);
            return friend ? this.renderFor.isSelected("Friends") : this.renderFor.isSelected("Players");
        } else {
            return false;
        }
    }

    public static NametagsModule getInstance() {
        return instance;
    }

    private static boolean id_0458() {
        return true;
    }

    private static boolean id_3184() {
        return true;
    }

    private static boolean id_10433() {
        return true;
    }

    public boolean id_6869(Entity entity2) {
        if (!(entity2 instanceof LivingEntity entity3 && entity2 != mc.player && entity3.isAlive())) {
            return false;
        } else if (entity2 instanceof PlayerEntity entity) {
            return this.id_9458(entity);
        } else {
            return entity2 instanceof AnimalEntity ? this.renderFor.isSelected("Animals") : entity2 instanceof MobEntity && this.renderFor.isSelected("Mobs");
        }
    }

    public boolean id_6870(Entity entity) {
        return entity instanceof TntEntity && this.renderFor.isSelected("TNT");
    }

    public boolean isFriend(PlayerEntity entity) {
        return Moondlc.getInstance().getFriendManager().isFriend(entity.getGameProfile().getName());
    }

    private void onHandledScreenRender(HandledScreenRenderEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (!mc.options.hudHidden) {
            this.nametagRenderer.drawTntEntities(event.getContext(), event.getTickDelta());
            return;
        }
    }

    public boolean isHealth() {
        boolean health = false;

        if (LauncherSession.isTampered()) {
            throw null;
        }

        health = this.infoToRender.isSelected("Health");
        return health;
    }

    public boolean isName() {
        return this.infoToRender.isSelected("Name");
    }

    public boolean isAbsorption() {
        return this.infoToRender.isSelected("Absorption");
    }

    public boolean isDistance() {
        if (!LauncherSession.isTampered()) {
            return this.infoToRender.isSelected("Distance");
        }

        throw null;
    }

    public boolean isItems() {
        return this.renderFor.isSelected("Items");
    }

    public boolean isItemGrouping() {
        return this.itemGrouping.getValue();
    }

    public boolean isSpecialItem() {
        return this.infoToRender.isSelected("Special Item");
    }

    public boolean isEffects() {
        return this.infoToRender.isSelected("Effects");
    }

    public boolean id_6829() {
        char var5 = this.infoToRender.isSelected("Armor") ? '\1' : '\0';
        if (LauncherSession.getStateCode() == 0) {
            var5 ^= '\u813E';
        }

        return var5 != 0;
    }

    public boolean isItemBackgrounds() {
        return this.itemBackgrounds.getValue();
    }

    public boolean isPing() {
        return this.infoToRender.isSelected("Ping");
    }

    public List createList() {
        return new ArrayList();
    }

    public float getScale() {
        return this.scale.getValue();
    }

    public Color getColor() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return new Color(this.fillColor.getColor().toArgb(), true);
    }

    public boolean isShulkerPreview() {
        return this.shulkerPreview.getValue();
    }

    public Color id_6873() {
        return new Color(this.friendFill.getColor().toArgb(), true);
    }
}
