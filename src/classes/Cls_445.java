package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;
import net.minecraft.class_1043;
import net.minecraft.class_156;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_640;
import net.minecraft.class_7833;
import net.minecraft.class_3675.class_306;
import us.movy.moondlc.Moondlc;

public class Cls_445 extends Cls_002 implements Cls_412, Cls_341 {
    public static final float id_7478 = 600.0F;
    public static final float id_3019 = 390.0F;
    public static final float id_7479 = 6.0F;
    public static final float id_3250 = 14.0F;
    public static final float id_7480 = 14.0F;
    public static final float id_7129 = 34.0F;
    public static final float Cls_606 = 6.0F;
    public static final int id_7481 = 3;
    public static final float id_5126 = 35.0F;
    public static final float id_7482 = 150.0F;
    public static final float id_7483 = 6.0F;
    public static final float id_7484 = 40.0F;
    public static final float id_7485 = 2.1236362F;
    public static final float id_7486 = 20.0F;
    public static final float id_5491 = 1.150685F;
    public static Cls_349 id_5039 = new Cls_349(250.0F, 250.0F, 252.0F, 255.0F);
    public static Cls_349 id_7487 = new Cls_349(240.0F, 240.0F, 245.0F, 255.0F);
    public static Cls_349 id_2407 = new Cls_349(24.0F, 24.0F, 30.0F, 255.0F);
    public static Cls_349 id_7488 = new Cls_349(113.0F, 113.0F, 122.0F, 255.0F);
    public static Cls_349 id_7489 = new Cls_349(220.0F, 220.0F, 228.0F, 255.0F);
    public static Cls_349 id_7490 = new Cls_349(244.0F, 244.0F, 248.0F, 255.0F);
    public static Cls_349 id_7491 = new Cls_349(34.0F, 197.0F, 94.0F, 255.0F);
    public static Cls_349 id_7492 = new Cls_349(34.0F, 197.0F, 94.0F, 255.0F);
    public static Cls_349 id_7493 = new Cls_349(245.0F, 158.0F, 11.0F, 255.0F);
    public static Cls_349 id_7494 = new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
    public static Cls_349 id_0955 = new Cls_349(24.0F, 24.0F, 28.0F, 255.0F);
    public static Cls_349 id_1609 = new Cls_349(100.0F, 100.0F, 110.0F, 255.0F);
    private static class_2960 Cls_668;
    private static class_2960 id_7495;
    private static class_2960 id_7496;
    private static class_2960 id_7497;
    private static class_2960 id_5317;
    private static class_2960 Cls_284 = class_2960.method_60655("moondlc", "textures/iconpack/palette.png");
    private static class_2960 id_6440;
    private static class_2960 Cls_748 = class_2960.method_60655("moondlc", "textures/iconpack/status_dnd.png");
    private static class_2960 id_7498 = class_2960.method_60655("moondlc", "textures/iconpack/status_invisible.png");
    private static class_2960 id_7499;
    private static class_2960 id_5148;
    private static class_2960 id_7500;
    private static class_2960 id_7501;
    private static class_2960 id_7502;
    private static class_2960 id_2086;
    private static class_2960 id_3671;
    private static class_2960 id_7503;
    private static class_2960 id_1503;
    private static class_2960 id_3341;
    private static class_2960 MotionBlurModule;
    private static class_2960 Cls_624 = class_2960.method_60655("moondlc", "textures/iconpack/logo.png");
    private final Map id_7504 = new HashMap();
    private Cls_050 id_7505 = Cls_050.id_0454;
    private Cls_480 id_7506 = Cls_480.id_7507;
    private Cls_160 id_7508 = null;
    private final Cls_735 id_7509;
    private float id_7510;
    private float id_7511;
    private boolean id_7512;
    private final Cls_331 id_7513 = new Cls_331();
    private final Cls_331 id_7514 = new Cls_331();
    private final List<Cls_115> id_7515;
    private final List<Cls_539> id_7516;
    private final List<Cls_180> id_4930;
    private final Cls_008 id_7517;
    private final Cls_008 id_4880;
    private final Cls_008 id_2712;
    private final Cls_008 id_4396;
    private final Cls_008 id_7518;
    private final Cls_008 id_7519;
    private final Cls_008 id_7520;
    private final Cls_008 id_7521;
    private final Cls_008 id_1790;
    private final Cls_008 id_7522;
    private final Cls_008 id_0406;
    private String id_7523 = null;
    private boolean id_2925 = false;
    private float id_7524;
    private float id_1980;
    private boolean id_7525 = false;
    private float id_7526;
    private float id_7527;
    private boolean id_4438 = false;
    private boolean id_7528 = false;
    private boolean id_7120 = false;
    private boolean id_7529 = false;
    private Cls_060 id_7530 = null;
    private float Cls_098;
    private float Cls_707;
    private boolean id_0231 = false;
    private float id_7531;
    private float id_6458;
    private boolean id_7532 = false;
    private boolean id_7533 = false;
    private boolean id_7534 = false;
    private boolean id_7535 = false;
    private boolean id_4653 = false;
    private BufferedImage id_3565;
    private BufferedImage Cls_140;
    private class_2960 id_0118;
    private class_2960 Cls_316;
    private float id_6917 = 1.0F;
    private float id_7536 = 0.0F;
    private float id_7537 = 0.0F;
    private final Cls_740 Cls_282 = new Cls_740(260L, 0.0F, Cls_546.Cls_453);
    private final Cls_740 id_7298 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_6370 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7538 = new Cls_740(260L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7539 = new Cls_740(350L, 0.0F, Cls_546.Cls_561);
    private final Cls_740 id_4134 = new Cls_740(240L, 0.0F, Cls_546.Cls_453);
    private final Cls_740 id_7540 = new Cls_740(240L, 0.0F, Cls_546.Cls_453);
    private final Cls_740 id_7541 = new Cls_740(260L, 0.0F, Cls_546.Cls_453);
    private final Cls_740 id_7542 = new Cls_740(240L, 1.0F, Cls_546.Cls_453);
    private final Cls_740 PredictionsModule = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_0880 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7543 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7544 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 Cls_076 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7545 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7546 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7547 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7548 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_6011 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private boolean id_7549 = false;
    private float id_3483;
    private float id_5360;
    private float id_7550;
    private float ClickGUIModule;
    private boolean id_3635 = false;
    private final Cls_008 id_7551;
    private final Cls_008 id_7552;
    private Cls_433 id_1843 = Cls_433.Cls_457;
    private boolean id_4525 = false;
    private Cls_208 id_7553 = null;
    private final float[] id_7554 = new float[3];
    private int id_6375 = -1;
    private Cls_095 id_7555 = null;
    private boolean Cls_621 = false;
    private boolean id_7556 = false;
    private boolean id_7557 = false;
    private boolean id_7558 = false;
    private boolean id_0097 = false;
    private final Cls_740 id_7559 = new Cls_740(240L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 Cls_082 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private final Cls_740 id_7560 = new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    private Cls_160 id_2316 = null;
    private boolean id_4977 = false;
    private float id_2735;
    private float id_3919;
    private boolean id_4473 = false;
    private float id_7561;
    private float id_0099;
    private boolean Cls_613 = false;
    private Cls_366 id_7562 = null;
    private boolean id_2828 = false;
    private String id_7563 = "";
    private class_2960 id_1520;
    private class_2960 id_7564;
    private BufferedImage id_7565;
    private BufferedImage id_5353;
    private float id_7566 = 1.0F;
    private float id_7567 = 0.0F;
    private float id_7568 = 0.0F;
    private final Cls_342 id_7569;
    private boolean id_7247;
    private final Cls_740 id_0919;
    private final Cls_740 id_7570;
    private final Cls_740 id_7571;
    private final Map<String, Cls_740> id_7572 = new HashMap<>();
    public Cls_447 id_4348;
    private final Map<Cls_214, Cls_740> id_7573 = new HashMap<>();
    private final Map<Cls_366, Cls_740> id_7574 = new HashMap<>();
    private final Map<Cls_528, Cls_740> id_7575 = new HashMap<>();
    private final Map<Cls_528, Cls_740> id_7576 = new HashMap<>();
    private final Map<Cls_575, Cls_740> id_7577 = new HashMap<>();
    private final Map<Object, Float> id_7578 = new HashMap<>();
    private final Map<Object, Boolean> id_3022 = new HashMap<>();
    private final Map<Object, Float> id_7579 = new HashMap<>();
    private final Map<Object, Object> id_6036 = new HashMap<>();
    private Cls_528 id_4063 = null;
    private int id_7580 = 0;
    private Cls_682 id_7581 = null;
    private final Map<Cls_208, Cls_740> id_7582 = new HashMap<>();
    private final Map<String, Cls_740> id_7583 = new HashMap<>();
    private boolean id_7584 = false;
    private boolean id_5672 = false;
    private boolean Cls_090 = false;
    private final List<Cls_529> id_7585 = new LinkedList<>();
    private Cls_160 id_7586 = null;
    private Cls_529 id_7587 = null;
    private final Cls_740 id_7588 = new Cls_740(280L, 0.0F, Cls_546.Cls_367);
    private long id_7589 = -1L;
    private float id_4604 = 0.0F;
    private Cls_529 id_7101 = null;
    private static final long id_7590 = 400L;
    private static final float id_7591 = 0.65F;
    private static Map Cls_244 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set id_7592 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static class_2960 id_2811;
    private static Map<String, String> id_7593 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Set<String> id_7594 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static boolean id_7595;
    private static final int wbfaptso3k4 = -346579680;
    private static final int lnnd14l = -1850838627;

    public Cls_445() {
        this.id_7515 = new LinkedList();
        this.id_7516 = new ArrayList();
        this.id_4930 = new LinkedList();
        this.id_4348 = new Cls_447();
        this.id_0919 = new Cls_740(300L, Cls_546.Cls_453);
        this.id_7570 = new Cls_740(350L, 0.0F, Cls_546.Cls_367);
        this.id_7571 = new Cls_740(350L, 35.0F, Cls_546.Cls_367);
        float var1 = id_1358.id_7596() / 2.0F - 300.0F;
        float var2 = id_1358.id_7597() / 2.0F - 195.0F;
        this.id_7509 = new Cls_735(var1, var2, 600.0F, 390.0F);

        for (Cls_480 var6 : Cls_480.values()) {
            LinkedList var7 = new LinkedList();
            Cls_539 var8 = new Cls_539(var6, var7);

            try {
                var8.id_7598(new Cls_342(Moondlc.id("penises/" + var6.getName().toLowerCase() + ".penis")));
            } catch (RuntimeException var10) {
            }

            this.id_7516.add(var8);
            var7.addAll(
                Moondlc.getInstance()
                    .getModuleManager()
                    .id_1400()
                    .stream()
                    .sorted(Comparator.comparing(IModule::getName))
                    .filter(m -> Cls_445.deobf_lambda_new_0(var6, m))
                    .map(m -> Cls_445.deobf_lambda_new_1(var8, m))
                    .toList()
            );
        }

        this.id_7517 = this.mkField("Search...");
        this.id_4880 = this.mkField("Config name...");
        this.id_2712 = this.mkField("Description...");
        this.id_4396 = this.mkField("Tags (comma separated)...");
        this.id_7518 = this.mkField("PNG image path...");
        this.id_7519 = this.mkField("Config name...");
        this.id_7520 = this.mkField("Description...");
        this.id_7521 = this.mkField("Tags (comma separated)...");
        this.id_1790 = this.mkField("PNG image path...");
        this.id_7522 = this.mkField("Username...");
        this.id_0406 = this.mkField("Friend alias...");
        this.id_7551 = this.mkField("Display Name");
        this.id_7552 = this.mkField("PNG path...");
        this.id_4880.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_2712.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_4396.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7518.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7519.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7520.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7521.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_1790.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7522.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_0406.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7551.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7552.Cls_144(new Cls_349(30.0F, 30.0F, 35.0F, 255.0F));
        this.id_7551.id_0219('A');
        this.id_7551.id_0219('l');
        this.id_7551.id_0219('y');
        this.id_7551.id_0219('a');
        this.loadProfileState();
        this.ensureFriendMetaLoaded();
        HashMap var11 = new HashMap();

        for (IModule var13 : Moondlc.getInstance().getModuleManager().id_1400()) {
            Cls_188 var14 = new Cls_188(var13::id_3000, Cls_445::deobf_lambda_new_2);
            var11.put(var13.getName().replace(" ", ""), var14);
            var11.put(var13.getName(), var14);
        }

        this.id_7517.id_0265(var11);
        this.id_7569 = new Cls_342(Moondlc.id("penises/search.penis"));
        this.id_7569.id_6092();
    }



    private static boolean deobf_lambda_new_0(Cls_480 var0, IModule var1) {
        return var1.id_2796().equals(var0.getCategory());
    }

    private static Cls_160 deobf_lambda_new_1(Cls_539 var0, IModule var1) {
        return new Cls_160(var1, var0);
    }

    private static void deobf_lambda_new_2() {
    }

    public void method_25393() {
        this.handleMovementKeys();
        super.method_25393();
    }

    @Override
    public void render(Cls_128 var1) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        this.id_0004.id_0255(this.id_0005 ? 0.0F : 1.0F);
        this.id_0004.id_0254(!this.id_0005 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_0004.id_0252((long)Cls_305.id_3012().id_3553());
        if (this.id_0005 && this.id_0004.id_0228() <= 0.01F) {
            this.finishCloseAnimation();
        } else {
            this.id_7513.id_5927();
            this.id_7514.id_5927();
            if (this.id_4438 && this.id_7505 != Cls_050.id_1075) {
                this.id_4438 = false;
            }

            if (this.id_7120 && this.id_7505 != Cls_050.id_1075) {
                this.id_7120 = false;
                this.id_7530 = null;
                this.id_7519.id_0236(false);
            }

            if (this.id_7528 && this.id_7505 != Cls_050.id_1076) {
                this.id_7528 = false;
            }

            if (this.id_7512) {
                this.id_7509.id_7599(var1.getMouseX() - this.id_7510);
                this.id_7509.id_4679(var1.getMouseY() - this.id_7511);
            }

            if (this.id_7517.id_0266() && !this.id_7247) {
                this.id_7569.id_6094();
            }

            this.id_7247 = this.id_7517.id_0266();
            float var2 = this.id_0004.id_0228();
            float var3 = class_3532.method_15363(var2, 0.0F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var3);
            Cls_305 var4 = Cls_305.id_3012();
            Cls_703 var5 = var4.id_3555();
            float var6 = this.id_7509.id_1363();
            float var7 = this.id_7509.AutoWebModule();
            float var8 = 0.5F + Math.max(0.0F, var2) * 0.5F;
            if (var5 == Cls_703.MultiTaskModule) {
                float var9 = var3;
                float var10 = (1.0F - var9) * -22.0F;
                float var11 = (1.0F - var9) * 12.0F;
                var1.method_51448().method_22903();
                var1.method_51448().method_46416(var6 + 300.0F, var7 + 195.0F, 0.0F);
                var1.method_51448().method_22907(class_7833.field_40716.rotationDegrees(var10));
                var1.method_51448().method_22907(class_7833.field_40714.rotationDegrees(var11));
                var1.method_51448().method_22905(var8, var8, 1.0F);
                var1.method_51448().method_46416(-(var6 + 300.0F), -(var7 + 195.0F), 0.0F);
            } else {
                var1.method_51448().method_22903();
                Cls_653.id_2367(var1.method_51448(), var6 + 300.0F, var7 + 195.0F, var8);
            }

            float var23 = this.id_7571.id_0228();
            float var24 = var23 - 35.0F;
            float var26 = var6 - var24 / 2.0F;
            float var12 = 600.0F + var24;
            boolean var13 = Cls_066.id_1360(var26, var7, var23 + 6.0F, 390.0, var1.getMouseX(), var1.getMouseY());
            this.id_7571.id_0252((long)var4.id_5672());
            this.id_7571.id_0255(var13 ? 115.0F : 35.0F);
            float var14 = this.id_7571.id_0228();
            var24 = var14 - 35.0F;
            var26 = var6 - var24 / 2.0F;
            var12 = 600.0F + var24;
            Cls_349 var15 = var4.id_3013() ? new Cls_349(9.0F, 9.0F, 9.0F, 255.0F) : id_5039;
            var1.drawShadow(var26 - 12.0F, var7 - 12.0F, var12 + 24.0F, 414.0F, 24.0F, Cls_691.all(12.0F), Cls_312.Cls_099.id_0251(0.12F * var3));
            float var16 = var4.id_5673() / 100.0F;
            if (var16 < 0.995F) {
                var1.drawRoundedRect(var26, var7, var14, 390.0F, Cls_691.left(6.0F, 6.0F), var15.id_0251(var3));
                float var17 = 0.35F + 0.65F * (var16 * var16);
                float var18 = (1.0F - var16) * 16.0F;
                if (var18 > 0.5F) {
                    Cls_349 var19 = var4.id_3013() ? Cls_312.Cls_099 : id_5039;
                    var1.drawBlurredRect(var26 + var14, var7, var12 - var14, 390.0F, var18, Cls_691.right(6.0F, 6.0F), var19.id_0249(100.0F * var3 * (1.0F - var16)));
                }

                var1.drawRoundedRect(var26 + var14, var7, var12 - var14, 390.0F, Cls_691.right(6.0F, 6.0F), var15.id_0251(var3 * var17));
                Cls_349 var31 = var4.id_3013() ? new Cls_349(35.0F, 35.0F, 40.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
                var1.drawRoundedBorder(var26, var7, var12, 390.0F, 0.18F, Cls_691.all(6.0F), var31.id_0251(var3));
            } else {
                var1.drawRoundedRect(var26, var7, var12, 390.0F, Cls_691.all(6.0F), var15.id_0251(var3));
            }

            Cls_349 var29 = var4.id_3013() ? new Cls_349(24.0F, 24.0F, 24.0F, 255.0F) : new Cls_349(235.0F, 235.0F, 238.0F, 255.0F);
            var1.drawRect(var26 + var14, var7 + 10.0F, 0.5F, 370.0F, var29.id_0251(var3));
            this.renderSidebar(var1, var26, var7, var14, var3);
            float var30 = var26 + var14 + 12.0F;
            float var32 = 541.0F;
            float var20 = var7 + 14.0F;
            switch (this.id_7505) {
                case id_0454:
                    this.renderModulesView(var1, var6, var7, var30, var20, var32, var3);
                    break;
                case id_1074:
                    this.renderFullSettingsPanel(var1, var6, var7, var30, var20, var32, var3);
                    break;
                case id_1075:
                    this.renderSectionView(var1, var6, var7, var30, var20, var32, var3, this::renderConfigsContent);
                    break;
                case id_1076:
                    this.renderSectionView(var1, var6, var7, var30, var20, var32, var3, this::renderFriendsContent);
                    break;
                case id_1077:
                    this.renderSectionView(var1, var6, var7, var30, var20, var32, var3, this::renderThemesContent);
                    break;
                case Cls_143:
                    this.renderSectionView(var1, var6, var7, var30, var20, var32, var3, this::deobf_lambda_render_5);
            }

            for (Cls_180 var22 : this.id_4930) {
                var22.id_4707(var1);
            }

            this.renderRipEffect(var1, var6, var7);

            for (Cls_529 var35 : this.id_7585) {
                if (!var35.id_7600()) {
                    var35.id_1005(var26 + var12 + 8.0F);
                }

                var35.id_4707(var1);
            }

            this.id_7585.removeIf(Cls_445::deobf_lambda_render_6);

            for (Cls_115 var36 : this.id_7515) {
                var36.id_4707(var1);
                if (var36.id_2381() != null) {
                    if (var36.id_2381().equals("Primary Accent")) {
                        var4.id_5674(var36.id_2360());
                    } else if (var36.id_2381().equals("Secondary Accent")) {
                        var4.id_5671(var36.id_2360());
                    }
                }
            }

            this.id_4930.removeIf(Cls_445::deobf_lambda_render_7);
            this.id_7515.removeIf(Cls_445::deobf_lambda_render_8);
            if (this.id_4525) {
                this.renderProfileSettings(var1, var6, var7);
            }

            if (this.Cls_621) {
                this.renderAvatarEditor(var1);
            }

            if (this.id_7534) {
                this.renderConfigThumbnailEditor(var1);
            }

            if (this.id_7120 && this.id_7505 == Cls_050.id_1075) {
                this.renderConfigActionsModal(var1);
            }

            if (this.id_4438 && this.id_7505 == Cls_050.id_1075) {
                this.renderSaveConfigModal(var1);
            }

            if (this.id_7528 && this.id_7505 == Cls_050.id_1076) {
                this.renderAddFriendModal(var1);
            }

            if (this.id_7558) {
                this.renderKeybindPopup(var1);
            }

            var1.method_51448().method_22909();
        }
    }

    public Cls_447 getTimer() {
        return this.id_4348;
    }

    public boolean method_25421() {
        return false;
    }

    public boolean method_25404(int var1, int var2, int var3) {
        if (this.id_7581 != null) {
            if (var1 == 256 || var1 == 257) {
                this.id_7581 = null;
                return true;
            }

            if (var1 == 259) {
                String var15 = this.id_7581.id_1111() != null ? this.id_7581.id_1111() : "";
                if (!var15.isEmpty()) {
                    this.id_7581.id_7601(var15.substring(0, var15.length() - 1));
                }

                return true;
            }
        }

        if (this.id_7558) {
            if (this.id_4977 && this.id_2316 != null) {
                if (var1 != 256 && var1 != 261 && var1 != 259) {
                    this.id_2316.id_3015().id_0942(var1);
                } else {
                    this.id_2316.id_3015().id_0942(-1);
                }

                this.id_4977 = false;
                return true;
            }

            if (var1 == 256) {
                this.id_0097 = true;
                return true;
            }
        }

        for (Cls_539 var5 : this.id_7516) {
            for (Cls_160 var7 : var5.id_7602()) {
                if (var7.id_2998()) {
                    if (var1 != 256 && var1 != 259) {
                        var7.id_3015().id_0942(var1);
                    } else {
                        var7.id_3015().id_0942(0);
                    }

                    var7.id_3008(false);
                    return true;
                }
            }
        }

        if (this.id_7555 != null) {
            if (var1 != 256 && var1 != 259) {
                this.id_7555.id_0887(var1);
            } else {
                this.id_7555.id_0887(0);
            }

            this.id_7555 = null;
            return true;
        } else {
            if (var1 == 256 && this.id_7534) {
                this.id_7535 = true;
                this.id_4653 = false;
                return true;
            }

            if (var1 == 256 && this.Cls_621) {
                this.id_7557 = true;
                this.Cls_613 = false;
                this.saveProfileState();
                return true;
            }

            if (var1 == 256 && this.id_4525) {
                this.id_7556 = true;
                this.blurProfileFields();
                this.saveProfileState();
                return true;
            }

            if (var1 == 256 && this.id_7120) {
                this.id_7529 = true;
                this.blurConfigFields();
                return true;
            }

            if (!this.id_7517.id_0266() && class_437.method_25441() && var1 == 70) {
                this.id_7517.id_0236(true);
            }

            if (this.id_7505 == Cls_050.id_1074) {
                this.id_7514.id_0890(var1);
            } else {
                this.id_7513.id_0890(var1);
            }

            for (Cls_529 var16 : this.id_7585) {
                var16.Cls_125(var1, var2, var3);
            }

            if (this.id_7587 != null && this.id_7505 == Cls_050.id_0454) {
                this.id_7587.Cls_125(var1, var2, var3);
            }

            for (Cls_180 var17 : this.id_4930) {
                var17.Cls_125(var1, var2, var3);
            }

            for (Cls_115 var18 : this.id_7515) {
                var18.Cls_125(var1, var2, var3);
            }

            if (this.id_7517.id_0266()) {
                this.id_7517.Cls_125(var1, var2, var3);
            }

            if (this.id_4880.id_0266()) {
                if (var1 == 257) {
                    this.focusOnly(this.id_4396);
                } else {
                    this.id_4880.Cls_125(var1, var2, var3);
                }
            }

            if (this.id_2712.id_0266()) {
                this.id_2712.Cls_125(var1, var2, var3);
            }

            if (this.id_4396.id_0266()) {
                if (var1 == 257) {
                    String var11 = this.id_4880.id_0259().trim();
                    String var19 = this.id_4396.id_0259().trim();
                    List var20 = var19.isEmpty()
                        ? Collections.emptyList()
                        : Arrays.stream(var19.split(",")).map(String::trim).filter(Cls_445::deobf_lambda_keyPressed_31).limit(3L).collect(Collectors.toList());
                    if (!var11.isEmpty()) {
                        Moondlc.getInstance().getConfigManager().id_1386(var11, "", var20, "");
                        this.id_4880.id_0268();
                        this.id_4396.id_0268();
                        Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, "Config created: " + var11);
                        this.id_7532 = true;
                    }
                } else {
                    this.id_4396.Cls_125(var1, var2, var3);
                }
            }

            if (this.id_7518.id_0266()) {
                this.id_7518.Cls_125(var1, var2, var3);
            }

            if (this.id_7519.id_0266()) {
                if (var1 == 257) {
                    this.renameSelectedConfig();
                    this.id_7519.id_0236(false);
                } else {
                    this.id_7519.Cls_125(var1, var2, var3);
                }
            }

            if (this.id_7520.id_0266()) {
                this.id_7520.Cls_125(var1, var2, var3);
            }

            if (this.id_7521.id_0266()) {
                this.id_7521.Cls_125(var1, var2, var3);
            }

            if (this.id_1790.id_0266()) {
                this.id_1790.Cls_125(var1, var2, var3);
            }

            if (this.id_7522.id_0266()) {
                if (var1 == 257) {
                    String var12 = this.id_7522.id_0259().trim();
                    if (!var12.isEmpty()) {
                        Moondlc.getInstance().getFriendManager().id_7603(var12);
                        if (this.id_2925) {
                            id_7594.add(var12);
                            this.saveFriendMeta();
                        }

                        this.id_7522.id_0268();
                    }

                    this.id_7533 = true;
                    this.id_7522.id_0236(false);
                } else {
                    this.id_7522.Cls_125(var1, var2, var3);
                }
            }

            if (this.id_0406.id_0266()) {
                if (var1 == 257) {
                    if (this.id_7523 != null) {
                        String var13 = this.id_0406.id_0259().trim();
                        if (!var13.isEmpty()) {
                            id_7593.put(this.id_7523, var13);
                        } else {
                            id_7593.remove(this.id_7523);
                        }

                        this.saveFriendMeta();
                        this.id_7523 = null;
                    }

                    this.id_0406.id_0236(false);
                } else {
                    this.id_0406.Cls_125(var1, var2, var3);
                }
            }

            if (!this.id_3635 && !this.id_7551.id_0266()) {
                if (this.id_7552.id_0266()) {
                    if (var1 != 257 && var1 != 335) {
                        this.id_7552.Cls_125(var1, var2, var3);
                    } else {
                        boolean var14 = this.loadAvatarFromPath(true);
                        if (var14) {
                            Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, "Avatar updated!");
                            this.id_7556 = true;
                            this.id_7552.id_0236(false);
                        } else {
                            Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0120, "Failed to load image");
                        }
                    }
                }

                return super.method_25404(var1, var2, var3);
            } else {
                this.id_7552.id_0236(false);
                if (var1 == 257 || var1 == 335) {
                    this.id_3635 = false;
                    this.id_7551.id_0236(false);
                    if (this.id_7551.id_0259().trim().isEmpty()) {
                        this.setFieldText(this.id_7551, "Alya");
                    }

                    this.saveProfileState();
                    return true;
                } else if (var1 == 256 && this.id_3635) {
                    this.id_3635 = false;
                    this.id_7551.id_0236(false);
                    this.loadProfileState();
                    return true;
                } else {
                    this.id_7551.id_0236(true);
                    this.id_7551.Cls_125(var1, var2, var3);
                    this.id_7551.id_0236(true);
                    this.saveProfileState();
                    return true;
                }
            }
        }
    }

    public boolean method_25422() {
        return true;
    }

    public void method_25419() {
        if (!this.id_0005) {
            this.id_0005 = true;
            this.id_0004.id_0254(Cls_546.id_2363);
            this.id_0004.id_0252((long)Cls_305.id_3012().id_3553());
            Cls_582.id_0350.play(0.8F);
            this.id_7562 = null;
            this.id_7584 = false;
            this.id_5672 = false;
            this.Cls_090 = false;
            this.Cls_613 = false;
            this.id_7549 = false;
            this.blurProfileFields();
            this.saveProfileState();
            if (Cls_008.id_0194 != null) {
                Cls_008.id_0194.id_0236(false);
            }
        }
    }

    protected void method_25426() {
        this.id_0005 = false;
        this.id_2828 = false;
        this.id_7562 = null;
        this.id_4063 = null;
        this.id_0004.id_0254(Cls_546.Cls_561);
        this.id_0004.id_0252(400L);
        this.id_0004.id_3293(0.0F);
        Cls_582.id_7604.play(0.8F);

        for (Cls_539 var2 : this.id_7516) {
            if (var2.id_2725() != null) {
                var2.id_2725().id_6092();
            }
        }

        super.method_25426();
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        if (this.id_7534 && this.id_3565 != null) {
            this.id_6917 = Math.max(0.5F, Math.min(4.0F, this.id_6917 + (float)var7 * 0.08F));
            this.updateCroppedConfigThumbnail();
            return true;
        }

        if (this.Cls_621 && this.id_7565 != null) {
            this.id_7566 = Math.max(0.5F, Math.min(4.0F, this.id_7566 + (float)var7 * 0.08F));
            this.updateCroppedAvatar();
            this.saveProfileState();
            return true;
        }

        if (this.id_7587 != null && this.id_7505 == Cls_050.id_0454 && Cls_066.id_1351(this.id_7587.id_1352(), this.id_7587.id_1353(), this.id_7587.id_1354(), this.id_7587.id_1355(), var1, var3)) {
            this.id_7587.id_7605(var1, var3, var5, var7);
            return true;
        }

        for (Cls_529 var10 : this.id_7585) {
            var10.id_7605(var1, var3, var5, var7);
        }

        for (Cls_180 var12 : this.id_4930) {
            var12.id_7605(var1, var3, var5, var7);
        }

        if (Cls_066.id_1362(this.id_7509, var1, var3)) {
            if (this.id_7505 == Cls_050.id_1074) {
                this.id_7514.id_5926(var7);
            } else {
                this.id_7513.id_5926(var7);
            }
        }

        return super.method_25401(var1, var3, var5, var7);
    }

    public boolean method_25400(char var1, int var2) {
        boolean var3 = false;
        if (this.id_7581 != null && var1 >= ' ' && var1 != 127) {
            String var8 = this.id_7581.id_1111() != null ? this.id_7581.id_1111() : "";
            this.id_7581.id_7601(var8 + var1);
            Cls_582.id_0263.play(0.7F);
            return true;
        }

        if (this.id_7552.id_0266()) {
            this.id_7552.id_0262(var1, var2);
            this.saveProfileState();
            Cls_582.id_0263.play(0.7F);
            return true;
        }

        if (this.id_7517.id_0266()) {
            this.id_7517.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_4880.id_0266()) {
            this.id_4880.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_2712.id_0266()) {
            this.id_2712.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_4396.id_0266()) {
            this.id_4396.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_7518.id_0266()) {
            this.id_7518.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_7519.id_0266()) {
            this.id_7519.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_7520.id_0266()) {
            this.id_7520.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_7521.id_0266()) {
            this.id_7521.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_1790.id_0266()) {
            this.id_1790.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_7522.id_0266()) {
            this.id_7522.id_0262(var1, var2);
            var3 = true;
        }

        if (this.id_0406.id_0266()) {
            this.id_0406.id_0262(var1, var2);
            var3 = true;
        }

        if (var3) {
            Cls_582.id_0263.play(0.7F);
        }

        for (Cls_529 var5 : this.id_7585) {
            if (var5.id_0262(var1, var2)) {
                return true;
            }
        }

        if (this.id_7587 != null && this.id_7505 == Cls_050.id_0454 && this.id_7587.id_0262(var1, var2)) {
            return true;
        }

        for (Cls_180 var9 : this.id_4930) {
            var9.id_0262(var1, var2);
        }

        for (Cls_115 var10 : this.id_7515) {
            var10.id_0262(var1, var2);
        }

        return super.method_25400(var1, var2);
    }

    public void renderTooltip(class_332 var1, int var2, int var3, float var4) {
    }

    public void method_25432() {
        if (!this.id_0005) {
            this.method_25419();
        }
    }

    private class_2960 getIcon(String var1, boolean var2) {
        return Moondlc.id("textures/iconpack/cat_" + var1 + (var2 ? "_on.png" : "_off.png"));
    }

