package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.util.SkinTextures.Model;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Capes", category = ModuleCategory.Cls_213, desc = "Selects and smoothly animates player capes")
public class CapesModule extends ModuleBase {
    private static Identifier id_10526 = Identifier.of("moondlc", "capes/client");
    private static final Map<String, Identifier> id_10220 = new java.util.HashMap<>();
    private static CapesModule id_10528;
    private final Cls_575 Cls_618 = new Cls_575(this, "Cape");
    private final Cls_019 id_1351 = new Cls_019(this, "Targets");
    private final Cls_658 id_6692 = new Cls_658(this.id_1351, "Self").id_0577();
    private final Cls_658 id_10529 = new Cls_658(this.id_1351, "Friends");
    private final Cls_658 id_4010 = new Cls_658(this.id_1351, "Enemies");
    private final Cls_214 id_7400 = new Cls_214(this, "Elytra").id_0305(false);
    private final Cls_214 id_10530 = new Cls_214(this, "Wave Cape").id_0305(true);
    private final Cls_366 id_5428 = new Cls_366(this, "Wave Strength", this::id_10531)
        .id_0154(0.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(2.2F);
    private final Cls_366 id_10532 = new Cls_366(this, "Wave Speed", this::id_9506)
        .id_0154(0.5F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(1.8F);
    private final Cls_366 id_10533 = new Cls_366(this, "Wave Smoothness", this::id_10534)
        .id_0154(3.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(11.0F);
    private final Map<Integer, Cls_568> id_9100 = new HashMap<>();
    private NativeImageBackedTexture id_0235;
    private static final int id_10535 = 1369772023;
    private static final int id_9614 = 801273334;

    public CapesModule() {
        id_10528 = this;
        new Cls_743(this.Cls_618, "Client").id_1416();
        new Cls_743(this.Cls_618, "Vanilla");

        for (String var2 : id_10220.keySet()) {
            new Cls_743(this.Cls_618, var2);
        }
    }

    @Override
    public void nc() {
        if (this.id_0235 != null) {
            if (id_10539(mc) != null) {
                mc.getTextureManager().destroyTexture(id_10526);
            }
        }

        this.id_0235 = null;
        this.id_9100.clear();
    }

    private static void id_2669(Map var0, String var1, String var2) {
        id_3872(var0, var1, var2);
    }

    private static String id_7848(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    public boolean id_7282(PlayerEntityRenderState var1) {
        return this.id_0007()
            && this.id_10530.id_0179()
            && var1 != null
            && !var1.invisible
            && var1.capeVisible
            && var1.skinTextures != null
            && var1.skinTextures.capeTexture() != null
            && this.id_9100.containsKey(var1.id);
    }

    private static int id_10540(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public boolean id_7030(MatrixStack var1, VertexConsumerProvider var2, int var3, PlayerEntityRenderState var4) {
        return Cls_150.id_2900(this, var1, var2, var3, var4);
    }

    private static int Cls_633(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public SkinTextures id_10197(SkinTextures var1, GameProfile var2) {
        if (id_10541(this) && var1 != null && var2 != null && id_10542(this, var2)) {
            Identifier var3;
            if (this.Cls_618.id_1907("Vanilla")) {
                var3 = id_5812(var1);
            } else if (this.Cls_618.id_1907("Client")) {
                var3 = this.id_10543();
            } else {
                var3 = (Identifier)id_10220.get(this.Cls_618.id_0343().getName());
            }

            if (var3 == null) {
                return var1;
            }

            Identifier var4 = id_10544(this.id_7400)
                ? var3
                : (
                    var1.elytraTexture() != null
                        ? var1.elytraTexture()
                        : id_10545(
                            id_10546(
                                    "\u0329\ufdeb\ude83뾠顴礀寊㓫ᗚ\uf643흽뀸鋐玞沾",
                                    -1382795713,
                                    id_10547(502644080) ^ 1522592074,
                                    -1729635222
                                )
                                .concat("/equipment/win")
                                .concat("gs/elytra.png")
                        )
                );
            return new SkinTextures(var1.texture(), var1.textureUrl(), var3, var4, id_10396(var1), var1.secure());
        } else {
            return var1;
        }
    }

    private boolean id_9506() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_10530.id_0179();
    }

    private static String id_8122(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static int id_1270(int var0) {
        return Integer.reverse(var0);
    }

    public Cls_568 id_2518(int var1) {
        return (Cls_568)this.id_9100.get(var1);
    }

    public void id_1018(AbstractClientPlayerEntity var1, PlayerEntityRenderState var2, float var3) {
        if (this.id_0007()
            && this.id_10530.id_0179()
            && var1 != null
            && var2 != null
            && var2.skinTextures != null
            && var2.skinTextures.capeTexture() != null
            && this.id_10548(var1.getGameProfile())) {
            long var4 = System.nanoTime();
            Cls_568 var6 = this.id_9100.computeIfAbsent(var2.id, var3x -> CapesModule.id_10549(var1, var4, var3x));
            var6.id_9140(var3, var4);
            var6.id_9141(var1, this.id_5428.id_0175(), this.id_10532.id_0175(), this.id_10533.id_0175());
            if (this.id_9100.size() > 256) {
                this.id_9100.entrySet().removeIf(entry -> CapesModule.id_10550(var4, entry));
            }
        } else {
            if (var2 != null) {
                this.id_9100.remove(var2.id);
            }
        }
    }

    private static String id_8851(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private boolean id_10534() {
        return !this.id_10530.id_0179();
    }

    private boolean id_10531() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_10530.id_0179();
        }
    }

    public static CapesModule id_2331() {
        return id_10528;
    }

    private static boolean id_10550(long var0, Entry var2) {
        return var0 - ((Cls_568)var2.getValue()).id_9133 > 15000000000L;
    }

    private boolean id_10548(GameProfile var1) {
        boolean var2 = mc.uuidEquals(var1.getId());
        String var3 = id_10551(var1);
        boolean var4 = var3 != null && id_6064(Moondlc.getInstance()).id_0177(var3);
        boolean var5 = !var2 && !var4;
        return var2 && this.id_6692.id_0525() || var4 && this.id_10529.id_0525() || var5 && this.id_4010.id_0525();
    }

    private Identifier id_10543() {
        if (this.id_0235 != null) {
            return id_10526;
        }

        try (InputStream var1 = CapesModule.class.getResourceAsStream("/assets/moondlc/textures/m0vy/2p/2pud0th4inazv.png")) {
            if (var1 == null) {
                Moondlc.id_0872
                    .error(
                        id_10553("Client cape", id_6920("蹭烪厎㊼ᕥ\uf417훍맭飅筟婰", id_10554(42809173) ^ -1071338303, -457075095, id_10540(2111099403, 27)))
                            .concat(" missing from ")
                            .concat("mod resources")
                    );
                return null;
            } else {
                NativeImage var2 = id_10555(var1);
                this.id_0235 = new NativeImageBackedTexture(var2);
                mc.getTextureManager().registerTexture(id_10526, this.id_0235);
                return id_10526;
            }
        } catch (Exception var8) {
            Moondlc.id_0872.error(id_10556("Failed to load c", "lient cape texture"), var8);
            return null;
        }
    }

    private static Cls_568 id_10549(AbstractClientPlayerEntity var0, long var1, Integer var3) {
        return new Cls_568(var0.age, var1);
    }

    private static Map id_10538() {
        LinkedHashMap var0 = new LinkedHashMap();
        id_3872(
            var0,
            id_6920("꾠具牃፰㓭헿", 1647982715, -2049426139, id_7822(248018395, 24))
                .concat(id_2850("殰镣똑휡\uf0e7ᆃ㍟屺約黜", 47912753, 1126661116, Cls_633(494322610, 10))),
            "15th_anniversary"
        );
        id_2669(var0, "Bacon", "bacon");
        id_3872(var0, id_6920("㭺얂\ue6ec蟅ꀌ䅳掫಄", -1812388849, id_1270(1492405591) ^ -905072330, -619788171), "birthday");
        id_3872(var0, id_7564("Cherry Bl", "ossom"), "cherry_blossom");
        id_3872(var0, id_6920("\uf2ecఓ⽫乇榟裴", -1769072547, -603655903, Cls_111(494322610, 10)), "cobalt");
        id_3872(var0, "Common", "common");
        id_3872(var0, "Danny Bstyle", "danny_bstyle");
        id_3872(var0, "Followers", "followers");
        id_3872(var0, "Home", "home");
        id_3872(var0, "MCC 15th Year", "mcc_15th_years");
        id_3872(var0, "Menace", "menace");
        id_3872(var0, "Migrator", "migrator");
        id_3872(var0, "Millionth Customer", "millionth_customer");
        id_3872(var0, "Minecon 2011", "minecon_2011");
        id_3872(var0, "Minecon 2012", "minecon_2012");
        id_3872(var0, "Minecon 2013", "minecon_2013");
        id_3872(var0, "Minecon 2014", "minecon_2014");
        id_3872(var0, "Minecon 2015", "minecon_2015");
        id_3872(var0, "Minecon 2016", "minecon_2016");
        id_3872(var0, "Minecon 2017", "minecon_2017");
        id_3872(var0, "Minecon 2018", "minecon_2018");
        id_3872(var0, "Minecon 2019", "minecon_2019");
        id_3872(var0, "Minecraft Experience", "minecraft_experience");
        id_3872(var0, "Mojang", "mojang");
        id_3872(var0, "Mojang Classic", "mojang_old");
        id_3872(var0, "Mojang Studios", "mojang_studios");
        id_3872(var0, "Mojira Moderator", "mojira_moderator");
        id_3872(var0, "New Years 2010", "new_years_2010");
        id_3872(var0, "New Years 2011", "new_years_2011");
        id_3872(var0, "Office", "office");
        id_3872(var0, "Pancake", "pancake");
        id_3872(var0, "Prismarine", "prismarine");
        id_3872(var0, "Purple Heart", "purple_heart");
        id_3872(var0, "Realms", "realms_new");
        id_3872(var0, "Realms Classic", "realms_old");
        id_3872(var0, "Scrolls", "scrolls");
        id_3872(var0, "Snowman", "snowman");
        id_3872(var0, "Spade", "spade");
        id_3872(var0, "Translator", "translator");
        id_3872(var0, "Turtle", "turtle");
        id_3872(var0, "Valentine", "valentine");
        id_3872(var0, "Yearn", "yearn");
        return Collections.unmodifiableMap(var0);
    }

    private static Cls_769 id_6064(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static String id_10557(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static NativeImage id_10555(InputStream var0) {
        try {
            return NativeImage.read(var0);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String id_10551(GameProfile var0) {
        return var0.getName();
    }

    private static int id_10547(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2850(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static int id_10554(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_10558(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static String id_10553(String var0, String var1) {
        return var0.concat(var1);
    }

    private static int id_7822(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10556(String var0, String var1) {
        return var0.concat(var1);
    }

    private static Identifier id_10545(String var0) {
        return Identifier.ofVanilla(var0);
    }

    private static boolean id_10544(Cls_214 var0) {
        return var0.id_0179();
    }

    private static TextureManager id_10539(MinecraftClient var0) {
        return var0.getTextureManager();
    }

    private static Identifier id_5812(SkinTextures var0) {
        return var0.capeTexture();
    }

    private static int Cls_111(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_6920(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 430731550 ^ var2 - var5) + id_9614, 11) ^ id_10535 + var5 * 392093997);
        }

        return new String(var4);
    }

    private static boolean id_10541(CapesModule var0) {
        return var0.id_0007();
    }

    private static String id_10546(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static Model id_10396(SkinTextures var0) {
        return var0.model();
    }

    private static void id_3872(Map var0, String var1, String var2) {
        var0.put(var1, Identifier.of("moondlc", "textures/cape/minecraft/" + var2 + ".png"));
    }

    private static String id_10552(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String id_2287(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static void id_10559(Throwable var0, Throwable var1) {
        var0.addSuppressed(var1);
    }

    private static boolean id_10542(CapesModule var0, GameProfile var1) {
        return var0.id_10548(var1);
    }

    private static String id_10560(String var0, int var1, int var2, int var3) {
        return id_6920(var0, var1, var2, var3);
    }

    private static String id_7564(String var0, String var1) {
        return var0.concat(var1);
    }

    private static String[] xawaqm89(String var0) {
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
