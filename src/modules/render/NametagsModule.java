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

@ModuleInfo(name = "Nametags", category = ModuleCategory.Cls_213, desc = "Shows custom nametags for players and world entities")
public class NametagsModule extends ModuleBase {
    private static NametagsModule id_3831;
    public final Cls_019 id_6831 = new Cls_019(this, "Render For");
    public final Cls_658 id_10423 = new Cls_658(this.id_6831, "Players").id_0577();
    public final Cls_658 id_10424 = new Cls_658(this.id_6831, "Friends").id_0577();
    public final Cls_658 id_6579 = new Cls_658(this.id_6831, "Mobs");
    public final Cls_658 id_10425 = new Cls_658(this.id_6831, "Animals");
    public final Cls_658 Cls_675 = new Cls_658(this.id_6831, "TNT");
    public final Cls_019 id_6204 = new Cls_019(this, "Info To Render");
    public final Cls_658 id_9435 = new Cls_658(this.id_6204, "Name").id_0577();
    public final Cls_658 id_3750 = new Cls_658(this.id_6204, "Health").id_0577();
    public final Cls_658 id_10426 = new Cls_658(this.id_6204, "Absorption").id_0577();
    public final Cls_658 id_10427 = new Cls_658(this.id_6204, "Distance");
    public final Cls_658 id_10428 = new Cls_658(this.id_6204, "Ping");
    public final Cls_658 id_6610 = new Cls_658(this.id_6204, "Armor").id_0577();
    public final Cls_658 id_0165 = new Cls_658(this.id_6204, "Hand Items").id_0577();
    public final Cls_658 id_9282 = new Cls_658(this.id_6204, "Enchants").id_0577();
    public final Cls_658 id_9575 = new Cls_658(this.id_6204, "Effects");
    public final Cls_658 id_10429 = new Cls_658(this.id_6204, "Special Item").id_0577();
    public final Cls_366 id_10430 = new Cls_366(this, "Scale")
        .id_0154(0.55F)
        .id_0155(1.75F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    public final Cls_366 id_10431 = new Cls_366(this, "Y Offset")
        .id_0154(-30.0F)
        .id_0155(40.0F)
        .id_0156(0.5F)
        .id_0157(0.0F);
    public final Cls_214 id_6862 = new Cls_214(this, "Blur").id_0305(false);
    public final Cls_214 id_1393 = new Cls_214(this, "Item Backgrounds", NametagsModule::id_3184).id_0305(true);
    public final Cls_214 id_6317 = new Cls_214(this, "Item Grouping", NametagsModule::id_0458).id_0305(true);
    public final Cls_214 id_10432 = new Cls_214(this, "Shulker Preview", NametagsModule::id_10433).id_0305(true);
    public final Cls_208 id_10434 = new Cls_208(this, "Fill Color")
        .id_0303(
            new Cls_349(
                10.0F,
                17.0F,
                15.0F,
                188.0F
            )
        );
    public final Cls_208 id_7807 = new Cls_208(this, "Accent Color")
        .id_0303(
            new Cls_349(
                154.0F,
                236.0F,
                83.0F,
                225.0F
            )
        );
    public final Cls_208 id_10435 = new Cls_208(this, "Friend Fill")
        .id_0303(
            new Cls_349(
                10.0F,
                28.0F,
                18.0F,
                188.0F
            )
        );
    private final Cls_392 id_9843 = new Cls_392(this);
    private final Cls_255<Cls_563> id_5492 = this::id_10436;
    private static final int id_10437 = -1290843375;
    private static final int id_9855 = -1806105188;

    public NametagsModule() {
        id_3831 = this;
    }

    public boolean id_3442() {
        return this.id_6204.id_0524("Enchants");
    }

    private static boolean id_3466(Cls_019 var0, String var1) {
        return var0.id_0524(var1);
    }

    public float id_6797() {
        return this.id_10431.id_0175();
    }

    private static boolean id_10439(Cls_019 var0, String var1) {
        return var0.id_0524(var1);
    }

    public Color Cls_744() {
        return new Color(id_10440(Cls_219(this.id_7807)), true);
    }

    private static float id_10194(Cls_366 var0) {
        return var0.id_0175();
    }

    public boolean id_2108() {
        return this.id_6204.id_0524("Hand Items");
    }

    public boolean id_9458(PlayerEntity var1) {
        if (var1 != null && var1 != mc.player && var1.isAlive()) {
            if (((AntiBotModule)Moondlc.getInstance().getModuleManager().id_0006(AntiBotModule.class)).id_0007() && AntiBotModule.id_3137(var1)) {
                return false;
            }

            boolean var2 = this.id_6871(var1);
            return var2 ? this.id_6831.id_0524("Friends") : this.id_6831.id_0524("Players");
        } else {
            return false;
        }
    }

    private static String id_8089(String var0, int var1, int var2, int var3) {
        return id_9599(var0, var1, var2, var3);
    }

    public static NametagsModule id_10443() {
        return id_3831;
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

    public boolean id_6869(Entity var1) {
        if (!(var1 instanceof LivingEntity var2 && var1 != mc.player && var2.isAlive())) {
            return false;
        } else if (var1 instanceof PlayerEntity var3) {
            return this.id_9458(var3);
        } else {
            return var1 instanceof AnimalEntity ? this.id_6831.id_0524("Animals") : var1 instanceof MobEntity && this.id_6831.id_0524("Mobs");
        }
    }

    public boolean id_6870(Entity var1) {
        return var1 instanceof TntEntity && this.id_6831.id_0524("TNT");
    }

    public boolean id_6871(PlayerEntity var1) {
        return id_10444(Moondlc.getInstance()).id_0177(var1.getGameProfile().getName());
    }

    private void id_10436(Cls_563 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (!mc.options.hudHidden) {
            this.id_9843.id_6830(var1.id_2258(), var1.id_4535());
            return;
        }
    }

    public boolean id_6820() {
        boolean var1 = false;

        if (Cls_834.id_0025()) {
            throw null;
        }

        var1 = id_2053(this.id_6204, "Health");
        return var1;
    }

    public boolean id_6816() {
        return this.id_6204.id_0524(id_9599("狝썞ᆧ柳", id_10446(-287822851, 12), 816038077, -1661213254));
    }

    public boolean id_0476() {
        return id_7055(this.id_6204, id_9599("巄\uec4b㺯䣯魅▪矺虔킏拺", id_10447(-1419644322) ^ -195294854, 302825522, 2034045878));
    }

    public boolean id_1524() {
        if (!Cls_834.id_0025()) {
            return this.id_6204.id_0524("Distance");
        }

        throw null;
    }

    public boolean id_6832() {
        return this.id_6831.id_0524("Items");
    }

    public boolean id_6865() {
        return this.id_6317.id_0195();
    }

    public boolean id_6843() {
        return id_3466(this.id_6204, "Special Item");
    }

    public boolean id_6872() {
        return this.id_6204.id_0524("Effects");
    }

    public boolean id_6829() {
        char var5 = id_10448(this.id_6204, id_9599("邠ℿ\uf3d5薋嘡", id_10449(1382175935) ^ -614364451, -284258133, 524165088)) ? '\1' : '\0';
        if (Cls_834.id_0661() == 0) {
            var5 ^= '\u813E';
        }

        return var5 != 0;
    }

    public boolean Cls_402() {
        return this.id_1393.id_0195();
    }

    public boolean id_5996() {
        return id_10439(this.id_6204, "Ping");
    }

    public List id_10450() {
        return new ArrayList();
    }

    public float id_6858() {
        return id_10194(this.id_10430);
    }

    public Color id_6864() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return new Color(this.id_10434.id_0337().Cls_623(), true);
    }

    public boolean id_6806() {
        return this.id_10432.id_0195();
    }

    public Color id_6873() {
        return new Color(id_6238(this.id_10435.id_0337()), true);
    }

    private static int id_6238(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static Cls_769 id_10444(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static boolean id_7055(Cls_019 var0, String var1) {
        return var0.id_0524(var1);
    }

    private static boolean id_10448(Cls_019 var0, String var1) {
        return var0.id_0524(var1);
    }

    private static String id_9599(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1076581636 ^ var2 ^ var5 * 1818962087 ^ id_10437, 18) ^ id_9855);
        }

        return new String(var4);
    }

    private static int id_10449(int var0) {
        return Integer.reverse(var0);
    }

    private static boolean id_2053(Cls_019 var0, String var1) {
        return var0.id_0524(var1);
    }

    private static Cls_349 Cls_219(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_10440(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static int id_10447(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_9194(String var0, int var1, int var2, int var3) {
        return id_9599(var0, var1, var2, var3);
    }

    private static String[] id_10442(String var0) {
        return var0.split("\u0001\u0017", -1);
    }

    private static int id_10446(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10451(String var0, int var1, int var2, int var3) {
        return id_9599(var0, var1, var2, var3);
    }

    private static String[] cybx9hfzb37(String var0) {
        return var0.split("\u0007\u001b", -1);
    }
}