    private static boolean deobf_lambda_openFlyingSettingsTab_4(Cls_529 var0) {
        return !var0.id_7606() && var0.id_7607().id_0228() < 0.01F;
    }

    private void renderConfigThumbnailEditor(Cls_128 var1) {
        this.Cls_282.id_0255(this.id_7535 ? 0.0F : 1.0F);
        float var2 = this.Cls_282.id_0228();
        if (var2 <= 0.01F && this.id_7535) {
            this.id_7534 = false;
            this.id_7535 = false;
            this.id_4653 = false;
        } else {
            boolean var3 = Cls_305.id_3012().id_3013();
            Cls_349 var4 = var3 ? new Cls_349(24.0F, 24.0F, 27.0F, 255.0F) : id_5039;
            Cls_349 var5 = var3 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7489;
            Cls_349 var6 = var3 ? id_5039 : id_2407;
            Cls_349 var7 = var3 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7490;
            Cls_349 var8 = var3 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : id_7489;
            Cls_349 var9 = Cls_305.id_3012().id_3014(id_1358.id_7596() / 2.0F);
            float var10 = 260.0F;
            float var11 = 220.0F;
            float var12 = id_1358.id_7596() / 2.0F - var10 / 2.0F;
            float var13 = id_1358.id_7597() / 2.0F - var11 / 2.0F;
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var12 + var10 / 2.0F, var13 + var11 / 2.0F, 0.9F + 0.1F * var2);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var2);
            var1.drawShadow(var12, var13 + 8.0F * (1.0F - var2), var10, var11, 26.0F, Cls_691.all(8.0F), Cls_312.Cls_099.id_0251(0.26F * var2));
            var1.drawRoundedRect(var12, var13, var10, var11, Cls_691.all(8.0F), var5.id_0251(var2));
            var1.drawRoundedRect(var12 + 1.0F, var13 + 1.0F, var10 - 2.0F, var11 - 2.0F, Cls_691.all(7.0F), var4.id_0251(var2));
            var1.drawText(Cls_295.id_2372.id_1295(9.0F), "Edit config image", var12 + 14.0F, var13 + 12.0F, var6.id_0251(var2));
            var1.drawRoundedRect(var12 + 14.0F, var13 + 24.0F, 24.0F, 2.0F, Cls_691.all(1.0F), var9.id_0251(var2));
            float var14 = var12 + var10 / 2.0F - 48.0F;
            float var15 = var13 + 38.0F;
            var1.drawRoundedRect(var14 - 4.0F, var15 - 4.0F, 104.0F, 104.0F, Cls_691.all(10.0F), (var3 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7490).id_0251(var2));
            if (this.Cls_316 != null) {
                var1.drawRoundedTexture(this.Cls_316, var14, var15, 96.0F, 96.0F, Cls_691.all(8.0F), id_5039.id_0251(var2));
            }

            var1.drawCenteredText(Cls_295.id_1294.id_1295(6.5F), "Drag image. Scroll to resize.", var12 + var10 / 2.0F, var13 + 150.0F, id_7488.id_0251(var2));
            boolean var16 = Cls_066.id_1361(var12 + 42.0F, var13 + 178.0F, 52.0, 20.0, var1);
            boolean var17 = Cls_066.id_1361(var12 + var10 - 94.0F, var13 + 178.0F, 52.0, 20.0, var1);
            float var18 = this.id_7298.id_0255(var16 ? 1.0F : 0.0F);
            float var19 = this.id_6370.id_0255(var17 ? 1.0F : 0.0F);
            var1.drawRoundedRect(var12 + 42.0F, var13 + 178.0F - var18, 52.0F, 20.0F, Cls_691.all(4.0F), var7.id_0248(var8, var18).id_0251(var2));
            var1.drawCenteredText(Cls_295.id_2372.id_1295(7.0F), "Reset", var12 + 68.0F, var13 + 178.0F + 10.0F - 2.5F - var18, var6.id_0251(var2));
            this.renderAccentButton(var1, var12 + var10 - 94.0F, var13 + 178.0F, 52.0F, 20.0F, "Done", var19, var2);
            if (var16 || var17 || Cls_066.id_1361(var14, var15, 96.0, 96.0, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var1.popMatrix();
        }
    }

    private static boolean deobf_lambda_openFloatingSettings_3(Cls_160 var0, Cls_180 var1) {
        return var1.id_3560() == var0;
    }

    private static void deobf_lambda_getOrFetchFriendAvatar_22(class_2960 var0, BufferedImage var1, String var2) {
        try {
            mc.method_1531().method_4616(var0, new class_1043(Cls_120.id_1230(var1, true)));
            Cls_244.put(var2, var0);
        } catch (Exception var4) {
        }
    }

    private boolean deobf_lambda_renderFriendsContent_21(String var1, List var2, String var3) {
        return var3.toLowerCase().contains(var1) || this.getFriendDisplayName(var3, var2.indexOf(var3)).toLowerCase().contains(var1);
    }

    private void saveConfigThumbnailToSelected() {
        if (this.id_7530 != null && this.Cls_140 != null) {
            String var1 = this.id_1790.id_0259().trim().replace("\"", "");
            if (var1.isEmpty()) {
                File var2 = this.id_7530.id_1238().getParentFile();
                File var3 = new File(var2, this.id_7530.id_1233() + "_thumb.png");
                var1 = var3.getAbsolutePath();
            }

            try {
                File var5 = new File(var1);
                File var6 = var5.getParentFile();
                if (var6 != null && !var6.exists()) {
                    var6.mkdirs();
                }

                ImageIO.write(this.Cls_140, "png", var5);
            } catch (IOException var4) {
            }

            Cls_060.id_1234();
            this.id_7530.id_1241(this.id_7530.id_1231(), this.id_7530.id_1235(), var1);
            this.setFieldText(this.id_1790, var1);
            Moondlc.getInstance().getConfigManager().id_1393();
        }
    }

    private static Cls_740 deobf_lambda_getOrCreateBoolAnim_14(Cls_214 var0, Cls_214 var1) {
        return new Cls_740(240L, var0.id_0179() ? 1.0F : 0.0F, Cls_546.Cls_367);
    }

    private boolean loadConfigThumbnailFromPath(String var1) {
        var1 = var1.trim().replace("\"", "");
        if (var1.isEmpty()) {
            return false;
        }

        try {
            BufferedImage var2 = ImageIO.read(new File(var1));
            if (var2 == null) {
                return false;
            }

            this.id_3565 = var2;
            this.id_0118 = Moondlc.id("cfg_thumb_src_" + System.currentTimeMillis());
            mc.method_1531().method_4616(this.id_0118, new class_1043(Cls_120.id_1230(var2, true)));
            this.id_6917 = 1.0F;
            this.id_7536 = 0.0F;
            this.id_7537 = 0.0F;
            this.updateCroppedConfigThumbnail();
            return true;
        } catch (IOException var3) {
            return false;
        }
    }

    private void deobf_lambda_getOrFetchFriendAvatar_23(String var1) {
        Cls_244.put(var1, this.getSteveHeadTexture());
    }

    private static Cls_740 deobf_lambda_getOrCreateSliderAnim_15(float var0, Cls_366 var1) {
        return new Cls_740(150L, var0, Cls_546.Cls_367);
    }

    private void registerCroppedAvatarTexture() {
        if (this.id_5353 != null) {
            this.id_7564 = Moondlc.id("local_profile_avatar_" + System.currentTimeMillis());
            mc.method_1531().method_4616(this.id_7564, new class_1043(Cls_120.id_1230(this.id_5353, true)));
            Cls_530.id_7608(this.id_7564);
        }
    }

    private void updateCroppedConfigThumbnail() {
        if (this.id_3565 != null) {
            BufferedImage var1 = new BufferedImage(128, 128, 2);
            Graphics2D var2 = var1.createGraphics();
            var2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            float var3 = Math.max(128.0F / this.id_3565.getWidth(), 128.0F / this.id_3565.getHeight());
            float var4 = var3 * this.id_6917;
            int var5 = Math.round(this.id_3565.getWidth() * var4);
            int var6 = Math.round(this.id_3565.getHeight() * var4);
            int var7 = Math.round((128 - var5) / 2.0F + this.id_7536);
            int var8 = Math.round((128 - var6) / 2.0F + this.id_7537);
            var2.drawImage(this.id_3565, var7, var8, var5, var6, null);
            var2.dispose();
            this.Cls_140 = var1;
            this.Cls_316 = Moondlc.id("cfg_thumb_crop_" + System.currentTimeMillis());
            mc.method_1531().method_4616(this.Cls_316, new class_1043(Cls_120.id_1230(this.Cls_140, true)));
        }
    }

    private static boolean deobf_lambda_renderConfigsContent_20(String var0, Cls_060 var1) {
        return var1.id_1233().toLowerCase().contains(var0) || var1.id_1231().toLowerCase().contains(var0);
    }

    private void deobf_lambda_getOrFetchFriendAvatar_24(String var1) {
        BufferedImage var2 = this.fetchHeadImage(var1);
        if (var2 != null) {
            BufferedImage var3 = var2;
            String var4 = var1.toLowerCase().replaceAll("[^a-z0-9_]", "");
            if (var4.isEmpty()) {
                var4 = "user";
            }

            class_2960 var5 = Moondlc.id("friend_avatar_" + var4);
            mc.execute(() -> Cls_445.deobf_lambda_getOrFetchFriendAvatar_22(var5, var3, var1));
        } else {
            mc.execute(() -> this.deobf_lambda_getOrFetchFriendAvatar_23(var1));
        }
    }

    private static Cls_740 deobf_lambda_renderFullSettingsPanel_13(boolean var0, String var1) {
        return new Cls_740(200L, var0 ? 1.0F : 0.0F, Cls_546.Cls_367);
    }

    private static Cls_740 deobf_lambda_renderDropdownOverlay_18(Cls_575 var0) {
        return new Cls_740(180L, 0.0F, Cls_546.Cls_367);
    }

    private float getOrCreateSliderAnim(Cls_366 var1, float var2) {
        Cls_740 var3 = this.id_7574.computeIfAbsent(var1, varK -> Cls_445.deobf_lambda_getOrCreateSliderAnim_15(var2, varK));
        var3.id_0255(var2);
        return var3.id_0228();
    }

    private class_2960 getOrFetchFriendAvatar(String var1) {
        if (var1 != null && !var1.trim().isEmpty()) {
            class_2960 var2 = (class_2960)Cls_244.get(var1);
            if (var2 != null) {
                return var2;
            }

            if (mc.field_1724 != null && mc.field_1724.field_3944 != null) {
                for (class_640 var4 : mc.field_1724.field_3944.method_2880()) {
                    if (var4.method_2966() != null && var4.method_2966().getName() != null && var4.method_2966().getName().equalsIgnoreCase(var1)) {
                        class_2960 var5 = var4.method_52810().comp_1626();
                        if (var5 != null) {
                            Cls_244.put(var1, var5);
                            return var5;
                        }
                    }
                }
            }

            if (!id_7592.contains(var1)) {
                id_7592.add(var1);
                CompletableFuture.runAsync(() -> this.deobf_lambda_getOrFetchFriendAvatar_24(var1));
            }

            return this.getSteveHeadTexture();
        } else {
            return this.getSteveHeadTexture();
        }
    }

    private void renderConfigsContent(Cls_128 var1, float var2, float var3, float var4, float var5, float var6) {
        List<Cls_060> var7 = Moondlc.getInstance().getConfigManager().id_1391();
        boolean var8 = Cls_305.id_3012().id_3013();
        Cls_349 var9 = var8 ? new Cls_349(11.5F, 11.5F, 13.0F, 255.0F) : id_5039;
        Cls_349 var10 = var8 ? id_5039 : id_2407;
        String var11 = this.id_7517.id_0259().trim().toLowerCase();
        List<Cls_060> var12 = var7;
        if (!var11.isEmpty()) {
            var12 = var7.stream().filter(varC -> Cls_445.deobf_lambda_renderConfigsContent_20(var11, varC)).collect(Collectors.toList());
        }

        if (var12.isEmpty()) {
            this.renderEmpty(var1, var2, var3, var4, var5, id_2086, "Nothing to find here.", "Please save a configuration first.", var6);
        } else {
            Cls_074.id_0244(var1.method_51448(), var2 - 2.0F, var3 - 4.0F, var4 + 4.0F, var5 + 8.0F);
            float var13 = 8.0F;
            float var14 = (var4 - var13 * 2.0F) / 3.0F;
            float var15 = 0.0F;
            float var16 = 48.0F;
            float var17 = (float)(-this.id_7513.id_1682());
            String var18 = Moondlc.getInstance().getConfigManager().id_1378();

            for (Cls_060 var20 : var12) {
                float var21 = var2 + var15 * (var14 + var13);
                float var22 = var3 + var17;
                if (var22 + var16 > var3 && var22 < var3 + var5) {
                    boolean var23 = Cls_066.id_1361(var21, var22, var14, var16, var1);
                    Cls_740 var24 = this.getThemeAnim("cfg_card_" + var20.id_1233());
                    var24.id_0240(var23);
                    float var25 = var24.id_0228();
                    if (var23) {
                        Cls_636.id_0015(Cls_224.id_1101);
                    }

                    Cls_349 var26 = Cls_305.id_3012().id_3014(var21);
                    boolean var27 = var20.id_1233().equalsIgnoreCase(var18);
                    float var28 = var22 - var25 * 1.5F;
                    if (var25 > 0.01F) {
                        var1.drawShadow(var21, var28 + 2.0F, var14, var16, 12.0F, Cls_691.all(6.0F), Cls_312.Cls_099.id_0251(0.18F * var25 * var6));
                    }

                    var1.drawRoundedRect(var21, var28, var14, var16, Cls_691.all(6.0F), var9.id_0251(var6));
                    if (var27) {
                        var1.drawRoundedBorder(var21, var28, var14, var16, 0.08F, Cls_691.all(6.0F), var26.id_0251(var6));
                    }

                    class_2960 var29 = this.getConfigServerIcon(var20);
                    float var30 = 34.0F;
                    float var31 = var21 + 7.0F;
                    float var32 = var28 + (var16 - var30) / 2.0F;
                    var1.drawSquircleTexture(var29, var31, var32, var30, var30, 1.4F, Cls_691.all(6.0F), id_5039.id_0251(var6));
                    float var33 = var21 + 48.0F;
                    float var34 = var28 + 6.5F;
                    var1.drawText(Cls_295.id_2372.id_1295(7.5F), var20.id_1233(), var33, var34, var10.id_0251(var6));
                    float var35 = var28 + 18.5F;
                    float var36 = Cls_295.id_5527.id_1295(6.5F).id_0234("\ue426");
                    var1.drawText(Cls_295.id_5527.id_1295(6.5F), "\ue426", var33, var35 + 1.2F, (var8 ? new Cls_349(150.0F, 150.0F, 160.0F, 255.0F) : id_7488).id_0251(var6));
                    float var37 = var33 + var36 + 4.0F;
                    List var38 = var20.id_1235();
                    if (var38 == null || var38.isEmpty()) {
                        var38 = List.of("HvH", "Visuals");
                    }

                    Cls_349 var39 = var8 ? new Cls_349(170.0F, 170.0F, 180.0F, 255.0F) : id_2407.id_0251(0.8F);
                    float var40 = var21 + var14 - 6.0F;

                    for (int var41 = 0; var41 < Math.min(var38.size(), 3); var41++) {
                        String var42 = (String)var38.get(var41);
                        float var43 = Cls_295.id_1294.id_1295(5.5F).id_0234(var42);
                        if (var37 + var43 > var40) {
                            break;
                        }

                        var1.drawText(Cls_295.id_1294.id_1295(5.5F), var42, var37, var35, var39.id_0251(var6));
                        var37 += var43 + 6.0F;
                    }

                    float var61 = var28 + 31.0F;
                    String var62 = var27 ? "Update" : "Load";
                    float var63 = Cls_295.id_5527.id_1295(6.0F).id_0234("\ue0bd");
                    float var44 = Cls_295.id_2372.id_1295(5.5F).id_0234(var62);
                    float var45 = var63 + var44 + 10.0F;
                    float var46 = 12.0F;
                    float var47 = var21 + var14 - var45 - 6.0F;
                    float var48 = var61 - 1.0F;
                    boolean var49 = Cls_066.id_1361(var47, var48, var45, var46, var1);
                    if (var49) {
                        Cls_636.id_0015(Cls_224.id_1101);
                    }

                    Cls_349 var50 = var26.id_0251(var49 ? 1.0F : 0.85F);
                    var1.drawRoundedRect(var47, var48, var45, var46, Cls_691.all(3.0F), var50.id_0251(var6));
                    float var51 = var63 + 2.5F + var44;
                    float var52 = var47 + (var45 - var51) / 2.0F;
                    var1.drawText(Cls_295.id_5527.id_1295(6.0F), "\ue0bd", var52, var48 + 4.2F, id_5039.id_0251(var6));
                    var1.drawText(Cls_295.id_2372.id_1295(5.5F), var62, var52 + var63 + 2.5F, var48 + 3.0F, id_5039.id_0251(var6));
                    float var53 = Cls_295.id_5527.id_1295(6.5F).id_0234("\ue058");
                    float var54 = var47 - var53 - 6.0F;
                    float var55 = var48 + 4.0F;
                    boolean var56 = Cls_066.id_1361(var54 - 2.0F, var55 - 2.0F, var53 + 4.0F, 13.0, var1);
                    if (var56) {
                        Cls_636.id_0015(Cls_224.id_1101);
                    }

                    Cls_349 var57 = var56 ? new Cls_349(255.0F, 60.0F, 60.0F, 255.0F) : id_7494;
                    var1.drawText(Cls_295.id_5527.id_1295(6.5F), "\ue058", var54, var55, var57.id_0251(var6));
                    float var58 = Cls_295.id_5527.id_1295(6.0F).id_0234("\ue24f");
                    var1.drawText(Cls_295.id_5527.id_1295(6.0F), "\ue24f", var33, var61 + 2.5F, (var8 ? new Cls_349(150.0F, 150.0F, 160.0F, 255.0F) : id_7488).id_0251(var6));
                    float var59 = var33 + var58 + 3.5F;
                    String var60 = var20.id_1237();
                    var1.drawText(Cls_295.id_1294.id_1295(5.5F), var60, var59, var61 + 1.8F, (var8 ? new Cls_349(150.0F, 150.0F, 160.0F, 255.0F) : id_7488).id_0251(var6));
                }

                if (++var15 >= 3.0F) {
                    var15 = 0.0F;
                    var17 += var16 + var13;
                }
            }

            if (var15 != 0.0F) {
                var17 += var16 + var13;
            }

            this.id_7513.id_5929(-(var17 - var5 + 8.0F));
            Cls_074.id_0258();
        }
    }

    private void renderProfileStatus(Cls_128 var1, float var2, float var3, float var4, float var5) {
        this.id_7542.id_0255(1.0F);
        float var6 = this.id_7542.id_0228();
        float var7 = var4 * (0.72F + 0.28F * var6);
        float var8 = var2 + var4 / 2.0F - var7 / 2.0F;
        float var9 = var3 + var4 / 2.0F - var7 / 2.0F;
        boolean var10 = Cls_305.id_3012().id_3013();
        Cls_349 var11 = var10 ? new Cls_349(24.0F, 24.0F, 27.0F, 255.0F) : id_5039;
        var1.drawRoundedRect(var2 - 1.0F, var3 - 1.0F, var4 + 2.0F, var4 + 2.0F, Cls_691.all((var4 + 2.0F) / 2.0F), var11.id_0251(var5));
        if (this.id_1843 == Cls_433.Cls_457) {
            var1.drawRoundedRect(var8, var9, var7, var7, Cls_691.all(var7 / 2.0F), id_7492.id_0251(var5));
        } else if (this.id_1843 == Cls_433.id_7414) {
            var1.drawRoundedTexture(Cls_748, var8, var9, var7, var7, Cls_691.all(var7 / 2.0F), id_5039.id_0251(var5));
        } else {
            var1.drawRoundedTexture(id_7498, var8, var9, var7, var7, Cls_691.all(var7 / 2.0F), id_5039.id_0251(var5));
        }
    }

    private float getSidebarLogoSeparatorY(float var1) {
        return var1 + 5.0F + 48.0F + 5.0F;
    }

    private static Cls_740 deobf_lambda_renderRangeRow_17(float var0, Cls_528 var1) {
        return new Cls_740(120L, var0, Cls_546.Cls_367);
    }

    private void renderThemeCardHeader(Cls_128 var1, float var2, float var3, float var4, String var5, String var6) {
        Cls_305 var7 = Cls_305.id_3012();
        boolean var8 = var7.id_3013();
        Cls_349 var9 = var8 ? new Cls_349(16.0F, 16.0F, 18.0F, 255.0F) : id_5039;
        Cls_349 var10 = var8 ? new Cls_349(26.0F, 26.0F, 28.0F, 255.0F) : id_7489;
        Cls_349 var11 = var8 ? new Cls_349(250.0F, 250.0F, 250.0F, 255.0F) : id_2407;
        Cls_349 var12 = var8 ? new Cls_349(161.0F, 161.0F, 170.0F, 255.0F) : id_7488;
        var1.drawRoundedRect(var2, var3, var4, 110.0F, Cls_691.all(6.0F), var9);
        var1.drawRoundedBorder(var2, var3, var4, 110.0F, 0.18F, Cls_691.all(6.0F), var10);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), var5, var2 + 10.0F, var3 + 8.0F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), var6, var2 + 10.0F, var3 + 20.0F, var12);
    }

    private static Cls_740 deobf_lambda_getThemeAnim_25(String var0) {
        return new Cls_740(150L, Cls_546.id_7609);
    }

    private void renderFriendsContent(Cls_128 var1, float var2, float var3, float var4, float var5, float var6) {
        List<String> var7 = Moondlc.getInstance().getFriendManager().id_1107();
        String var8 = this.id_7517.id_0259().trim().toLowerCase();
        List<String> var9 = var7;
        if (!var8.isEmpty()) {
            var9 = var7.stream().filter(varS -> this.deobf_lambda_renderFriendsContent_21(var8, var7, varS)).collect(Collectors.toList());
        }

        boolean var10 = Cls_305.id_3012().id_3013();
        Cls_349 var11 = var10 ? new Cls_349(16.0F, 16.0F, 18.0F, 255.0F) : new Cls_349(206.0F, 206.0F, 206.0F, 255.0F);
        Cls_349 var12 = var10 ? id_5039 : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F);
        if (var10) {
            new Cls_349(135.0F, 135.0F, 145.0F, 255.0F);
        } else {
            new Cls_349(105.0F, 105.0F, 110.0F, 255.0F);
        }

        if (var9.isEmpty()) {
            float var44 = var2 + var4 / 2.0F;
            float var45 = var3 + var5 / 2.0F;
            Cls_349 var46 = (var10 ? id_5039 : id_2407).id_0251(var6);
            Cls_349 var47 = (var10 ? id_7488 : new Cls_349(120.0F, 120.0F, 125.0F, 255.0F)).id_0251(var6);
            var1.drawTexture(id_2086, var44 - 22.0F, var45 - 38.0F, 44.0F, 44.0F, var47);
            var1.drawCenteredText(Cls_295.id_1147.id_1295(11.0F), "U don’t have any Friends", var44, var45 + 14.0F, var46);
            var1.drawCenteredText(Cls_295.id_1294.id_1295(7.5F), "Go find GF lmao stfu .", var44, var45 + 28.0F, var47);
        } else {
            Cls_074.id_0244(var1.method_51448(), var2, var3, var4, var5);
            float var14 = 8.0F;
            float var15 = (var4 - var14) / 2.0F;
            float var16 = 0.0F;
            float var17 = 36.0F;
            float var18 = (float)(-this.id_7513.id_1682());

            for (int var19 = 0; var19 < var9.size(); var19++) {
                String var20 = (String)var9.get(var19);
                int var21 = var7.indexOf(var20);
                float var22 = var2 + var16 * (var15 + var14);
                float var23 = var3 + var18;
                if (var23 + var17 > var3 && var23 < var3 + var5) {
                    if (!var10) {
                        var1.drawShadow(var22, var23 + 1.0F, var15, var17, 6.0F, Cls_691.all(5.0F), Cls_312.Cls_099.id_0251(0.1F * var6));
                    }

                    var1.drawRoundedRect(var22, var23, var15, var17, Cls_691.all(5.0F), var11.id_0251(var6));
                    if (!var10) {
                        var1.drawRoundedBorder(var22, var23, var15, var17, 0.2F, Cls_691.all(5.0F), new Cls_349(190.0F, 190.0F, 190.0F, 255.0F).id_0251(var6));
                    }

                    float var24 = 25.0F;
                    float var25 = var22 + 5.0F;
                    float var26 = var23 + (var17 - var24) / 2.0F;
                    Cls_349 var27 = var10 ? new Cls_349(24.0F, 24.0F, 28.0F, 255.0F) : new Cls_349(180.0F, 180.0F, 180.0F, 255.0F);
                    var1.drawRoundedRect(var25, var26, var24, var24, Cls_691.all(4.0F), var27.id_0251(var6));
                    class_2960 var28 = this.getOrFetchFriendAvatar(var20);
                    if (var28 != null) {
                        var1.drawRoundedTexture(var28, var25, var26, var24, var24, Cls_691.all(4.0F), id_5039.id_0251(var6));
                    }

                    boolean var29 = this.isFriendOnline(var20);
                    Cls_349 var30 = var29 ? new Cls_349(38.0F, 192.0F, 48.0F, 255.0F) : new Cls_349(178.0F, 11.0F, 11.0F, 255.0F);
                    float var31 = 6.0F;
                    float var32 = var25 + var24 - var31 + 0.5F;
                    float var33 = var26 + var24 - var31 + 0.5F;
                    var1.drawRoundedRect(var32 - 0.8F, var33 - 0.8F, var31 + 1.6F, var31 + 1.6F, Cls_691.all((var31 + 1.6F) / 2.0F), var11.id_0251(var6));
                    var1.drawRoundedRect(var32, var33, var31, var31, Cls_691.all(var31 / 2.0F), var30.id_0251(var6));
                    float var34 = var22 + var24 + 8.0F;
                    String var35 = this.getFriendDisplayName(var20, var21);
                    if (var20.equals(this.id_7523)) {
                        this.id_0406.id_1005(var34);
                        this.id_0406.id_7610(var23 + 1.5F);
                        this.id_0406.id_7611(var15 - (var34 - var22) - 20.0F);
                        this.id_0406.id_7612(14.0F);
                        this.id_0406.Cls_144(var12);
                        this.id_0406.id_4707(var1);
                    } else {
                        float var36 = Cls_295.id_1147.id_1295(8.5F).id_0234(var35);
                        var1.drawText(Cls_295.id_1147.id_1295(8.5F), var35, var34, var23 + 6.0F, var12.id_0251(var6));
                        float var37 = var34 + var36 + 3.5F;
                        float var38 = var23 + 5.0F;
                        float var39 = 7.5F;
                        boolean var40 = Cls_066.id_1361(var37 - 2.0F, var38 - 2.0F, var39 + 4.0F, var39 + 4.0F, var1);
                        Cls_349 var41 = var40 ? (var10 ? id_5039 : id_2407) : (var10 ? new Cls_349(180.0F, 180.0F, 190.0F, 255.0F) : new Cls_349(100.0F, 100.0F, 105.0F, 255.0F));
                        var1.drawTexture(id_7502, var37, var38, var39, var39, var41.id_0251(var6));
                        if (var40) {
                            Cls_636.id_0015(Cls_224.id_1101);
                        }
                    }

                    Cls_349 var48 = var10 ? new Cls_349(165.0F, 165.0F, 175.0F, 255.0F) : new Cls_349(115.0F, 115.0F, 120.0F, 255.0F);
                    var1.drawText(Cls_295.id_1294.id_1295(6.8F), "#" + var20, var34, var23 + 18.0F, var48.id_0251(var6));
                    float var49 = 9.5F;
                    float var50 = var22 + var15 - var49 - 6.5F;
                    float var51 = var23 + 5.5F;
                    boolean var52 = Cls_066.id_1361(var50 - 2.0F, var51 - 2.0F, var49 + 4.0F, var49 + 4.0F, var1);
                    Cls_740 var53 = this.getThemeAnim("friend_rm_" + var20);
                    var53.id_0240(var52);
                    float var42 = var53.id_0228();
                    Cls_349 var43 = (var10 ? new Cls_349(160.0F, 160.0F, 170.0F, 255.0F) : new Cls_349(100.0F, 100.0F, 105.0F, 255.0F)).id_0248(id_7494, var42);
                    var1.drawTexture(id_3671, var50, var51, var49, var49, var43.id_0251(var6));
                    if (var52) {
                        Cls_636.id_0015(Cls_224.id_1101);
                    }
                }

                if (++var16 >= 2.0F) {
                    var16 = 0.0F;
                    var18 += var17 + var14;
                }
            }

            if (var16 != 0.0F) {
                var18 += var17 + var14;
            }

            this.id_7513.id_5929(-(var18 - var5 + 8.0F));
            Cls_074.id_0258();
        }
    }

    private float getProfileTextAlpha(float var1) {
        return Math.max(0.0F, Math.min(1.0F, (var1 - 70.0F) / 80.0F));
    }

    public void closeDockedSettings() {
        this.id_7586 = null;
    }

    private void renderConfigActionsModal(Cls_128 var1) {
        this.id_4134.id_0255(this.id_7529 ? 0.0F : 1.0F);
        float var2 = this.id_4134.id_0228();
        if (var2 <= 0.01F && this.id_7529) {
            this.id_7120 = false;
            this.id_7529 = false;
            this.id_7530 = null;
            this.blurConfigFields();
        } else if (this.id_7530 == null) {
            this.id_7529 = true;
        } else {
            if (this.id_0231) {
                this.Cls_098 = var1.getMouseX() - this.id_7531;
                this.Cls_707 = var1.getMouseY() - this.id_6458;
            }

            float var3 = this.Cls_098;
            float var4 = this.Cls_707;
            float var5 = 240.0F;
            float var6 = 154.0F;
            boolean var7 = Cls_305.id_3012().id_3013();
            Cls_349 var8 = Cls_305.id_3012().id_3014(var3);
            Cls_349 var9 = var7 ? new Cls_349(24.0F, 24.0F, 27.0F, 255.0F) : id_5039;
            Cls_349 var10 = var7 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7489;
            Cls_349 var11 = var7 ? id_5039 : id_2407;
            Cls_349 var12 = var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 255.0F) : id_7490;
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var3 + var5 / 2.0F, var4 + var6 / 2.0F, 0.9F + 0.1F * var2);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var2);
            var1.drawShadow(var3, var4, var5, var6, 22.0F, Cls_691.all(8.0F), Cls_312.Cls_099.id_0251(0.22F * var2));
            var1.drawRoundedRect(var3, var4, var5, var6, Cls_691.all(8.0F), var10.id_0251(var2));
            var1.drawRoundedRect(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, var6 - 2.0F, Cls_691.all(7.0F), var9.id_0251(var2));
            var1.drawText(Cls_295.id_2372.id_1295(8.5F), "Config settings", var3 + 12.0F, var4 + 8.0F, var11.id_0251(var2));
            var1.drawRoundedRect(var3 + 12.0F, var4 + 21.0F, 28.0F, 2.0F, Cls_691.all(1.0F), var8.id_0251(var2));
            float var13 = var3 + var5 - 18.0F;
            boolean var14 = Cls_066.id_1361(var13, var4 + 7.5F, 10.0, 10.0, var1);
            var1.drawTexture(id_3671, var13, var4 + 7.5F, 10.0F, 10.0F, (var14 ? id_7494 : var11).id_0251(var2));
            var1.drawRect(var3, var4 + 25.0F, var5, 0.5F, (var7 ? new Cls_349(45.0F, 45.0F, 50.0F, 255.0F) : id_7489).id_0251(var2));
            Cls_349 var15 = this.id_7519.id_0266() ? var8 : (var7 ? new Cls_349(50.0F, 50.0F, 55.0F, 255.0F) : id_7489);
            var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Name", var3 + 12.0F, var4 + 34.0F, id_7488.id_0251(var2));
            var1.drawRoundedRect(var3 + 50.0F, var4 + 30.0F, var5 - 62.0F, 16.0F, Cls_691.all(4.0F), var15.id_0251(var2));
            var1.drawRoundedRect(var3 + 51.0F, var4 + 31.0F, var5 - 64.0F, 14.0F, Cls_691.all(3.0F), var12.id_0251(var2));
            this.id_7519.id_7613(var3 + 50.0F, var4 + 30.0F, var5 - 62.0F, 16.0F);
            this.id_7519.Cls_144(var11);
            this.id_7519.id_4707(var1);
            Cls_349 var16 = this.id_7520.id_0266() ? var8 : (var7 ? new Cls_349(50.0F, 50.0F, 55.0F, 255.0F) : id_7489);
            var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Desc", var3 + 12.0F, var4 + 54.0F, id_7488.id_0251(var2));
            var1.drawRoundedRect(var3 + 50.0F, var4 + 50.0F, var5 - 62.0F, 16.0F, Cls_691.all(4.0F), var16.id_0251(var2));
            var1.drawRoundedRect(var3 + 51.0F, var4 + 51.0F, var5 - 64.0F, 14.0F, Cls_691.all(3.0F), var12.id_0251(var2));
            this.id_7520.id_7613(var3 + 50.0F, var4 + 50.0F, var5 - 62.0F, 16.0F);
            this.id_7520.Cls_144(var11);
            this.id_7520.id_4707(var1);
            Cls_349 var17 = this.id_7521.id_0266() ? var8 : (var7 ? new Cls_349(50.0F, 50.0F, 55.0F, 255.0F) : id_7489);
            var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Tags", var3 + 12.0F, var4 + 74.0F, id_7488.id_0251(var2));
            var1.drawRoundedRect(var3 + 50.0F, var4 + 70.0F, var5 - 62.0F, 16.0F, Cls_691.all(4.0F), var17.id_0251(var2));
            var1.drawRoundedRect(var3 + 51.0F, var4 + 71.0F, var5 - 64.0F, 14.0F, Cls_691.all(3.0F), var12.id_0251(var2));
            this.id_7521.id_7613(var3 + 50.0F, var4 + 70.0F, var5 - 62.0F, 16.0F);
            this.id_7521.Cls_144(var11);
            this.id_7521.id_4707(var1);
            Cls_349 var18 = this.id_1790.id_0266() ? var8 : (var7 ? new Cls_349(50.0F, 50.0F, 55.0F, 255.0F) : id_7489);
            var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Image", var3 + 12.0F, var4 + 94.0F, id_7488.id_0251(var2));
            var1.drawRoundedRect(var3 + 50.0F, var4 + 90.0F, var5 - 62.0F, 16.0F, Cls_691.all(4.0F), var18.id_0251(var2));
            var1.drawRoundedRect(var3 + 51.0F, var4 + 91.0F, var5 - 64.0F, 14.0F, Cls_691.all(3.0F), var12.id_0251(var2));
            this.id_1790.id_7613(var3 + 50.0F, var4 + 90.0F, var5 - 62.0F, 16.0F);
            this.id_1790.Cls_144(var11);
            this.id_1790.id_4707(var1);
            float var19 = var4 + 111.0F;
            float var20 = var4 + 128.0F;
            float var21 = 13.0F;
            float var22 = (var5 - 30.0F) / 2.0F;
            boolean var23 = Cls_066.id_1361(var3 + 10.0F, var19, var22, var21, var1);
            boolean var24 = Cls_066.id_1361(var3 + 20.0F + var22, var19, var22, var21, var1);
            boolean var25 = Cls_066.id_1361(var3 + 10.0F, var20, var22, var21, var1);
            boolean var26 = Cls_066.id_1361(var3 + 20.0F + var22, var20, var22, var21, var1);
            this.renderAccentButton(var1, var3 + 10.0F, var19, var22, var21, "Update", this.id_7546.id_0255(var23 ? 1.0F : 0.0F), var2);
            this.renderAccentButton(var1, var3 + 20.0F + var22, var19, var22, var21, "Rename", this.id_7547.id_0255(var24 ? 1.0F : 0.0F), var2);
            this.renderAccentButton(var1, var3 + 10.0F, var20, var22, var21, "Load", this.id_7548.id_0255(var25 ? 1.0F : 0.0F), var2);
            float var27 = this.id_6011.id_0255(var26 ? 1.0F : 0.0F);
            Cls_349 var28;
            Cls_349 var29;
            if (var7) {
                Cls_349 var30 = new Cls_349(40.0F, 24.0F, 27.0F, 255.0F);
                var28 = var30.id_0248(id_7494, var27);
                var29 = var26 ? id_5039 : id_7494;
            } else {
                Cls_349 var32 = new Cls_349(254.0F, 226.0F, 226.0F, 255.0F);
                Cls_349 var31 = new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
                var28 = var32.id_0248(var31, var27);
                var29 = var26 ? id_5039 : new Cls_349(220.0F, 38.0F, 38.0F, 255.0F);
            }

            var1.drawRoundedRect(var3 + 20.0F + var22, var20, var22, var21, Cls_691.all(3.0F), var28.id_0251(var2));
            if (!var7) {
                Cls_349 var33 = new Cls_349(252.0F, 165.0F, 165.0F, 255.0F).id_0248(new Cls_349(220.0F, 38.0F, 38.0F, 255.0F), var27);
                var1.drawRoundedBorder(var3 + 20.0F + var22, var20, var22, var21, 0.18F, Cls_691.all(3.0F), var33.id_0251(var2));
            }

            var1.drawTexture(id_7501, var3 + 28.0F + var22, var20 + 2.0F, 9.0F, 9.0F, var29.id_0251(var2));
            var1.drawCenteredText(Cls_295.id_2372.id_1295(6.2F), "Delete", var3 + 20.0F + var22 + var22 / 2.0F + 4.0F, var20 + 4.0F, var29.id_0251(var2));
            if (var14 || var23 || var24 || var25 || var26 || Cls_066.id_1361(var3 + 50.0F, var4 + 30.0F, var5 - 62.0F, 76.0, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var1.popMatrix();
        }
    }

    private static Cls_740 deobf_lambda_renderSidebar_9(String var0) {
        return new Cls_740(220L, 0.0F, Cls_546.Cls_367);
    }

    private File getProfileStateFile() {
        return new File(Cls_586.id_2782, "modern_profile.json");
    }

    private float getOrCreateBoolAnim(Cls_214 var1) {
        Cls_740 var2 = this.id_7573.computeIfAbsent(var1, varK -> Cls_445.deobf_lambda_getOrCreateBoolAnim_14(var1, varK));
        var2.id_0240(var1.id_0179());
        return var2.id_0228();
    }

    private float getProfileTextWidth(float var1, float var2) {
        return Math.max(0.0F, this.getProfileBrushX(var1, var2) - this.getProfileNameX(var1) - 6.0F);
    }

    private void renameSelectedConfig() {
        if (this.id_7530 != null) {
            String var1 = this.id_7519.id_0259().trim().replace("\"", "");
            if (!var1.isEmpty() && !var1.equalsIgnoreCase(this.id_7530.id_1233())) {
                Cls_060 var2 = Moondlc.getInstance().getConfigManager().id_1404(var1, true);
                if (var2 == null) {
                    File var3 = new File(this.id_7530.id_1238().getParentFile(), var1 + ".moon");
                    if (this.id_7530.id_1238().renameTo(var3)) {
                        Moondlc.getInstance().getConfigManager().id_1393();
                        this.id_7530 = Moondlc.getInstance().getConfigManager().id_1404(var1, true);
                        if (this.id_7530 != null) {
                            this.setFieldText(this.id_7519, this.id_7530.id_1233());
                        }
                    }
                }
            }
        }
    }

    public void openFlyingSettingsTab(Cls_160 var1, float var2, float var3) {
        if (var1.id_3003()) {
            for (Cls_529 var5 : this.id_7585) {
                if (var5.id_0609() == var1 && var5.id_7606()) {
                    var5.id_7614();
                    return;
                }
            }

            for (Cls_529 var17 : this.id_7585) {
                var17.id_7614();
            }

            this.id_7585.removeIf(Cls_445::deobf_lambda_openFlyingSettingsTab_4);
            float var16 = id_1358.id_7596();
            float var18 = id_1358.id_7597();
            float var6 = 185.0F;
            float var7 = 10.0F;
            float var8 = 8.0F;
            float var9 = 600.0F + var7 + var6 + var8;
            if (this.id_7509.id_1363() + var9 > var16) {
                float var10 = Math.max(var8, var16 - var9);
                this.id_7509.id_7599(var10);
            }

            float var19 = Math.min(this.id_7509.id_1363() + 600.0F + var7, var16 - var6 - var8);
            float var11 = this.id_7509.AutoWebModule();
            float var12 = Math.min(250.0F, 200.0F);
            float var13 = var11;
            if (var13 + var12 > var18 - var8) {
                var13 = Math.max(var8, var18 - var12 - var8);
            }

            Cls_529 var14 = new Cls_529(var1, this, var19, var13);
            this.id_7585.add(var14);
        }
    }

    private static Cls_740 deobf_lambda_renderSidebar_10(String var0) {
        return new Cls_740(220L, 0.0F, Cls_546.Cls_367);
    }

    public void openFloatingSettings(Cls_160 var1, float var2, float var3) {
        this.id_4930.removeIf(varW -> Cls_445.deobf_lambda_openFloatingSettings_3(var1, varW));
        this.id_4930.add(new Cls_180(var1, var2, var3));
    }

    private void renderProfileAvatar(Cls_128 var1, float var2, float var3, float var4, float var5) {
        class_2960 var6 = this.id_7564 != null ? this.id_7564 : Cls_530.id_1678();
        var1.drawRoundedTexture(var6, var2, var3, var4, var4, Cls_691.all(var4 / 2.0F), id_5039.id_0251(var5));
    }

    private static boolean deobf_lambda_renderModuleGrid_12(Cls_160 var0, Cls_180 var1) {
        return var1.id_3560() == var0;
    }

    private void renderFullSettingsPanel(Cls_128 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        this.id_7570.id_0255(1.0F);
        float var8 = Math.min(1.0F, this.id_7570.id_0228()) * var7;
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var8);
        boolean var9 = Cls_305.id_3012().id_3013();
        Cls_349 var10 = (var9 ? id_5039 : id_2407).id_0251(var8);
        Cls_349 var11 = Cls_305.id_3012().id_3014(var4).id_0251(var8);
        boolean var12 = Cls_066.id_1361(var4, var5, 52.0, 16.0, var1);
        if (var12) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var13 = (var12 ? (var9 ? id_5039 : id_2407) : id_7488).id_0251(var8);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), "← Back", var4, var5 + 1.0F, var13);
        IModule var14 = this.id_7508.id_3015();
        var1.drawText(Cls_295.id_1147.id_1295(16.0F), var14.getName(), var4, var5 + 22.0F, var10);
        var1.drawText(Cls_295.id_1294.id_1295(7.5F), var14.id_0624(), var4, var5 + 40.0F, id_7488.id_0251(var8));
        boolean var15 = var14.id_0007();
        Cls_740 var16 = this.id_7572.computeIfAbsent("mod_toggle_" + var14.getName(), varK -> Cls_445.deobf_lambda_renderFullSettingsPanel_13(var15, varK));
        var16.id_0255(var15 ? 1.0F : 0.0F);
        float var17 = var16.id_0228();
        float var18 = 24.0F;
        float var19 = 14.0F;
        float var20 = var2 + 600.0F - 14.0F - 34.0F;
        float var21 = var5 + 22.0F;
        Cls_349 var22 = (var9 ? new Cls_349(45.0F, 45.0F, 50.0F, 255.0F) : new Cls_349(209.0F, 213.0F, 219.0F, 255.0F)).id_0251(var8);
        Cls_349 var23 = var22.id_0248(var11, var17);
        var1.drawRoundedRect(var20, var21, var18, var19, Cls_691.all(7.0F), var23);
        float var24 = 10.0F;
        float var25 = var20 + 2.0F + 10.0F * var17;
        Cls_349 var26 = (var9 ? (var17 > 0.5F ? id_5039 : new Cls_349(18.0F, 18.0F, 20.0F, 255.0F)) : id_5039).id_0251(var8);
        var1.drawRoundedRect(var25, var21 + 2.0F, var24, var24, Cls_691.all(5.0F), var26);
        if (Cls_066.id_1361(var20, var21, var18, var19, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        float var27 = var5 + 56.0F;
        Cls_349 var28 = (var9 ? new Cls_349(36.0F, 36.0F, 40.0F, 150.0F) : id_7489).id_0251(var8);
        var1.drawRect(var4, var27, var6, 0.5F, var28);
        float var29 = var27 + 4.0F;
        float var30 = 390.0F - (var29 - var3) - 14.0F + 6.0F;
        float var31 = (float)(-this.id_7514.id_1682());
        Cls_074.id_0244(var1.method_51448(), var4, var29, var6, var30);
        float var32 = var29 + var31;
        float var33 = 0.0F;
        ArrayList<Cls_575> var34 = new ArrayList<>();

        for (Cls_113 var36 : var14.id_1382()) {
            if (var36.id_1936()) {
                if (var36 instanceof Cls_575 var37) {
                    var34.add(var37);
                }

                float var40 = this.renderSettingRow(var1, var36, var4, var32, var6, var29, var29 + var30, var8, var9, var11, var10);
                var32 += var40 + 4.0F;
                var33 += var40 + 4.0F;
            }
        }

        this.id_7514.id_5929(-Math.max(0.0F, var33 - var30 + 8.0F));
        Cls_074.id_0258();

        for (Cls_575 var39 : var34) {
            this.renderDropdownOverlay(var1, var39, var11, var10, var8, var9);
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private boolean deobf_lambda_renderModuleGrid_11(Cls_539 var1) {
        return var1.id_7615() == this.id_7506;
    }

    private static Cls_740 deobf_lambda_renderColorRow_19(Cls_208 var0) {
        return new Cls_740(220L, 0.0F, Cls_546.Cls_367);
    }

    private float getSidebarTextAlpha(float var1) {
        return Math.max(0.0F, Math.min(1.0F, (var1 - 35.0F) / 115.0F));
    }

    private void renderThemesContent(Cls_128 var1, float var2, float var3, float var4, float var5, float var6) {
        Cls_305 var7 = Cls_305.id_3012();
        boolean var8 = var7.id_3013();
        boolean var9 = var7.id_5675();
        Cls_349 var10 = (var8 ? new Cls_349(250.0F, 250.0F, 250.0F, 255.0F) : id_2407).id_0251(var6);
        Cls_349 var11 = var10;
        Cls_349 var12 = (var8 ? new Cls_349(140.0F, 144.0F, 154.0F, 255.0F) : id_7488).id_0251(var6);
        Cls_349 var13 = (var8 ? new Cls_349(20.0F, 20.0F, 23.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F)).id_0251(var6);
        Cls_349 var14 = (var8 ? new Cls_349(11.5F, 11.5F, 13.0F, 255.0F) : id_5039).id_0251(var6);
        Cls_349 var15 = var7.id_3014(var2).id_0251(var6);
        Cls_349 var16 = (var8 ? new Cls_349(18.0F, 18.0F, 21.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F)).id_0251(var6);
        Cls_349 var17 = (var8 ? new Cls_349(16.0F, 16.0F, 18.5F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F)).id_0251(var6);
        Cls_349 var18 = (var8 ? new Cls_349(140.0F, 140.0F, 150.0F, 255.0F) : new Cls_349(140.0F, 140.0F, 148.0F, 255.0F)).id_0251(var6);
        float var19 = 8.0F;
        float var20 = Math.round((var4 - var19 * 2.0F) * 0.31F);
        float var21 = Math.round((var4 - var19 * 2.0F) * 0.38F);
        float var22 = var4 - var19 * 2.0F - var20 - var21;
        float var23 = var2;
        float var24 = var2 + var20 + var19;
        float var25 = var24 + var21 + var19;
        float var26 = var3;
        float var27 = 84.0F;
        var1.drawRoundedRect(var23, var26, var20, var27, Cls_691.all(6.0F), var14);
        var1.drawRoundedBorder(var23, var26, var20, var27, 0.18F, Cls_691.all(6.0F), var13);
        var1.drawTexture(Cls_284, var23 + 10.0F, var26 + 8.0F, 10.0F, 10.0F, var18);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), "Main color", var23 + 24.0F, var26 + 9.5F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Choose the main gui theme.", var23 + 10.0F, var26 + 21.0F, var12);
        float var28 = (var20 - 26.0F) / 2.0F;
        float var29 = 36.0F;
        float var30 = var23 + 10.0F;
        float var31 = var26 + 33.0F;
        float var32 = var30 + var28 + 6.0F;
        boolean var33 = !var8;
        boolean var34 = var8;
        Cls_740 var35 = this.getThemeAnim("light_hov");
        Cls_740 var36 = this.getThemeAnim("dark_hov");
        var35.id_0240(Cls_066.id_1361(var30, var31, var28, var29, var1));
        var36.id_0240(Cls_066.id_1361(var32, var31, var28, var29, var1));
        float var37 = var35.id_0228();
        float var38 = var36.id_0228();
        if (var37 > 0.01F || var38 > 0.01F) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var39 = var33 ? var15 : var13.id_0248(var15, var37 * 0.5F);
        var1.drawRoundedRect(var30, var31, var28, var29, Cls_691.all(6.0F), id_5039.id_0251(var6));
        var1.drawRoundedBorder(var30, var31, var28, var29, 0.18F, Cls_691.all(6.0F), var39);
        var1.drawRect(var30 + 5.0F, var31 + 4.0F, 8.0F, 28.0F, new Cls_349(244.0F, 244.0F, 245.0F, 255.0F).id_0251(var6));
        var1.drawRoundedRect(var30 + 16.0F, var31 + 7.0F, var28 - 22.0F, 3.5F, Cls_691.all(1.75F), new Cls_349(228.0F, 228.0F, 231.0F, 255.0F).id_0251(var6));
        var1.drawRoundedRect(var30 + 16.0F, var31 + 14.0F, var28 - 22.0F, 3.5F, Cls_691.all(1.75F), new Cls_349(228.0F, 228.0F, 231.0F, 255.0F).id_0251(var6));
        var1.drawRoundedRect(var30 + 16.0F, var31 + 21.0F, (var28 - 22.0F) * 0.6F, 3.5F, Cls_691.all(1.75F), new Cls_349(228.0F, 228.0F, 231.0F, 255.0F).id_0251(var6));
        var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), "Light", var30 + var28 / 2.0F, var31 + var29 + 3.0F, var33 ? var11 : var12);
        Cls_349 var40 = var34 ? var15 : var13.id_0248(var15, var38 * 0.5F);
        var1.drawRoundedRect(
            var32, var31, var28, var29, Cls_691.all(6.0F), (var8 ? new Cls_349(11.5F, 11.5F, 13.0F, 255.0F) : new Cls_349(18.0F, 18.0F, 20.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedBorder(var32, var31, var28, var29, 0.18F, Cls_691.all(6.0F), var40);
        var1.drawRect(var32 + 5.0F, var31 + 4.0F, 8.0F, 28.0F, new Cls_349(18.0F, 18.0F, 21.0F, 255.0F).id_0251(var6));
        var1.drawRoundedRect(var32 + 16.0F, var31 + 7.0F, var28 - 22.0F, 3.5F, Cls_691.all(1.75F), new Cls_349(30.0F, 30.0F, 34.0F, 255.0F).id_0251(var6));
        var1.drawRoundedRect(var32 + 16.0F, var31 + 14.0F, var28 - 22.0F, 3.5F, Cls_691.all(1.75F), new Cls_349(30.0F, 30.0F, 34.0F, 255.0F).id_0251(var6));
        var1.drawRoundedRect(var32 + 16.0F, var31 + 21.0F, (var28 - 22.0F) * 0.6F, 3.5F, Cls_691.all(1.75F), new Cls_349(30.0F, 30.0F, 34.0F, 255.0F).id_0251(var6));
        var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), "Dark", var32 + var28 / 2.0F, var31 + var29 + 3.0F, var34 ? var11 : var12);
        float var41 = var3;
        Cls_740 var42 = this.getThemeAnim("grad_expand");
        var42.id_0255(var9 ? 1.0F : 0.0F);
        float var43 = var42.id_0228();
        float var44 = 92.0F + var43 * 28.0F;
        var1.drawRoundedRect(var24, var41, var21, var44, Cls_691.all(6.0F), var14);
        var1.drawRoundedBorder(var24, var41, var21, var44, 0.18F, Cls_691.all(6.0F), var13);
        Cls_349 var45 = (var8 ? id_5039 : id_2407).id_0251(var6);
        var1.drawTexture(id_6440, var24 + 10.0F, var41 + 8.0F, 10.0F, 10.0F, var45);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), "Accent color", var24 + 24.0F, var41 + 9.5F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Accent color of the gui.", var24 + 10.0F, var41 + 21.0F, var12);
        float var46 = var24 + 10.0F;
        float var47 = var41 + 34.0F;
        Cls_349[] var48 = Cls_305.id_5666;
        float var49 = (var21 - 20.0F - 12.0F * var48.length) / Math.max(1, var48.length - 1);

        for (int var50 = 0; var50 < var48.length; var50++) {
            Cls_349 var51 = var48[var50];
            float var52 = var46 + var50 * (12.0F + var49);
            boolean var53 = Cls_066.id_1361(var52 - 1.0F, var47 - 1.0F, 14.0, 14.0, var1);
            Cls_740 var54 = this.getThemeAnim("sw_" + var50);
            var54.id_0240(var53);
            float var55 = var54.id_0228();
            if (var53) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            float var56 = 12.0F + var55 * 2.0F;
            float var57 = (var56 - 12.0F) / 2.0F;
            var1.drawRoundedRect(var52 - var57, var47 - var57, var56, var56, Cls_691.all(var56 / 2.0F), var51.id_0251(var6));
            boolean var58 = var7.Cls_757().id_6171(var51);
            if (var58) {
                float var59 = 3.0F;
                float var60 = var56 + var59 * 2.0F;
                var1.drawRoundedBorder(var52 - var57 - var59, var47 - var57 - var59, var60, var60, 0.18F, Cls_691.all(var60 / 2.0F), var51.id_0251(var6));
            }
        }

        float var120 = var24 + 10.0F;
        float var121 = var41 + 52.0F;
        float var122 = (var21 - 26.0F) / 2.0F;
        var1.drawText(Cls_295.id_1294.id_1295(6.0F), "Primary", var120, var121, var12);
        var1.drawText(Cls_295.id_1294.id_1295(6.0F), "Secondary", var120 + var122 + 6.0F, var121, var12);
        boolean var123 = Cls_066.id_1361(var120, var121 + 8.0F, var122, 15.0, var1);
        boolean var124 = Cls_066.id_1361(var120 + var122 + 6.0F, var121 + 8.0F, var122, 15.0, var1);
        if (var123 || var124) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        var1.drawRoundedRect(var120, var121 + 8.0F, var122, 15.0F, Cls_691.all(7.5F), var17);
        if (!var8) {
            var1.drawRoundedBorder(var120, var121 + 8.0F, var122, 15.0F, 0.18F, Cls_691.all(7.5F), var13);
        }

        var1.drawRoundedRect(var120 + 4.0F, var121 + 11.5F, 8.0F, 8.0F, Cls_691.all(4.0F), var7.Cls_757().id_0251(var6));
        var1.drawText(Cls_295.id_2372.id_1295(6.5F), var7.Cls_757().id_2385().substring(1, 7).toUpperCase(), var120 + 16.0F, var121 + 12.0F, var11);
        var1.drawRoundedRect(var120 + var122 + 6.0F, var121 + 8.0F, var122, 15.0F, Cls_691.all(7.5F), var17);
        if (!var8) {
            var1.drawRoundedBorder(var120 + var122 + 6.0F, var121 + 8.0F, var122, 15.0F, 0.18F, Cls_691.all(7.5F), var13);
        }

        var1.drawRoundedRect(var120 + var122 + 10.0F, var121 + 11.5F, 8.0F, 8.0F, Cls_691.all(4.0F), var7.id_4525().id_0251(var6));
        var1.drawText(Cls_295.id_2372.id_1295(6.5F), var7.id_4525().id_2385().substring(1, 7).toUpperCase(), var120 + var122 + 22.0F, var121 + 12.0F, var11);
        float var125 = var24 + var21 - 28.0F;
        float var126 = var121 + 27.0F;
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Animation gradient", var120, var121 + 28.0F, var12);
        Cls_740 var127 = this.getThemeAnim("grad_switch");
        var127.id_0240(var9);
        float var128 = var127.id_0228();
        boolean var129 = Cls_066.id_1361(var125, var126, 20.0, 11.0, var1);
        if (var129) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var130 = (var8 ? new Cls_349(18.0F, 18.0F, 21.0F, 255.0F) : var13).id_0248(var7.id_3014(var125), var128).id_0251(var6);
        var1.drawRoundedRect(var125, var126, 20.0F, 11.0F, Cls_691.all(5.5F), var130);
        float var61 = var125 + 1.0F + var128 * 9.0F;
        var1.drawRoundedRect(var61, var126 + 1.0F, 9.0F, 9.0F, Cls_691.all(4.5F), id_5039.id_0251(var6));
        if (var43 > 0.01F) {
            float var62 = var24 + 10.0F;
            float var63 = var41 + 92.0F + (var44 - 92.0F) - 18.0F;
            float var64 = var21 - 20.0F;
            float var65 = var6 * var43;
            var1.drawRoundedRect(var62, var63, var64, 8.0F, Cls_691.all(4.0F), var16.id_0251(var43));
            var1.drawRoundedRect(var62 + 1.0F, var63 + 1.0F, 6.0F, 6.0F, Cls_691.left(3.0F, 3.0F), var7.id_3014(var62).id_0251(var65));
            var1.drawRoundedRect(var62 + var64 - 7.0F, var63 + 1.0F, 6.0F, 6.0F, Cls_691.right(3.0F, 3.0F), var7.id_3014(var62 + var64).id_0251(var65));

            for (int var66 = 4; var66 < (int)(var64 - 8.0F); var66++) {
                var1.drawRect(var62 + 1.0F + var66, var63 + 1.0F, 1.0F, 6.0F, var7.id_3014(var62 + var66).id_0251(var65));
            }
        }

        float var131 = var3;
        float var132 = 72.0F;
        var1.drawRoundedRect(var25, var131, var22, var132, Cls_691.all(6.0F), var14);
        var1.drawRoundedBorder(var25, var131, var22, var132, 0.18F, Cls_691.all(6.0F), var13);
        var1.drawTexture(Cls_284, var25 + 10.0F, var131 + 8.0F, 10.0F, 10.0F, var18);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), "Animation", var25 + 24.0F, var131 + 9.5F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Gui open/close animations.", var25 + 10.0F, var131 + 21.0F, var12);
        float var133 = var131 + 32.0F;
        float var134 = 18.0F;
        float var135 = (var22 - 23.0F) / 2.0F;
        String[] var67 = new String[]{"Fade", "Tilt"};
        Cls_703[] var68 = Cls_703.values();

        for (int var69 = 0; var69 < var67.length; var69++) {
            float var70 = var25 + 10.0F + var69 * (var135 + 3.0F);
            boolean var71 = var7.id_3555() == var68[var69];
            boolean var72 = Cls_066.id_1361(var70, var133, var135, var134, var1);
            Cls_740 var73 = this.getThemeAnim("anim_btn_" + var69);
            var73.id_0240(var71 || var72);
            float var74 = var73.id_0228();
            if (var72) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            Cls_349 var75 = var8 ? new Cls_349(16.0F, 16.0F, 18.5F, 255.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 255.0F);
            Cls_349 var76 = var75.id_0248(var7.id_3014(var70), var71 ? 1.0F : var74 * 0.4F).id_0251(var6);
            var1.drawRoundedRect(var70, var133, var135, var134, Cls_691.all(5.0F), var76);
            if (!var8 && !var71) {
                var1.drawRoundedBorder(var70, var133, var135, var134, 0.18F, Cls_691.all(5.0F), var13);
            }

            Cls_349 var77 = (var71 ? id_5039 : var11.id_0251(0.7F + var74 * 0.3F)).id_0251(var6);
            var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), var67[var69], var70 + var135 / 2.0F, var133 + 4.5F, var77);
        }

        float var136 = var7.id_3553();
        float var137 = (var136 - 100.0F) / 900.0F;
        float var138 = var25 + 10.0F;
        float var139 = var131 + 54.0F;
        float var140 = var139 + 4.0F;
        float var141 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Speed", 7.0F);
        String var142 = (int)var136 + "ms";
        float var143 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var142, 6.5F);
        float var144 = var25 + var22 - 10.0F - var143;
        var1.drawText(Cls_295.id_2372.id_1295(7.0F), "Speed", var138, var140 - 3.2F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), var142, var144, var140 - 2.8F, var12);
        float var78 = var138 + var141 + 6.0F;
        float var79 = var144 - 6.0F;
        float var80 = Math.max(10.0F, var79 - var78);
        var1.drawRoundedRect(var78, var140 - 1.5F, var80, 3.0F, Cls_691.all(1.5F), var16);
        float var81 = Math.max(0.0F, var80 * var137);
        if (var81 > 0.0F) {
            Cls_691 var82 = var81 >= var80 - 2.0F ? Cls_691.all(1.5F) : Cls_691.left(1.5F, 1.5F);
            var1.drawRoundedRect(var78, var140 - 1.5F, var81, 3.0F, var82, var15);
        }

        float var145 = var78 + var80 * var137;
        var1.drawRoundedRect(var145 - 3.5F, var140 - 3.5F, 7.0F, 7.0F, Cls_691.all(3.5F), id_5039.id_0251(var6));
        var1.drawRoundedRect(var145 - 2.5F, var140 - 2.5F, 5.0F, 5.0F, Cls_691.all(2.5F), var15);
        boolean var83 = this.id_5672 || Cls_066.id_1361(var78 - 2.0F, var140 - 6.0F, var80 + 4.0F, 12.0, var1);
        if (var83) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        float var84 = var23;
        float var85 = var26 + var27 + 8.0F;
        float var86 = 50.0F;
        var1.drawRoundedRect(var84, var85, var20, var86, Cls_691.all(6.0F), var14);
        var1.drawRoundedBorder(var84, var85, var20, var86, 0.18F, Cls_691.all(6.0F), var13);
        var1.drawTexture(Cls_284, var84 + 10.0F, var85 + 8.0F, 10.0F, 10.0F, var18);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), "Sidebar speed", var84 + 24.0F, var85 + 9.5F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), "How fast side bar expands.", var84 + 10.0F, var85 + 21.0F, var12);
        float var87 = var7.id_5672();
        float var88 = (var87 - 10.0F) / 290.0F;
        float var89 = var84 + 10.0F;
        float var90 = var85 + 34.0F;
        float var91 = var90 + 4.0F;
        float var92 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Speed", 7.0F);
        String var93 = (int)var87 + "ms";
        float var94 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var93, 6.5F);
        float var95 = var84 + var20 - 10.0F - var94;
        var1.drawText(Cls_295.id_2372.id_1295(7.0F), "Speed", var89, var91 - 3.2F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), var93, var95, var91 - 2.8F, var12);
        float var96 = var89 + var92 + 6.0F;
        float var97 = var95 - 6.0F;
        float var98 = Math.max(10.0F, var97 - var96);
        var1.drawRoundedRect(var96, var91 - 1.5F, var98, 3.0F, Cls_691.all(1.5F), var16);
        float var99 = Math.max(0.0F, var98 * var88);
        if (var99 > 0.0F) {
            Cls_691 var100 = var99 >= var98 - 2.0F ? Cls_691.all(1.5F) : Cls_691.left(1.5F, 1.5F);
            var1.drawRoundedRect(var96, var91 - 1.5F, var99, 3.0F, var100, var15);
        }

        float var146 = var96 + var98 * var88;
        var1.drawRoundedRect(var146 - 3.5F, var91 - 3.5F, 7.0F, 7.0F, Cls_691.all(3.5F), id_5039.id_0251(var6));
        var1.drawRoundedRect(var146 - 2.5F, var91 - 2.5F, 5.0F, 5.0F, Cls_691.all(2.5F), var15);
        boolean var101 = this.id_7584 || Cls_066.id_1361(var96 - 2.0F, var91 - 6.0F, var98 + 4.0F, 12.0, var1);
        if (var101) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        float var102 = var25;
        float var103 = var131 + var132 + 8.0F;
        float var104 = 50.0F;
        var1.drawRoundedRect(var102, var103, var22, var104, Cls_691.all(6.0F), var14);
        var1.drawRoundedBorder(var102, var103, var22, var104, 0.18F, Cls_691.all(6.0F), var13);
        var1.drawTexture(Cls_284, var102 + 10.0F, var103 + 8.0F, 10.0F, 10.0F, var18);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), "Transparent", var102 + 24.0F, var103 + 9.5F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), "Make ur gui transparent.", var102 + 10.0F, var103 + 21.0F, var12);
        float var105 = var7.id_5673();
        float var106 = var105 / 100.0F;
        float var107 = var102 + 10.0F;
        float var108 = var103 + 34.0F;
        float var109 = var108 + 4.0F;
        float var110 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Opacity", 7.0F);
        String var111 = (int)var105 + "%";
        float var112 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var111, 6.5F);
        float var113 = var102 + var22 - 10.0F - var112;
        var1.drawText(Cls_295.id_2372.id_1295(7.0F), "Opacity", var107, var109 - 3.2F, var11);
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), var111, var113, var109 - 2.8F, var12);
        float var114 = var107 + var110 + 6.0F;
        float var115 = var113 - 6.0F;
        float var116 = Math.max(10.0F, var115 - var114);
        var1.drawRoundedRect(var114, var109 - 1.5F, var116, 3.0F, Cls_691.all(1.5F), var16);
        float var117 = Math.max(0.0F, var116 * var106);
        if (var117 > 0.0F) {
            Cls_691 var118 = var117 >= var116 - 2.0F ? Cls_691.all(1.5F) : Cls_691.left(1.5F, 1.5F);
            var1.drawRoundedRect(var114, var109 - 1.5F, var117, 3.0F, var118, var15);
        }

        float var147 = var114 + var116 * var106;
        var1.drawRoundedRect(var147 - 3.5F, var109 - 3.5F, 7.0F, 7.0F, Cls_691.all(3.5F), id_5039.id_0251(var6));
        var1.drawRoundedRect(var147 - 2.5F, var109 - 2.5F, 5.0F, 5.0F, Cls_691.all(2.5F), var15);
        boolean var119 = this.Cls_090 || Cls_066.id_1361(var114 - 2.0F, var109 - 6.0F, var116 + 4.0F, 12.0, var1);
        if (var119) {
            Cls_636.id_0015(Cls_224.id_1101);
        }
    }

    private void renderDropdownOverlay(Cls_128 var1, Cls_575 var2, Cls_349 var3, Cls_349 var4, float var5, boolean var6) {
        Boolean var7 = (Boolean)this.id_3022.get(var2);
        boolean var8 = var7 != null && var7;
        Cls_740 var9 = this.id_7577.computeIfAbsent(var2, Cls_445::deobf_lambda_renderDropdownOverlay_18);
        var9.id_0255(var8 ? 1.0F : 0.0F);
        float var10 = var9.id_0228();
        if (!(var10 < 0.01F)) {
            Float var11 = (Float)this.id_7578.get(var2);
            Float var12 = (Float)this.id_6036.get(var2);
            Float var13 = (Float)this.id_7579.get(var2);
            if (var11 != null && var12 != null && var13 != null) {
                float var14 = 15.0F;
                float var15 = var2.id_1202().size() * var14 + 4.0F;
                float var16 = var15 * var10;
                float var17 = var12 + 16.0F + 2.0F;
                Cls_349 var18 = var6 ? new Cls_349(24.0F, 24.0F, 28.0F, 255.0F) : id_5039;
                Cls_349 var19 = var6 ? new Cls_349(45.0F, 45.0F, 50.0F, 255.0F) : new Cls_349(220.0F, 220.0F, 225.0F, 255.0F);
                var1.drawShadow(var11 - 2.0F, var17 - 2.0F, var13 + 4.0F, var16 + 4.0F, 10.0F, Cls_691.all(4.0F), Cls_312.Cls_099.id_0251(0.2F * var5 * var10));
                var1.drawRoundedRect(var11, var17, var13, var16, Cls_691.all(4.0F), var18.id_0251(var5 * var10));
                var1.drawRoundedBorder(var11, var17, var13, var16, 0.18F, Cls_691.all(4.0F), var19.id_0251(var5 * var10));
                Cls_074.id_0244(var1.method_51448(), var11, var17, var13, var16);
                float var20 = var17 + 2.0F;

                for (Cls_743 var22 : var2.id_1202()) {
                    boolean var23 = Cls_066.id_1361(var11.floatValue(), var20, var13.floatValue(), var14, var1);
                    if (var23) {
                        var1.drawRoundedRect(var11 + 2.0F, var20, var13 - 4.0F, var14, Cls_691.all(2.5F), var3.id_0251(0.2F * var5 * var10));
                        Cls_636.id_0015(Cls_224.id_1101);
                    }

                    boolean var24 = var22.id_0328();
                    Cls_349 var25 = var24 ? var3 : var4;
                    var1.drawText(
                        Cls_295.id_1294.id_1295(7.5F), this.formatSettingName(var22.getName()), var11 + 6.0F, var20 + (var14 - 7.5F) / 2.0F + 0.5F, var25.id_0251(var5 * var10)
                    );
                    if (var24) {
                        var1.drawTexture(MotionBlurModule, var11 + var13 - 12.0F, var20 + 4.0F, 7.0F, 7.0F, var3.id_0251(var5 * var10));
                    }

                    var20 += var14;
                }

                Cls_074.id_0258();
            }
        }
    }

    private static Cls_740 deobf_lambda_renderRangeRow_16(float var0, Cls_528 var1) {
        return new Cls_740(120L, var0, Cls_546.Cls_367);
    }

    private void updateCroppedAvatar() {
        if (this.id_7565 != null) {
            BufferedImage var1 = new BufferedImage(128, 128, 2);
            Graphics2D var2 = var1.createGraphics();
            var2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            float var3 = Math.max(128.0F / this.id_7565.getWidth(), 128.0F / this.id_7565.getHeight());
            float var4 = var3 * this.id_7566;
            int var5 = Math.round(this.id_7565.getWidth() * var4);
            int var6 = Math.round(this.id_7565.getHeight() * var4);
            int var7 = Math.round((128 - var5) / 2.0F + this.id_7567);
            int var8 = Math.round((128 - var6) / 2.0F + this.id_7568);
            var2.drawImage(this.id_7565, var7, var8, var5, var6, null);
            var2.dispose();
            this.id_5353 = var1;
            this.registerCroppedAvatarTexture();
        }
    }

    @Override
    public void finishCloseAnimation() {
        if (!this.id_2828) {
            this.id_2828 = true;

            try {
                ((ModernClickGUIModule)Moondlc.getInstance().getModuleManager().id_0006(ModernClickGUIModule.class)).id_2790();
            } catch (Exception var4) {
            }

            try {
                ((ClickGUIModule)Moondlc.getInstance().getModuleManager().id_0006(ClickGUIModule.class)).id_2790();
            } catch (Exception var3) {
            }

            try {
                ((MenuModule)Moondlc.getInstance().getModuleManager().id_0006(MenuModule.class)).id_2790();
            } catch (Exception var2) {
            }

            Moondlc.getInstance().getFileManager().id_2358("client");
            if (Moondlc.getInstance().getConfigManager().id_1402() != null) {
                Moondlc.getInstance().getConfigManager().id_1402().id_1239();
            }

            if (Cls_008.id_0194 != null) {
                Cls_008.id_0194.id_0236(false);
            }

            mc.method_1507((class_437)null);
        }
    }

    private class_2960 getConfigServerIcon(Cls_060 var1) {
        String var2 = var1.id_1233();
        if (this.id_7504.containsKey(var2)) {
            return (class_2960)this.id_7504.get(var2);
        }

        Cls_803 var3 = Moondlc.getInstance().getConfigManager().id_1412(var2);
        if (!var3.singleplayer() && var3.serverIconBase64() != null && !var3.serverIconBase64().isBlank()) {
            try {
                byte[] var4 = Base64.getDecoder().decode(var3.serverIconBase64());
                BufferedImage var5 = ImageIO.read(new ByteArrayInputStream(var4));
                if (var5 != null) {
                    class_2960 var6 = Moondlc.id("config_server_icon_" + Math.abs(var2.hashCode()));
                    mc.method_1531().method_4616(var6, new class_1043(Cls_120.id_1230(var5, true)));
                    this.id_7504.put(var2, var6);
                    return var6;
                }
            } catch (Exception var7) {
            }

            this.id_7504.put(var2, Cls_624);
            return Cls_624;
        } else {
            this.id_7504.put(var2, Cls_624);
            return Cls_624;
        }
    }

    public static String getAccountUidFormatted() {
        long var0 = Cls_834.id_4767().id_7616();
        if (var0 <= 0L) {
            return "#001";
        } else if (var0 < 10L) {
            return String.format("#%03d", var0);
        } else {
            return var0 < 100L ? String.format("#%03d", var0) : "#" + var0;
        }
    }

    private void renderProfileSettings(Cls_128 var1, float var2, float var3) {
        this.id_7540.id_0254(!this.id_7556 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_7540.id_0252((long)Cls_305.id_3012().id_3553());
        this.id_7540.id_0255(this.id_7556 ? 0.0F : 1.0F);
        float var4 = this.id_7540.id_0228();
        float var5 = class_3532.method_15363(var4, 0.0F, 1.0F);
        if (var5 <= 0.01F && this.id_7556) {
            this.id_4525 = false;
            this.id_7556 = false;
            this.blurProfileFields();
            this.saveProfileState();
        } else {
            boolean var6 = Cls_305.id_3012().id_3013();
            Cls_349 var7 = Cls_305.id_3012().id_3014(var2);
            Cls_349 var8 = var6 ? new Cls_349(13.0F, 13.0F, 14.5F, 255.0F) : id_5039;
            Cls_349 var9 = var6 ? id_5039 : id_2407;
            Cls_349 var10 = var6 ? new Cls_349(22.0F, 22.0F, 25.0F, 255.0F) : new Cls_349(240.0F, 240.0F, 243.0F, 255.0F);
            float var11 = 145.0F;
            float var12 = 44.0F;
            float var13 = var2 + 38.0F;
            float var14 = var3 + 390.0F - 52.0F;
            float var15 = 0.5F + Math.max(0.0F, var4) * 0.5F;
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var13 + var11 / 2.0F, var14 + var12 / 2.0F, var15);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var5);
            var1.drawShadow(var13, var14 + 2.0F, var11, var12, 8.0F, Cls_691.all(5.0F), Cls_312.Cls_099.id_0251(0.25F * var5));
            var1.drawRoundedRect(var13, var14, var11, var12, Cls_691.all(5.0F), var8.id_0251(var5));
            var1.drawText(Cls_295.id_2372.id_1295(7.2F), "Avatar Path", var13 + 8.5F, var14 + 7.5F, var9.id_0251(var5));
            float var16 = 5.5F;
            float var17 = var13 + var11 - 9.5F;
            float var18 = var14 + 4.5F;
            boolean var19 = Cls_066.id_1361(var17 - 1.5, var18 - 1.5, var16 + 3.0, var16 + 3.0, var1);
            Cls_349 var20 = var19 ? new Cls_349(248.0F, 113.0F, 113.0F, 255.0F) : new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
            var1.drawRoundedRect(var17, var18, var16, var16, Cls_691.all(var16 / 2.0F), var20.id_0251(var5));
            var1.drawCenteredText(Cls_295.id_1147.id_1295(4.5F), "×", var17 + var16 / 2.0F, var18 + 0.3F, id_5039.id_0251(var5));
            if (var19) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            float var21 = var11 - 17.0F;
            float var22 = 15.0F;
            float var23 = var14 + 19.5F;
            var1.drawRoundedRect(var13 + 8.5F, var23, var21, var22, Cls_691.all(3.0F), var10.id_0251(var5));
            if (this.id_7552.id_0266()) {
                var1.drawRoundedBorder(var13 + 8.5F, var23, var21, var22, 0.18F, Cls_691.all(3.0F), var7.id_0251(var5));
            }

            this.id_7552.id_7613(var13 + 8.5F, var23, var21, var22);
            this.id_7552.Cls_144(var9);
            this.id_7552.id_4707(var1);
            var1.popMatrix();
        }
    }

    private void renderSaveConfigModal(Cls_128 var1) {
        this.id_7538.id_0254(!this.id_7532 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_7538.id_0252((long)Cls_305.id_3012().id_3553());
        this.id_7538.id_0255(this.id_7532 ? 0.0F : 1.0F);
        float var2 = this.id_7538.id_0228();
        float var3 = class_3532.method_15363(var2, 0.0F, 1.0F);
        if (var3 <= 0.01F && this.id_7532) {
            this.id_4438 = false;
            this.id_7532 = false;
        } else {
            if (this.id_7549 && this.id_7505 == Cls_050.id_1075) {
                this.id_7550 = var1.getMouseX() - this.id_3483;
                this.ClickGUIModule = var1.getMouseY() - this.id_5360;
            }

            float var4 = 145.0F;
            float var5 = 82.0F;
            float var6 = this.id_7550;
            float var7 = this.ClickGUIModule;
            float var8 = 0.5F + Math.max(0.0F, var2) * 0.5F;
            boolean var9 = Cls_305.id_3012().id_3013();
            Cls_349 var10 = Cls_305.id_3012().id_3014(var6);
            Cls_349 var11 = var9 ? new Cls_349(13.0F, 13.0F, 14.5F, 255.0F) : id_5039;
            Cls_349 var12 = var9 ? id_5039 : id_2407;
            Cls_349 var13 = var9 ? new Cls_349(22.0F, 22.0F, 25.0F, 255.0F) : new Cls_349(240.0F, 240.0F, 243.0F, 255.0F);
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var6 + var4 / 2.0F, var7 + var5 / 2.0F, var8);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var3);
            var1.drawShadow(var6, var7 + 2.0F, var4, var5, 8.0F, Cls_691.all(5.0F), Cls_312.Cls_099.id_0251(0.25F * var3));
            var1.drawRoundedRect(var6, var7, var4, var5, Cls_691.all(5.0F), var11.id_0251(var3));
            var1.drawText(Cls_295.id_2372.id_1295(7.2F), "Create config", var6 + 8.5F, var7 + 8.0F, var12.id_0251(var3));
            float var14 = 5.5F;
            float var15 = var6 + var4 - 9.5F;
            float var16 = var7 + 4.5F;
            boolean var17 = Cls_066.id_1361(var15 - 1.5, var16 - 1.5, var14 + 3.0, var14 + 3.0, var1);
            Cls_349 var18 = var17 ? new Cls_349(248.0F, 113.0F, 113.0F, 255.0F) : new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
            var1.drawRoundedRect(var15, var16, var14, var14, Cls_691.all(var14 / 2.0F), var18.id_0251(var3));
            var1.drawCenteredText(Cls_295.id_1147.id_1295(4.5F), "×", var15 + var14 / 2.0F, var16 + 0.3F, id_5039.id_0251(var3));
            if (var17) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            float var19 = var4 - 17.0F;
            float var20 = 14.0F;
            float var21 = var7 + 19.5F;
            var1.drawRoundedRect(var6 + 8.5F, var21, var19, var20, Cls_691.all(3.0F), var13.id_0251(var3));
            if (this.id_4880.id_0266()) {
                var1.drawRoundedBorder(var6 + 8.5F, var21, var19, var20, 0.18F, Cls_691.all(3.0F), var10.id_0251(var3));
            }

            this.id_4880.id_7613(var6 + 8.5F, var21, var19, var20);
            this.id_4880.Cls_144(var12);
            this.id_4880.id_4707(var1);
            float var22 = var7 + 36.5F;
            var1.drawRoundedRect(var6 + 8.5F, var22, var19, var20, Cls_691.all(3.0F), var13.id_0251(var3));
            if (this.id_4396.id_0266()) {
                var1.drawRoundedBorder(var6 + 8.5F, var22, var19, var20, 0.18F, Cls_691.all(3.0F), var10.id_0251(var3));
            }

            this.id_4396.id_7613(var6 + 8.5F, var22, var19, var20);
            this.id_4396.Cls_144(var12);
            this.id_4396.id_4707(var1);
            float var23 = var19;
            float var24 = 14.0F;
            float var25 = var6 + 8.5F;
            float var26 = var7 + 54.5F;
            boolean var27 = Cls_066.id_1361(var25, var26, var23, var24, var1);
            if (var27) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            Cls_349 var28 = var10.id_0251(var27 ? 1.0F : 0.88F);
            var1.drawRoundedRect(var25, var26, var23, var24, Cls_691.all(3.0F), var28.id_0251(var3));
            var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), "Create", var25 + var23 / 2.0F, var26 + 3.0F, id_5039.id_0251(var3));
            var1.popMatrix();
        }
    }

    private String getFriendDisplayName(String var1, int var2) {
        this.ensureFriendMetaLoaded();
        String var3 = (String)id_7593.get(var1);
        return var3 != null && !var3.trim().isEmpty() ? var3 : "Friend " + (var2 + 1);
    }

    private void ensureFriendMetaLoaded() {
        if (!id_7595) {
            id_7595 = true;

            try {
                File var1 = new File(Cls_586.id_2782, "friend_meta.json");
                if (!var1.exists()) {
                    return;
                }

                try (FileReader var2 = new FileReader(var1)) {
                    JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();
                    if (var3.has("aliases")) {
                        JsonObject var4 = var3.getAsJsonObject("aliases");

                        for (String var6 : var4.keySet()) {
                            id_7593.put(var6, var4.get(var6).getAsString());
                        }
                    }

                    if (var3.has("trusted")) {
                        for (JsonElement var11 : var3.getAsJsonArray("trusted")) {
                            id_7594.add(var11.getAsString());
                        }
                    }
                }
            } catch (Exception var9) {
            }
        }
    }

    private class_2960 getSteveHeadTexture() {
        if (id_2811 != null) {
            return id_2811;
        }

        try {
            byte var1 = 8;
            BufferedImage var2 = new BufferedImage(var1, var1, 2);
            int[] var3 = new int[]{
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -13953010,
                -13953010,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -1,
                -14141308,
                -4818094,
                -4818094,
                -4818094,
                -4818094,
                -14141308,
                -1,
                -4818094,
                -4818094,
                -4818094,
                -7121353,
                -7121353,
                -4818094,
                -4818094,
                -4818094,
                -13953010,
                -13953010,
                -9881049,
                -9881049,
                -9881049,
                -9881049,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010,
                -13953010
            };
            var2.setRGB(0, 0, var1, var1, var3, 0, var1);
            id_2811 = Moondlc.id("friend_steve_default");
            mc.method_1531().method_4616(id_2811, new class_1043(Cls_120.id_1230(var2, true)));
            return id_2811;
        } catch (Exception var4) {
            return Moondlc.id("textures/mainmenu/steve.png");
        }
    }

    private void renderAddFriendModal(Cls_128 var1) {
        this.id_7539.id_0254(!this.id_7533 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_7539.id_0255(this.id_7533 ? 0.0F : 1.0F);
        float var2 = this.id_7539.id_0228();
        float var3 = class_3532.method_15363(var2, 0.0F, 1.0F);
        if (var3 <= 0.01F && this.id_7533) {
            this.id_7528 = false;
        } else {
            if (this.id_7525 && this.id_7505 == Cls_050.id_1076) {
                this.id_7524 = var1.getMouseX() - this.id_7526;
                this.id_1980 = var1.getMouseY() - this.id_7527;
            }

            float var4 = 130.0F;
            float var5 = 36.0F;
            float var6 = this.id_7524;
            float var7 = this.id_1980;
            float var8 = 0.5F + Math.max(0.0F, var2) * 0.5F;
            boolean var9 = Cls_305.id_3012().id_3013();
            Cls_349 var10 = Cls_305.id_3012().id_3014(var6);
            Cls_349 var11 = var9 ? new Cls_349(20.0F, 20.0F, 23.0F, 255.0F) : id_5039;
            Cls_349 var12 = var9 ? new Cls_349(36.0F, 36.0F, 42.0F, 255.0F) : new Cls_349(222.0F, 222.0F, 226.0F, 255.0F);
            Cls_349 var13 = var9 ? id_5039 : new Cls_349(32.0F, 32.0F, 36.0F, 255.0F);
            Cls_349 var14 = var9 ? new Cls_349(30.0F, 30.0F, 35.0F, 255.0F) : new Cls_349(232.0F, 232.0F, 234.0F, 255.0F);
            Cls_349 var15 = this.id_7522.id_0266() ? var10 : (var9 ? new Cls_349(45.0F, 45.0F, 52.0F, 255.0F) : new Cls_349(210.0F, 210.0F, 214.0F, 255.0F));
            Cls_349 var16 = var9 ? new Cls_349(150.0F, 150.0F, 160.0F, 255.0F) : new Cls_349(156.0F, 163.0F, 175.0F, 255.0F);
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var6 + var4 / 2.0F, var7 + var5 / 2.0F, var8);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var3);
            var1.drawShadow(var6, var7, var4, var5, 14.0F, Cls_691.all(6.0F), Cls_312.Cls_099.id_0251(0.2F * var3));
            if (!var9) {
                var1.drawRoundedRect(var6, var7, var4, var5, Cls_691.all(6.0F), var12.id_0251(var3));
                var1.drawRoundedRect(var6 + 0.8F, var7 + 0.8F, var4 - 1.6F, var5 - 1.6F, Cls_691.all(5.2F), var11.id_0251(var3));
            } else {
                var1.drawRoundedRect(var6, var7, var4, var5, Cls_691.all(6.0F), var11.id_0251(var3));
            }

            float var17 = var6 + 4.0F;
            float var18 = var7 + 4.0F;
            float var19 = var4 - 21.0F;
            float var20 = 13.5F;
            var1.drawRoundedRect(var17, var18, var19, var20, Cls_691.all(3.0F), var15.id_0251(var3));
            var1.drawRoundedRect(var17 + 0.8F, var18 + 0.8F, var19 - 1.6F, var20 - 1.6F, Cls_691.all(2.5F), var14.id_0251(var3));
            this.id_7522.id_1005(var17 + 2.0F);
            this.id_7522.id_7610(var18 + 0.5F);
            this.id_7522.id_7611(var19 - 4.0F);
            this.id_7522.id_7612(var20 - 1.0F);
            this.id_7522.Cls_144(var13);
            this.id_7522.id_4707(var1);
            float var21 = var6 + var4 - 13.0F;
            float var22 = var7 + 3.5F;
            float var23 = 9.0F;
            boolean var24 = Cls_066.id_1361(var21 - 2.0F, var22 - 2.0F, var23 + 4.0F, var23 + 4.0F, var1);
            Cls_349 var25 = var24 ? new Cls_349(248.0F, 80.0F, 80.0F, 255.0F) : new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
            var1.drawRoundedRect(var21, var22, var23, var23, Cls_691.all(var23 / 2.0F), var25.id_0251(var3));
            var1.drawTexture(id_3671, var21 + 1.8F, var22 + 1.8F, var23 - 3.6F, var23 - 3.6F, id_5039.id_0251(var3));
            if (var24) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            float var26 = var6 + 6.0F;
            float var27 = var7 + 23.0F;
            var1.drawText(Cls_295.id_1147.id_1295(6.8F), "Trusted", var26, var27, var16.id_0251(var3));
            float var28 = var6 + var4 - 15.0F;
            float var29 = var7 + 21.0F;
            float var30 = 10.5F;
            boolean var31 = Cls_066.id_1361(var28 - 2.0F, var29 - 2.0F, var30 + 4.0F, var30 + 4.0F, var1);
            Cls_349 var32 = this.id_2925
                ? (var9 ? new Cls_349(18.0F, 18.0F, 22.0F, 255.0F) : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F))
                : (var9 ? new Cls_349(26.0F, 26.0F, 30.0F, 255.0F) : new Cls_349(232.0F, 232.0F, 234.0F, 255.0F));
            Cls_349 var33 = this.id_2925
                ? (var9 ? new Cls_349(55.0F, 55.0F, 65.0F, 255.0F) : new Cls_349(24.0F, 24.0F, 27.0F, 255.0F))
                : (var9 ? new Cls_349(45.0F, 45.0F, 52.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 204.0F, 255.0F));
            var1.drawRoundedRect(var28, var29, var30, var30, Cls_691.all(2.5F), var33.id_0251(var3));
            var1.drawRoundedRect(var28 + 0.8F, var29 + 0.8F, var30 - 1.6F, var30 - 1.6F, Cls_691.all(2.0F), var32.id_0251(var3));
            if (this.id_2925) {
                var1.drawTexture(MotionBlurModule, var28 + 1.2F, var29 + 1.2F, var30 - 2.4F, var30 - 2.4F, id_5039.id_0251(var3));
            }

            if (var31) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            var1.popMatrix();
        }
    }

    public float getDockedSplitProgress() {
        return this.id_7588.id_0228();
    }

    private float renderEmbeddedColorPicker(Cls_128 var1, Cls_208 var2, float var3, float var4, float var5, Cls_349 var6, boolean var7, float var8) {
        float var9 = var2.id_4151() ? 120.0F : 106.0F;
        Cls_349 var10 = (var7 ? new Cls_349(24.0F, 24.0F, 28.0F, 255.0F) : new Cls_349(242.0F, 242.0F, 246.0F, 255.0F)).id_0251(var8);
        Cls_349 var11 = (var7 ? new Cls_349(42.0F, 42.0F, 46.0F, 255.0F) : new Cls_349(225.0F, 225.0F, 230.0F, 255.0F)).id_0251(var8);
        var1.drawRoundedRect(var3, var4, var5, var9, Cls_691.all(6.0F), var10);
        var1.drawRoundedBorder(var3, var4, var5, var9, 0.18F, Cls_691.all(6.0F), var11);
        var1.drawRoundedRect(var3 + 8.0F, var4 + 7.0F, 12.0F, 12.0F, Cls_691.all(3.0F), var2.id_0337().id_0251(var8));
        String var12 = String.format("#%02X%02X%02X", (int)var2.id_0337().id_0349(), (int)var2.id_0337().id_0325(), (int)var2.id_0337().id_0352());
        float var13 = Cls_295.Cls_821.id_1295(7.0F).id_0234(var12) + 8.0F;
        float var14 = var3 + var5 - 8.0F - var13;
        Cls_349 var15 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 255.0F) : id_5039).id_0251(var8);
        var1.drawRoundedRect(var14, var4 + 6.0F, var13, 14.0F, Cls_691.all(3.0F), var15);
        Cls_349 var16 = (var7 ? id_5039 : id_2407).id_0251(var8);
        var1.drawText(Cls_295.Cls_821.id_1295(7.0F), var12, var14 + 4.0F, var4 + 8.5F, var16);
        var1.drawText(Cls_295.id_2372.id_1295(8.0F), this.formatSettingName(var2.getName()), var3 + 24.0F, var4 + 8.0F, var16);
        float var17 = var3 + 8.0F;
        float var18 = var4 + 24.0F;
        float var19 = var5 - 16.0F;
        float var20 = 56.0F;
        Cls_349 var21 = Cls_349.id_0686(this.id_7554[0], 1.0F, 1.0F).id_0251(var8);
        Cls_349 var22 = Cls_312.id_1988.id_0251(var8);
        Cls_349 var23 = Cls_312.Cls_099.id_0251(var8);
        Cls_097.id_1975(var1.method_51448(), var17, var18, var19, var20, Cls_691.all(4.0F), var22, var23, var23, var21);
        float var24 = var17 + var19 * this.id_7554[1];
        float var25 = var18 + var20 * (1.0F - this.id_7554[2]);
        var1.drawRoundedRect(var24 - 4.5F, var25 - 4.5F, 9.0F, 9.0F, Cls_691.all(4.5F), var6);
        var1.drawRoundedRect(var24 - 2.5F, var25 - 2.5F, 5.0F, 5.0F, Cls_691.all(2.5F), Cls_312.id_1988.id_0251(var8));
        float var26 = var17;
        float var27 = var18 + var20 + 5.0F;
        float var28 = var19;
        float var29 = 8.0F;
        byte var30 = 48;

        for (int var31 = 0; var31 < var30; var31++) {
            float var32 = (float)var31 / (var30 - 1);
            Cls_349 var33 = Cls_349.id_0686(var32, 1.0F, 1.0F).id_0251(var8);
            var1.drawRect(var26 + var31 * (var28 / var30), var27, var28 / var30 + 0.45F, var29, var33);
        }

        float var37 = class_3532.method_15363(var26 + var28 * this.id_7554[0], var26 + 2.0F, var26 + var28 - 2.0F);
        var1.drawRoundedRect(var37 - 3.0F, var27 - 1.5F, 6.0F, var29 + 3.0F, Cls_691.all(3.0F), Cls_312.id_1988.id_0251(var8));
        if (var2.id_4151()) {
            float var38 = var27 + var29 + 4.0F;
            float var39 = 8.0F;
            Cls_349 var34 = new Cls_349(var2.id_0337().id_0349(), var2.id_0337().id_0325(), var2.id_0337().id_0352(), 255.0F).id_0251(var8);
            var1.drawRoundedRect(var26, var38, var28, var39, Cls_691.all(3.0F), var34);
            float var35 = var2.id_0337().id_0326() / 255.0F;
            float var36 = class_3532.method_15363(var26 + var28 * var35, var26 + 2.0F, var26 + var28 - 2.0F);
            var1.drawRoundedRect(var36 - 3.0F, var38 - 1.5F, 6.0F, var39 + 3.0F, Cls_691.all(3.0F), Cls_312.id_1988.id_0251(var8));
        }

        return var9;
    }

    private File getProfileAvatarFile() {
        return new File(Cls_586.id_2782, "modern_profile_avatar.png");
    }

    public Cls_740 getCurrentCategoryAnim() {
        return this.id_0919;
    }

    private static boolean deobf_lambda_onMouseClicked_28(String var0, Cls_060 var1) {
        return var1.id_1233().toLowerCase().contains(var0) || var1.id_1231().toLowerCase().contains(var0);
    }

    private static boolean deobf_lambda_keyPressed_31(String var0) {
        return !var0.isEmpty();
    }

    private static boolean deobf_lambda_onMouseClicked_27(String var0) {
        return !var0.isEmpty();
    }

    private static boolean deobf_lambda_onMouseClicked_26(String var0) {
        return !var0.isEmpty();
    }

    private boolean deobf_lambda_onMouseClicked_30(Cls_539 var1) {
        return var1.id_7615() == this.id_7506;
    }

    private boolean deobf_lambda_onMouseClicked_29(String var1, List var2, String var3) {
        return var3.toLowerCase().contains(var1) || this.getFriendDisplayName(var3, var2.indexOf(var3)).toLowerCase().contains(var1);
    }

    private String formatSettingName(String var1) {
        if (var1 != null && !var1.isEmpty()) {
            String var2 = Cls_681.id_1398(var1);
            if (var2.equals(var1) && (var1.startsWith("setting.") || var1.startsWith("module.") || var1.startsWith("settings.") || var1.startsWith("modules."))
                )
             {
                var2 = var2.substring(var2.lastIndexOf(46) + 1);
            }

            if (!var2.matches(".*\\d+.*") || !var2.contains(".") && !var2.contains("+")) {
                var2 = var2.replaceAll("([a-z])([A-Z])", "$1 $2");
                if (!var2.isEmpty() && Character.isLowerCase(var2.charAt(0))) {
                    var2 = Character.toUpperCase(var2.charAt(0)) + var2.substring(1);
                }

                return var2;
            } else {
                return var2;
            }
        } else {
            return "";
        }
    }

    private float getRowHeight(Cls_113 var1) {
        if (var1 instanceof Cls_366 || var1 instanceof Cls_528) {
            return 34.0F;
        } else if (var1 instanceof Cls_214) {
            return 26.0F;
        } else if (var1 instanceof Cls_208 var13) {
            Cls_740 var14 = (Cls_740)this.id_7582.get(var13);
            float var15 = var14 != null ? var14.id_0228() : (this.id_7553 == var13 ? 1.0F : 0.0F);
            float var16 = var13.id_4151() ? 152.0F : 138.0F;
            return 26.0F + (var16 - 26.0F) * var15;
        } else {
            if (var1 instanceof Cls_095 || var1 instanceof Cls_682) {
                return 26.0F;
            }

            if (var1 instanceof Cls_742) {
                return 28.0F;
            }

            if (var1 instanceof Cls_575) {
                return 26.0F;
            }

            if (var1 instanceof Cls_019 var2) {
                float var3 = 600.0F - this.id_7571.id_0228() - 32.0F;
                float var4 = 10.0F;
                float var5 = 18.0F;
                float var6 = 16.0F;
                float var7 = var3 - 10.0F;
                float var8 = var5;

                for (Cls_658 var10 : var2.id_0533()) {
                    String var11 = this.formatSettingName(var10.getName());
                    float var12 = Cls_295.id_2372.id_1295(7.5F).id_0234(var11) + 14.0F;
                    if (var4 + var12 > var7) {
                        var4 = 10.0F;
                        var5 += var6 + 4.0F;
                    }

                    var4 += var12 + 5.0F;
                    var8 = Math.max(var8, var5);
                }

                return var8 + var6 + 4.0F;
            } else {
                return 24.0F;
            }
        }
    }

    private float renderSettingRow(
        Cls_128 var1, Cls_113 var2, float var3, float var4, float var5, float var6, float var7, float var8, boolean var9, Cls_349 var10, Cls_349 var11
    ) {
        if (var4 + 34.0F < var6 || var4 > var7) {
            return this.getRowHeight(var2);
        } else if (var2 instanceof Cls_214 var21) {
            return this.renderBooleanRow(var1, var21, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_366 var20) {
            return this.renderSliderRow(var1, var20, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_528 var19) {
            return this.renderRangeRow(var1, var19, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_575 var18) {
            return this.renderModeRow(var1, var18, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_019 var17) {
            return this.renderSelectRow(var1, var17, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_682 var16) {
            return this.renderStringRow(var1, var16, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_742 var15) {
            return this.renderButtonRow(var1, var15, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_350 var14) {
            return this.renderBlockListRow(var1, var14, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_208 var13) {
            return this.renderColorRow(var1, var13, var3, var4, var5, var8, var9, var10, var11);
        } else if (var2 instanceof Cls_095 var12) {
            return this.renderBindRow(var1, var12, var3, var4, var5, var8, var9, var10, var11);
        } else {
            return var2 instanceof id_7617
                ? this.renderGenericRow(var1, var2, var3, var4, var5, var8, var9, var11)
                : this.renderGenericRow(var1, var2, var3, var4, var5, var8, var9, var11);
        }
    }

    private float renderSliderRow(Cls_128 var1, Cls_366 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 34.0F;
        Cls_349 var11 = (var7 ? new Cls_349(36.0F, 36.0F, 40.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F)).id_0251(var6);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + 4.0F, var9);
        float var12 = var2.id_0175();
        float var13 = (var12 - var2.id_2624()) / (var2.id_2625() - var2.id_2624());
        float var14 = this.getOrCreateSliderAnim(var2, var13);
        float var15 = var3 + 10.0F;
        float var16 = var4 + 22.0F;
        float var17 = var5 - 20.0F;
        var1.drawRoundedRect(var15, var16, var17, 4.0F, Cls_691.all(2.0F), var11);
        if (!var7) {
            var1.drawRoundedBorder(var15, var16, var17, 4.0F, 0.18F, Cls_691.all(2.0F), id_7489.id_0251(var6));
        }

        float var18 = Math.max(0.0F, var17 * var14);
        if (var18 > 0.0F) {
            Cls_691 var19 = var18 >= var17 - 2.0F ? Cls_691.all(2.0F) : Cls_691.left(2.0F, 2.0F);
            var1.drawRoundedRect(var15, var16, var18, 4.0F, var19, var8);
        }

        float var23 = 8.0F;
        float var20 = var15 + var17 * var14 - var23 / 2.0F;
        float var21 = var16 + 2.0F - var23 / 2.0F;
        var1.drawShadow(var20, var21, var23, var23, 4.0F, Cls_691.all(var23 / 2.0F), Cls_312.Cls_099.id_0251(0.22F * var6));
        var1.drawRoundedRect(var20, var21, var23, var23, Cls_691.all(var23 / 2.0F), Cls_312.id_1988.id_0251(var6));
        var1.drawRoundedBorder(
            var20,
            var21,
            var23,
            var23,
            0.4F,
            Cls_691.all(var23 / 2.0F),
            (var7 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedRect(var20 + 2.0F, var21 + 2.0F, var23 - 4.0F, var23 - 4.0F, Cls_691.all((var23 - 4.0F) / 2.0F), var8);
        String var22 = String.format(Locale.US, "%.1f%s", var12, var2.id_2948());
        var1.drawRightText(Cls_295.id_1294.id_1295(7.0F), var22, var3 + var5 - 10.0F, var4 + 4.0F, id_7488.id_0251(var6));
        if (Cls_066.id_1361(var15, var16 - 5.0, var17, 14.0, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        return var10;
    }

    private float renderModeRow(Cls_128 var1, Cls_575 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 26.0F;
        boolean var11 = Cls_066.id_1361(var3, var4, var5, var10, var1);
        if (var11) {
            Cls_349 var12 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 160.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 180.0F)).id_0251(var6);
            var1.drawRoundedRect(var3, var4, var5, var10, Cls_691.all(5.0F), var12);
        }

        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + (var10 - 8.5F) / 2.0F + 0.5F, var9);
        float var20 = 110.0F;
        float var13 = 16.0F;
        float var14 = var3 + var5 - var20 - 10.0F;
        float var15 = var4 + (var10 - var13) / 2.0F;
        this.id_7578.put(var2, var14);
        this.id_6036.put(var2, var15);
        this.id_7579.put(var2, var20);
        Cls_349 var16 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 255.0F) : new Cls_349(238.0F, 238.0F, 242.0F, 255.0F)).id_0251(var6);
        var1.drawRoundedRect(var14, var15, var20, var13, Cls_691.all(4.0F), var16);
        if (!var7) {
            var1.drawRoundedBorder(var14, var15, var20, var13, 0.18F, Cls_691.all(4.0F), id_7489.id_0251(var6));
        }

        String var17 = var2.id_0343() != null ? this.formatSettingName(var2.id_0343().getName()) : "None";
        var1.drawText(Cls_295.id_1294.id_1295(7.5F), var17, var14 + 6.0F, var15 + (var13 - 7.5F) / 2.0F + 0.5F, var9);
        boolean var18 = this.id_3022.getOrDefault(var2, false);
        String var19 = var18 ? "▲" : "▼";
        var1.drawText(Cls_295.id_1294.id_1295(6.5F), var19, var14 + var20 - 12.0F, var15 + 4.5F, id_7488.id_0251(var6));
        if (Cls_066.id_1361(var14, var15, var20, var13, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        return var10;
    }

    private void renderAvatarEditor(Cls_128 var1) {
        this.id_7541.id_0255(this.id_7557 ? 0.0F : 1.0F);
        float var2 = this.id_7541.id_0228();
        if (var2 <= 0.01F && this.id_7557) {
            this.Cls_621 = false;
            this.id_7557 = false;
            this.saveProfileState();
        } else {
            boolean var3 = Cls_305.id_3012().id_3013();
            Cls_349 var4 = var3 ? new Cls_349(24.0F, 24.0F, 27.0F, 255.0F) : id_5039;
            Cls_349 var5 = var3 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7489;
            Cls_349 var6 = var3 ? id_5039 : id_2407;
            Cls_349 var7 = var3 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7490;
            Cls_349 var8 = var3 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : id_7489;
            float var9 = 260.0F;
            float var10 = 220.0F;
            float var11 = id_1358.id_7596() / 2.0F - var9 / 2.0F;
            float var12 = id_1358.id_7597() / 2.0F - var10 / 2.0F;
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var11 + var9 / 2.0F, var12 + var10 / 2.0F, 0.9F + 0.1F * var2);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var2);
            var1.drawShadow(var11, var12 + 8.0F * (1.0F - var2), var9, var10, 26.0F, Cls_691.all(8.0F), Cls_312.Cls_099.id_0251(0.26F * var2));
            var1.drawRoundedRect(var11, var12, var9, var10, Cls_691.all(8.0F), var5.id_0251(var2));
            var1.drawRoundedRect(var11 + 1.0F, var12 + 1.0F, var9 - 2.0F, var10 - 2.0F, Cls_691.all(7.0F), var4.id_0251(var2));
            var1.drawText(Cls_295.id_2372.id_1295(9.0F), "Edit profile picture", var11 + 14.0F, var12 + 12.0F, var6.id_0251(var2));
            float var13 = var11 + var9 / 2.0F - 48.0F;
            float var14 = var12 + 42.0F;
            var1.drawRoundedRect(var13 - 4.0F, var14 - 4.0F, 104.0F, 104.0F, Cls_691.all(52.0F), (var3 ? new Cls_349(39.0F, 39.0F, 42.0F, 255.0F) : id_7490).id_0251(var2));
            if (this.id_7564 != null) {
                var1.drawRoundedTexture(this.id_7564, var13, var14, 96.0F, 96.0F, Cls_691.all(48.0F), id_5039.id_0251(var2));
            }

            var1.drawCenteredText(Cls_295.id_1294.id_1295(6.5F), "Drag image. Scroll to resize.", var11 + var9 / 2.0F, var12 + 150.0F, id_7488.id_0251(var2));
            boolean var15 = Cls_066.id_1361(var11 + 42.0F, var12 + 178.0F, 52.0, 20.0, var1);
            boolean var16 = Cls_066.id_1361(var11 + var9 - 94.0F, var12 + 178.0F, 52.0, 20.0, var1);
            float var17 = this.id_7543.id_0255(var15 ? 1.0F : 0.0F);
            float var18 = this.id_7544.id_0255(var16 ? 1.0F : 0.0F);
            var1.drawRoundedRect(var11 + 42.0F, var12 + 178.0F - var17, 52.0F, 20.0F, Cls_691.all(4.0F), var7.id_0248(var8, var17).id_0251(var2));
            var1.drawCenteredText(Cls_295.id_2372.id_1295(7.0F), "Reset", var11 + 68.0F, var12 + 184.0F - var17, var6.id_0251(var2));
            this.renderAccentButton(var1, var11 + var9 - 94.0F, var12 + 178.0F, 52.0F, 20.0F, "Done", var18, var2);
            if (var15 || var16 || Cls_066.id_1361(var13, var14, 96.0, 96.0, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var1.popMatrix();
        }
    }

    private void focusProfileField(Cls_008 var1) {
        this.id_7551.id_0236(var1 == this.id_7551);
        this.id_7552.id_0236(var1 == this.id_7552);
        this.id_7517.id_0236(false);
        this.id_4880.id_0236(false);
        this.id_7522.id_0236(false);
        this.id_0406.id_0236(false);
        Cls_008.id_0194 = var1;
    }

    private void blurProfileFields() {
        this.id_7551.id_0236(false);
        this.id_7552.id_0236(false);
    }

    private void deobf_lambda_render_5(Cls_128 var1, float var2, float var3, float var4, float var5, float var6) {
        this.renderEmpty(var1, var2, var3, var4, var5, id_2086, "Cosmetics are coming next update.", "Check back in the next update", var6);
    }

    private void renderSectionView(Cls_128 var1, float var2, float var3, float var4, float var5, float var6, float var7, Cls_554 var8) {
        boolean var9 = Cls_305.id_3012().id_3013();
        Cls_349 var10 = (var9 ? id_5039 : id_2407).id_0251(var7);
        float var11 = var5 - 1.0F;
        String var12 = this.id_7505 == Cls_050.id_1075 ? "Configs" : (this.id_7505 == Cls_050.id_1077 ? "Themes" : (this.id_7505 == Cls_050.Cls_143 ? "Cosmetics" : "Friends"));
        var1.drawText(Cls_295.id_1147.id_1295(13.0F), var12, var4, var11 + 3.0F, var10);
        float var13 = Cls_295.id_1147.id_1295(13.0F).id_0250().id_4633(var12, 13.0F);
        if (this.id_7505 == Cls_050.id_1075) {
            float var14 = var4 + var13 + 10.0F;
            float var15 = var11;
            float var16 = 110.0F;
            float var17 = 16.0F;
            Cls_349 var18 = var9 ? new Cls_349(16.0F, 16.0F, 17.0F, 255.0F) : id_5039;
            var1.drawRoundedRect(var14, var15, var16, var17, Cls_691.all(4.0F), var18.id_0251(var7));
            if (!var9) {
                var1.drawRoundedBorder(var14, var15, var16, var17, 0.18F, Cls_691.all(4.0F), id_7489.id_0251(var7));
            }

            if (Cls_066.id_1361(var14, var15, var16, var17, var1)) {
                Cls_636.id_0015(Cls_224.id_0242);
            }

            var1.drawTexture(Moondlc.id("textures/iconpack/search.png"), var14 + 5.0F, var15 + 3.5F, 9.0F, 9.0F, id_7488.id_0251(var7));
            this.id_7517.id_0267(var7);
            this.id_7517.id_7613(var14 + 11.5F, var15, var16 - 13.0F, var17);
            this.id_7517.Cls_144(var9 ? id_5039 : id_2407);
            float var19 = var14 + var16 + 6.0F;
            float var20 = var11;
            float var21 = 16.0F;
            boolean var22 = Cls_066.id_1361(var19, var20, var21, var21, var1);
            if (var22) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            Cls_349 var23 = var9 ? (var22 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(18.0F, 18.0F, 20.0F, 255.0F)) : (var22 ? id_7490 : id_5039);
            var1.drawRoundedRect(var19, var20, var21, var21, Cls_691.all(4.0F), var23.id_0251(var7));
            float var24 = Cls_295.id_5527.id_1295(8.0F).id_0234("\ue247");
            Cls_349 var25 = var22 ? (var9 ? id_5039 : id_2407) : id_7488;
            var1.drawText(Cls_295.id_5527.id_1295(8.0F), "\ue247", var19 + (var21 - var24) / 2.0F, var20 + 5.5F, var25.id_0251(var7));
            float var26 = var19 + var21 + 6.0F;
            float var27 = var11;
            float var28 = 16.0F;
            boolean var29 = Cls_066.id_1361(var26, var27, var28, var28, var1);
            if (var29) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            Cls_349 var30 = var9 ? (var29 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(18.0F, 18.0F, 20.0F, 255.0F)) : (var22 ? id_7490 : id_5039);
            var1.drawRoundedRect(var26, var27, var28, var28, Cls_691.all(4.0F), var30.id_0251(var7));
            float var31 = Cls_295.id_5527.id_1295(8.0F).id_0234("\ue72d");
            Cls_349 var32 = var29 ? (var9 ? id_5039 : id_2407) : id_7488;
            var1.drawText(Cls_295.id_5527.id_1295(8.0F), "\ue72d", var26 + (var28 - var31) / 2.0F, var27 + 5.5F, var32.id_0251(var7));
        } else if (this.id_7505 == Cls_050.id_1076) {
            float var33 = var4 + var13 + 8.0F;
            float var35 = var11;
            float var37 = 16.0F;
            boolean var38 = Cls_066.id_1361(var33, var35, var37, var37, var1);
            if (var38) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            Cls_349 var39 = var9 ? (var38 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : new Cls_349(18.0F, 18.0F, 20.0F, 255.0F)) : (var38 ? id_7490 : id_5039);
            var1.drawRoundedRect(var33, var35, var37, var37, Cls_691.all(4.0F), var39.id_0251(var7));
            float var40 = Cls_295.id_5527.id_1295(8.0F).id_0234("\ue72d");
            Cls_349 var41 = var38 ? (var9 ? id_5039 : id_2407) : id_7488;
            var1.drawText(Cls_295.id_5527.id_1295(8.0F), "\ue72d", var33 + (var37 - var40) / 2.0F, var35 + 5.5F, var41.id_0251(var7));
        }

        float var34 = var5 + 20.0F;
        float var36 = 390.0F - (var34 - var3) - 10.0F;
        var8.render(var1, var4, var34, var6, var36, var7);
    }

    public void mergeSettingsTab(Cls_529 var1) {
        var1.id_7614();
        this.id_7586 = var1.id_0609();
        this.id_7587 = new Cls_529(this.id_7586, this, 0.0F, 0.0F);
        this.id_7587.id_7618(true);
        this.id_7588.id_3293(0.0F);
        this.id_7505 = Cls_050.id_0454;
    }

    public static String getAccountUsername() {
        String var0 = Cls_834.id_4767().id_4768();
        return var0 != null && !var0.isEmpty() && !var0.equalsIgnoreCase("Offline") && !var0.equalsIgnoreCase("Unknown") ? var0 : "CrackedByLunex";
    }

    private void renderSearchBar(Cls_128 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        float var8 = Math.min(120.0F, Math.max(60.0F, var6 - 10.0F));
        float var9 = var4;
        float var10 = var5 - 2.0F;
        boolean var11 = Cls_305.id_3012().id_3013();
        Cls_349 var12 = var11 ? new Cls_349(16.0F, 16.0F, 17.0F, 255.0F) : id_5039;
        Cls_349 var13 = id_7489;
        Cls_349 var14 = var11 ? id_5039 : id_2407;
        var1.drawRoundedRect(var9, var10, var8, 16.0F, Cls_691.all(4.0F), var12.id_0251(var7));
        if (!var11) {
            var1.drawRoundedBorder(var9, var10, var8, 16.0F, 0.18F, Cls_691.all(4.0F), var13.id_0251(var7));
        }

        if (Cls_066.id_1361(var9, var10, var8, 16.0, var1)) {
            Cls_636.id_0015(Cls_224.id_0242);
        }

        var1.drawTexture(Moondlc.id("textures/iconpack/search.png"), var9 + 5.0F, var10 + 3.5F, 9.0F, 9.0F, id_7488.id_0251(var7));
        this.id_7517.id_0267(var7);
        this.id_7517.id_7613(var9 + 11.5F, var10, var8 - 13.0F, 16.0F);
        this.id_7517.Cls_144(var14);
        this.id_7517.id_4707(var1);
    }

    private void renderModuleGrid(Cls_128 var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        Cls_074.id_0244(var1.method_51448(), var2, var3, var4, var5);
        int var8 = var7 ? 1 : 2;
        float var9 = var7 ? var4 : (var4 - 6.0F) / 2.0F;
        float var10 = 0.0F;
        float var11 = var6;
        boolean var12 = !this.id_7517.id_0259().trim().isEmpty();
        List<Cls_160> var13;
        if (var12) {
            var13 = new ArrayList<>();

            for (Cls_539 var15 : this.id_7516) {
                var13.addAll(var15.id_7602());
            }
        } else {
            Cls_539 var20 = this.id_7516.stream().filter(this::deobf_lambda_renderModuleGrid_11).findFirst().orElse(null);
            if (var20 == null) {
                Cls_074.id_0258();
                return;
            }

            var13 = var20.id_7602();
        }

        ArrayList<Cls_160> var21 = new ArrayList<>();

        for (Cls_160 var16 : var13) {
            if (!this.searchHides(var16)) {
                boolean var17 = this.id_4930.stream().anyMatch(varW -> Cls_445.deobf_lambda_renderModuleGrid_12(var16, varW));
                var16.id_3016().id_0240(!var17);
                var16.id_2757().id_0240(!var17);
                float var18 = var2 + var10 * (var9 + 6.0F);
                float var19 = var3 + var11;
                var16.id_7613(var18, var19, var9, 34.0F);
                if (var19 + 34.0F > var3 && var19 < var3 + var5) {
                    var21.add(var16);
                }

                if (++var10 >= var8) {
                    var10 = 0.0F;
                    var11 += 40.0F;
                }
            }
        }

        float var23 = class_3532.method_15363(this.id_0004.id_0228(), 0.0F, 1.0F);

        for (Cls_160 var27 : var21) {
            var27.id_3006(var1, var23);
            if (var27.id_0241(var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }
        }

        for (Cls_160 var28 : var21) {
            var28.id_1467(var1, var23);
            var28.MotionBlurModule(var1, var23);
        }

        Cls_057 var26 = new Cls_057(class_290.field_1575, Cls_295.id_2372);

        for (Cls_160 var32 : var21) {
            var32.id_3005(var1, var23);
        }

        var26.id_0253();

        for (Cls_160 var33 : var21) {
            var33.id_3011(var1, var23);
        }

        float var31 = var11 + (var10 > 0.0F ? 40.0F : 0.0F) - var6;
        this.id_7513.id_5929(-Math.max(0.0F, var31 - var5 + 8.0F));
        Cls_074.id_0258();
    }

    private float renderSelectRow(Cls_128 var1, Cls_019 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + 4.0F, var9);
        float var10 = var3 + 10.0F;
        float var11 = var4 + 18.0F;
        float var12 = 18.0F;
        float var13 = var3 + var5 - 10.0F;
        float var14 = var11;

        for (Cls_658 var16 : var2.id_0533()) {
            if (!var16.id_2857()) {
                String var17 = this.formatSettingName(var16.getName());
                float var18 = Cls_295.id_1294.id_1295(8.0F).id_0234(var17) + 16.0F;
                if (var10 + var18 > var13 && var10 > var3 + 10.0F) {
                    var10 = var3 + 10.0F;
                    var11 += var12 + 4.0F;
                }

                boolean var19 = var16.id_0525();
                boolean var20 = Cls_066.id_1361(var10, var11, var18, var12, var1);
                if (var20) {
                    Cls_636.id_0015(Cls_224.id_1101);
                }

                Cls_349 var21 = (var20
                        ? (var7 ? new Cls_349(82.0F, 82.0F, 86.0F, 255.0F) : new Cls_349(210.0F, 210.0F, 215.0F, 255.0F))
                        : (var7 ? new Cls_349(68.0F, 68.0F, 72.0F, 255.0F) : new Cls_349(225.0F, 225.0F, 230.0F, 255.0F)))
                    .id_0251(var6);
                Cls_349 var22 = var19 ? var8 : var21;
                var1.drawRoundedRect(var10, var11, var18, var12, Cls_691.all(5.0F), var22);
                if (!var7 && !var19) {
                    var1.drawRoundedBorder(var10, var11, var18, var12, 0.18F, Cls_691.all(5.0F), id_7489.id_0251(var6));
                }

                Cls_349 var23 = (var19 ? id_5039 : (var7 ? id_5039 : id_2407)).id_0251(var6);
                var1.drawCenteredText(Cls_295.id_1294.id_1295(8.0F), var17, var10 + var18 / 2.0F, var11 + (var12 - 8.0F) / 2.0F + 0.5F, var23);
                var10 += var18 + 5.0F;
                var14 = Math.max(var14, var11);
            }
        }

        return var14 - var4 + var12 + 4.0F;
    }

    private float renderStringRow(Cls_128 var1, Cls_682 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 26.0F;
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + (var10 - 8.5F) / 2.0F + 0.5F, var9);
        boolean var11 = this.id_7581 == var2;
        String var12 = var2.id_1111() != null ? var2.id_1111() : "";
        if (var11) {
            long var13 = System.currentTimeMillis() / 400L;
            if (var13 % 2L == 0L) {
                var12 = var12 + "|";
            }
        }

        float var18 = 110.0F;
        float var14 = 16.0F;
        float var15 = var3 + var5 - var18 - 10.0F;
        float var16 = var4 + (var10 - var14) / 2.0F;
        Cls_349 var17 = (var11
                ? (var7 ? new Cls_349(40.0F, 40.0F, 45.0F, 255.0F) : new Cls_349(245.0F, 245.0F, 250.0F, 255.0F))
                : (var7 ? new Cls_349(30.0F, 30.0F, 34.0F, 255.0F) : new Cls_349(238.0F, 238.0F, 242.0F, 255.0F)))
            .id_0251(var6);
        var1.drawRoundedRect(var15, var16, var18, var14, Cls_691.all(4.0F), var17);
        if (var11) {
            var1.drawRoundedBorder(var15, var16, var18, var14, 0.18F, Cls_691.all(4.0F), var8);
        } else if (!var7) {
            var1.drawRoundedBorder(var15, var16, var18, var14, 0.18F, Cls_691.all(4.0F), id_7489.id_0251(var6));
        }

        var1.drawText(Cls_295.id_1294.id_1295(7.5F), var12, var15 + 6.0F, var16 + (var14 - 7.5F) / 2.0F + 0.5F, var9);
        if (Cls_066.id_1361(var15, var16, var18, var14, var1)) {
            Cls_636.id_0015(Cls_224.id_0242);
        }

        return var10;
    }

    private static boolean deobf_lambda_render_8(Cls_115 var0) {
        return var0.id_2387().id_0228() == 0.0F && !var0.id_2384();
    }

    private float renderButtonRow(Cls_128 var1, Cls_742 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 28.0F;
        float var11 = var5 - 20.0F;
        float var12 = 20.0F;
        float var13 = var3 + 10.0F;
        float var14 = var4 + 4.0F;
        boolean var15 = Cls_066.id_1361(var13, var14, var11, var12, var1);
        if (var15) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        Cls_349 var16 = (var15 ? var8.id_0251(0.85F) : (var7 ? new Cls_349(36.0F, 36.0F, 40.0F, 255.0F) : new Cls_349(235.0F, 235.0F, 240.0F, 255.0F))).id_0251(var6);
        var1.drawRoundedRect(var13, var14, var11, var12, Cls_691.all(4.0F), var16);
        if (!var7 && !var15) {
            var1.drawRoundedBorder(var13, var14, var11, var12, 0.18F, Cls_691.all(4.0F), id_7489.id_0251(var6));
        }

        var1.drawCenteredText(Cls_295.id_2372.id_1295(8.0F), this.formatSettingName(var2.getName()), var13 + var11 / 2.0F, var14 + 5.5F, var15 ? id_5039.id_0251(var6) : var9);
        return var10;
    }

    private void renderRipEffect(Cls_128 var1, float var2, float var3) {
    }

    private float renderBooleanRow(Cls_128 var1, Cls_214 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 26.0F;
        boolean var11 = Cls_066.id_1361(var3, var4, var5, var10, var1);
        if (var11) {
            Cls_349 var12 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 160.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 180.0F)).id_0251(var6);
            var1.drawRoundedRect(var3, var4, var5, var10, Cls_691.all(5.0F), var12);
            Cls_636.id_0015(Cls_224.id_1101);
        }

        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + (var10 - 8.5F) / 2.0F + 0.5F, var9);
        float var22 = this.getOrCreateBoolAnim(var2);
        float var13 = 24.0F;
        float var14 = 14.0F;
        float var15 = var3 + var5 - var13 - 10.0F;
        float var16 = var4 + (var10 - var14) / 2.0F;
        Cls_349 var17 = (var7 ? new Cls_349(45.0F, 45.0F, 50.0F, 255.0F) : new Cls_349(209.0F, 213.0F, 219.0F, 255.0F)).id_0251(var6);
        Cls_349 var18 = var17.id_0248(var8, var22);
        var1.drawRoundedRect(var15, var16, var13, var14, Cls_691.all(7.0F), var18);
        float var19 = 10.0F;
        float var20 = var15 + 2.0F + 10.0F * var22;
        Cls_349 var21 = (var7 ? (var22 > 0.5F ? id_5039 : new Cls_349(18.0F, 18.0F, 20.0F, 255.0F)) : id_5039).id_0251(var6);
        var1.drawRoundedRect(var20, var16 + 2.0F, var19, var19, Cls_691.all(5.0F), var21);
        return var10;
    }

    private void saveProfileState() {
        try {
            if (!Cls_586.id_2782.exists()) {
                Cls_586.id_2782.mkdirs();
            }

            JsonObject var1 = new JsonObject();
            var1.addProperty("displayName", this.id_7551.id_0259());
            var1.addProperty("avatarPath", this.id_7552.id_0259().trim().replace("\"", ""));
            var1.addProperty("status", this.id_1843.name());
            var1.addProperty("avatarZoom", this.id_7566);
            var1.addProperty("avatarOffsetX", this.id_7567);
            var1.addProperty("avatarOffsetY", this.id_7568);
            FileWriter var2 = new FileWriter(this.getProfileStateFile());

            try {
                var2.write(Cls_586.id_4952.toJson(var1));
            } catch (Throwable var6) {
                try {
                    var2.close();
                } catch (Throwable var5) {
                    var6.addSuppressed(var5);
                }

                throw var6;
            }

            var2.close();
            if (this.id_5353 != null) {
                ImageIO.write(this.id_5353, "png", this.getProfileAvatarFile());
            }
        } catch (IOException var7) {
        }
    }

    private float renderBlockListRow(Cls_128 var1, Cls_350 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 26.0F;
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + (var10 - 8.5F) / 2.0F + 0.5F, var9);
        float var11 = 80.0F;
        float var12 = 16.0F;
        float var13 = var3 + var5 - var11 - 10.0F;
        float var14 = var4 + (var10 - var12) / 2.0F;
        boolean var15 = Cls_066.id_1361(var13, var14, var11, var12, var1);
        if (var15) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        int var16 = var2.id_3488() != null ? var2.id_3488().size() : 0;
        String var17 = var16 + " blocks";
        Cls_349 var18 = (var15 ? var8.id_0251(0.85F) : (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 255.0F) : new Cls_349(238.0F, 238.0F, 242.0F, 255.0F))).id_0251(var6);
        var1.drawRoundedRect(var13, var14, var11, var12, Cls_691.all(4.0F), var18);
        if (!var7 && !var15) {
            var1.drawRoundedBorder(var13, var14, var11, var12, 0.18F, Cls_691.all(4.0F), id_7489.id_0251(var6));
        }

        var1.drawCenteredText(Cls_295.id_1294.id_1295(7.5F), var17, var13 + var11 / 2.0F, var14 + 4.0F, var15 ? id_5039.id_0251(var6) : var9);
        return var10;
    }

    private float renderColorRow(Cls_128 var1, Cls_208 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 26.0F;
        boolean var11 = this.id_7553 == var2;
        Cls_740 var12 = this.id_7582.computeIfAbsent(var2, Cls_445::deobf_lambda_renderColorRow_19);
        var12.id_0255(var11 ? 1.0F : 0.0F);
        float var13 = var12.id_0228();
        boolean var14 = Cls_066.id_1361(var3, var4, var5, var10, var1);
        if (var14) {
            Cls_349 var15 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 160.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 180.0F)).id_0251(var6);
            var1.drawRoundedRect(var3, var4, var5, var10, Cls_691.all(5.0F), var15);
            Cls_636.id_0015(Cls_224.id_1101);
        }

        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + (var10 - 8.5F) / 2.0F + 0.5F, var9);
        Cls_349 var24 = var2.id_0337();
        float var16 = 16.0F;
        float var17 = var3 + var5 - var16 - 10.0F;
        float var18 = var4 + (var10 - var16) / 2.0F;
        String var19 = String.format("#%02X%02X%02X", (int)var24.id_0349(), (int)var24.id_0325(), (int)var24.id_0352());
        float var20 = Cls_295.Cls_821.id_1295(7.5F).id_0234(var19);
        var1.drawText(Cls_295.Cls_821.id_1295(7.5F), var19, var17 - var20 - 8.0F, var4 + (var10 - 7.5F) / 2.0F + 0.5F, id_7488.id_0251(var6));
        var1.drawRoundedRect(var17, var18, var16, var16, Cls_691.all(4.0F), var24.id_0251(var6));
        Cls_349 var21 = (var7 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6);
        var1.drawRoundedBorder(var17, var18, var16, var16, 0.18F, Cls_691.all(4.0F), var21);
        if (var13 > 0.005F) {
            float var22 = var2.id_4151() ? 120.0F : 106.0F;
            float var23 = var22 * var13;
            Cls_074.id_0244(var1.method_51448(), var3 + 10.0F, var4 + var10 + 4.0F, var5 - 20.0F, var23);
            this.renderEmbeddedColorPicker(var1, var2, var3 + 10.0F, var4 + var10 + 4.0F, var5 - 20.0F, var8, var7, var6 * var13);
            Cls_074.id_0258();
            return var10 + 4.0F + var23;
        } else {
            return var10;
        }
    }

    private float renderBindRow(Cls_128 var1, Cls_095 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 26.0F;
        boolean var11 = Cls_066.id_1361(var3, var4, var5, var10, var1);
        if (var11) {
            Cls_349 var12 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 160.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 180.0F)).id_0251(var6);
            var1.drawRoundedRect(var3, var4, var5, var10, Cls_691.all(5.0F), var12);
            Cls_636.id_0015(Cls_224.id_1101);
        }

        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + (var10 - 8.5F) / 2.0F + 0.5F, var9);
        boolean var18 = this.id_7555 == var2;
        String var13 = var18 ? "..." : (var2.id_1934() <= 0 ? "NONE" : id_3556.id_3557(var2.id_1934()));
        float var14 = Math.max(34.0F, Cls_295.Cls_821.id_1295(7.5F).id_0234(var13) + 14.0F);
        float var15 = var3 + var5 - var14 - 10.0F;
        float var16 = var4 + (var10 - 14.0F) / 2.0F;
        Cls_349 var17 = (var18 ? var8 : (var7 ? new Cls_349(36.0F, 36.0F, 40.0F, 255.0F) : id_7491)).id_0251(var6);
        var1.drawRoundedRect(var15, var16, var14, 14.0F, Cls_691.all(4.0F), var17);
        var1.drawCenteredText(Cls_295.Cls_821.id_1295(7.5F), var13, var15 + var14 / 2.0F, var16 + 3.5F, id_5039.id_0251(var6));
        return var10;
    }

    private float renderGenericRow(Cls_128 var1, Cls_113 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8) {
        float var9 = 24.0F;
        boolean var10 = Cls_066.id_1361(var3, var4, var5, var9, var1);
        if (var10) {
            Cls_349 var11 = (var7 ? new Cls_349(32.0F, 32.0F, 36.0F, 160.0F) : new Cls_349(244.0F, 244.0F, 245.0F, 180.0F)).id_0251(var6);
            var1.drawRoundedRect(var3, var4, var5, var9, Cls_691.all(4.0F), var11);
        }

        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + 6.0F, var8);
        return var9;
    }

    public void undockSettingsTab(Cls_529 var1) {
        Cls_160 var2 = var1.id_0609();
        this.id_7586 = null;
        float var3 = this.id_7509.id_1363();
        float var4 = this.id_7509.AutoWebModule();
        this.openFlyingSettingsTab(var2, var3 + 600.0F + 8.0F, var4);
    }

    private static boolean deobf_lambda_render_6(Cls_529 var0) {
        return !var0.id_7606() && var0.id_7607().id_0228() < 0.01F;
    }

    private void setFieldText(Cls_008 var1, String var2) {
        var1.id_0268();
        if (var2 != null && !var2.isEmpty()) {
            var1.id_0218(var2);
        }

        var1.id_0236(false);
    }

    private void renderKeybindPopup(Cls_128 var1) {
        this.id_7559.id_0254(!this.id_0097 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_7559.id_0252((long)Cls_305.id_3012().id_3553());
        this.id_7559.id_0255(this.id_0097 ? 0.0F : 1.0F);
        float var2 = this.id_7559.id_0228();
        float var3 = class_3532.method_15363(var2, 0.0F, 1.0F);
        if (this.id_0097 && var2 <= 0.01F) {
            this.id_7558 = false;
            this.id_0097 = false;
            this.id_2316 = null;
            this.id_4977 = false;
        } else if (this.id_2316 != null) {
            IModule var4 = this.id_2316.id_3015();
            if (this.id_4473) {
                this.id_2735 = var1.getMouseX() - this.id_7561;
                this.id_3919 = var1.getMouseY() - this.id_0099;
            }

            float var5 = 120.0F;
            float var6 = 48.0F;
            float var7 = this.id_2735;
            float var8 = this.id_3919;
            float var9 = 0.5F + Math.max(0.0F, var2) * 0.5F;
            var1.pushMatrix();
            Cls_653.id_2367(var1.method_51448(), var7 + var5 / 2.0F, var8 + var6 / 2.0F, var9);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var3);
            boolean var10 = Cls_305.id_3012().id_3013();
            Cls_349 var11 = var10 ? new Cls_349(13.0F, 13.0F, 14.5F, 255.0F) : id_5039;
            var1.drawShadow(var7, var8 + 2.0F, var5, var6, 8.0F, Cls_691.all(5.0F), Cls_312.Cls_099.id_0251(0.25F * var3));
            var1.drawRoundedRect(var7, var8, var5, var6, Cls_691.all(5.0F), var11.id_0251(var3));
            float var12 = 5.5F;
            float var13 = var7 + var5 - 9.5F;
            float var14 = var8 + 4.5F;
            boolean var15 = Cls_066.id_1361(var13 - 1.5, var14 - 1.5, var12 + 3.0, var12 + 3.0, var1);
            Cls_349 var16 = var15 ? new Cls_349(248.0F, 113.0F, 113.0F, 255.0F) : new Cls_349(239.0F, 68.0F, 68.0F, 255.0F);
            var1.drawRoundedRect(var13, var14, var12, var12, Cls_691.all(var12 / 2.0F), var16.id_0251(var3));
            var1.drawCenteredText(Cls_295.id_1147.id_1295(4.5F), "×", var13 + var12 / 2.0F, var14 + 0.3F, id_5039.id_0251(var3));
            if (var15) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            float var17 = var7 + 8.5F;
            float var18 = var17;
            float var19 = var8 + 8.5F;
            Cls_349 var20 = var10 ? id_5039 : new Cls_349(100.0F, 100.0F, 100.0F, 255.0F);
            var1.drawText(Cls_295.id_2372.id_1295(7.2F), var4.getName(), var18, var19, var20.id_0251(var3));
            float var21 = Cls_295.id_2372.id_1295(7.2F).id_0234(var4.getName());
            float var22 = var17 + var21 + 6.0F;
            float var23 = var8 + 7.5F;
            float var24 = 18.0F;
            float var25 = 9.0F;
            this.Cls_082.id_0255(var4.id_0007() ? 1.0F : 0.0F);
            float var26 = this.Cls_082.id_0228();
            Cls_349 var27 = var10 ? new Cls_349(45.0F, 45.0F, 50.0F, 255.0F) : new Cls_349(185.0F, 185.0F, 185.0F, 255.0F);
            Cls_349 var28 = Cls_305.id_3012().id_3014(var22);
            Cls_349 var29 = var27.id_0248(var28, var26);
            var1.drawRoundedRect(var22, var23, var24, var25, Cls_691.all(var25 / 2.0F), var29.id_0251(var3));
            float var30 = 6.6F;
            float var31 = var22 + 1.2F + var26 * (var24 - var30 - 2.4F);
            float var32 = var23 + 1.2F;
            var1.drawShadow(var31, var32, var30, var30, 2.5F, Cls_691.all(var30 / 2.0F), Cls_312.Cls_099.id_0251(0.15F * var3));
            var1.drawRoundedRect(var31, var32, var30, var30, Cls_691.all(var30 / 2.0F), id_5039.id_0251(var3));
            if (Cls_066.id_1361(var22, var23, var24, var25, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            float var33 = var17;
            float var34 = var8 + 21.5F;
            Cls_349 var35 = var10 ? new Cls_349(140.0F, 144.0F, 154.0F, 255.0F) : new Cls_349(141.0F, 141.0F, 141.0F, 255.0F);
            var1.drawText(Cls_295.id_1294.id_1295(6.0F), "Keybind", var33, var34, var35.id_0251(var3));
            String var36;
            if (this.id_4977) {
                var36 = "...";
            } else if (var4.id_1799() && var4.id_2791() != 0 && var4.id_2791() != -1) {
                var36 = Cls_160.id_2999(var4.id_2791());
                if (var36.isEmpty()) {
                    var36 = "n/a";
                }
            } else {
                var36 = "n/a";
            }

            Cls_481 var37 = Cls_295.id_2372.id_1295(5.5F);
            float var38 = var37.id_0234(var36);
            float var39 = Math.max(13.0F, var38 + 5.0F);
            float var40 = 9.0F;
            float var41 = var17 + Cls_295.id_1294.id_1295(6.0F).id_0234("Keybind") + 5.0F;
            float var42 = var8 + 20.0F;
            Cls_349 var43 = this.id_4977
                ? new Cls_349(245.0F, 158.0F, 11.0F, 255.0F)
                : (var10 ? new Cls_349(36.0F, 36.0F, 42.0F, 255.0F) : new Cls_349(54.0F, 54.0F, 54.0F, 255.0F));
            boolean var44 = Cls_066.id_1361(var41, var42, var39, var40, var1);
            if (var44) {
                var43 = var43.id_0248(id_5039, 0.15F);
                Cls_636.id_0015(Cls_224.id_1101);
            }

            var1.drawRoundedRect(var41, var42, var39, var40, Cls_691.all(2.0F), var43.id_0251(var3));
            var1.drawCenteredText(var37, var36, var41 + var39 / 2.0F, var42 + 1.8F, id_5039.id_0251(var3));
            float var45 = var17;
            float var46 = var8 + 34.5F;
            var1.drawText(Cls_295.id_1294.id_1295(6.0F), "Keybind type", var45, var46, var35.id_0251(var3));
            boolean var47 = var4.id_1408();
            float var48 = var17 + Cls_295.id_1294.id_1295(6.0F).id_0234("Keybind type") + 6.0F;
            float var49 = var8 + 34.5F;
            Cls_349 var50 = var10 ? id_5039 : new Cls_349(25.0F, 25.0F, 25.0F, 255.0F);
            Cls_349 var51 = !var47 ? var50 : var35;
            var1.drawText(!var47 ? Cls_295.id_2372.id_1295(6.0F) : Cls_295.id_1294.id_1295(6.0F), "Toggle", var48, var49, var51.id_0251(var3));
            float var52 = var48 + Cls_295.id_2372.id_1295(6.0F).id_0234("Toggle") + 4.0F;
            float var53 = var8 + 33.5F;
            float var54 = 18.0F;
            float var55 = 9.0F;
            this.id_7560.id_0255(var47 ? 1.0F : 0.0F);
            float var56 = this.id_7560.id_0228();
            Cls_349 var57 = var10 ? new Cls_349(45.0F, 45.0F, 50.0F, 255.0F) : new Cls_349(185.0F, 185.0F, 185.0F, 255.0F);
            var1.drawRoundedRect(var52, var53, var54, var55, Cls_691.all(var55 / 2.0F), var57.id_0251(var3));
            float var58 = var52 + 1.2F + var56 * (var54 - var30 - 2.4F);
            float var59 = var53 + 1.2F;
            var1.drawShadow(var58, var59, var30, var30, 2.5F, Cls_691.all(var30 / 2.0F), Cls_312.Cls_099.id_0251(0.15F * var3));
            var1.drawRoundedRect(var58, var59, var30, var30, Cls_691.all(var30 / 2.0F), id_5039.id_0251(var3));
            float var60 = var52 + var54 + 4.0F;
            float var61 = var8 + 34.5F;
            Cls_349 var62 = var47 ? var50 : var35;
            var1.drawText(var47 ? Cls_295.id_2372.id_1295(6.2F) : Cls_295.id_1294.id_1295(6.2F), "Hold", var60, var61, var62.id_0251(var3));
            boolean var63 = Cls_066.id_1361(var48 - 2.0F, var53 - 2.0F, var60 + 18.0F - var48, var55 + 4.0F, var1);
            if (var63) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var1.popMatrix();
        }
    }

    private float renderRangeRow(Cls_128 var1, Cls_528 var2, float var3, float var4, float var5, float var6, boolean var7, Cls_349 var8, Cls_349 var9) {
        float var10 = 34.0F;
        Cls_349 var11 = (var7 ? new Cls_349(36.0F, 36.0F, 40.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F)).id_0251(var6);
        var1.drawText(Cls_295.id_2372.id_1295(8.5F), this.formatSettingName(var2.getName()), var3 + 10.0F, var4 + 4.0F, var9);
        float var12 = (var2.id_3350() - var2.id_2248()) / (var2.id_2254() - var2.id_2248());
        float var13 = (var2.id_7619() - var2.id_2248()) / (var2.id_2254() - var2.id_2248());
        Cls_740 var14 = this.id_7575.computeIfAbsent(var2, varK -> Cls_445.deobf_lambda_renderRangeRow_16(var12, varK));
        Cls_740 var15 = this.id_7576.computeIfAbsent(var2, varK -> Cls_445.deobf_lambda_renderRangeRow_17(var13, varK));
        var14.id_0255(var12);
        var15.id_0255(var13);
        float var16 = var14.id_0228();
        float var17 = var15.id_0228();
        String var18 = String.format(Locale.US, "%.1f - %.1f", var2.id_3350(), var2.id_7619());
        var1.drawRightText(Cls_295.id_1294.id_1295(7.0F), var18, var3 + var5 - 10.0F, var4 + 4.0F, id_7488.id_0251(var6));
        float var19 = var3 + 10.0F;
        float var20 = var4 + 22.0F;
        float var21 = var5 - 20.0F;
        var1.drawRoundedRect(var19, var20, var21, 4.0F, Cls_691.all(2.0F), var11);
        if (!var7) {
            var1.drawRoundedBorder(var19, var20, var21, 4.0F, 0.18F, Cls_691.all(2.0F), id_7489.id_0251(var6));
        }

        float var22 = var19 + var21 * var16;
        float var23 = Math.max(0.0F, var21 * (var17 - var16));
        if (var23 > 0.0F) {
            var1.drawRoundedRect(var22, var20, var23, 4.0F, Cls_691.all(2.0F), var8);
        }

        float var24 = 8.0F;
        float var25 = var19 + var21 * var16 - var24 / 2.0F;
        float var26 = var19 + var21 * var17 - var24 / 2.0F;
        float var27 = var20 + 2.0F - var24 / 2.0F;
        var1.drawShadow(var25, var27, var24, var24, 4.0F, Cls_691.all(var24 / 2.0F), Cls_312.Cls_099.id_0251(0.22F * var6));
        var1.drawRoundedRect(var25, var27, var24, var24, Cls_691.all(var24 / 2.0F), Cls_312.id_1988.id_0251(var6));
        var1.drawRoundedBorder(
            var25,
            var27,
            var24,
            var24,
            0.4F,
            Cls_691.all(var24 / 2.0F),
            (var7 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedRect(var25 + 2.0F, var27 + 2.0F, var24 - 4.0F, var24 - 4.0F, Cls_691.all((var24 - 4.0F) / 2.0F), var8);
        var1.drawShadow(var26, var27, var24, var24, 4.0F, Cls_691.all(var24 / 2.0F), Cls_312.Cls_099.id_0251(0.22F * var6));
        var1.drawRoundedRect(var26, var27, var24, var24, Cls_691.all(var24 / 2.0F), Cls_312.id_1988.id_0251(var6));
        var1.drawRoundedBorder(
            var26,
            var27,
            var24,
            var24,
            0.4F,
            Cls_691.all(var24 / 2.0F),
            (var7 ? new Cls_349(55.0F, 55.0F, 60.0F, 255.0F) : new Cls_349(200.0F, 200.0F, 205.0F, 255.0F)).id_0251(var6)
        );
        var1.drawRoundedRect(var26 + 2.0F, var27 + 2.0F, var24 - 4.0F, var24 - 4.0F, Cls_691.all((var24 - 4.0F) / 2.0F), var8);
        if (Cls_066.id_1361(var19, var20 - 5.0, var21, 14.0, var1)) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        return var10;
    }

    private void loadProfileState() {
        File var1 = this.getProfileStateFile();
        if (var1.exists()) {
            try (FileReader var2 = new FileReader(var1)) {
                JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();
                if (var3.has("displayName")) {
                    this.setFieldText(this.id_7551, var3.get("displayName").getAsString());
                }

                if (var3.has("avatarPath")) {
                    this.setFieldText(this.id_7552, var3.get("avatarPath").getAsString());
                }

                if (var3.has("status")) {
                    this.id_1843 = Cls_433.valueOf(var3.get("status").getAsString());
                }

                if (var3.has("avatarZoom")) {
                    this.id_7566 = var3.get("avatarZoom").getAsFloat();
                }

                if (var3.has("avatarOffsetX")) {
                    this.id_7567 = var3.get("avatarOffsetX").getAsFloat();
                }

                if (var3.has("avatarOffsetY")) {
                    this.id_7568 = var3.get("avatarOffsetY").getAsFloat();
                }

                String var4 = this.id_7552.id_0259().trim();
                if (!var4.isEmpty()) {
                    this.loadAvatarFromPath(false);
                }
            } catch (Exception var8) {
            }
        }

        if (this.id_7564 == null) {
            File var9 = this.getProfileAvatarFile();
            if (var9.exists()) {
                try {
                    this.id_5353 = ImageIO.read(var9);
                    this.registerCroppedAvatarTexture();
                } catch (IOException var5) {
                }
            }
        }

        if (this.id_7564 != null) {
            Cls_530.id_7608(this.id_7564);
        }

        this.blurProfileFields();
    }

    public static Cls_445 getCurrentScreen() {
        return mc.field_1755 instanceof Cls_445 var0 ? var0 : null;
    }

    private void renderSidebar(Cls_128 var1, float var2, float var3, float var4, float var5) {
        Cls_295.ensureLoaded();
        Cls_074.id_0244(var1.method_51448(), var2, var3, var4, 390.0F);
        float var6 = class_3532.method_15363((var4 - 35.0F) / 80.0F, 0.0F, 1.0F);
        float var7 = class_3532.method_15363(var6 * 1.6F, 0.0F, 1.0F) * var5;
        float var8 = (1.0F - var6) * -12.0F;
        float var9 = var2 + 30.0F + var8;
        float var10 = var2 + 17.5F;
        float var11 = var3 + 8.0F;
        float var12 = 22.0F;
        boolean var13 = Cls_305.id_3012().id_3013();
        Cls_349 var14 = (var13 ? id_5039 : id_2407).id_0251(var5);
        float var15 = var2 + 6.5F;
        var1.drawText(Cls_295.Cls_456.id_1295(var12), "A", var15, var11, var14);
        if (var7 > 0.005F) {
            float var16 = var15 + var12 + 6.0F + var8;
            var1.drawText(Cls_295.id_1147.id_1295(12.0F), "Moondlc", var16, var11 + 3.0F, var14.id_0251(var7));
            var1.drawText(Cls_295.id_1294.id_1295(7.5F), "Version:", var16, var11 + 14.5F, new Cls_349(103.0F, 103.0F, 103.0F, 255.0F).id_0251(var7));
            float var17 = Cls_295.id_1294.id_1295(7.5F).id_0234("Version: ");
            var1.drawText(Cls_295.id_1294.id_1295(7.5F), "CrackedByLunex", var16 + var17, var11 + 14.5F, Cls_305.id_3012().id_3014(var16).id_0251(var7));
        }

        float var36 = var11 + var12 + 8.0F;
        Cls_349 var37 = var13 ? new Cls_349(36.0F, 36.0F, 40.0F, 150.0F) : new Cls_349(235.0F, 235.0F, 238.0F, 255.0F);
        var1.drawRect(var2 + 8.0F, var36, var4 - 16.0F, 0.5F, var37.id_0251(var7));
        float var18 = var36 + 10.0F;
        if (var7 > 0.005F) {
            var1.drawText(Cls_295.id_1147.id_1295(7.5F), "FEATURES", var9 - 20.0F + var8, var18, new Cls_349(103.0F, 103.0F, 103.0F, 255.0F).id_0251(var7));
        }

        var18 += 12.0F;
        String[] var19 = new String[]{"Combat", "Movement", "Visuals", "Player", "Misc"};
        Cls_480[] var20 = new Cls_480[]{Cls_480.id_7507, Cls_480.id_7620, Cls_480.id_0718, Cls_480.id_7621, Cls_480.id_2322};
        String[] var21 = new String[]{"combat", "movement", "visuals", "player", "misc"};
        String[] var22 = new String[]{"\ue65e", "\ue4f6", "\ue1dd", "\ue468", "\ue343"};

        for (int var23 = 0; var23 < var20.length; var23++) {
            boolean var24 = (this.id_7505 == Cls_050.id_0454 || this.id_7505 == Cls_050.id_1074) && this.id_7506 == var20[var23];
            boolean var25 = Cls_066.id_1361(var2, var18, var4, 13.0, var1);
            if (var25) {
                Cls_636.id_0015(Cls_224.id_1101);
                Cls_349 var26 = var13 ? new Cls_349(39.0F, 39.0F, 42.0F, 100.0F) : id_7490.id_0251(0.4F);
                var1.drawRoundedRect(var2 + 4.0F, var18 - 1.0F, var4 - 8.0F, 13.0F, Cls_691.all(3.0F), var26.id_0251(var5));
            }

            Cls_740 var44 = this.id_7572.computeIfAbsent(var21[var23], Cls_445::deobf_lambda_renderSidebar_9);
            var44.id_0255(var24 ? 1.0F : 0.0F);
            float var27 = var44.id_0228();
            Cls_349 var28 = id_7488;
            Cls_349 var29 = var13 ? id_5039 : id_2407;
            Cls_349 var30 = var25 ? var29.id_0251(0.85F) : var28;
            var30 = var30.id_0248(var29, var27).id_0251(var5);
            float var31 = Cls_295.id_5527.id_1295(10.0F).id_0234(var22[var23]);
            var1.drawText(Cls_295.id_5527.id_1295(10.0F), var22[var23], var10 - var31 / 2.0F, var18 + 1.5F, var30);
            if (var7 > 0.005F) {
                var1.drawText(var24 ? Cls_295.id_2372.id_1295(7.5F) : Cls_295.id_1294.id_1295(7.5F), var19[var23], var9, var18 + 2.0F, var30.id_0251(var7));
            }

            var18 += 14.0F;
        }

        var18 += 6.0F;
        if (var7 > 0.005F) {
            var1.drawText(Cls_295.id_1147.id_1295(7.5F), "OTHERS", var9 - 20.0F + var8, var18, new Cls_349(103.0F, 103.0F, 103.0F, 255.0F).id_0251(var7));
        }

        var18 += 12.0F;
        String[] var41 = new String[]{"Configs", "Friends", "Themes", "Cosmetics"};
        Cls_050[] var42 = new Cls_050[]{Cls_050.id_1075, Cls_050.id_1076, Cls_050.id_1077, Cls_050.Cls_143};
        String[] var43 = new String[]{"configs", "friends", "themes", "cosmetics"};
        String[] var45 = new String[]{"\ue6fb", "\ue46e", "\ue2e7", "\ue5e3"};

        for (int var46 = 0; var46 < var42.length; var46++) {
            boolean var48 = this.id_7505 == var42[var46];
            boolean var50 = Cls_066.id_1361(var2, var18, var4, 13.0, var1);
            if (var50) {
                Cls_636.id_0015(Cls_224.id_1101);
                Cls_349 var53 = var13 ? new Cls_349(39.0F, 39.0F, 42.0F, 100.0F) : id_7490.id_0251(0.4F);
                var1.drawRoundedRect(var2 + 4.0F, var18 - 1.0F, var4 - 8.0F, 13.0F, Cls_691.all(3.0F), var53.id_0251(var5));
            }

            Cls_740 var54 = this.id_7572.computeIfAbsent(var43[var46], Cls_445::deobf_lambda_renderSidebar_10);
            var54.id_0255(var48 ? 1.0F : 0.0F);
            float var56 = var54.id_0228();
            Cls_349 var32 = id_7488;
            Cls_349 var33 = var13 ? id_5039 : id_2407;
            Cls_349 var34 = var50 ? var33.id_0251(0.85F) : var32;
            var34 = var34.id_0248(var33, var56).id_0251(var5);
            float var35 = Cls_295.id_5527.id_1295(10.0F).id_0234(var45[var46]);
            var1.drawText(Cls_295.id_5527.id_1295(10.0F), var45[var46], var10 - var35 / 2.0F, var18 + 1.5F, var34);
            if (var7 > 0.005F) {
                var1.drawText(var48 ? Cls_295.id_2372.id_1295(7.5F) : Cls_295.id_1294.id_1295(7.5F), var41[var46], var9, var18 + 2.0F, var34.id_0251(var7));
            }

            var18 += 14.0F;
        }

        float var47 = var3 + 390.0F - 30.0F;
        this.renderProfileAvatar(var1, var2 + 6.0F, var47, 19.0F, var5);
        this.renderProfileStatus(var1, var2 + 18.5F, var47 + 12.5F, 7.0F, var5);
        if (var7 > 0.005F) {
            float var49 = var2 + 30.0F + var8;
            Cls_481 var51 = Cls_295.id_2372.id_1295(7.5F);
            Cls_349 var55 = (var13 ? id_5039 : id_2407).id_0251(var5);
            String var57 = getAccountUsername();
            String var58 = getAccountUidFormatted();
            var1.drawText(var51, var57, var49, var47 + 2.0F, var55.id_0251(var7));
            var1.drawText(Cls_295.id_2372.id_1295(6.5F), var58, var49, var47 + 12.0F, id_7488.id_0251(var7));
        }

        Cls_074.id_0258();
    }

    private static boolean deobf_lambda_render_7(Cls_180 var0) {
        return var0.id_3558().id_0228() == 0.0F && !var0.id_2205();
    }

    public void openModuleSettings(Cls_160 var1) {
        this.id_7508 = var1;
        this.id_7514.id_0569();
        this.id_7570.id_3293(0.0F);
        this.id_7505 = Cls_050.id_1074;
    }

    private void renderModulesView(Cls_128 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        float var8 = (float)(-this.id_7513.id_1682());
        boolean var9 = Cls_305.id_3012().id_3013();
        Cls_349 var10 = var9 ? id_5039 : id_2407;
        this.id_7588.id_0255(this.id_7586 != null ? 1.0F : 0.0F);
        float var11 = this.id_7588.id_0228();
        if (this.id_7586 == null && var11 < 0.001F) {
            this.id_7587 = null;
        }

        float var12 = 16.0F;
        float var13 = (var6 - 6.0F) / 2.0F;
        float var14 = (var6 - var12) * 0.44F;
        boolean var15 = this.id_7586 != null || var11 > 0.001F;
        float var16 = var15 ? var13 + (var14 - var13) * var11 : var6;
        boolean var17 = var15;
        this.renderSearchBar(var1, var2, var3, var4, var5, var16, var7);
        boolean var18 = !this.id_7517.id_0259().trim().isEmpty();
        String var19 = var18 ? "All" : (this.id_7506 == Cls_480.id_2322 ? "Misc" : this.id_7506.getName());
        var1.drawText(Cls_295.id_1147.id_1295(13.0F), var19, var4, var5 + 22.0F, var10.id_0251(var7));
        float var20 = var5 + 38.0F;
        float var21 = 390.0F - (var20 - var3) - 10.0F;
        this.renderModuleGrid(var1, var4, var20, var16, var21, var8, var17);
        if (var11 > 0.001F && this.id_7587 != null) {
            float var22 = var4 + var16 + var12 / 2.0F;
            Cls_349 var23 = var9 ? new Cls_349(24.0F, 24.0F, 24.0F, 255.0F) : new Cls_349(235.0F, 235.0F, 238.0F, 255.0F);
            var1.drawRect(var22, var3 + 10.0F, 0.5F, 370.0F, var23.id_0251(var7 * var11));
            float var24 = var22 + var12 / 2.0F + (1.0F - var11) * 16.0F;
            float var25 = var6 - var16 - var12;
            float var26 = var5;
            float var27 = 390.0F - (var26 - var3) - 10.0F;
            this.id_7587.id_7613(var24, var26, var25, var27);
            Cls_074.id_0244(var1.method_51448(), var22 + 1.0F, var26, var25 + var12, var27);
            this.id_7587.id_4707(var1);
            Cls_074.id_0258();
        }
    }

    private boolean searchHides(Cls_160 var1) {
        String var2 = this.id_7517.id_0259();
        if (var2 != null && !var2.isBlank()) {
            String var3 = var2.toLowerCase();
            String var4 = var1.id_3015().getName().toLowerCase();
            return !var4.contains(var3) && !var4.replace(" ", "").contains(var3);
        } else {
            return false;
        }
    }

    private void handleMovementKeys() {
        if (mc.field_1724 != null && !this.isTyping()) {
            long var1 = mc.method_22683().method_4490();
            class_304[] var3 = new class_304[]{
                mc.field_1690.field_1894, mc.field_1690.field_1881, mc.field_1690.field_1913, mc.field_1690.field_1849, mc.field_1690.field_1903
            };

            for (class_304 var7 : var3) {
                if (var7 != null) {
                    try {
                        String var8 = var7.method_1428();
                        class_306 var9 = class_3675.method_15981(var8);
                        int var10 = var9.method_1444();
                        class_304.method_1416(var9, class_3675.method_15987(var1, var10));
                    } catch (Exception var12) {
                    }
                }
            }

            if (mc.field_1724.method_31549().field_7479) {
                try {
                    String var13 = mc.field_1690.field_1832.method_1428();
                    class_306 var14 = class_3675.method_15981(var13);
                    int var15 = var14.method_1444();
                    class_304.method_1416(var14, class_3675.method_15987(var1, var15));
                } catch (Exception var11) {
                }
            }
        }
    }

    private void renderAccentButton(Cls_128 var1, float var2, float var3, float var4, float var5, String var6, float var7, float var8) {
        float var9 = 1.0F * var7;
        float var10 = 1.0F + 0.025F * var7;
        Cls_349 var11 = Cls_305.id_3012().id_3014(var2);
        Cls_349 var12 = Cls_305.id_3012().id_3013() ? new Cls_349(32.0F, 32.0F, 36.0F, 255.0F) : id_2407;
        Cls_349 var13 = var12.id_0248(var11, var7 * 0.75F + (var7 > 0.01F ? 0.2F : 0.0F));
        var1.pushMatrix();
        Cls_653.id_2367(var1.method_51448(), var2 + var4 / 2.0F, var3 + var5 / 2.0F, var10);
        var1.drawShadow(var2, var3 - var9, var4, var5, 8.0F + 4.0F * var7, Cls_691.all(4.0F), Cls_312.Cls_099.id_0251((0.1F + 0.1F * var7) * var8));
        var1.drawRoundedRect(var2, var3 - var9, var4, var5, Cls_691.all(4.0F), var13.id_0251(var8));
        if (!var6.isEmpty()) {
            var1.drawCenteredText(Cls_295.id_2372.id_1295(7.0F), var6, var2 + var4 / 2.0F, var3 + var5 / 2.0F - 2.5F - var9, id_5039.id_0251(var8));
        }

        var1.popMatrix();
    }

    public void openKeybindPopup(Cls_160 var1, float var2, float var3) {
        this.id_2316 = var1;
        this.id_7558 = true;
        this.id_0097 = false;
        this.id_4977 = false;
        this.id_4473 = false;
        this.id_7559.id_0254(Cls_546.Cls_561);
        this.id_7559.id_0252((long)Cls_305.id_3012().id_3553());
        this.id_7559.id_3293(0.0F);
        this.Cls_082.id_3293(var1.id_3015().id_0007() ? 1.0F : 0.0F);
        this.id_7560.id_3293(var1.id_3015().id_1408() ? 1.0F : 0.0F);
        float var4 = 120.0F;
        float var5 = 48.0F;
        float var6 = mc.method_22683().method_4486();
        float var7 = mc.method_22683().method_4502();
        this.id_2735 = class_3532.method_15363(var2 - var4 / 2.0F, 10.0F, var6 - var4 - 10.0F);
        this.id_3919 = class_3532.method_15363(var3 - var5 / 2.0F, 10.0F, var7 - var5 - 10.0F);
    }

    private void renderBlackButton(Cls_128 var1, float var2, float var3, float var4, float var5, String var6, float var7, float var8) {
        this.renderAccentButton(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    private void openConfigActions(Cls_060 var1, float var2, float var3) {
        this.id_7530 = var1;
        this.id_7120 = true;
        this.id_7529 = false;
        this.id_4134.id_3293(0.0F);
        this.Cls_098 = Math.max(this.id_7509.id_1363() + 8.0F, Math.min(var2, this.id_7509.id_1363() + 600.0F - 250.0F));
        this.Cls_707 = Math.max(this.id_7509.AutoWebModule() + 8.0F, Math.min(var3, this.id_7509.AutoWebModule() + 390.0F - 184.0F));
        this.setFieldText(this.id_7519, var1.id_1233());
        this.setFieldText(this.id_7520, var1.id_1231());
        this.setFieldText(this.id_7521, String.join(", ", var1.id_1235()));
        this.setFieldText(this.id_1790, var1.id_1229());
        this.blurConfigFields();
    }

    private float getProfileBrushX(float var1, float var2) {
        return var1 + Math.min(var2, 150.0F) - 18.0F;
    }

    private boolean isFriendOnline(String var1) {
        if (mc.field_1724 != null && mc.field_1724.field_3944 != null && var1 != null) {
            for (class_640 var3 : mc.field_1724.field_3944.method_2880()) {
                if (var3.method_2966() != null && var3.method_2966().getName() != null && var3.method_2966().getName().equalsIgnoreCase(var1)) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    private float getProfileNameX(float var1) {
        return var1 + 28.0F;
    }

    private void saveFriendMeta() {
        try {
            File var1 = Cls_586.id_2782;
            if (!var1.exists()) {
                var1.mkdirs();
            }

            File var2 = new File(var1, "friend_meta.json");
            JsonObject var3 = new JsonObject();
            JsonObject var4 = new JsonObject();

            for (Entry var6 : id_7593.entrySet()) {
                var4.addProperty((String)var6.getKey(), (String)var6.getValue());
            }

            var3.add("aliases", var4);
            JsonArray var12 = new JsonArray();

            for (String var7 : id_7594) {
                var12.add(var7);
            }

            var3.add("trusted", var12);

            try (FileWriter var14 = new FileWriter(var2)) {
                var14.write(var3.toString());
            }
        } catch (Exception var11) {
        }
    }

    private boolean loadAvatarFromPath(boolean var1) {
        String var2 = this.id_7552.id_0259().trim().replace("\"", "");
        if (var2.isEmpty()) {
            this.id_7563 = "SpeedModule path";
            return false;
        }

        try {
            BufferedImage var3;
            if (!var2.startsWith("http://") && !var2.startsWith("https://")) {
                var3 = ImageIO.read(new File(var2));
            } else {
                var3 = ImageIO.read(new URI(var2).toURL());
            }

            if (var3 == null) {
                this.id_7563 = "Not an image";
                return false;
            }

            this.id_7565 = var3;
            this.id_1520 = Moondlc.id("local_profile_source_" + System.currentTimeMillis());
            mc.method_1531().method_4616(this.id_1520, new class_1043(Cls_120.id_1230(var3, true)));
            if (var1) {
                this.id_7566 = 1.0F;
                this.id_7567 = 0.0F;
                this.id_7568 = 0.0F;
            }

            this.updateCroppedAvatar();
            this.id_7563 = "Loaded";
            this.saveProfileState();
            return true;
        } catch (Exception var4) {
            this.id_7563 = "Load failed";
            return false;
        }
    }

    private boolean loadAvatarFromPath() {
        return this.loadAvatarFromPath(true);
    }

    private Cls_740 getThemeAnim(String var1) {
        return this.id_7583.computeIfAbsent(var1, Cls_445::deobf_lambda_getThemeAnim_25);
    }

    private void cycleProfileStatus() {
        this.id_1843 = this.id_1843 == Cls_433.Cls_457 ? Cls_433.id_7414 : (this.id_1843 == Cls_433.id_7414 ? Cls_433.id_7415 : Cls_433.Cls_457);
        this.id_7542.id_3293(0.0F);
        this.saveProfileState();
    }

    private void renderEmpty(Cls_128 var1, float var2, float var3, float var4, float var5, class_2960 var6, String var7, String var8, float var9) {
        float var10 = var2 + var4 / 2.0F;
        float var11 = var3 + var5 / 2.0F;
        boolean var12 = Cls_305.id_3012().id_3013();
        Cls_349 var13 = (var12 ? id_5039 : id_2407).id_0251(var9);
        Cls_349 var14 = (var12 ? id_5039 : id_7488).id_0251(var9);
        var1.drawTexture(var6, var10 - 22.0F, var11 - 34.0F, 44.0F, 44.0F, var14);
        var1.drawCenteredText(Cls_295.id_2372.id_1295(10.0F), var7, var10, var11 + 16.0F, var13);
        var1.drawCenteredText(Cls_295.id_1294.id_1295(7.5F), var8, var10, var11 + 30.0F, id_7488.id_0251(var9));
    }

    private void blurConfigFields() {
        this.focusOnly(null);
    }

    private BufferedImage fetchHeadImage(String var1) {
        String[] var2 = new String[]{
            "https://mc-heads.net/avatar/" + var1 + "/128",
            "https://minotar.net/helm/" + var1 + "/128",
            "https://crafatar.com/avatars/" + var1 + "?size=128&overlay"
        };

        for (String var6 : var2) {
            try {
                URL var7 = URI.create(var6).toURL();
                HttpURLConnection var8 = (HttpURLConnection)var7.openConnection();
                var8.setConnectTimeout(3000);
                var8.setReadTimeout(3000);
                var8.setRequestProperty("User-Agent", "Mozilla/5.0");
                if (var8.getResponseCode() == 200) {
                    BufferedImage var9 = ImageIO.read(var8.getInputStream());
                    if (var9 != null) {
                        return var9;
                    }
                }
            } catch (Exception var10) {
            }
        }

        return null;
    }

    public Cls_735 getMenuWindow() {
        return this.id_7509;
    }

    @Override
    public void onMouseReleased(double var1, double var3, Cls_402 var5) {
        if (this.id_7512) {
            this.id_7512 = false;
        }

        if (this.id_7549) {
            this.id_7549 = false;
        }

        if (this.id_7525) {
            this.id_7525 = false;
        }

        if (this.id_0231) {
            this.id_0231 = false;
        }

        if (this.id_4473) {
            this.id_4473 = false;
        }

        if (this.id_7584) {
            this.id_7584 = false;
        }

        if (this.id_5672) {
            this.id_5672 = false;
        }

        if (this.Cls_090) {
            this.Cls_090 = false;
        }

        if (this.Cls_613) {
            this.Cls_613 = false;
            this.saveProfileState();
        }

        if (this.id_4653) {
            this.id_4653 = false;
        }

        this.id_7562 = null;
        this.id_4063 = null;
        this.id_7580 = 0;
        this.id_6375 = -1;

        for (Cls_529 var7 : this.id_7585) {
            var7.Cls_373(var1, var3, var5);
        }

        if (this.id_7587 != null) {
            this.id_7587.Cls_373(var1, var3, var5);
        }

        for (Cls_180 var10 : this.id_4930) {
            var10.Cls_373(var1, var3, var5);
        }

        for (Cls_115 var11 : this.id_7515) {
            var11.Cls_373(var1, var3, var5);
        }

        if (this.id_7517.id_0266()) {
            this.id_7517.Cls_373(var1, var3, var5);
        }

        if (this.id_4880.id_0266()) {
            this.id_4880.Cls_373(var1, var3, var5);
        }

        if (this.id_2712.id_0266()) {
            this.id_2712.Cls_373(var1, var3, var5);
        }

        if (this.id_4396.id_0266()) {
            this.id_4396.Cls_373(var1, var3, var5);
        }

        if (this.id_7518.id_0266()) {
            this.id_7518.Cls_373(var1, var3, var5);
        }

        if (this.id_7519.id_0266()) {
            this.id_7519.Cls_373(var1, var3, var5);
        }

        if (this.id_7520.id_0266()) {
            this.id_7520.Cls_373(var1, var3, var5);
        }

        if (this.id_7521.id_0266()) {
            this.id_7521.Cls_373(var1, var3, var5);
        }

        if (this.id_1790.id_0266()) {
            this.id_1790.Cls_373(var1, var3, var5);
        }

        if (this.id_7522.id_0266()) {
            this.id_7522.Cls_373(var1, var3, var5);
        }

        if (this.id_0406.id_0266()) {
            this.id_0406.Cls_373(var1, var3, var5);
        }

        if (this.id_7551.id_0266()) {
            this.id_7551.Cls_373(var1, var3, var5);
        }

        if (this.id_7552.id_0266()) {
            this.id_7552.Cls_373(var1, var3, var5);
        }

        super.onMouseReleased(var1, var3, var5);
    }

    public boolean isBindingModule() {
        return false;
    }

    @Override
    public void onMouseDragged(double var1, double var3, Cls_402 var5, double var6, double var8) {
        if (this.id_7558 && this.id_4473 && var5 == Cls_402.id_0232) {
            this.id_2735 = (float)var1 - this.id_7561;
            this.id_3919 = (float)var3 - this.id_0099;
        } else if (this.id_7528 && this.id_7525 && var5 == Cls_402.id_0232 && this.id_7505 == Cls_050.id_1076) {
            this.id_7524 = (float)var1 - this.id_7526;
            this.id_1980 = (float)var3 - this.id_7527;
        } else if (this.Cls_621 && this.Cls_613 && var5 == Cls_402.id_0232) {
            this.id_7567 += (float)var6;
            this.id_7568 += (float)var8;
            this.updateCroppedAvatar();
        } else if (this.id_7534 && this.id_4653 && var5 == Cls_402.id_0232) {
            this.id_7536 += (float)var6;
            this.id_7537 += (float)var8;
            this.updateCroppedConfigThumbnail();
        } else if (this.id_7584 && var5 == Cls_402.id_0232 && this.id_7505 == Cls_050.id_1077) {
            float var35 = this.id_7571.id_0228();
            float var39 = this.id_7509.id_1363() - (var35 - 35.0F) / 2.0F + var35 + 12.0F;
            float var42 = 541.0F;
            float var45 = 8.0F;
            float var48 = Math.round((var42 - var45 * 2.0F) * 0.31F);
            float var51 = var39 + 10.0F;
            float var54 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Speed", 7.0F);
            String var57 = (int)Cls_305.id_3012().id_5672() + "ms";
            float var60 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var57, 6.5F);
            float var63 = var51 + var54 + 6.0F;
            float var66 = var39 + var48 - 10.0F - var60 - 6.0F;
            float var69 = Math.max(10.0F, var66 - var63);
            float var72 = (float)Math.max(0.0, Math.min(1.0, (var1 - var63) / var69));
            Cls_305.id_3012().id_5521(10.0F + var72 * 290.0F);
        } else if (this.id_5672 && var5 == Cls_402.id_0232 && this.id_7505 == Cls_050.id_1077) {
            float var34 = this.id_7571.id_0228();
            float var38 = this.id_7509.id_1363() - (var34 - 35.0F) / 2.0F + var34 + 12.0F;
            float var41 = 541.0F;
            float var44 = 8.0F;
            float var47 = Math.round((var41 - var44 * 2.0F) * 0.31F);
            float var50 = Math.round((var41 - var44 * 2.0F) * 0.38F);
            float var53 = var41 - var44 * 2.0F - var47 - var50;
            float var56 = var38 + var47 + var44 + var50 + var44;
            float var59 = var56 + 10.0F;
            float var62 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Speed", 7.0F);
            String var65 = (int)Cls_305.id_3012().id_3553() + "ms";
            float var68 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var65, 6.5F);
            float var71 = var59 + var62 + 6.0F;
            float var74 = var56 + var53 - 10.0F - var68 - 6.0F;
            float var78 = Math.max(10.0F, var74 - var71);
            float var82 = (float)Math.max(0.0, Math.min(1.0, (var1 - var71) / var78));
            Cls_305.id_3012().id_5676(100.0F + var82 * 900.0F);
        } else if (this.Cls_090 && var5 == Cls_402.id_0232 && this.id_7505 == Cls_050.id_1077) {
            float var33 = this.id_7571.id_0228();
            float var37 = this.id_7509.id_1363() - (var33 - 35.0F) / 2.0F + var33 + 12.0F;
            float var40 = 541.0F;
            float var43 = 8.0F;
            float var46 = Math.round((var40 - var43 * 2.0F) * 0.31F);
            float var49 = Math.round((var40 - var43 * 2.0F) * 0.38F);
            float var52 = var40 - var43 * 2.0F - var46 - var49;
            float var55 = var37 + var46 + var43 + var49 + var43;
            float var58 = var55;
            float var61 = var58 + 10.0F;
            float var64 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Opacity", 7.0F);
            String var67 = (int)Cls_305.id_3012().id_5673() + "%";
            float var70 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var67, 6.5F);
            float var73 = var61 + var64 + 6.0F;
            float var77 = var58 + var52 - 10.0F - var70 - 6.0F;
            float var81 = Math.max(10.0F, var77 - var73);
            float var85 = (float)Math.max(0.0, Math.min(1.0, (var1 - var73) / var81));
            Cls_305.id_3012().id_1827(var85 * 100.0F);
        } else {
            for (Cls_529 var11 : this.id_7585) {
                var11.id_1420(var1, var3, var5, var6, var8);
            }

            if (this.id_7587 != null && this.id_7586 != null && this.id_7505 == Cls_050.id_0454) {
                this.id_7587.id_1420(var1, var3, var5, var6, var8);
            }

            if (this.id_7505 == Cls_050.id_1074 && var5 == Cls_402.id_0232 && this.id_7508 != null) {
                float var32 = this.id_7509.id_1363();
                float var36 = this.id_7509.AutoWebModule();
                float var12 = this.id_7571.id_0228();
                float var13 = var32 - (var12 - 35.0F) / 2.0F;
                float var14 = var13 + var12 + 12.0F;
                float var15 = 541.0F;
                float var16 = var36 + 14.0F + 56.0F + 4.0F;
                float var17 = (float)(-this.id_7514.id_1682());
                float var18 = var16 + var17;

                for (Cls_113 var20 : this.id_7508.id_3015().id_1382()) {
                    if (var20.id_1936()) {
                        float var21 = this.getRowHeight(var20);
                        if (var20 instanceof Cls_366 var22) {
                            float var24 = var14 + 10.0F;
                            float var25 = var18 + 22.0F;
                            float var26 = var15 - 20.0F;
                            if (this.id_7562 == var22 || Cls_066.id_1351(var24, var25 - 6.0, var26, 16.0, var1, var3)) {
                                float var27 = class_3532.method_15363((float)((var1 - var24) / var26), 0.0F, 1.0F);
                                float var28 = var22.id_2624() + var27 * (var22.id_2625() - var22.id_2624());
                                float var29 = var22.Cls_204();
                                if (var29 > 0.0F) {
                                    var28 = var22.id_2624() + Math.round((var28 - var22.id_2624()) / var29) * var29;
                                }

                                var22.id_2628(var28);
                                Cls_740 var30 = (Cls_740)this.id_7574.get(var22);
                                if (var30 != null) {
                                    var30.id_3293(var27);
                                }
                            }
                        } else if (var20 instanceof Cls_528 var23) {
                            float var75 = var14 + 10.0F;
                            float var79 = var15 - 20.0F;
                            if (this.id_4063 == var23) {
                                float var83 = class_3532.method_15363((float)((var1 - var75) / var79), 0.0F, 1.0F);
                                float var86 = var23.id_2248() + var83 * (var23.id_2254() - var23.id_2248());
                                if (this.id_7580 == 1) {
                                    var23.id_5504(Math.min(var86, var23.id_7619()));
                                } else if (this.id_7580 == 2) {
                                    var23.id_7622(Math.max(var86, var23.id_3350()));
                                }

                                float var88 = (var23.id_3350() - var23.id_2248()) / (var23.id_2254() - var23.id_2248());
                                float var90 = (var23.id_7619() - var23.id_2248()) / (var23.id_2254() - var23.id_2248());
                                Cls_740 var92 = (Cls_740)this.id_7575.get(var23);
                                Cls_740 var31 = (Cls_740)this.id_7576.get(var23);
                                if (var92 != null) {
                                    var92.id_3293(var88);
                                }

                                if (var31 != null) {
                                    var31.id_3293(var90);
                                }
                            }
                        } else if (var20 == this.id_7553 && this.id_6375 >= 0 && var5 == Cls_402.id_0232) {
                            float var76 = var18 + 30.0F;
                            float var80 = var14 + 18.0F;
                            float var84 = var76 + 8.0F;
                            float var87 = var15 - 36.0F;
                            float var89 = 56.0F;
                            float var91 = var80;
                            float var93 = var87;
                            if (this.id_6375 == 0) {
                                this.id_7554[1] = class_3532.method_15363(((float)var1 - var80) / var87, 0.0F, 1.0F);
                                this.id_7554[2] = 1.0F - class_3532.method_15363(((float)var3 - var84) / var89, 0.0F, 1.0F);
                                int var94 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                this.id_7553.id_4152(new Cls_349(var94 >> 16 & 0xFF, var94 >> 8 & 0xFF, var94 & 0xFF, this.id_7553.id_0337().id_0326()));
                            } else if (this.id_6375 == 1) {
                                this.id_7554[0] = class_3532.method_15363(((float)var1 - var91) / var93, 0.0F, 1.0F);
                                int var95 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                this.id_7553.id_4152(new Cls_349(var95 >> 16 & 0xFF, var95 >> 8 & 0xFF, var95 & 0xFF, this.id_7553.id_0337().id_0326()));
                            } else if (this.id_6375 == 2 && this.id_7553.id_4151()) {
                                float var96 = class_3532.method_15363(((float)var1 - var91) / var93, 0.0F, 1.0F);
                                this.id_7553.id_4152(new Cls_349(this.id_7553.id_0337().id_0349(), this.id_7553.id_0337().id_0325(), this.id_7553.id_0337().id_0352(), var96 * 255.0F));
                            }
                        }

                        var18 += var21 + 4.0F;
                    }
                }
            }

            super.onMouseDragged(var1, var3, var5, var6, var8);
        }
    }

    public Cls_480 getCurrentCategory() {
        return this.id_7506;
    }

    public List getCategories() {
        return this.id_7516;
    }

    public Cls_331 getScrollHandler() {
        return this.id_7513;
    }

    public boolean isPrevFocused() {
        return this.id_7247;
    }

    public Cls_342 getSearchPenis() {
        return this.id_7569;
    }

    public List getColorPickers() {
        return this.id_7515;
    }

    @Override
    public void onMouseClicked(double var1, double var3, Cls_402 var5) {
        for (Cls_115 var18 : this.id_7515) {
            boolean var19 = var18.id_2383();
            var18.id_0230(var1, var3, var5);
            if (var18.id_0231(var1, var3) || var19) {
                return;
            }

            var18.id_2382(false);
        }

        for (Cls_539 var109 : this.id_7516) {
            for (Cls_160 var20 : var109.id_7602()) {
                if (var20.id_2998()) {
                    var20.id_3015().id_0942(var5.getButtonIndex());
                    var20.id_3008(false);
                    return;
                }
            }
        }

        for (Cls_529 var110 : this.id_7585) {
            var110.id_0230(var1, var3, var5);
            if (var110.id_0231(var1, var3)) {
                return;
            }
        }

        for (Cls_180 var111 : this.id_4930) {
            var111.id_0230(var1, var3, var5);
            if (var111.id_0231(var1, var3)) {
                return;
            }
        }

        float var108 = this.id_7509.id_1363();
        float var112 = this.id_7509.AutoWebModule();
        float var114 = this.id_7571.id_0228();
        float var115 = var114 - 35.0F;
        float var21 = var108 - var115 / 2.0F;
        float var22 = var21 + 10.0F;
        float var23 = var112 + 8.0F;
        float var24 = 22.0F;
        if (this.id_7558 && this.id_2316 != null) {
            float var119 = this.id_2735;
            float var124 = this.id_3919;
            float var130 = 120.0F;
            float var136 = 48.0F;
            IModule var142 = this.id_2316.id_3015();
            if (this.id_4977) {
                int var149 = var5.getButtonIndex() - 100;
                var142.id_0942(var149);
                this.id_4977 = false;
            } else if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var119 + var130 - 13.0, var124 + 2.0, 11.0, 10.0, var1, var3)) {
                this.id_0097 = true;
            } else {
                float var148 = var119 + 8.5F;
                float var151 = Cls_295.id_2372.id_1295(7.2F).id_0234(var142.getName());
                float var153 = var148 + var151 + 6.0F;
                float var155 = var124 + 7.5F;
                float var167 = 18.0F;
                float var178 = 9.0F;
                if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var153 - 1.0, var155 - 1.0, var167 + 2.0, var178 + 2.0, var1, var3)) {
                    var142.id_3000();
                } else {
                    String var190 = var142.id_1799() && var142.id_2791() != 0 && var142.id_2791() != -1 ? Cls_160.id_2999(var142.id_2791()) : "n/a";
                    Cls_481 var201 = Cls_295.id_2372.id_1295(5.5F);
                    float var211 = Math.max(13.0F, var201.id_0234(var190) + 5.0F);
                    float var221 = 9.0F;
                    float var232 = var148 + Cls_295.id_1294.id_1295(6.0F).id_0234("Keybind") + 5.0F;
                    float var242 = var124 + 20.0F;
                    if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var232 - 1.0, var242 - 1.0, var211 + 2.0, var221 + 2.0, var1, var3)) {
                        this.id_4977 = true;
                    } else {
                        float var253 = var148 + Cls_295.id_1294.id_1295(6.0F).id_0234("Keybind type") + 6.0F;
                        float var261 = var253 + Cls_295.id_2372.id_1295(6.0F).id_0234("Toggle") + 4.0F;
                        float var269 = var124 + 33.5F;
                        float var277 = 9.0F;
                        float var285 = var261 + 18.0F + 4.0F;
                        if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var253 - 2.0, var269 - 1.5, var285 + 16.0F - var253, var277 + 3.0, var1, var3)) {
                            var142.id_1381(!var142.id_1408());
                        } else if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var119, var124, var130, 10.0, var1, var3)) {
                            this.id_4473 = true;
                            this.id_7561 = (float)var1 - var119;
                            this.id_0099 = (float)var3 - var124;
                        } else if (!Cls_066.id_1351(var119, var124, var130, var136, var1, var3)) {
                            this.id_0097 = true;
                        }
                    }
                }
            }
        } else if (this.id_7534) {
            float var118 = 260.0F;
            float var123 = 220.0F;
            float var129 = id_1358.id_7596() / 2.0F - var118 / 2.0F;
            float var135 = id_1358.id_7597() / 2.0F - var123 / 2.0F;
            float var141 = var129 + var118 / 2.0F - 48.0F;
            float var147 = var135 + 38.0F;
            if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var141, var147, 96.0, 96.0, var1, var3)) {
                this.id_4653 = true;
            } else if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var129 + 42.0F, var135 + 178.0F, 52.0, 20.0, var1, var3)) {
                this.id_6917 = 1.0F;
                this.id_7536 = 0.0F;
                this.id_7537 = 0.0F;
                this.updateCroppedConfigThumbnail();
            } else if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var129 + var118 - 94.0F, var135 + 178.0F, 52.0, 20.0, var1, var3)) {
                this.saveConfigThumbnailToSelected();
                this.id_7535 = true;
                this.id_4653 = false;
            } else if (!Cls_066.id_1351(var129, var135, var118, var123, var1, var3)) {
                this.id_7535 = true;
            }
        } else if (this.Cls_621) {
            float var117 = 260.0F;
            float var122 = 220.0F;
            float var128 = id_1358.id_7596() / 2.0F - var117 / 2.0F;
            float var134 = id_1358.id_7597() / 2.0F - var122 / 2.0F;
            float var140 = var128 + var117 / 2.0F - 48.0F;
            float var146 = var134 + 42.0F;
            if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var140, var146, 96.0, 96.0, var1, var3)) {
                this.Cls_613 = true;
            } else if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var128 + 42.0F, var134 + 178.0F, 52.0, 20.0, var1, var3)) {
                this.id_7566 = 1.0F;
                this.id_7567 = 0.0F;
                this.id_7568 = 0.0F;
                this.updateCroppedAvatar();
            } else if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var128 + var117 - 94.0F, var134 + 178.0F, 52.0, 20.0, var1, var3)) {
                this.id_7557 = true;
                this.Cls_613 = false;
                this.saveProfileState();
            } else if (!Cls_066.id_1351(var128, var134, var117, var122, var1, var3)) {
                this.id_7557 = true;
            }
        } else {
            if (this.id_4525) {
                float var25 = var108 + 38.0F;
                float var26 = var112 + 390.0F - 52.0F;
                float var27 = 145.0F;
                float var28 = 44.0F;
                float var29 = 5.5F;
                float var30 = var25 + var27 - 9.5F;
                float var31 = var26 + 4.5F;
                if (Cls_066.id_1351(var30 - 1.5, var31 - 1.5, var29 + 3.0, var29 + 3.0, var1, var3)) {
                    this.id_7556 = true;
                    this.blurProfileFields();
                    this.saveProfileState();
                    return;
                }

                float var32 = var27 - 17.0F;
                float var33 = 15.0F;
                float var34 = var26 + 19.5F;
                if (Cls_066.id_1351(var25 + 8.5, var34, var32, var33, var1, var3)) {
                    this.focusOnly(this.id_7552);
                    this.id_7552.id_0230(var1, var3, var5);
                    return;
                }

                if (Cls_066.id_1351(var25, var26, var27, var28, var1, var3)) {
                    return;
                }

                this.id_7556 = true;
                this.blurProfileFields();
                this.saveProfileState();
            }

            float var116 = var23 + var24 + 8.0F;
            float var120 = var116 + 10.0F + 12.0F;

            for (Cls_480 var143 : new Cls_480[]{Cls_480.id_7507, Cls_480.id_7620, Cls_480.id_0718, Cls_480.id_7621, Cls_480.id_2322}) {
                if (Cls_066.id_1351(var21, var120, var114, 13.0, var1, var3)) {
                    if (this.id_7506 != var143 || this.id_7505 != Cls_050.id_0454) {
                        Cls_582.id_7623.play(0.8F);
                    }

                    this.id_7505 = Cls_050.id_0454;
                    this.id_7506 = var143;
                    this.id_7513.id_0569();
                    this.id_7562 = null;
                    return;
                }

                var120 += 14.0F;
            }

            var120 += 18.0F;

            for (Cls_050 var144 : new Cls_050[]{Cls_050.id_1075, Cls_050.id_1076, Cls_050.id_1077, Cls_050.Cls_143}) {
                if (Cls_066.id_1351(var21, var120, var114, 13.0, var1, var3)) {
                    if (this.id_7505 != var144) {
                        Cls_582.id_7623.play(0.8F);
                    }

                    this.id_7505 = var144;
                    this.id_7513.id_0569();
                    this.id_7562 = null;
                    return;
                }

                var120 += 14.0F;
            }

            float var127 = var112 + 390.0F - 30.0F;
            float var133 = class_3532.method_15363((var114 - 35.0F) / 80.0F, 0.0F, 1.0F);
            float var139 = (1.0F - var133) * -12.0F;
            if (var5 == Cls_402.id_0232 && Cls_066.id_1351(var21, var127 - 3.0F, var114, 27.0, var1, var3)) {
                this.cycleProfileStatus();
            } else if (var5 == Cls_402.id_5396 && Cls_066.id_1351(var21, var127 - 3.0F, var114, 27.0, var1, var3)) {
                this.id_4525 = true;
                this.id_7556 = false;
                this.id_7540.id_3293(0.0F);
            } else {
                float var145 = var21 + var114 + 12.0F;
                float var150 = 541.0F;
                float var152 = var112 + 14.0F;
                float var154 = var152 + 36.0F;
                if (this.id_7587 != null
                    && this.id_7586 != null
                    && this.id_7505 == Cls_050.id_0454
                    && Cls_066.id_1351(this.id_7587.id_1352(), this.id_7587.id_1353(), this.id_7587.id_1354(), this.id_7587.id_1355(), var1, var3)) {
                    this.id_7587.id_0230(var1, var3, var5);
                } else {
                    if (this.id_7505 == Cls_050.id_1075) {
                        float var156 = Cls_295.id_1147.id_1295(13.0F).id_0250().id_4633("Configs", 13.0F);
                        float var35 = var145 + var156 + 10.0F;
                        float var36 = var152 - 1.0F;
                        float var37 = 110.0F;
                        float var38 = 16.0F;
                        if (Cls_066.id_1351(var35, var36, var37, var38, var1, var3)) {
                            this.focusOnly(this.id_7517);
                            this.id_7517.id_0230(var1, var3, var5);
                            return;
                        }

                        float var39 = var35 + var37 + 6.0F;
                        float var40 = var36;
                        float var41 = 16.0F;
                        if (Cls_066.id_1351(var39, var40, var41, var41, var1, var3)) {
                            if (var5 == Cls_402.id_0232) {
                                try {
                                    File var243 = new File(Cls_096.id_0220);
                                    if (!var243.exists()) {
                                        var243.mkdirs();
                                    }

                                    class_156.method_668().method_672(var243);
                                } catch (Exception var100) {
                                }
                            }

                            return;
                        }

                        float var42 = var39 + var41 + 6.0F;
                        float var43 = var36;
                        float var44 = 16.0F;
                        if (Cls_066.id_1351(var42, var43, var44, var44, var1, var3)) {
                            if (var5 == Cls_402.id_0232) {
                                if (this.id_4438) {
                                    this.id_7532 = true;
                                } else {
                                    this.id_4438 = true;
                                    this.id_7532 = false;
                                    this.id_7538.id_3293(0.0F);
                                    this.id_7550 = var145 + var150 / 2.0F - 72.5F;
                                    this.ClickGUIModule = var152 + 30.0F;
                                    this.id_4880.id_0268();
                                    this.id_4396.id_0268();
                                    this.focusOnly(this.id_4880);
                                }
                            }

                            return;
                        }
                    } else if (this.id_7505 == Cls_050.id_1076) {
                        float var157 = var145 + Cls_295.id_1147.id_1295(13.0F).id_0250().id_4633("Friends", 13.0F) + 8.0F;
                        float var168 = var152 - 1.0F;
                        float var179 = 16.0F;
                        if (Cls_066.id_1351(var157, var168, var179, var179, var1, var3)) {
                            if (var5 == Cls_402.id_0232) {
                                if (this.id_7528) {
                                    this.id_7533 = true;
                                } else {
                                    this.id_7528 = true;
                                    this.id_7533 = false;
                                    this.id_7539.id_3293(0.0F);
                                    this.id_7524 = var145 + 130.0F;
                                    this.id_1980 = var152 - 4.0F;
                                    this.id_7522.id_0268();
                                    this.focusOnly(this.id_7522);
                                }
                            }

                            return;
                        }
                    }

                    if (this.id_7505 == Cls_050.id_1074 && this.id_7508 != null) {
                        if (Cls_066.id_1351(var145, var152, 52.0, 16.0, var1, var3)) {
                            this.id_7505 = Cls_050.id_0454;
                            this.id_7573.clear();
                            this.id_7562 = null;
                            this.id_4063 = null;
                            this.id_7581 = null;
                        } else {
                            float var166 = var108 + 600.0F - 14.0F - 34.0F;
                            float var177 = var152 + 22.0F;
                            if (Cls_066.id_1351(var166, var177, 26.0, 14.0, var1, var3) && var5 == Cls_402.id_0232) {
                                this.id_7508.id_3015().id_3000();
                            } else {
                                for (Cls_113 var199 : this.id_7508.id_3015().id_1382()) {
                                    if (var199 instanceof Cls_575 var209 && this.id_3022.getOrDefault(var209, false)) {
                                        Float var219 = (Float)this.id_7578.get(var209);
                                        Float var230 = (Float)this.id_6036.get(var209);
                                        Float var240 = (Float)this.id_7579.get(var209);
                                        if (var219 != null && var230 != null && var240 != null) {
                                            float var251 = 15.0F;
                                            float var259 = var230 + 16.0F + 2.0F;
                                            float var267 = var209.id_1202().size() * var251 + 4.0F;
                                            if (Cls_066.id_1351(var219.floatValue(), var259, var240.floatValue(), var267, var1, var3) && var5 == Cls_402.id_0232) {
                                                float var275 = var259 + 2.0F;

                                                for (Cls_743 var290 : var209.id_1202()) {
                                                    if (Cls_066.id_1351(var219.floatValue(), var275, var240.floatValue(), var251, var1, var3)) {
                                                        var290.id_1416();
                                                        this.id_3022.put(var209, false);
                                                        return;
                                                    }

                                                    var275 += var251;
                                                }

                                                return;
                                            }
                                        }
                                    }
                                }

                                float var189 = var152 + 56.0F + 4.0F;
                                float var200 = (float)(-this.id_7514.id_1682());
                                float var210 = var189 + var200;

                                for (Cls_113 var231 : this.id_7508.id_3015().id_1382()) {
                                    if (var231.id_1936()) {
                                        float var241 = this.getRowHeight(var231);
                                        if (var231 instanceof Cls_214 var252) {
                                            if (Cls_066.id_1351(var145, var210, var150, var241, var1, var3) && var5 == Cls_402.id_0232) {
                                                var252.id_3000();
                                                return;
                                            }
                                        } else if (var231 instanceof Cls_366 var260) {
                                            float var316 = var145 + 10.0F;
                                            float var327 = var150 - 20.0F;
                                            float var337 = var210 + 22.0F;
                                            if (Cls_066.id_1351(var145 + 10.0F, var210 + 16.0F, var150 - 20.0F, 14.0, var1, var3) && var5 == Cls_402.id_0232) {
                                                float var346 = (float)((var1 - var316) / var327);
                                                var346 = Math.max(0.0F, Math.min(1.0F, var346));
                                                var260.id_2628(var260.id_2624() + var346 * (var260.id_2625() - var260.id_2624()));
                                                this.id_7562 = var260;
                                                return;
                                            }
                                        } else if (var231 instanceof Cls_528 var268) {
                                            float var315 = var145 + 10.0F;
                                            float var326 = var150 - 20.0F;
                                            float var336 = var210 + 22.0F;
                                            if (Cls_066.id_1351(var315, var336 - 6.0, var326, 14.0, var1, var3) && var5 == Cls_402.id_0232) {
                                                float var345 = class_3532.method_15363((float)((var1 - var315) / var326), 0.0F, 1.0F);
                                                float var352 = var268.id_2248() + var345 * (var268.id_2254() - var268.id_2248());
                                                float var357 = Math.abs(var352 - var268.id_3350());
                                                float var362 = Math.abs(var352 - var268.id_7619());
                                                this.id_4063 = var268;
                                                this.id_7580 = var357 <= var362 ? 1 : 2;
                                                if (this.id_7580 == 1) {
                                                    var268.id_5504(Math.min(var352, var268.id_7619()));
                                                } else {
                                                    var268.id_7622(Math.max(var352, var268.id_3350()));
                                                }

                                                return;
                                            }
                                        } else if (var231 instanceof Cls_575 var276) {
                                            Float var314 = (Float)this.id_7578.get(var276);
                                            Float var325 = (Float)this.id_6036.get(var276);
                                            Float var335 = (Float)this.id_7579.get(var276);
                                            if (var314 != null
                                                && var325 != null
                                                && var335 != null
                                                && Cls_066.id_1351(var314.floatValue(), var325.floatValue(), var335.floatValue(), 16.0, var1, var3)
                                                && var5 == Cls_402.id_0232) {
                                                this.id_3022.put(var276, !this.id_3022.getOrDefault(var276, false));
                                                return;
                                            }
                                        } else if (var231 instanceof Cls_019 var284) {
                                            float var313 = var145 + 10.0F;
                                            float var324 = var210 + 18.0F;
                                            float var334 = 16.0F;
                                            float var344 = var145 + var150 - 10.0F;

                                            for (Cls_658 var356 : var284.id_0533()) {
                                                String var361 = this.formatSettingName(var356.getName());
                                                float var366 = Cls_295.id_2372.id_1295(7.5F).id_0234(var361) + 14.0F;
                                                if (var313 + var366 > var344) {
                                                    var313 = var145 + 10.0F;
                                                    var324 += var334 + 4.0F;
                                                }

                                                if (Cls_066.id_1351(var313, var324, var366, var334, var1, var3) && var5 == Cls_402.id_0232) {
                                                    var356.id_0577();
                                                    return;
                                                }

                                                var313 += var366 + 5.0F;
                                            }
                                        } else if (var231 instanceof Cls_682 var291) {
                                            float var309 = 110.0F;
                                            float var321 = 16.0F;
                                            float var331 = var145 + var150 - var309 - 10.0F;
                                            float var341 = var210 + (var241 - var321) / 2.0F;
                                            if (Cls_066.id_1351(var331, var341, var309, var321, var1, var3) && var5 == Cls_402.id_0232) {
                                                this.id_7581 = var291;
                                                return;
                                            }
                                        } else if (var231 instanceof Cls_742 var295) {
                                            float var310 = var150 - 20.0F;
                                            float var322 = 20.0F;
                                            float var332 = var145 + 10.0F;
                                            float var342 = var210 + 4.0F;
                                            if (Cls_066.id_1351(var332, var342, var310, var322, var1, var3) && var5 == Cls_402.id_0232) {
                                                if (var295.id_7624() != null) {
                                                    var295.id_7624().run();
                                                }

                                                return;
                                            }
                                        } else if (var231 instanceof Cls_208 var299) {
                                            if (this.id_7553 == var299) {
                                                float var311 = var210 + 30.0F;
                                                float var323 = var145 + 18.0F;
                                                float var333 = var311 + 8.0F;
                                                float var343 = var150 - 36.0F;
                                                float var350 = 56.0F;
                                                float var355 = var323;
                                                float var360 = var333 + var350 + 5.0F;
                                                float var365 = var343;
                                                float var368 = 8.0F;
                                                float var369 = var360 + var368 + 4.0F;
                                                float var370 = 8.0F;
                                                if (Cls_066.id_1351(var323, var333, var343, var350, var1, var3) && var5 == Cls_402.id_0232) {
                                                    this.id_6375 = 0;
                                                    this.id_7554[1] = class_3532.method_15363(((float)var1 - var323) / var343, 0.0F, 1.0F);
                                                    this.id_7554[2] = 1.0F - class_3532.method_15363(((float)var3 - var333) / var350, 0.0F, 1.0F);
                                                    int var373 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                                    var299.id_4152(new Cls_349(var373 >> 16 & 0xFF, var373 >> 8 & 0xFF, var373 & 0xFF, var299.id_0337().id_0326()));
                                                    return;
                                                }

                                                if (Cls_066.id_1351(var355, var360, var365, var368, var1, var3) && var5 == Cls_402.id_0232) {
                                                    this.id_6375 = 1;
                                                    this.id_7554[0] = class_3532.method_15363(((float)var1 - var355) / var365, 0.0F, 1.0F);
                                                    int var372 = Color.HSBtoRGB(this.id_7554[0], this.id_7554[1], this.id_7554[2]);
                                                    var299.id_4152(new Cls_349(var372 >> 16 & 0xFF, var372 >> 8 & 0xFF, var372 & 0xFF, var299.id_0337().id_0326()));
                                                    return;
                                                }

                                                if (var299.id_4151() && Cls_066.id_1351(var355, var369, var365, var370, var1, var3) && var5 == Cls_402.id_0232) {
                                                    this.id_6375 = 2;
                                                    float var371 = class_3532.method_15363(((float)var1 - var355) / var365, 0.0F, 1.0F);
                                                    var299.id_4152(new Cls_349(var299.id_0337().id_0349(), var299.id_0337().id_0325(), var299.id_0337().id_0352(), var371 * 255.0F));
                                                    return;
                                                }
                                            }

                                            if (Cls_066.id_1351(var145, var210, var150, 26.0, var1, var3) && var5 == Cls_402.id_0232) {
                                                if (this.id_7553 == var299) {
                                                    this.id_7553 = null;
                                                } else {
                                                    this.id_7553 = var299;
                                                    Cls_349 var312 = var299.id_0337();
                                                    Color.RGBtoHSB((int)var312.id_0349(), (int)var312.id_0325(), (int)var312.id_0352(), this.id_7554);
                                                }

                                                return;
                                            }
                                        } else if (var231 instanceof Cls_095 var304 && Cls_066.id_1351(var145, var210, var150, 26.0, var1, var3) && var5 == Cls_402.id_0232) {
                                            this.id_7555 = this.id_7555 == var304 ? null : var304;
                                            return;
                                        }

                                        var210 += var241 + 4.0F;
                                    }
                                }
                            }
                        }
                    } else {
                        if (var5 != Cls_402.id_0843) {
                            float var158 = var21 + var114 + 12.0F;
                            float var169 = 120.0F;
                            float var180 = var158;
                            float var191 = var152 - 2.0F;
                            if (Cls_066.id_1351(var180, var191, var169, 16.0, var1, var3) && var5 == Cls_402.id_0232) {
                                this.focusOnly(this.id_7517);
                                this.id_7517.id_0236(true);
                            }

                            this.id_7517.id_0230(var1, var3, var5);
                            this.id_4880.id_0230(var1, var3, var5);
                            this.id_2712.id_0230(var1, var3, var5);
                            this.id_4396.id_0230(var1, var3, var5);
                            this.id_7518.id_0230(var1, var3, var5);
                            this.id_7522.id_0230(var1, var3, var5);
                        }

                        if (this.id_7120 && this.id_7505 == Cls_050.id_1075 && !this.id_7529) {
                            float var159 = this.Cls_098;
                            float var170 = this.Cls_707;
                            float var181 = 250.0F;
                            float var192 = 184.0F;
                            if (Cls_066.id_1351(var159 + 50.0F, var170 + 30.0F, var181 - 62.0F, 16.0, var1, var3)) {
                                this.focusOnly(this.id_7519);
                                this.id_7519.id_0230(var1, var3, var5);
                                return;
                            }

                            if (Cls_066.id_1351(var159 + 50.0F, var170 + 50.0F, var181 - 62.0F, 16.0, var1, var3)) {
                                this.focusOnly(this.id_7520);
                                this.id_7520.id_0230(var1, var3, var5);
                                return;
                            }

                            if (Cls_066.id_1351(var159 + 50.0F, var170 + 70.0F, var181 - 62.0F, 16.0, var1, var3)) {
                                this.focusOnly(this.id_7521);
                                this.id_7521.id_0230(var1, var3, var5);
                                return;
                            }

                            if (Cls_066.id_1351(var159 + 50.0F, var170 + 90.0F, var181 - 62.0F, 16.0, var1, var3)) {
                                this.focusOnly(this.id_1790);
                                this.id_1790.id_0230(var1, var3, var5);
                                return;
                            }

                            if (Cls_066.id_1351(var159, var170, var181, 25.0, var1, var3) && !Cls_066.id_1351(var159 + var181 - 18.0F, var170 + 7.5, 10.0, 10.0, var1, var3)) {
                                this.id_0231 = true;
                                this.id_7531 = (float)var1 - var159;
                                this.id_6458 = (float)var3 - var170;
                                return;
                            }

                            if (Cls_066.id_1351(var159 + var181 - 18.0F, var170 + 7.5, 10.0, 10.0, var1, var3)) {
                                this.id_7529 = true;
                                return;
                            }

                            float var202 = var170 + 112.0F;
                            float var212 = var170 + 132.0F;
                            float var222 = 16.0F;
                            float var233 = (var181 - 30.0F) / 2.0F;
                            if (this.id_7530 != null && Cls_066.id_1351(var159 + 10.0F, var202, var233, var222, var1, var3)) {
                                String var250 = this.id_7519.id_0259().trim().replace("\"", "");
                                String var258 = this.id_7520.id_0259().trim();
                                String var266 = this.id_7521.id_0259().trim();
                                String var274 = this.id_1790.id_0259().trim().replace("\"", "");
                                List var282 = var266.isEmpty()
                                    ? Collections.emptyList()
                                    : Arrays.stream(var266.split(",")).map(String::trim).filter(Cls_445::deobf_lambda_onMouseClicked_26).collect(Collectors.toList());
                                if (!var250.isEmpty() && !var250.equalsIgnoreCase(this.id_7530.id_1233())) {
                                    this.renameSelectedConfig();
                                }

                                if (this.id_7530 != null) {
                                    this.id_7530.id_1239();
                                    this.id_7530.id_1241(var258, var282, var274);
                                    Moondlc.getInstance().getConfigManager().id_1393();
                                }

                                return;
                            }

                            if (Cls_066.id_1351(var159 + 20.0F + var233, var202, var233, var222, var1, var3)) {
                                this.renameSelectedConfig();
                                return;
                            }

                            if (this.id_7530 != null && Cls_066.id_1351(var159 + 10.0F, var212, var233, var222, var1, var3)) {
                                this.id_7530.id_1242();
                                return;
                            }

                            if (this.id_7530 != null && Cls_066.id_1351(var159 + 20.0F + var233, var212, var233, var222, var1, var3)) {
                                this.id_7530.id_1226();
                                Moondlc.getInstance().getConfigManager().id_1393();
                                this.id_7529 = true;
                                return;
                            }

                            if (Cls_066.id_1351(var159, var170, var181, var192, var1, var3)) {
                                return;
                            }

                            this.id_7529 = true;
                        }

                        if (this.id_4438 && this.id_7505 == Cls_050.id_1075 && !this.id_7532) {
                            float var10 = this.id_7550;
                            float var9 = this.ClickGUIModule;
                            float var8 = 145.0F;
                            float var7 = 82.0F;
                            float var160 = var8 - 17.0F;
                            float var171 = 14.0F;
                            if (Cls_066.id_1351(var10 + 8.5, var9 + 19.5, var160, var171, var1, var3)) {
                                this.focusOnly(this.id_4880);
                                this.id_4880.id_0230(var1, var3, var5);
                                return;
                            }

                            if (Cls_066.id_1351(var10 + 8.5, var9 + 36.5, var160, var171, var1, var3)) {
                                this.focusOnly(this.id_4396);
                                this.id_4396.id_0230(var1, var3, var5);
                                return;
                            }

                            float var182 = var160;
                            float var193 = 14.0F;
                            float var203 = var10 + 8.5F;
                            float var213 = var9 + 54.5F;
                            if (Cls_066.id_1351(var203, var213, var182, var193, var1, var3)) {
                                String var229 = this.id_4880.id_0259().trim();
                                String var239 = this.id_4396.id_0259().trim();
                                List var249 = var239.isEmpty()
                                    ? Collections.emptyList()
                                    : Arrays.stream(var239.split(","))
                                        .map(String::trim)
                                        .filter(Cls_445::deobf_lambda_onMouseClicked_27)
                                        .limit(3L)
                                        .collect(Collectors.toList());
                                if (!var229.isEmpty()) {
                                    Moondlc.getInstance().getConfigManager().id_1386(var229, "", var249, "");
                                    this.id_4880.id_0268();
                                    this.id_4396.id_0268();
                                    Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, "Config created: " + var229);
                                }

                                this.id_7532 = true;
                                return;
                            }

                            float var223 = 5.5F;
                            float var234 = var10 + var8 - 9.5F;
                            float var244 = var9 + 4.5F;
                            if (Cls_066.id_1351(var234 - 1.5, var244 - 1.5, var223 + 3.0, var223 + 3.0, var1, var3)) {
                                this.id_7532 = true;
                                return;
                            }

                            if (Cls_066.id_1351(var10, var9, var8, 18.0, var1, var3)) {
                                this.id_7549 = true;
                                this.id_3483 = (float)var1 - var10;
                                this.id_5360 = (float)var3 - var9;
                                return;
                            }

                            if (Cls_066.id_1351(var10, var9, var8, var7, var1, var3)) {
                                return;
                            }
                        }

                        if (this.id_7528 && this.id_7505 == Cls_050.id_1076 && !this.id_7533) {
                            float var104 = this.id_7524;
                            float var103 = this.id_1980;
                            float var102 = 130.0F;
                            float var101 = 36.0F;
                            float var161 = var104 + var102 - 13.0F;
                            float var172 = var103 + 3.5F;
                            float var183 = 9.0F;
                            if (Cls_066.id_1351(var161 - 3.0F, var172 - 3.0F, var183 + 6.0F, var183 + 6.0F, var1, var3)) {
                                this.id_7533 = true;
                                return;
                            }

                            float var194 = var104 + 4.0F;
                            float var204 = var103 + 4.0F;
                            float var214 = var102 - 21.0F;
                            float var224 = 13.5F;
                            if (Cls_066.id_1351(var194, var204, var214, var224, var1, var3)) {
                                this.focusOnly(this.id_7522);
                                this.id_7522.id_0230(var1, var3, var5);
                                return;
                            }

                            if (Cls_066.id_1351(var104 + 4.0F, var103 + 18.0F, var102 - 8.0F, 16.0, var1, var3)) {
                                this.id_2925 = !this.id_2925;
                                return;
                            }

                            if (Cls_066.id_1351(var104, var103, var102, var101, var1, var3)) {
                                if (var5 == Cls_402.id_0232) {
                                    this.id_7525 = true;
                                    this.id_7526 = (float)var1 - var104;
                                    this.id_7527 = (float)var3 - var103;
                                }

                                return;
                            }
                        }

                        if (this.id_7505 == Cls_050.id_1075) {
                            List<Cls_060> var162 = Moondlc.getInstance().getConfigManager().id_1391();
                            String var173 = this.id_7517.id_0259().trim().toLowerCase();
                            if (!var173.isEmpty()) {
                                var162 = var162.stream().filter(varC -> Cls_445.deobf_lambda_onMouseClicked_28(var173, varC)).collect(Collectors.toList());
                            }

                            float var184 = 8.0F;
                            float var195 = (var150 - var184 * 2.0F) / 3.0F;
                            float var205 = 0.0F;
                            float var215 = (float)(-this.id_7513.id_1682());
                            float var225 = var152 + 20.0F;
                            float var235 = 390.0F - (var225 - var112) - 10.0F;
                            float var245 = 48.0F;
                            String var254 = Moondlc.getInstance().getConfigManager().id_1378();

                            for (Cls_060 var45 : new ArrayList<>(var162)) {
                                float var46 = var145 + var205 * (var195 + var184);
                                float var47 = var225 + var215;
                                if (var47 + var245 > var225 && var47 < var225 + var235) {
                                    boolean var48 = var45.id_1233().equalsIgnoreCase(var254);
                                    String var49 = var48 ? "Update" : "Load";
                                    float var50 = Cls_295.id_5527.id_1295(6.0F).id_0234("\ue0bd");
                                    float var51 = Cls_295.id_2372.id_1295(5.5F).id_0234(var49);
                                    float var52 = var50 + var51 + 10.0F;
                                    float var53 = 12.0F;
                                    float var54 = var46 + var195 - var52 - 6.0F;
                                    float var55 = var47 + 30.0F;
                                    float var56 = Cls_295.id_5527.id_1295(6.5F).id_0234("\ue058");
                                    float var57 = var54 - var56 - 6.0F;
                                    float var58 = var55 + 4.0F;
                                    if (Cls_066.id_1351(var54, var55, var52, var53, var1, var3)) {
                                        if (var5 == Cls_402.id_0232) {
                                            if (var48) {
                                                var45.id_1239();
                                                Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_0119, "Config updated: " + var45.id_1233());
                                            } else {
                                                var45.id_1242();
                                            }
                                        }

                                        return;
                                    }

                                    if (Cls_066.id_1351(var57 - 2.0F, var58 - 2.0F, var56 + 4.0F, 13.0, var1, var3)) {
                                        if (var5 == Cls_402.id_0232) {
                                            var45.id_1226();
                                            Moondlc.getInstance().getNotificationManager().id_1397(Cls_754.id_3476, "Config deleted: " + var45.id_1233());
                                        }

                                        return;
                                    }

                                    if (Cls_066.id_1351(var46, var47, var195, var245, var1, var3)) {
                                        if (var5 == Cls_402.id_0232) {
                                            var45.id_1242();
                                        } else if (var5 == Cls_402.id_5396) {
                                            this.openConfigActions(var45, (float)var1, (float)var3);
                                        }

                                        return;
                                    }
                                }

                                if (++var205 >= 3.0F) {
                                    var205 = 0.0F;
                                    var215 += var245 + var184;
                                }
                            }
                        }

                        if (this.id_7505 == Cls_050.id_1076) {
                            Cls_769 var163 = Moondlc.getInstance().getFriendManager();
                            List<String> var174 = var163.id_1107();
                            String var185 = this.id_7517.id_0259().trim().toLowerCase();
                            List<String> var196 = var174;
                            if (!var185.isEmpty()) {
                                var196 = var174.stream().filter(varS -> this.deobf_lambda_onMouseClicked_29(var185, var174, varS)).collect(Collectors.toList());
                            }

                            float var206 = 8.0F;
                            float var216 = (var150 - var206) / 2.0F;
                            float var226 = 0.0F;
                            float var236 = (float)(-this.id_7513.id_1682());
                            float var246 = 36.0F;
                            float var255 = var152 + 20.0F;
                            boolean var263 = false;

                            for (int var270 = 0; var270 < var196.size(); var270++) {
                                String var278 = (String)var196.get(var270);
                                int var286 = var174.indexOf(var278);
                                float var292 = var145 + var226 * (var216 + var206);
                                float var296 = var255 + var236;
                                if (Cls_066.id_1351(var292, var296, var216, var246, var1, var3)) {
                                    var263 = true;
                                }

                                if (var278.equals(this.id_7523)) {
                                    float var300 = 25.0F;
                                    float var305 = var292 + var300 + 8.0F;
                                    float var317 = var216 - (var305 - var292) - 20.0F;
                                    if (Cls_066.id_1351(var305, var296 + 1.5, var317, 14.0, var1, var3)) {
                                        this.focusOnly(this.id_0406);
                                        this.id_0406.id_0230(var1, var3, var5);
                                        return;
                                    }
                                }

                                float var301 = 9.5F;
                                float var306 = var292 + var216 - var301 - 6.5F - 2.0F;
                                float var318 = var296 + 5.5F - 2.0F;
                                if (Cls_066.id_1351(var306, var318, var301 + 4.0, var301 + 4.0, var1, var3)) {
                                    var163.id_7625(var278);
                                    id_7593.remove(var278);
                                    id_7594.remove(var278);
                                    this.saveFriendMeta();
                                    if (var278.equals(this.id_7523)) {
                                        this.id_7523 = null;
                                    }

                                    return;
                                }

                                float var328 = 25.0F;
                                float var338 = var292 + var328 + 8.0F;
                                String var348 = this.getFriendDisplayName(var278, var286);
                                float var353 = Cls_295.id_1147.id_1295(8.5F).id_0234(var348);
                                float var358 = var338 + var353 + 3.5F;
                                float var363 = var296 + 5.0F;
                                float var59 = 7.5F;
                                if (Cls_066.id_1351(var358 - 2.0, var363 - 2.0, var59 + 4.0, var59 + 4.0, var1, var3)) {
                                    this.id_7523 = var278;
                                    this.setFieldText(this.id_0406, var348);
                                    this.focusOnly(this.id_0406);
                                    this.id_0406.id_0236(true);
                                    return;
                                }

                                if (++var226 >= 2.0F) {
                                    var226 = 0.0F;
                                    var236 += var246 + var206;
                                }
                            }

                            if (this.id_7523 != null) {
                                String var271 = this.id_0406.id_0259().trim();
                                if (!var271.isEmpty()) {
                                    id_7593.put(this.id_7523, var271);
                                } else {
                                    id_7593.remove(this.id_7523);
                                }

                                this.saveFriendMeta();
                                this.id_7523 = null;
                                this.id_0406.id_0236(false);
                            }

                            if (!var263 && var5 == Cls_402.id_0232 && !this.id_7528 && Cls_066.id_1351(var145, var152 + 20.0, var150, 350.0, var1, var3)) {
                                this.id_7528 = true;
                                this.id_7533 = false;
                                this.id_7539.id_3293(0.0F);
                                this.id_7524 = var145 + 130.0F;
                                this.id_1980 = var152 - 4.0F;
                                this.id_7522.id_0268();
                                this.focusOnly(this.id_7522);
                                return;
                            }
                        }

                        if (this.id_7505 == Cls_050.id_0454) {
                            float var164 = 16.0F;
                            float var175 = this.id_7588.id_0228();
                            float var186 = (var150 - 6.0F) / 2.0F;
                            float var197 = (var150 - var164) * 0.44F;
                            boolean var207 = this.id_7586 != null || var175 > 0.001F;
                            float var217 = var145;
                            float var227 = var152 + 38.0F;
                            float var237 = var207 ? var186 + (var197 - var186) * var175 : var150;
                            float var247 = 390.0F - (var227 - var112) - 10.0F;
                            boolean var256 = var207;
                            if (Cls_066.id_1351(var217, var227, var237, var247, var1, var3)) {
                                boolean var265 = !this.id_7517.id_0259().trim().isEmpty();
                                List<Cls_160> var273;
                                if (var265) {
                                    var273 = new ArrayList<>();

                                    for (Cls_539 var288 : this.id_7516) {
                                        var273.addAll(var288.id_7602());
                                    }
                                } else {
                                    Cls_539 var6 = this.id_7516.stream().filter(this::deobf_lambda_onMouseClicked_30).findFirst().orElse(null);
                                    var273 = var6 != null ? var6.id_7602() : Collections.emptyList();
                                }

                                if (!var273.isEmpty()) {
                                    int var281 = var256 ? 1 : 2;
                                    float var289 = var256 ? var237 : (var237 - 6.0F) / 2.0F;
                                    float var294 = 0.0F;
                                    float var298 = (float)(-this.id_7513.id_1682());

                                    for (Cls_160 var308 : var273) {
                                        if (!this.searchHides(var308)) {
                                            float var320 = var217 + var294 * (var289 + 6.0F);
                                            float var330 = var227 + var298;
                                            float var340 = 34.0F;
                                            var308.id_7613(var320, var330, var289, var340);
                                            if (var330 + var340 > var227 && var330 < var227 + var247 && Cls_066.id_1351(var320, var330, var289, var340, var1, var3)) {
                                                var308.id_0230(var1, var3, var5);
                                                return;
                                            }

                                            if (++var294 >= var281) {
                                                var294 = 0.0F;
                                                var298 += 40.0F;
                                            }
                                        }
                                    }
                                }

                                return;
                            }
                        }

                        if (this.id_7505 == Cls_050.id_1077 && var5 == Cls_402.id_0232) {
                            Cls_305 var165 = Cls_305.id_3012();
                            float var176 = var21 + var114 + 12.0F;
                            float var187 = 541.0F;
                            float var198 = var112 + 14.0F;
                            float var208 = var198 + 20.0F;
                            float var218 = 8.0F;
                            float var228 = Math.round((var187 - var218 * 2.0F) * 0.31F);
                            float var238 = Math.round((var187 - var218 * 2.0F) * 0.38F);
                            float var248 = var187 - var218 * 2.0F - var228 - var238;
                            float var257 = var176;
                            float var264 = var176 + var228 + var218;
                            float var272 = var264 + var238 + var218;
                            float var279 = var208;
                            float var287 = var208;
                            float var293 = var208;
                            float var297 = (var228 - 26.0F) / 2.0F;
                            float var302 = 36.0F;
                            float var307 = var257 + 10.0F;
                            float var319 = var279 + 33.0F;
                            float var329 = var307 + var297 + 6.0F;
                            if (Cls_066.id_1351(var307, var319, var297, var302, var1, var3)) {
                                var165.id_5677(false);
                                return;
                            }

                            if (Cls_066.id_1351(var329, var319, var297, var302, var1, var3)) {
                                var165.id_5677(true);
                                return;
                            }

                            float var339 = 84.0F;
                            float var349 = var257;
                            float var354 = var279 + var339 + 8.0F;
                            float var359 = var349 + 10.0F;
                            float var364 = var354 + 34.0F;
                            float var367 = var364 + 4.0F;
                            float var60 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Speed", 7.0F);
                            String var61 = (int)var165.id_5672() + "ms";
                            float var62 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var61, 6.5F);
                            float var63 = var359 + var60 + 6.0F;
                            float var64 = var349 + var228 - 10.0F - var62 - 6.0F;
                            float var65 = Math.max(10.0F, var64 - var63);
                            if (Cls_066.id_1351(var63 - 4.0F, var367 - 6.0F, var65 + 8.0F, 15.0, var1, var3)) {
                                float var374 = (float)Math.max(0.0, Math.min(1.0, (var1 - var63) / var65));
                                var165.id_5521(10.0F + var374 * 290.0F);
                                this.id_7584 = true;
                                return;
                            }

                            float var66 = var264 + 10.0F;
                            float var67 = var287 + 34.0F;
                            Cls_349[] var68 = Cls_305.id_5666;
                            float var69 = (var238 - 20.0F - 12.0F * var68.length) / Math.max(1, var68.length - 1);

                            for (int var70 = 0; var70 < var68.length; var70++) {
                                float var71 = var66 + var70 * (12.0F + var69);
                                if (Cls_066.id_1351(var71 - 2.0F, var67 - 2.0F, 16.0, 16.0, var1, var3)) {
                                    var165.id_5674(var68[var70]);
                                    return;
                                }
                            }

                            float var375 = var264 + 10.0F;
                            float var376 = var287 + 52.0F;
                            float var72 = (var238 - 26.0F) / 2.0F;
                            if (Cls_066.id_1351(var375, var376 + 8.0F, var72, 15.0, var1, var3)) {
                                boolean var378 = false;

                                for (Cls_115 var384 : this.id_7515) {
                                    if ("Primary Accent".equals(var384.id_2381()) && var384.id_2384()) {
                                        var384.id_2382(false);
                                        var378 = true;
                                    }
                                }

                                if (!var378) {
                                    this.id_7515.clear();
                                    Cls_115 var382 = new Cls_115(var375, var376 + 28.0F, 2.0F, false, var165.Cls_757(), "Primary Accent");
                                    this.id_7515.add(var382);
                                }

                                return;
                            }

                            if (Cls_066.id_1351(var375 + var72 + 6.0F, var376 + 8.0F, var72, 15.0, var1, var3)) {
                                boolean var377 = false;

                                for (Cls_115 var383 : this.id_7515) {
                                    if ("Secondary Accent".equals(var383.id_2381()) && var383.id_2384()) {
                                        var383.id_2382(false);
                                        var377 = true;
                                    }
                                }

                                if (!var377) {
                                    this.id_7515.clear();
                                    Cls_115 var380 = new Cls_115(var375 + var72 + 6.0F, var376 + 28.0F, 2.0F, false, var165.id_4525(), "Secondary Accent");
                                    this.id_7515.add(var380);
                                }

                                return;
                            }

                            float var73 = var264 + var238 - 28.0F;
                            float var74 = var376 + 27.0F;
                            if (Cls_066.id_1351(var73, var74, 20.0, 11.0, var1, var3)) {
                                var165.id_2372(!var165.id_5675());
                                return;
                            }

                            float var75 = var293 + 32.0F;
                            float var76 = 18.0F;
                            float var77 = (var248 - 23.0F) / 2.0F;
                            Cls_703[] var78 = Cls_703.values();

                            for (int var79 = 0; var79 < var78.length; var79++) {
                                float var80 = var272 + 10.0F + var79 * (var77 + 3.0F);
                                if (Cls_066.id_1351(var80, var75, var77, var76, var1, var3)) {
                                    var165.id_5668(var78[var79]);
                                    return;
                                }
                            }

                            float var385 = var272 + 10.0F;
                            float var386 = var293 + 54.0F;
                            float var81 = var386 + 4.0F;
                            float var82 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Speed", 7.0F);
                            String var83 = (int)var165.id_3553() + "ms";
                            float var84 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var83, 6.5F);
                            float var85 = var385 + var82 + 6.0F;
                            float var86 = var272 + var248 - 10.0F - var84 - 6.0F;
                            float var87 = Math.max(10.0F, var86 - var85);
                            if (Cls_066.id_1351(var85 - 4.0F, var81 - 6.0F, var87 + 8.0F, 15.0, var1, var3)) {
                                float var387 = (float)Math.max(0.0, Math.min(1.0, (var1 - var85) / var87));
                                var165.id_5676(100.0F + var387 * 900.0F);
                                this.id_5672 = true;
                                return;
                            }

                            float var88 = var272;
                            float var89 = var293 + 72.0F + 8.0F;
                            float var90 = var88 + 10.0F;
                            float var91 = var89 + 34.0F;
                            float var92 = var91 + 4.0F;
                            float var93 = Cls_295.id_2372.id_1295(7.0F).id_0250().id_4633("Opacity", 7.0F);
                            String var94 = (int)var165.id_5673() + "%";
                            float var95 = Cls_295.id_1294.id_1295(6.5F).id_0250().id_4633(var94, 6.5F);
                            float var96 = var90 + var93 + 6.0F;
                            float var97 = var88 + var248 - 10.0F - var95 - 6.0F;
                            float var98 = Math.max(10.0F, var97 - var96);
                            if (Cls_066.id_1351(var96 - 4.0F, var92 - 6.0F, var98 + 8.0F, 15.0, var1, var3)) {
                                float var99 = (float)Math.max(0.0, Math.min(1.0, (var1 - var96) / var98));
                                var165.id_1827(var99 * 100.0F);
                                this.Cls_090 = true;
                                return;
                            }

                            if (Cls_066.id_1351(var176, var198, var187, 460.0, var1, var3)) {
                                return;
                            }
                        }

                        if (var5 == Cls_402.id_0232 && Cls_066.id_1362(this.id_7509, var1, var3)) {
                            this.id_7512 = true;
                            this.id_7510 = (float)(var1 - this.id_7509.id_1363());
                            this.id_7511 = (float)(var3 - this.id_7509.AutoWebModule());
                        }

                        super.onMouseClicked(var1, var3, var5);
                    }
                }
            }
        }
    }

    public Cls_008 getSearchField() {
        return this.id_7517;
    }

    private static String[] a55folghjwioca(String var0) {
        return var0.split("\u0006\u001f", -1);
    }

    private static CallSite y7rw1c2jzq(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wbfaptso3k4 ^ var1.hashCode() ^ var5 + lnnd14l + var8 * -1853030513) + wbfaptso3k4) ^ lnnd14l
                );
            }

            String[] var9 = a55folghjwioca(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private Cls_008 mkField(String var1) {
        Cls_008 var2 = new Cls_008(Cls_295.id_2372.id_1295(7.0F));
        var2.id_0260(var1);
        return var2;
    }

    private void focusOnly(Cls_008 var1) {
        this.id_7517.id_0236(this.id_7517 == var1);
        this.id_4880.id_0236(this.id_4880 == var1);
        this.id_2712.id_0236(this.id_2712 == var1);
        this.id_4396.id_0236(this.id_4396 == var1);
        this.id_7518.id_0236(this.id_7518 == var1);
        this.id_7519.id_0236(this.id_7519 == var1);
        this.id_7520.id_0236(this.id_7520 == var1);
        this.id_7521.id_0236(this.id_7521 == var1);
        this.id_1790.id_0236(this.id_1790 == var1);
        this.id_7522.id_0236(this.id_7522 == var1);
        this.id_0406.id_0236(this.id_0406 == var1);
        this.id_7551.id_0236(this.id_7551 == var1);
        this.id_7552.id_0236(this.id_7552 == var1);
        if (var1 != null) {
            var1.id_0236(true);
        }
    }

    private boolean isTyping() {
        return mc.field_1755 != null && Cls_008.id_0194 != null && Cls_008.id_0194.id_0266();
    }

    private void render404(Cls_128 var1, float var2, float var3, float var4, float var5, String var6, float var7) {
        float var8 = var2 + var4 / 2.0F;
        float var9 = var3 + var5 / 2.0F;
        boolean var10 = Cls_305.id_3012().id_3013();
        Cls_349 var11 = (var10 ? id_5039 : id_2407).id_0251(var7);
        var1.drawTexture(Moondlc.id("textures/iconpack/404.png"), var8 - 18.0F, var9 - 36.0F, 36.0F, 36.0F, var11);
        var1.drawCenteredText(Cls_295.id_2372.id_1295(9.5F), var6, var8, var9 + 8.0F, var11);
        var1.drawCenteredText(Cls_295.id_1294.id_1295(7.5F), "Check back in the next update \ud83d\ude0e", var8, var9 + 22.0F, id_7488.id_0251(var7));
    }

    public List getWindows() {
        return this.id_4930;
    }
}
