package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1011;
import net.minecraft.class_10142;
import net.minecraft.class_1074;
import net.minecraft.class_1309;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_490;
import net.minecraft.class_745;
import net.minecraft.class_7923;
import net.minecraft.class_8573;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

public class Cls_716 extends class_437 implements Cls_525 {
    public final Cls_323 id_2465 = new Cls_323(400L, us.m0vy.moondlc.m0vyguard.Cls_086.Cls_060);
    public boolean Cls_077 = false;
    public Runnable id_6391 = null;
    private Cls_750 id_3676 = Cls_750.id_4796;
    private final Cls_323 id_10561 = new Cls_323(200L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1740);
    private float Cls_425 = 0.0F;
    private float id_10562 = 0.0F;
    private final EnumMap<Cls_750, Float> id_3011 = new EnumMap<>(Cls_750.class);
    private final EnumMap<Cls_750, Float> id_10563 = new EnumMap<>(Cls_750.class);
    private String id_10564 = "";
    private boolean id_10565 = false;
    private String id_1348 = "";
    private boolean id_10566 = false;
    private boolean id_10567 = false;
    private int id_10568 = 3;
    private boolean id_10569 = false;
    private String Cls_736 = "";
    private boolean id_10570 = false;
    private boolean id_8860 = false;
    private final Cls_323 id_3715 = new Cls_323(300L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1732);
    private String id_10121 = "";
    private boolean id_6934 = false;
    private float id_7465 = 0.0F;
    private float id_8306 = 0.0F;
    private final Map<String, class_745> id_9144 = new HashMap<>();
    private boolean id_10571 = false;
    private boolean BlockHighlightModule = false;
    private boolean Cls_702 = false;
    private String id_7108 = "";
    private int id_10572 = new Color(19, 105, 4).getRGB();
    private int id_6267 = new Color(0, 255, 21).getRGB();
    private int id_10573 = 0;
    private int id_10574 = 1;
    private int id_2812 = -1;
    private final float[] id_2739 = new float[]{0.31F, 0.92F, 0.82F};
    private final Cls_323 id_8943 = new Cls_323(300L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1732);
    private final Cls_323 id_8479 = new Cls_323(300L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1732);
    private final Cls_323 id_10575 = new Cls_323(350L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1740);
    private Cls_515 id_3364 = null;
    private String id_10576 = "";
    private boolean id_8695 = false;
    private float id_5310 = 0.0F;
    private float id_0566 = 0.0F;
    private final List<class_2248> id_7166 = new ArrayList<>();
    private final List id_9451 = new ArrayList();
    private final Map<Cls_513, Cls_323> id_5289 = new HashMap<>();
    private final Map<Cls_513, Boolean> id_0367 = new HashMap<>();
    private final Map<Cls_513, Cls_323> id_10577 = new HashMap<>();
    private final Map<Cls_211, Cls_323> id_10578 = new HashMap<>();
    private final Map<Object, Integer> id_6584 = new HashMap<>();
    private Cls_513 id_8254 = null;
    private long id_6702 = 0L;
    private Cls_211 id_10089 = null;
    private float Cls_086 = 0.0F;
    private boolean id_0125 = false;
    private Cls_207 id_9379 = null;
    private float[] id_8409 = new float[3];
    private float id_10579 = 0.0F;
    private float id_10580 = 0.0F;
    private float id_3085 = 0.0F;
    private int Cls_294 = -1;
    private boolean id_0071 = false;
    private final Cls_323 id_10581 = new Cls_323(300L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1732);
    private long id_8355 = 0L;
    private Cls_259 id_5738 = Cls_259.id_4219;
    private Cls_519 id_10582 = null;
    private Cls_513 id_0326 = null;
    private Cls_651 id_10583 = null;
    private static final int SwingAnimationModule = 760;
    private static final int id_10584 = 452;
    private static final int id_4388 = 135;
    private static final int id_10585 = 56;
    private static final int id_8378 = 48;
    private static final int id_10586 = 32;
    private static final int id_1702 = 128;
    private static final long id_7383 = 1250L;
    private static final float id_8117 = 84.0F;
    private static final float id_8324 = 66.0F;
    private static final int id_10587 = 14;
    private static final float id_10444 = 22.0F;
    private static final float id_6080 = 35.0F;
    private static final float id_10588 = 49.0F;
    private static final float id_0797 = 8.0F;
    private static final float id_9281 = 7.0F;
    private static final float Cls_817 = 122.0F;
    private static final float id_10589 = 84.0F;
    private static final float id_9072 = 184.0F;
    private static final float id_1607 = 118.0F;
    private static final float id_9885 = 8.0F;
    private static final float id_9641 = 28.0F;
    private static final float id_2659 = 62.0F;
    private static final float id_8954 = 99.0F;
    private static final float id_10590 = 9.0F;
    private static final String id_10591 = "0";
    private static final String id_7904 = "1";
    private static final String id_10592 = "2";
    private static final String id_3400 = "3";
    private static final String id_10593 = "4";
    private static final String id_8239 = "2";
    private static final String id_10594 = "5";
    private static final String id_8446 = "\uf002";
    private static final class_2960 id_10595 = class_2960.method_60655("moondlc", "textures/image/mainmenu/moon.png");
    private static final class_2960 id_10596 = class_2960.method_60655("moondlc", "textures/image/mainmenu/moon_outline_preview.png");
    private static final class_2960 id_5414 = class_2960.method_60656("textures/misc/unknown_server.png");
    private final LinkedHashMap id_10445 = new LinkedHashMap();
    private Cls_615 id_0347 = null;
    private int id_10480 = 0;
    private int id_6725 = 0;
    private int id_10597 = 0;

    public Cls_716() {
        super(class_2561.method_30163("FigmaMenuScreen"));

        for (class_2248 var2 : class_7923.field_41175) {
            if (var2 != class_2246.field_10124 && var2.method_8389() != null && !var2.method_9518().getString().contains("Air")) {
                this.id_7166.add(var2);
            }
        }

        this.id_7166.sort(Comparator.comparing(Cls_716::deobf_lambda_new_0));
        this.id_9451.addAll(this.id_7166);

        for (Cls_750 var4 : Cls_750.values()) {
            this.id_3011.put(var4, 0.0F);
            this.id_10563.put(var4, 0.0F);
        }
    }

    private static String deobf_lambda_new_0(class_2248 var0) {
        return var0.method_9518().getString();
    }

    public boolean method_25421() {
        return false;
    }

    public boolean method_25404(int var1, int var2, int var3) {
        if (class_437.method_25441() && var1 == 70) {
            this.id_10583 = null;
            this.Cls_702 = false;
            if (this.id_3364 != null) {
                this.id_8695 = true;
                this.id_10565 = false;
                this.id_10566 = false;
            } else if (this.id_3676 == Cls_750.id_10207 && this.BlockHighlightModule) {
                this.id_10565 = true;
                this.id_10566 = false;
                this.id_10570 = false;
            } else if (this.id_3676 == Cls_750.id_10207) {
                this.id_10566 = true;
                this.id_10565 = false;
                this.id_10570 = false;
            } else {
                this.id_10565 = true;
                this.id_10566 = false;
            }

            return true;
        } else {
            if (var1 == 256 && this.id_0326 != null && this.id_10582 == null) {
                this.id_0326.setKeyCode(-1);
                this.id_0326 = null;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            }

            if (var1 == 256 && this.id_10582 != null) {
                this.id_10582.id_8524(-1);
                this.id_10582 = null;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            }

            if (var1 == 256) {
                if (this.id_8860) {
                    this.id_8860 = false;
                    this.id_6934 = false;
                    Cls_580.id_2662(Cls_580.id_9254);
                    return true;
                } else if (this.id_10573 != 0) {
                    this.id_10573 = 0;
                    this.id_2812 = -1;
                    return true;
                } else if (this.Cls_702) {
                    this.Cls_702 = false;
                    return true;
                } else if (this.id_3676 == Cls_750.id_10207 && this.BlockHighlightModule) {
                    this.BlockHighlightModule = false;
                    this.Cls_425 = 0.0F;
                    this.id_10562 = 0.0F;
                    return true;
                } else if (this.id_10570) {
                    this.id_10570 = false;
                    return true;
                } else if (this.id_10566) {
                    this.id_10566 = false;
                    return true;
                } else if (this.id_10583 != null) {
                    this.id_10583 = null;
                    return true;
                } else if (this.id_10565) {
                    this.id_10565 = false;
                    return true;
                } else if (this.id_8695) {
                    this.id_8695 = false;
                    return true;
                } else {
                    this.method_25419();
                    return true;
                }
            } else if (this.id_8860 && this.id_6934) {
                if (var1 == 259) {
                    if (!this.id_10121.isEmpty()) {
                        this.id_10121 = this.id_10121.substring(0, this.id_10121.length() - 1);
                        Cls_580.id_9286(1.2F);
                    }
                } else if (var1 == 257 || var1 == 335) {
                    if (!this.id_10121.trim().isEmpty()) {
                        Moondlc.getInstance().getFriendManager().id_7603(this.id_10121.trim());
                        this.id_10121 = "";
                    }

                    this.id_8860 = false;
                    this.id_6934 = false;
                    Cls_580.id_2662(Cls_580.id_2663);
                }

                return true;
            } else if (this.id_3676 == Cls_750.id_10207 && this.BlockHighlightModule && this.Cls_702) {
                if (var1 == 259) {
                    if (!this.id_7108.isEmpty()) {
                        this.id_7108 = this.id_7108.substring(0, this.id_7108.length() - 1);
                        Cls_580.id_9286(1.2F);
                    }
                } else if (var1 == 257) {
                    this.createThemeFromDraft();
                }

                return true;
            } else if (this.id_10570) {
                if (var1 == 259) {
                    if (!this.Cls_736.isEmpty()) {
                        this.Cls_736 = this.Cls_736.substring(0, this.Cls_736.length() - 1);
                        Cls_580.id_9286(1.2F);
                    }
                } else if (var1 == 257) {
                    if (!this.Cls_736.trim().isEmpty()) {
                        Cls_067.id_0873().id_1240(this.Cls_736.trim());
                        this.id_10569 = false;
                        this.Cls_736 = "";
                        Cls_580.id_2662(Cls_580.id_9254);
                    }

                    this.id_10570 = false;
                }

                return true;
            } else if (this.id_10566) {
                if (var1 == 259) {
                    if (!this.id_1348.isEmpty()) {
                        this.id_1348 = this.id_1348.substring(0, this.id_1348.length() - 1);
                        Cls_580.id_9286(1.2F);
                    }
                } else if (var1 == 257) {
                    this.id_10566 = false;
                }

                return true;
            } else if (this.id_0326 != null && this.id_10582 == null) {
                int var6 = var1;
                if (var1 == 256 || var1 == 261) {
                    var6 = -1;
                }

                this.id_0326.setKeyCode(var6);
                this.id_0326 = null;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            } else if (this.id_10582 == null) {
                if (this.id_10583 != null) {
                    if (var1 == 259) {
                        String var5 = this.id_10583.id_6665();
                        this.id_10583.id_4409();
                        if (!var5.equals(this.id_10583.id_6665())) {
                            Cls_580.id_9286(1.2F);
                        }
                    } else if (var1 == 257) {
                        this.id_10583 = null;
                    }

                    return true;
                } else if (this.id_10565) {
                    if (var1 == 259) {
                        if (!this.id_10564.isEmpty()) {
                            this.id_10564 = this.id_10564.substring(0, this.id_10564.length() - 1);
                            Cls_580.id_9286(1.2F);
                        }
                    } else if (var1 == 257) {
                        this.id_10565 = false;
                    }

                    return true;
                } else if (this.id_3364 != null && this.id_8695) {
                    if (var1 == 259) {
                        if (!this.id_10576.isEmpty()) {
                            this.id_10576 = this.id_10576.substring(0, this.id_10576.length() - 1);
                            this.filterBlocks();
                            Cls_580.id_9286(1.2F);
                        }
                    } else if (var1 == 257) {
                        this.id_8695 = false;
                    }

                    return true;
                } else {
                    return super.method_25404(var1, var2, var3);
                }
            } else {
                int var4 = var1;
                if (var1 == 256 || var1 == 261) {
                    var4 = -1;
                }

                this.id_10582.id_8524(var4);
                this.id_10582 = null;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            }
        }
    }

    public void method_25394(class_332 var1, int var2, int var3, float var4) {
        if (!this.Cls_077 || !(this.id_2465.id_5323() <= 0.01F)) {
            this.id_6391 = () -> this.deobf_lambda_render_5(var1, var2, var3, var4);
            this.renderContent(var1, var2, var3, var4);
        }
    }

    public void method_25419() {
        this.startClosing();
        super.method_25419();
    }

    protected void method_25426() {
        this.Cls_077 = false;
        this.id_2465.id_3209(us.m0vy.moondlc.m0vyguard.Cls_086.Cls_060);
        this.id_2465.id_3027(0.0F);
        this.id_2465.id_5862(0.0F);
        this.id_2465.id_1625(true);
        this.id_10561.id_3027(this.getCategoryIndex(this.id_3676));
        this.id_10561.id_5862(this.getCategoryIndex(this.id_3676));
        this.id_10561.id_1625(true);
        this.id_0347 = null;
        this.id_10583 = null;
        this.id_10565 = false;
        this.id_8695 = false;
        this.id_1348 = "";
        this.id_10566 = false;
        this.id_10567 = false;
        this.id_10569 = false;
        this.Cls_736 = "";
        this.id_10570 = false;
        this.id_10571 = false;
        this.Cls_702 = false;
        this.id_10573 = 0;
        this.id_2812 = -1;
        this.id_8943.id_5856();
        this.id_8479.id_5856();
        this.id_0071 = false;
        this.id_9379 = null;
        this.Cls_294 = -1;
        this.id_10581.id_5856();
    }

    public boolean method_25402(double var1, double var3, int var5) {
        if (var5 >= 0 && var5 <= 4) {
            if (this.id_0326 != null && this.id_10582 == null) {
                this.id_0326.setKeyCode(var5);
                this.id_0326 = null;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            }

            if (this.id_10582 != null) {
                this.id_10582.id_8524(var5);
                this.id_10582 = null;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            }
        }

        int var6 = this.field_22789;
        int var7 = this.field_22790;
        float var8 = var6 * 0.9F / 760.0F;
        float var9 = var7 * 0.9F / 452.0F;
        float var10 = Math.min(0.85F, Math.min(var8, var9));
        float var11 = var10 * this.getClickGuiAnimationScale();
        float var12 = 760.0F * var11;
        float var13 = 452.0F * var11;
        float var14 = 135.0F * var11;
        float var15 = 56.0F * var11;
        float var16 = var6 / 2.0F - var12 / 2.0F;
        float var17 = var7 / 2.0F - var13 / 2.0F;
        int var18 = (int)var1;
        int var19 = (int)var3;
        if (this.id_8860) {
            float var61 = 110.0F * var11;
            float var63 = 57.0F * var11;
            float var66 = this.id_7465;
            float var68 = this.id_8306;
            if (var66 + var61 > var6 - 10.0F * var11) {
                var66 = var6 - var61 - 10.0F * var11;
            }

            if (var68 + var63 > var7 - 10.0F * var11) {
                var68 = var7 - var63 - 10.0F * var11;
            }

            float var71 = var68 + 10.0F * var11;
            if (id_5162.id_4027(var18, var19, var66 + 8.0F * var11, var71, 94.0F * var11, 19.0F * var11)) {
                this.id_6934 = true;
                Cls_580.id_2662(Cls_580.id_9254);
                return true;
            }

            float var77 = var68 + 35.0F * var11;
            if (id_5162.id_4027(var18, var19, var66 + 8.0F * var11, var77, 94.0F * var11, 13.0F * var11)) {
                if (!this.id_10121.trim().isEmpty()) {
                    Moondlc.getInstance().getFriendManager().id_7603(this.id_10121.trim());
                    this.id_10121 = "";
                }

                this.id_8860 = false;
                this.id_6934 = false;
                Cls_580.id_2662(Cls_580.id_2663);
                return true;
            } else {
                if (!id_5162.id_4027(var18, var19, var66, var68, var61, var63)) {
                    this.id_8860 = false;
                    this.id_6934 = false;
                    Cls_580.id_2662(Cls_580.id_9254);
                }

                return true;
            }
        } else {
            if (this.id_3676 == Cls_750.id_7914) {
                float var20 = var16 + var14 + 16.0F * var11;
                float var21 = var17 + var15 + 12.0F * var11;
                float var22 = var12 - var14 - 32.0F * var11;
                float var23 = var13 - var15 - 24.0F * var11;
                List var24 = Moondlc.getInstance().getFriendManager().id_1107();
                if (!var24.isEmpty()) {
                    float var25 = var21;
                    float var26 = var23;
                    float var27 = (var22 - 12.0F * var11) / 2.0F;
                    float var28 = 32.0F * var11;
                    float var29 = 12.0F * var11;
                    float var30 = 8.0F * var11;
                    float var31 = var25 + this.Cls_425;

                    for (int var32 = 0; var32 < var24.size(); var32++) {
                        String var33 = (String)var24.get(var32);
                        int var34 = var32 % 2;
                        int var35 = var32 / 2;
                        float var36 = var20 + var34 * (var27 + var29);
                        float var37 = var31 + var35 * (var28 + var30);
                        if (!(var37 + var28 < var25) && !(var37 > var25 + var26) && id_5162.id_4027(var18, var19, var36, var37, var27, var28) && var5 == 1) {
                            Moondlc.getInstance().getFriendManager().id_7625(var33);
                            Cls_580.id_2662(Cls_580.id_9254);
                            return true;
                        }
                    }
                }

                if (var5 == 0 && id_5162.id_4027(var18, var19, var20, var21, var22, var23)) {
                    this.id_7465 = var18;
                    this.id_8306 = var19;
                    this.id_8860 = true;
                    this.id_6934 = true;
                    Cls_580.id_2662(Cls_580.id_9254);
                    return true;
                }
            }

            float var60 = var16 + var12 - 130.0F * var11;
            float var62 = var17 + 18.0F * var11;
            if (id_5162.id_4027(var18, var19, var60, var62, 130.0F * var11, 24.0F * var11)) {
                this.id_10565 = true;
                this.id_3364 = null;
                this.id_8695 = false;
                this.id_10583 = null;
                return true;
            }

            this.id_10565 = false;
            float var64 = var17 + var15 + 32.0F * var11;
            Cls_750[] var67 = new Cls_750[]{Cls_750.id_4796, Cls_750.id_8500, Cls_750.id_8501, Cls_750.id_2421, Cls_750.id_8499};

            for (Cls_750 var83 : var67) {
                if (id_5162.id_4027(var18, var19, var16 + 8.0F * var11, var64, var14 - 16.0F * var11, 26.0F * var11)) {
                    this.BlockHighlightModule = false;
                    this.id_10571 = false;
                    this.id_10573 = 0;
                    this.id_2812 = -1;
                    this.Cls_702 = false;
                    this.selectCategory(var83);
                    this.id_3364 = null;
                    this.id_8695 = false;
                    this.id_10583 = null;
                    this.closeModuleColorPicker();
                    Cls_580.id_2662(Cls_580.id_9254);
                    return true;
                }

                var64 += 32.0F * var11;
            }

            var64 = var17 + var13 - 136.0F * var11;
            Cls_750[] var70 = new Cls_750[]{Cls_750.id_7914, Cls_750.id_10207};

            for (Cls_750 var88 : var70) {
                if (id_5162.id_4027(var18, var19, var16 + 8.0F * var11, var64, var14 - 16.0F * var11, 26.0F * var11)) {
                    this.BlockHighlightModule = false;
                    this.id_10571 = false;
                    this.id_10573 = 0;
                    this.id_2812 = -1;
                    this.Cls_702 = false;
                    this.selectCategory(var88);
                    this.id_3364 = null;
                    this.id_8695 = false;
                    this.id_10583 = null;
                    this.closeModuleColorPicker();
                    Cls_580.id_2662(Cls_580.id_9254);
                    return true;
                }

                var64 += 32.0F * var11;
            }

            if (this.id_0347 != null) {
                Cls_615 var74 = this.id_0347;
                int var80 = this.id_10480;
                int var85 = this.id_6725;
                int var89 = this.id_10597;
                float var92 = var74.Cls_060().id_5323();
                int var95 = Math.min(14, var74.Cls_276().size());
                int var98 = Math.max(0, var74.Cls_276().size() - var95);
                int var101 = class_3532.method_15340(this.id_6584.getOrDefault(var74, 0), 0, var98);
                float var107 = (var95 * 16 + 8) * var11;
                float var113 = var107 * var92;
                if (id_5162.id_4027(var18, var19, var80, var85, var89, var113)) {
                    for (int var119 = 0; var119 < var95; var119++) {
                        float var125 = var85 + (4.0F + var119 * 16.0F) * var11;
                        if (id_5162.id_4027(var18, var19, var80, var125, var89, 16.0F * var11)) {
                            var74.id_1221(((Cls_641)var74.Cls_276().get(var101 + var119)).getName());
                            var74.id_9542(false);
                            Cls_580.id_2662(Cls_580.id_9254);
                            return true;
                        }
                    }
                } else {
                    var74.id_9542(false);
                }
            }

            if (this.id_3676 == Cls_750.id_10207) {
                float var76 = var16 + var14 + 16.0F * var11;
                float var82 = var17 + var15 + 12.0F * var11;
                float var87 = var12 - var14 - 32.0F * var11;
                float var91 = var76 + var87 - 150.0F * var11;
                float var94 = 68.0F * var11;
                float var97 = var76 + (var87 - var94) / 2.0F;
                if (!this.BlockHighlightModule && id_5162.id_4027(var18, var19, var97, var82, var94, 34.0F * var11)) {
                    this.BlockHighlightModule = true;
                    this.id_10571 = false;
                    this.id_10573 = 0;
                    this.id_10566 = false;
                    this.id_10570 = false;
                    this.Cls_425 = 0.0F;
                    this.id_10562 = 0.0F;
                    Cls_580.id_2662(Cls_580.id_9254);
                    return true;
                }

                if (this.BlockHighlightModule) {
                    return this.handleThemesTabClick(var1, var3, var5, var16, var17, var12, var13, var14, var15, var11);
                }

                float var100 = var97 - var76 - 8.0F * var11;
                if (id_5162.id_4027(var18, var19, var76, var82, var100, 34.0F * var11)) {
                    this.id_10566 = true;
                    this.id_10570 = false;
                    return true;
                }

                this.id_10566 = false;

                for (int var103 = 0; var103 < 4; var103++) {
                    float var109 = var91 + var103 * 40.0F * var11;
                    if (id_5162.id_4027(var18, var19, var109, var82, 34.0F * var11, 34.0F * var11)) {
                        Cls_580.id_2662(Cls_580.id_9254);
                        if (var103 == 0) {
                            this.id_10569 = !this.id_10569;
                            this.id_10567 = false;
                            this.Cls_736 = "";
                        } else if (var103 == 1) {
                            class_156.method_668().method_672(new File(Cls_096.id_0220));
                        } else if (var103 != 2 && var103 == 3) {
                            this.id_10567 = !this.id_10567;
                            this.id_10569 = false;
                        }

                        return true;
                    }
                }

                if (this.id_10567) {
                    float var104 = 108.0F * var11;
                    float var110 = 80.0F * var11;
                    float var116 = var91 + 120.0F * var11 - var104 + 34.0F * var11;
                    float var122 = var82 + 38.0F * var11;
                    if (id_5162.id_4027(var18, var19, var116, var122, var104, var110)) {
                        for (int var130 = 0; var130 < 4; var130++) {
                            if (id_5162.id_4027(var18, var19, var116, var122 + (6.0F + var130 * 17.0F) * var11, var104, 14.0F * var11)) {
                                this.id_10568 = var130;
                                this.id_10567 = false;
                                Cls_580.id_2662(Cls_580.id_9254);
                                return true;
                            }
                        }

                        return true;
                    }

                    this.id_10567 = false;
                }

                if (this.id_10569) {
                    float var105 = 110.0F * var11;
                    float var111 = 57.0F * var11;
                    float var117 = var91;
                    float var123 = var82 + 38.0F * var11;
                    if (id_5162.id_4027(var18, var19, var117, var123, var105, var111)) {
                        float var129 = var123 + 10.0F * var11;
                        if (id_5162.id_4027(var18, var19, var117 + 8.0F * var11, var129, 94.0F * var11, 19.0F * var11)) {
                            this.id_10570 = true;
                            return true;
                        }

                        this.id_10570 = false;
                        float var134 = var123 + 35.0F * var11;
                        if (id_5162.id_4027(var18, var19, var117 + 8.0F * var11, var134, 94.0F * var11, 13.0F * var11)) {
                            if (!this.Cls_736.trim().isEmpty()) {
                                Cls_067.id_0873().id_1240(this.Cls_736.trim());
                                this.id_10569 = false;
                                this.Cls_736 = "";
                                Cls_580.id_2662(Cls_580.id_9254);
                            }

                            return true;
                        }

                        return true;
                    }

                    this.id_10569 = false;
                    this.id_10570 = false;
                }

                ArrayList<String> var106 = new ArrayList<>(Cls_067.id_0873().id_1392());
                if (!this.id_1348.isEmpty()) {
                    var106.removeIf(this::deobf_lambda_mouseClicked_11);
                }

                var106.sort(this::deobf_lambda_mouseClicked_12);
                float var112 = var82 + 46.0F * var11;
                byte var118 = 13;
                boolean var124 = var12 >= 600.0F * var11;
                float var128 = var124 ? (var87 - var118 * var11) / 2.0F : var87;
                float var133 = 64.0F * var11;
                float var136 = var112 + this.Cls_425;
                float var138 = var112 + this.Cls_425;

                for (int var140 = 0; var140 < var106.size(); var140++) {
                    String var142 = (String)var106.get(var140);
                    boolean var145 = !var124 || var136 <= var138;
                    float var148 = var145 ? var76 : var76 + var128 + var118 * var11;
                    float var152 = var145 ? var136 : var138;
                    if (id_5162.id_4027(var18, var19, var148, var152, var128, var133)) {
                        for (int var155 = 0; var155 < 3; var155++) {
                            float var158 = var148 + 64.0F * var11 + var155 * 24.0F * var11;
                            float var160 = var152 + 42.0F * var11;
                            float var170 = 18.0F * var11;
                            float var179 = 14.0F * var11;
                            if (id_5162.id_4027(var18, var19, var158, var160, var170, var179)) {
                                Cls_580.id_2662(Cls_580.id_9254);
                                if (var155 == 0) {
                                    Cls_067.id_0873().id_0874(var142);
                                } else if (var155 == 1) {
                                    Cls_067.id_0873().id_1240(var142);
                                } else if (var155 == 2 && !"default".equalsIgnoreCase(var142)) {
                                    Cls_067.id_0873().id_1227(var142);
                                }

                                return true;
                            }
                        }

                        return true;
                    }

                    if (var145) {
                        var136 += var133 + var118 * var11;
                    } else {
                        var138 += var133 + var118 * var11;
                    }
                }

                return true;
            } else {
                float var75 = var16 + var14 + 16.0F * var11;
                float var81 = var17 + var15 + 12.0F * var11;
                float var86 = var12 - var14 - 32.0F * var11;
                List var90 = this.getVisibleModules();
                byte var93 = 12;
                boolean var96 = var12 >= 600.0F * var11;
                float var99 = var96 ? (var86 - var93 * var11) / 2.0F : var86;
                float var102 = var81 + this.Cls_425;
                float var108 = var81 + this.Cls_425;

                for (int var114 = 0; var114 < var90.size(); var114++) {
                    Cls_513 var120 = (Cls_513)var90.get(var114);
                    boolean var126 = !var96 || var102 <= var108;
                    float var131 = var126 ? var75 : var75 + var99 + var93 * var11;
                    float var38 = var126 ? var102 : var108;
                    Cls_323 var39 = (Cls_323)this.id_5289.get(var120);
                    float var40 = var39 != null ? var39.id_5323() : 0.0F;
                    float var41 = 0.0F;
                    if (var40 > 0.01F) {
                        for (Cls_211 var43 : var120.getSettings()) {
                            if (var43.Cls_008()) {
                                var41 += (this.getSettingHeight(var43, var99 / var11) + 12.0F) * var11;
                            }
                        }

                        if (var41 > 0.0F) {
                            var41 += 8.0F * var11;
                        }
                    }

                    float var143 = 50.0F * var11;
                    float var146 = var143 + var41 * var40;
                    if (id_5162.id_4027(var18, var19, var131, var38, var99, var146)) {
                        if (id_5162.id_4027(var18, var19, var131, var38, var99, var143)) {
                            if (var5 == 0) {
                                String var150 = var120.getKeyCode() == -1 ? "NONE" : GLFW.glfwGetKeyName(var120.getKeyCode(), 0);
                                if (var150 == null) {
                                    var150 = "NONE";
                                }

                                float var153 = id_5619.id_9586.id_10598(var150, 11.0F * var11);
                                float var156 = Math.max(32.0F * var11, var153 + 10.0F * var11);
                                float var159 = var131 + var99 - 14.0F * var11 - 24.0F * var11 - 8.0F * var11 - var156;
                                float var169 = var38 + 16.0F * var11;
                                if (id_5162.id_4027(var18, var19, var159, var169, var156, 18.0F * var11)) {
                                    this.id_0326 = var120;
                                    this.id_10582 = null;
                                    this.id_10583 = null;
                                    return true;
                                }

                                float var178 = var131 + var99 - 36.0F * var11;
                                float var186 = var38 + 17.0F * var11;
                                float var190 = 24.0F * var11;
                                float var193 = 15.0F * var11;
                                if (id_5162.id_4027(var18, var19, var178, var186, var190, var193)) {
                                    var120.setToggled(!var120.isEnabled());
                                    Cls_580.id_2662(Cls_580.id_9252);
                                    return true;
                                }

                                var120.setToggled(!var120.isEnabled());
                                Cls_580.id_2662(Cls_580.id_9252);
                                return true;
                            }

                            if (var5 == 1) {
                                if (!this.hasVisibleSettings(var120)) {
                                    this.id_8254 = var120;
                                    this.id_6702 = System.currentTimeMillis() + 1250L;
                                    Cls_580.id_2662(Cls_580.id_9255);
                                    return true;
                                }

                                boolean var149 = this.id_0367.getOrDefault(var120, false);
                                this.id_0367.put(var120, !var149);
                                if (var149 && this.id_9379 != null && var120.getSettings().contains(this.id_9379)) {
                                    this.closeModuleColorPicker();
                                }

                                Cls_580.id_9272(Cls_580.id_2663, 0.8F, 1.3F);
                                return true;
                            }
                        }

                        if (var40 > 0.9F && var5 == 0) {
                            float var44 = var38 + var143 + 4.0F * var11;

                            for (Cls_211 var46 : var120.getSettings()) {
                                if (var46.Cls_008()) {
                                    float var47 = this.getSettingHeight(var46, var99 / var11) * var11;
                                    if (id_5162.id_4027(var18, var19, var131 + 14.0F * var11, var44, var99 - 28.0F * var11, var47)) {
                                        this.id_10583 = null;
                                        if (var46 instanceof Cls_414 var168) {
                                            var168.id_7058(!var168.id_6175());
                                            Cls_580.id_2662(Cls_580.id_9252);
                                            return true;
                                        }

                                        if (var46 instanceof Cls_136) {
                                            float var167 = var131 + var99 - 14.0F * var11 - 120.0F * var11;
                                            if (id_5162.id_4027(var18, var19, var167, var44 + 2.0F * var11, 84.0F * var11, 16.0F * var11)) {
                                                this.id_10089 = var46;
                                                this.Cls_086 = var131;
                                                this.closeModuleColorPicker();
                                                this.updateNumberSettingFromMouse((Cls_136)var46, var18, var167, 84.0F * var11);
                                                return true;
                                            }
                                        } else if (var46 instanceof Cls_109 var166) {
                                            float var177 = 120.0F * var11;
                                            float var185 = var131 + var99 - 14.0F * var11 - var177;
                                            float var189 = 66.0F * var11;
                                            if (id_5162.id_4027(var18, var19, var185, var44 + 2.0F * var11, var189, 16.0F * var11)) {
                                                this.id_10089 = var46;
                                                this.Cls_086 = var131;
                                                float var192 = (var166.id_2245() - var166.id_2247()) / (var166.id_2253() - var166.id_2247());
                                                float var194 = (var166.id_2249() - var166.id_2247()) / (var166.id_2253() - var166.id_2247());
                                                double var54 = var18 - var185;
                                                double var56 = Math.abs(var54 - var189 * var192);
                                                double var58 = Math.abs(var54 - var189 * var194);
                                                this.id_0125 = var56 < var58;
                                                this.closeModuleColorPicker();
                                                this.updateRangeSettingFromMouse(var166, var18, var185, var189);
                                                return true;
                                            }
                                        } else if (var46 instanceof Cls_615 var165) {
                                            float var176 = 110.0F * var11;
                                            float var184 = var131 + var99 - 14.0F * var11 - var176;
                                            if (id_5162.id_4027(var18, var19, var184, var44 + 2.0F * var11, var176, 16.0F * var11)) {
                                                var165.id_9542(!var165.id_9547());
                                                Cls_580.id_2662(Cls_580.id_9254);
                                                return true;
                                            }
                                        } else if (var46 instanceof Cls_329 var164) {
                                            float var175 = var131 + 14.0F * var11;
                                            float var183 = var44 + 20.0F * var11;

                                            for (Cls_375 var191 : var164.id_3175()) {
                                                float var53 = id_5619.id_10599.id_10598(var191.getName(), 10.0F * var11) + 12.0F * var11;
                                                if (var175 > var131 + 14.0F * var11 && var175 + var53 > var131 + var99 - 14.0F * var11) {
                                                    var175 = var131 + 14.0F * var11;
                                                    var183 += 20.0F * var11;
                                                }

                                                if (id_5162.id_4027(var18, var19, var175, var183, var53, 16.0F * var11)) {
                                                    var191.id_5896(!var191.Cls_128());
                                                    Cls_580.id_2662(Cls_580.id_9252);
                                                    return true;
                                                }

                                                var175 += var53 + 6.0F * var11;
                                            }
                                        } else if (var46 instanceof Cls_207 var163) {
                                            float var174 = 110.0F * var11;
                                            float var182 = var131 + var99 - 14.0F * var11 - var174;
                                            float var187 = this.getModuleColorPickerProgress(var163);
                                            if (var187 > 0.85F) {
                                                this.positionEmbeddedModuleColorPicker(var131, var99, var44, var11);
                                                if (this.handleModuleColorPickerClick(var1, var3, var5, var11)) {
                                                    return true;
                                                }
                                            }

                                            if (id_5162.id_4027(var18, var19, var182, var44 + 1.0F * var11, var174, 22.0F * var11)) {
                                                this.openModuleColorPicker(var163);
                                                return true;
                                            }
                                        } else if (var46 instanceof Cls_515 var162) {
                                            float var173 = 110.0F * var11;
                                            float var181 = var131 + var99 - 14.0F * var11 - var173;
                                            if (id_5162.id_4027(var18, var19, var181, var44 + 2.0F * var11, var173, 16.0F * var11)) {
                                                this.id_3364 = var162;
                                                this.id_8695 = true;
                                                return true;
                                            }
                                        } else if (!(var46 instanceof Cls_519 var48)) {
                                            if (var46 instanceof Cls_651 var161) {
                                                float var172 = 120.0F * var11;
                                                float var180 = var131 + var99 - 14.0F * var11 - var172;
                                                if (id_5162.id_4027(var18, var19, var180, var44 + 2.0F * var11, var172, 18.0F * var11)) {
                                                    this.id_10583 = var161;
                                                    return true;
                                                }
                                            }
                                        } else {
                                            String var49 = var48.id_6886();
                                            if (var49 == null || var49.isEmpty() || var49.equalsIgnoreCase("none")) {
                                                var49 = "NONE";
                                            }

                                            var49 = var49.toUpperCase();
                                            float var50 = id_5619.id_9586.id_10598(var49, 12.0F * var11);
                                            float var51 = Math.max(36.0F * var11, var50 + 12.0F * var11);
                                            float var52 = var131 + var99 - 14.0F * var11 - var51;
                                            if (id_5162.id_4027(var18, var19, var52, var44 + 2.0F * var11, var51, 18.0F * var11)) {
                                                this.id_10582 = var48;
                                                this.id_0326 = null;
                                                return true;
                                            }
                                        }
                                    }

                                    var44 += var47 + 12.0F * var11;
                                }
                            }
                        }
                    }

                    if (var126) {
                        var102 += var146 + var93 * var11;
                    } else {
                        var108 += var146 + var93 * var11;
                    }
                }

                if (this.id_3364 != null && this.id_10575.id_5323() > 0.9F) {
                    float var115 = 236.0F * var11;
                    float var121 = 312.0F * var11;
                    float var127 = var16 - var115 - 10.0F * var11;
                    float var132 = var17 + var15 + 10.0F * var11;
                    if (id_5162.id_4027(var18, var19, var127, var132, var115, var121)) {
                        this.id_10583 = null;
                        float var135 = var127 + 8.0F * var11;
                        float var137 = var132 + 8.0F * var11;
                        float var139 = var115 - 16.0F * var11;
                        float var141 = var121 - 16.0F * var11;
                        float var144 = var137 + 8.0F * var11;
                        if (id_5162.id_4027(var18, var19, var135 + 8.0F * var11, var144, var139 - 16.0F * var11, 20.0F * var11)) {
                            this.id_10565 = false;
                            this.id_8695 = true;
                            return true;
                        }

                        float var147 = var144 + 28.0F * var11;

                        for (int var151 = 0; var151 < this.id_9451.size(); var151++) {
                            class_2248 var154 = (class_2248)this.id_9451.get(var151);
                            float var157 = var147 + var151 * 26.0F * var11 + this.id_5310;
                            if (id_5162.id_4027(var18, var19, var135 + 8.0F * var11, var157, var139 - 16.0F * var11, 22.0F * var11)) {
                                this.id_3364.id_4547(var154);
                                Cls_580.id_2662(Cls_580.id_9254);
                                return true;
                            }
                        }

                        return true;
                    }

                    this.id_3364 = null;
                    this.id_8695 = false;
                }

                return super.method_25402(var1, var3, var5);
            }
        }
    }

    public boolean method_25406(double var1, double var3, int var5) {
        this.id_10089 = null;
        this.id_2812 = -1;
        this.Cls_294 = -1;
        return super.method_25406(var1, var3, var5);
    }

    public boolean method_25403(double var1, double var3, int var5, double var6, double var8) {
        int var10 = this.field_22789;
        int var11 = this.field_22790;
        float var12 = var10 * 0.9F / 760.0F;
        float var13 = var11 * 0.9F / 452.0F;
        float var14 = Math.min(0.85F, Math.min(var12, var13));
        float var15 = var14 * this.getClickGuiAnimationScale();
        int var16 = (int)var1;
        float var17 = 760.0F * var15;
        float var18 = 452.0F * var15;
        float var19 = 135.0F * var15;
        if (this.id_3676 == Cls_750.id_10207 && this.BlockHighlightModule && this.id_10573 != 0 && this.id_2812 >= 0) {
            float var28 = var10 / 2.0F - var17 / 2.0F;
            float var30 = var11 / 2.0F - var18 / 2.0F;
            float var32 = this.getThemeCreatorPanelX(var28, var17, var15);
            float var34 = this.getThemeCreatorPanelY(var30, var15);
            float var36 = this.getThemeColorPickerX(var32, var15);
            float var38 = this.getThemeColorPickerY(var34, var15);
            this.updateThemeColorFromMouse((float)var1, (float)var3, var36, var38, 184.0F * var15, var15);
            return true;
        } else if (this.id_9379 != null && this.Cls_294 >= 0) {
            this.updateModuleColorFromMouse((float)var1, (float)var3, var15);
            return true;
        } else if (this.id_10089 instanceof Cls_136 var27) {
            float var29 = var17 - var19 - 32.0F * var15;
            byte var31 = 12;
            boolean var33 = var17 >= 600.0F * var15;
            float var35 = var33 ? (var29 - var31 * var15) / 2.0F : var29;
            float var37 = this.Cls_086 + var35 - 14.0F * var15 - 120.0F * var15;
            this.updateNumberSettingFromMouse(var27, var16, var37, 84.0F * var15);
            return true;
        } else if (this.id_10089 instanceof Cls_109 var20) {
            float var21 = 120.0F * var15;
            float var22 = var17 - var19 - 32.0F * var15;
            byte var23 = 12;
            boolean var24 = var17 >= 600.0F * var15;
            float var25 = var24 ? (var22 - var23 * var15) / 2.0F : var22;
            float var26 = this.Cls_086 + var25 - 14.0F * var15 - var21;
            this.updateRangeSettingFromMouse(var20, var16, var26, 66.0F * var15);
            return true;
        } else {
            return super.method_25403(var1, var3, var5, var6, var8);
        }
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var9 = this.field_22789;
        int var10 = this.field_22790;
        float var11 = var9 * 0.9F / 760.0F;
        float var12 = var10 * 0.9F / 452.0F;
        float var13 = Math.min(0.85F, Math.min(var11, var12));
        float var14 = var13 * this.getClickGuiAnimationScale();
        float var15 = 760.0F * var14;
        float var16 = 452.0F * var14;
        float var17 = 135.0F * var14;
        float var18 = 56.0F * var14;
        float var19 = var9 / 2.0F - var15 / 2.0F;
        float var20 = var10 / 2.0F - var16 / 2.0F;
        int var21 = (int)var1;
        int var22 = (int)var3;
        if (this.id_0347 != null && this.id_0347.id_9547()) {
            Cls_615 var23 = this.id_0347;
            int var24 = Math.min(14, var23.Cls_276().size());
            int var25 = Math.max(0, var23.Cls_276().size() - var24);
            float var26 = (var24 * 16.0F + 8.0F) * var14;
            if (var25 > 0 && id_5162.id_4027(var21, var22, this.id_10480, this.id_6725, this.id_10597, var26)) {
                int var27 = this.id_6584.getOrDefault(var23, 0);
                int var28 = var7 < 0.0 ? 1 : (var7 > 0.0 ? -1 : 0);
                this.id_6584.put(var23, class_3532.method_15340(var27 + var28 * 3, 0, var25));
                return true;
            }
        }

        if (this.id_3364 != null && this.id_10575.id_5323() > 0.5F) {
            float var29 = 236.0F * var14;
            float var30 = 312.0F * var14;
            float var31 = var19 - var29 - 10.0F * var14;
            float var32 = var20 + var18 + 10.0F * var14;
            if (id_5162.id_4027(var21, var22, var31, var32, var29, var30)) {
                this.id_0566 = (float)(this.id_0566 + var7 * 24.0 * var14);
                return true;
            }
        }

        this.id_10562 = (float)(this.id_10562 + var7 * 24.0 * var14);
        return true;
    }

    public boolean method_25400(char var1, int var2) {
        if (this.id_8860 && this.id_6934) {
            if (this.id_10121.length() < 16 && this.isValidConfigNameCharacter(var1)) {
                this.id_10121 = this.id_10121 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_3676 == Cls_750.id_10207 && this.BlockHighlightModule && this.Cls_702) {
            if (this.id_7108.length() < 24 && this.isValidConfigNameCharacter(var1)) {
                this.id_7108 = this.id_7108 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10570) {
            if (this.Cls_736.length() < 32 && this.isValidConfigNameCharacter(var1)) {
                this.Cls_736 = this.Cls_736 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10566) {
            if (this.id_1348.length() < 48 && this.isValidInputCharacter(var1)) {
                this.id_1348 = this.id_1348 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10583 != null) {
            if (this.id_10583.id_6665().length() < 128 && this.isValidInputCharacter(var1)) {
                this.id_10583.id_9890(var1);
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_10565) {
            if (this.id_10564.length() < 48 && this.isValidInputCharacter(var1)) {
                this.id_10564 = this.id_10564 + var1;
                this.playTypingSound(var1);
            }

            return true;
        } else if (this.id_3364 != null && this.id_8695) {
            if (this.id_10576.length() < 48 && this.isValidInputCharacter(var1)) {
                this.id_10576 = this.id_10576 + var1;
                this.filterBlocks();
                this.playTypingSound(var1);
            }

            return true;
        } else {
            return super.method_25400(var1, var2);
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private int getCategoryIndex(Cls_750 var1) {
        return switch (id_7072.id_3505[var1.ordinal()]) {
            case 1 -> 0;
            case 2 -> 1;
            case 3 -> 2;
            case 4 -> 3;
            case 5 -> 4;
            case 6 -> 5;
            case 7 -> 6;
            default -> 0;
        };
    }

    private int getColorPickerControl(double var1, double var3, float var5, float var6, float var7, float var8) {
        float var9 = getColorPickerSquareX(var5, var8);
        float var10 = getColorPickerTrackWidth(var7, var8);
        if (id_5162.id_4027(var1, var3, var9, getColorPickerSquareY(var6, var8), var10, 62.0F * var8)) {
            return 0;
        } else {
            return id_5162.id_4027(var1, var3, var9, getColorPickerHueY(var6, var8), var10, 9.0F * var8) ? 1 : -1;
        }
    }

    private boolean deobf_lambda_renderConfigsTab_8(String var1) {
        return !var1.toLowerCase().contains(this.id_1348.toLowerCase());
    }

    private float getThemeCreatorPanelY(float var1, float var2) {
        return var1 + 21.0F * var2;
    }

    private void renderHsvColorPicker(Cls_108 var1, float var2, float var3, float var4, float[] var5, int var6, String var7, float var8, float var9, float var10) {
        float var11 = 118.0F * var9;
        float var12 = Math.max(0.0F, var10);
        var8 *= class_3532.method_15363(var12, 0.0F, 1.0F);
        class_4587 var13 = var1.method_51448();
        beginHudWidgetTransform(var13, var2, var3, var4, var11, var12);
        Cls_358.id_2236(var1.method_51448(), var2, var3, var4, var11, Cls_549.all(6.0F * var9), new Cls_259(32, 32, 32, (int)(var8 * 255.0F)));
        Cls_358.id_2236(var1.method_51448(), var2, var3, var4, var11, Cls_549.all(6.0F * var9), new Cls_259(22, 22, 22, (int)(var8 * 120.0F)));
        Cls_259 var14 = new Cls_259(var6).id_5177(var8 * 255.0F);
        Cls_358.id_2236(var1.method_51448(), var2 + 8.0F * var9, var3 + 6.0F * var9, 16.0F * var9, 16.0F * var9, Cls_549.all(4.0F * var9), var14);
        String var15 = this.formatThemeColor(var6);
        float var16 = id_5619.id_9586.id_10598(var15, 10.0F * var9);
        float var17 = var16 + 10.0F * var9;
        float var18 = var2 + var4 - 8.0F * var9 - var17;
        Cls_358.id_2236(var1.method_51448(), var18, var3 + 7.0F * var9, var17, 14.0F * var9, Cls_549.all(4.0F * var9), new Cls_259(32, 32, 32, (int)(var8 * 255.0F)));
        String var19 = this.ellipsizeEnd(var7, id_5619.id_9266, 11.0F * var9, Math.max(0.0F, var18 - var2 - 38.0F * var9));
        var1.drawText(id_5619.id_9266.id_9674(11.0F * var9), var19, var2 + 31.0F * var9, var3 + 9.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
        var1.drawText(id_5619.id_9586.id_9674(10.0F * var9), var15, var18 + 5.0F * var9, var3 + 10.0F * var9, new Cls_259(170, 170, 170, (int)(var8 * 255.0F)));
        float var20 = getColorPickerSquareX(var2, var9);
        float var21 = getColorPickerSquareY(var3, var9);
        float var22 = getColorPickerTrackWidth(var4, var9);
        float var23 = 62.0F * var9;
        Cls_259 var24 = Cls_259.id_5175(var5[0], 1.0F, 1.0F).id_5177(var8 * 255.0F);
        Cls_259 var25 = new Cls_259(255, 255, 255, (int)(var8 * 255.0F));
        Cls_259 var26 = new Cls_259(0, 0, 0, (int)(var8 * 255.0F));
        Cls_358.id_6283(var1.method_51448(), var20, var21, var22, var23, Cls_549.all(4.0F * var9), var25, var26, var26, var24);
        float var27 = var20 + var22 * var5[1];
        float var28 = var21 + var23 * (1.0F - var5[2]);
        float var29 = 8.0F * var9;
        Cls_358.id_2236(var1.method_51448(), var27 - var29 / 2.0F, var28 - var29 / 2.0F, var29, var29, Cls_549.all(var29 / 2.0F), this.themeAccent(var8 * 255.0F));
        float var30 = 4.0F * var9;
        Cls_358.id_2236(var1.method_51448(), var27 - var30 / 2.0F, var28 - var30 / 2.0F, var30, var30, Cls_549.all(var30 / 2.0F), var25);
        float var31 = var20;
        float var32 = getColorPickerHueY(var3, var9);
        float var33 = var22;
        float var34 = 9.0F * var9;
        Cls_358.id_2236(
            var1.method_51448(),
            var31 - 1.0F * var9,
            var32 - 1.0F * var9,
            var33 + 2.0F * var9,
            var34 + 2.0F * var9,
            Cls_549.all(4.0F * var9),
            new Cls_259(32, 32, 32, (int)(var8 * 255.0F))
        );
        byte var35 = 48;

        for (int var36 = 0; var36 < var35; var36++) {
            Cls_259 var37 = Cls_259.id_5175((float)var36 / (var35 - 1), 1.0F, 1.0F).id_5177(var8 * 255.0F);
            Cls_358.id_2238(var1.method_51448(), var31 + var36 * var33 / var35, var32, var33 / var35 + 0.45F, var34, var37);
        }

        float var39 = var31 + var33 * var5[0];
        Cls_358.id_2236(
            var1.method_51448(),
            var39 - 3.0F * var9,
            var32 - 2.0F * var9,
            6.0F * var9,
            var34 + 4.0F * var9,
            Cls_549.all(3.0F * var9),
            this.themeAccent(var8 * 255.0F)
        );
        Cls_358.id_2236(var1.method_51448(), var39 - 1.5F * var9, var32 - 1.0F * var9, 3.0F * var9, var34 + 2.0F * var9, Cls_549.all(1.5F * var9), var25);
        var13.method_22909();
    }

    private static void beginHudWidgetTransform(class_4587 var0, float var1, float var2, float var3, float var4, float var5) {
        float var6 = 0.5F + Math.max(0.0F, var5) * 0.5F;
        float var7 = var1 + var3 * 0.5F;
        float var8 = var2 + var4 * 0.5F;
        var0.method_22903();
        var0.method_46416(var7, var8, 0.0F);
        var0.method_22905(var6, var6, 1.0F);
        var0.method_46416(-var7, -var8, 0.0F);
    }

    private void updateModuleColorFromMouse(float var1, float var2, float var3) {
        if (this.id_9379 != null && this.Cls_294 >= 0 && !(var3 <= 0.0F)) {
            this.updateHsbFromMouse(this.id_8409, this.Cls_294, var1, var2, this.id_10579, this.id_10580, this.id_3085, var3);
            this.id_9379.id_4144(Color.HSBtoRGB(this.id_8409[0], this.id_8409[1], this.id_8409[2]));
        }
    }

    private void renderOpenDropdownOverlay(Cls_108 var1, float var2, float var3) {
        if (this.id_0347 != null) {
            Cls_615 var4 = this.id_0347;
            int var5 = this.id_10480;
            int var6 = this.id_6725;
            int var7 = this.id_10597;
            float var8 = var4.Cls_060().id_5323();
            int var9 = Math.min(14, var4.Cls_276().size());
            int var10 = Math.max(0, var4.Cls_276().size() - var9);
            int var11 = class_3532.method_15340(this.id_6584.getOrDefault(var4, 0), 0, var10);
            this.id_6584.put(var4, var11);
            float var12 = (var9 * 16 + 8) * var3;
            float var13 = var12 * var8;
            var1.method_44379(var5, var6 - 2, var5 + var7, (int)(var6 + var13 + 2.0F));
            Cls_358.id_2236(var1.method_51448(), var5, var6, var7, var12, Cls_549.all(4.0F * var3), new Cls_259(32, 32, 32, (int)(var2 * var8 * 255.0F)));
            Cls_358.id_2236(var1.method_51448(), var5, var6, var7, var12, Cls_549.all(4.0F * var3), new Cls_259(22, 22, 22, (int)(var2 * var8 * 255.0F)));

            for (int var14 = 0; var14 < var9; var14++) {
                int var15 = var11 + var14;
                Cls_641 var16 = (Cls_641)var4.Cls_276().get(var15);
                boolean var17 = var4.id_1205(var16.getName());
                Cls_259 var18 = var17 ? new Cls_259(255, 255, 255, (int)(var2 * var8 * 255.0F)) : new Cls_259(77, 77, 77, (int)(var2 * var8 * 255.0F));
                var1.drawText(id_5619.id_9266.id_9674(12.0F * var3), var16.getName(), var5 + 8.0F * var3, var6 + (4.0F + var14 * 16.0F) * var3, var18);
            }

            if (var10 > 0) {
                float var19 = var6 + 4.0F * var3;
                float var20 = var9 * 16.0F * var3;
                float var21 = Math.max(14.0F * var3, var20 * var9 / var4.Cls_276().size());
                float var22 = var19 + (var20 - var21) * var11 / var10;
                Cls_358.id_2236(var1.method_51448(), var5 + var7 - 3.0F * var3, var22, 1.5F * var3, var21, Cls_549.all(0.75F * var3), this.themeAccent(var2 * var8 * 210.0F));
            }

            var1.method_44380();
        }
    }

    private void drawVanillaConfigIcon(Cls_108 var1, float var2, float var3, float var4, class_2960 var5, float var6, float var7) {
        Cls_358.id_2236(var1.method_51448(), var2, var3, var4, var4, Cls_549.all(6.0F * var7), new Cls_259(255, 255, 255, (int)(12.0F * var6)));
        Cls_058.id_1196.id_6396(var1.method_51448(), var2, var3, var4, var4, 6.0F * var7, new Color(255, 255, 255, (int)(240.0F * var6)), 0.0F, 0.0F, 1.0F, 1.0F, var5);
    }

    private float getClickGuiAnimationScale() {
        return 0.5F + Math.max(0.0F, this.id_2465.id_5323()) * 0.5F;
    }

    private static float getColorPickerSquareY(float var0, float var1) {
        return var0 + 28.0F * var1;
    }

    private void updateThemeColorFromMouse(float var1, float var2, float var3, float var4, float var5, float var6) {
        if (this.id_10573 != 0 && this.id_2812 >= 0 && !(var6 <= 0.0F)) {
            this.updateHsbFromMouse(this.id_2739, this.id_2812, var1, var2, var3, var4, var5, var6);
            int var7 = Color.HSBtoRGB(this.id_2739[0], this.id_2739[1], this.id_2739[2]);
            if (this.id_10573 == 1) {
                this.id_10572 = var7;
            } else {
                this.id_6267 = var7;
            }
        }
    }

    private String resolveLauncherUuid(Cls_834 var1) {
        String var2 = this.normalizeUuid(var1.id_10600());
        if (!var2.isEmpty()) {
            return var2;
        } else {
            return this.field_22787 != null && this.field_22787.field_1724 != null ? this.field_22787.field_1724.method_5667().toString() : "";
        }
    }

    private float getThemeCreatorPanelX(float var1, float var2, float var3) {
        float var4 = 122.0F * var3;
        float var5 = var1 + var2 + 19.0F * var3;
        return var5 + var4 <= this.field_22789 - 4.0F ? var5 : var1 + var2 - var4 - 8.0F * var3;
    }

    private void rememberCurrentScroll() {
        this.id_3011.put(this.id_3676, this.Cls_425);
        this.id_10563.put(this.id_3676, this.id_10562);
    }

    private static boolean deobf_lambda_deleteTheme_7(String var0, Cls_439 var1) {
        return var1 != null && var1.id_1626() != null && var1.id_1626().getName().equalsIgnoreCase(var0);
    }

    private static Cls_323 deobf_lambda_updateAnimations_4(Cls_211 var0) {
        return new Cls_323(200L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1740);
    }

    private int deobf_lambda_mouseClicked_12(String var1, String var2) {
        Cls_803 var3 = Cls_067.id_0873().id_1412(var1);
        Cls_803 var4 = Cls_067.id_0873().id_1412(var2);
        switch (this.id_10568) {
            case 0:
                return var1.compareToIgnoreCase(var2);
            case 1:
                return var2.compareToIgnoreCase(var1);
            case 2:
                return Long.compare(var3.createdAt(), var4.createdAt());
            case 3:
            default:
                return Long.compare(var4.createdAt(), var3.createdAt());
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private id_3563 getCategoryIconFont(Cls_750 var1) {
        switch (id_7072.id_3505[var1.ordinal()]) {
            case 1:
            case 5:
            case 7:
                return id_5619.id_0429;
            default:
                return id_5619.id_9596;
        }
    }

    private float getThemeColorPickerY(float var1, float var2) {
        float var3 = var1 + 89.0F * var2;
        return class_3532.method_15363(var3, 4.0F, this.field_22790 - 118.0F * var2 - 4.0F);
    }

    private void drawPlayerPreviewModel(Cls_108 var1, float var2, float var3, float var4, float var5, class_1309 var6) {
        if (var6 != null && var1 != null) {
            float var7 = var6.field_6283;
            float var8 = var6.method_36454();
            float var9 = var6.method_36455();
            float var10 = var6.field_6241;
            float var11 = var6.field_6259;
            var6.field_6283 = 180.0F - var5;
            var6.method_36456(180.0F - var5);
            var6.method_36457(0.0F);
            var6.field_6241 = 180.0F - var5;
            var6.field_6259 = 180.0F - var5;
            Quaternionf var12 = new Quaternionf().rotationXYZ((float)Math.toRadians(5.0), (float)Math.toRadians(var5), (float)Math.toRadians(180.0));

            try {
                class_490.method_48472(var1, var2, var3, var4, new Vector3f(0.0F, 0.0F, 0.0F), var12, null, var6);
            } catch (Exception var14) {
            }

            var6.field_6283 = var7;
            var6.method_36456(var8);
            var6.method_36457(var9);
            var6.field_6241 = var10;
            var6.field_6259 = var11;
        }
    }

    private static Cls_323 deobf_lambda_updateAnimations_3(Cls_513 var0) {
        return new Cls_323(200L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1740);
    }

    private void renderThemeCreatorPanel(Cls_108 var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
        float var9 = this.id_8943.id_5323();
        float var10 = Math.max(0.0F, var9);
        var7 *= class_3532.method_15363(var10, 0.0F, 1.0F);
        float var11 = this.getThemeCreatorPanelX(var2, var4, var8);
        float var12 = this.getThemeCreatorPanelY(var3, var8);
        float var13 = 122.0F * var8;
        float var14 = 84.0F * var8;
        class_4587 var15 = var1.method_51448();
        beginHudWidgetTransform(var15, var11, var12, var13, var14, var10);
        Cls_358.id_2236(var1.method_51448(), var11, var12, var13, var14, Cls_549.all(5.0F * var8), new Cls_259(18, 18, 18, (int)(var7 * 255.0F)));
        float var16 = var11 + 5.0F * var8;
        float var17 = var12 + 5.0F * var8;
        float var18 = 112.0F * var8;
        float var19 = 17.0F * var8;
        Cls_358.id_2236(var1.method_51448(), var16, var17, var18, var19, Cls_549.all(2.0F * var8), new Cls_259(24, 24, 24, (int)(var7 * 255.0F)));
        String var20 = this.id_7108.isEmpty() && !this.Cls_702 ? "Enter theme name..." : this.id_7108 + (this.Cls_702 && System.currentTimeMillis() % 1000L > 500L ? "|" : "");
        var20 = this.fitTextFromEnd(var20, id_5619.id_9586, 7.75F * var8, var18 - 8.0F * var8);
        var1.drawText(
            id_5619.id_9586.id_9674(7.75F * var8),
            var20,
            var16 + 4.0F * var8,
            var17 + 4.5F * var8,
            this.id_7108.isEmpty() && !this.Cls_702 ? new Cls_259(103, 103, 103, (int)(var7 * 255.0F)) : new Cls_259(255, 255, 255, (int)(var7 * 255.0F))
        );
        float var21 = var12 + 27.0F * var8;
        float var22 = 54.0F * var8;
        float var23 = 23.0F * var8;
        float var24 = var11 + 5.0F * var8;
        float var25 = var11 + 63.0F * var8;
        Cls_358.id_2236(var1.method_51448(), var24, var21, var22, var23, Cls_549.all(4.0F * var8), new Cls_259(this.id_10572).id_5177(var7 * 255.0F));
        Cls_358.id_2236(var1.method_51448(), var25, var21, var22, var23, Cls_549.all(4.0F * var8), new Cls_259(this.id_6267).id_5177(var7 * 255.0F));
        if (this.id_10573 != 0) {
            float var26 = this.id_10573 == 1 ? var24 : var25;
            Cls_358.id_2240(var1.method_51448(), var26, var21, var22, var23, 1.0F * var8, Cls_549.all(4.0F * var8), new Cls_259(255, 255, 255, (int)(var7 * 230.0F)));
        }

        float var34 = var11 + 5.0F * var8;
        float var27 = var12 + 60.0F * var8;
        float var28 = 112.0F * var8;
        float var29 = 17.0F * var8;
        boolean var30 = id_5162.id_4027(var5, var6, var34, var27, var28, var29);
        Cls_358.id_2236(
            var1.method_51448(),
            var34,
            var27,
            var28,
            var29,
            Cls_549.all(2.0F * var8),
            var30 ? new Cls_259(28, 28, 28, (int)(var7 * 255.0F)) : new Cls_259(24, 24, 24, (int)(var7 * 255.0F))
        );
        var1.drawText(id_5619.id_9586.id_9674(7.75F * var8), "Click to confirm", var34 + 4.0F * var8, var27 + 4.5F * var8, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
        var15.method_22909();
        float var31 = this.id_8479.id_5323();
        if (var31 > 0.01F) {
            this.renderThemeColorPicker(var1, this.getThemeColorPickerX(var11, var8), this.getThemeColorPickerY(var12, var8), var7, var8, var31);
        }
    }

    private void createThemeFromDraft() {
        String var1 = this.id_7108.trim();
        String var2 = this.uniqueThemeName(var1.isEmpty() ? "Custom" : var1);
        Cls_736 var3 = new Cls_736(var2);

        for (Cls_774 var5 : var3.id_1636()) {
            if (var5.getName().equalsIgnoreCase("Primary")) {
                var5.id_1637(new Color(this.id_10572, true));
            } else if (var5.getName().equalsIgnoreCase("Secondary")) {
                var5.id_1637(new Color(this.id_6267, true));
            }
        }

        Cls_464.id_1642().id_1643(var3);
        Cls_411.id_1619().id_1620().add(new Cls_439(var3));
        Cls_126.getInstance().getThemeManager().id_1622();

        for (Cls_431 var7 : Cls_126.getInstance().getThemeManager().id_1623()) {
            if (var7.getName().equalsIgnoreCase(var2)) {
                Cls_126.getInstance().getThemeManager().id_1641(var7);
                break;
            }
        }

        this.id_7108 = "";
        this.id_10571 = false;
        this.Cls_702 = false;
        this.id_10573 = 0;
        this.id_2812 = -1;
        Cls_580.id_2662(Cls_580.id_9254);
    }

    private class_2960 getConfigServerIconTexture(Cls_803 var1) {
        if (var1.serverIconBase64() != null && !var1.serverIconBase64().isBlank()) {
            String var2 = var1.name().toLowerCase(Locale.ROOT) + ":" + var1.serverIconBase64().hashCode();
            class_8573 var3 = (class_8573)this.id_10445.get(var2);
            if (var3 != null) {
                return var3.method_52201();
            }

            try {
                byte[] var4 = Base64.getDecoder().decode(var1.serverIconBase64());
                var3 = class_8573.method_52202(class_310.method_1551().method_1531(), "moondlc-config-" + var2);
                var3.method_52199(class_1011.method_49277(var4));
                this.id_10445.put(var2, var3);
                return var3.method_52201();
            } catch (Throwable var5) {
                return null;
            }
        } else {
            return null;
        }
    }

    private void renderThemeColorPicker(Cls_108 var1, float var2, float var3, float var4, float var5, float var6) {
        int var7 = this.id_10574 == 1 ? this.id_10572 : this.id_6267;
        String var8 = this.id_10574 == 1 ? "Primary color" : "Secondary color";
        this.renderHsvColorPicker(var1, var2, var3, 184.0F * var5, this.id_2739, var7, var8, var4, var5, var6);
    }

    private static Boolean deobf_lambda_updateAnimations_2(Cls_513 var0) {
        return false;
    }

    private static float getColorPickerSquareX(float var0, float var1) {
        return var0 + 8.0F * var1;
    }

    private static Cls_323 deobf_lambda_updateAnimations_1(Cls_513 var0) {
        return new Cls_323(250L, us.m0vy.moondlc.m0vyguard.Cls_086.id_1740);
    }

    private void drawThemeWaveFeather(Matrix4f var1, float[] var2, float[] var3, float[] var4, float[] var5, Cls_259 var6, Cls_259 var7, float var8, float var9) {
        int var10 = var2.length - 1;
        class_287 var11 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27379, class_290.field_1576);
        float var12 = 1.45F * var8;
        float var13 = 0.18F * var8;
        float var14 = 0.62F * var8;

        for (int var15 = 0; var15 < var10; var15++) {
            int var16 = var15 + 1;
            Cls_259 var17 = Cls_259.id_5180(var6, var7, (float)var15 / var10).id_5177(var9 * 255.0F);
            Cls_259 var18 = Cls_259.id_5180(var6, var7, (float)var16 / var10).id_5177(var9 * 255.0F);
            Cls_259 var19 = var17.id_5167(0);
            Cls_259 var20 = var18.id_5167(0);
            float var21 = var2[var15] - var4[var15] * var12;
            float var22 = var3[var15] - var5[var15] * var12;
            float var23 = var2[var16] - var4[var16] * var12;
            float var24 = var3[var16] - var5[var16] * var12;
            float var25 = var2[var15] - var4[var15] * var13;
            float var26 = var3[var15] - var5[var15] * var13;
            float var27 = var2[var16] - var4[var16] * var13;
            float var28 = var3[var16] - var5[var16] * var13;
            float var29 = var2[var15] + var4[var15] * var14;
            float var30 = var3[var15] + var5[var15] * var14;
            float var31 = var2[var16] + var4[var16] * var14;
            float var32 = var3[var16] + var5[var16] * var14;
            var11.method_22918(var1, var21, var22, 0.0F).method_39415(var19.id_2231());
            var11.method_22918(var1, var23, var24, 0.0F).method_39415(var20.id_2231());
            var11.method_22918(var1, var27, var28, 0.0F).method_39415(var18.id_2231());
            var11.method_22918(var1, var21, var22, 0.0F).method_39415(var19.id_2231());
            var11.method_22918(var1, var27, var28, 0.0F).method_39415(var18.id_2231());
            var11.method_22918(var1, var25, var26, 0.0F).method_39415(var17.id_2231());
            var11.method_22918(var1, var25, var26, 0.0F).method_39415(var17.id_2231());
            var11.method_22918(var1, var27, var28, 0.0F).method_39415(var18.id_2231());
            var11.method_22918(var1, var31, var32, 0.0F).method_39415(var18.id_2231());
            var11.method_22918(var1, var25, var26, 0.0F).method_39415(var17.id_2231());
            var11.method_22918(var1, var31, var32, 0.0F).method_39415(var18.id_2231());
            var11.method_22918(var1, var29, var30, 0.0F).method_39415(var17.id_2231());
        }

        class_286.method_43433(var11.method_60800());
    }

    private void closeModuleColorPicker() {
        this.id_0071 = false;
        this.Cls_294 = -1;
    }

    private float getThemeColorPickerX(float var1, float var2) {
        return class_3532.method_15363(var1, 4.0F, this.field_22789 - 184.0F * var2 - 4.0F);
    }

    private void drawConfigServerIcon(Cls_108 var1, float var2, float var3, float var4, Cls_803 var5, float var6, float var7) {
        if (!var5.singleplayer() && !"default".equalsIgnoreCase(var5.name())) {
            class_2960 var8 = this.getConfigServerIconTexture(var5);
            if (var8 != null) {
                this.drawVanillaConfigIcon(var1, var2, var3, var4, var8, var6, var7);
            } else {
                this.drawVanillaConfigIcon(var1, var2, var3, var4, id_5414, var6, var7);
            }
        } else {
            this.drawVanillaConfigIcon(var1, var2, var3, var4, id_5414, var6, var7);
        }
    }

    private class_745 getOrCreatePreviewPlayer(String var1) {
        return this.field_22787 != null && this.field_22787.field_1687 != null && var1 != null && !var1.isEmpty()
            ? this.id_9144.computeIfAbsent(var1.toLowerCase(Locale.ROOT), var2 -> this.deobf_lambda_getOrCreatePreviewPlayer_10(var1, var2))
            : null;
    }

    private boolean deobf_lambda_mouseClicked_11(String var1) {
        return !var1.toLowerCase().contains(this.id_1348.toLowerCase());
    }

    private boolean isValidInputCharacter(char var1) {
        return !Character.isISOControl(var1);
    }

    private void openModuleColorPicker(Cls_207 var1) {
        if (this.id_9379 == var1 && this.id_0071) {
            this.closeModuleColorPicker();
            Cls_580.id_2662(Cls_580.id_0632);
        } else {
            if (this.id_9379 != var1) {
                this.id_10581.id_5856();
            }

            this.id_9379 = var1;
            this.id_0071 = true;
            this.Cls_294 = -1;
            Color.RGBtoHSB(var1.id_4147().id_4873(), var1.id_4147().id_4102(), var1.id_4147().id_5117(), this.id_8409);
            this.id_10089 = null;
            Cls_580.id_2662(Cls_580.id_2663);
        }
    }

    private static boolean deobf_lambda_getVisibleThemes_6(String var0, Cls_431 var1) {
        return !var1.getName().toLowerCase(Locale.ROOT).contains(var0);
    }

    private boolean isValidConfigNameCharacter(char var1) {
        return Character.isLetterOrDigit(var1) || var1 == ' ' || var1 == '_' || var1 == '-' || var1 == '.';
    }

    private int deobf_lambda_renderConfigsTab_9(String var1, String var2) {
        Cls_803 var3 = Cls_067.id_0873().id_1412(var1);
        Cls_803 var4 = Cls_067.id_0873().id_1412(var2);
        switch (this.id_10568) {
            case 0:
                return var1.compareToIgnoreCase(var2);
            case 1:
                return var2.compareToIgnoreCase(var1);
            case 2:
                return Long.compare(var3.createdAt(), var4.createdAt());
            case 3:
            default:
                return Long.compare(var4.createdAt(), var3.createdAt());
        }
    }

    private boolean handleThemesTabClick(
        double var1, double var3, int var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12
    ) {
        float var13 = var6 + var10 + 16.0F * var12;
        float var14 = var7 + var11 + 12.0F * var12;
        float var15 = var8 - var10 - 32.0F * var12;
        if (var5 == 0 && id_5162.id_4027(var1, var3, var13, var14, var15, 22.0F * var12)) {
            this.id_10571 = !this.id_10571;
            this.Cls_702 = false;
            this.id_10573 = 0;
            this.id_2812 = -1;
            Cls_580.id_2662(this.id_10571 ? Cls_580.id_2663 : Cls_580.id_0632);
            return true;
        }

        if (this.id_10571 && this.id_8943.id_5323() > 0.85F) {
            float var16 = this.getThemeCreatorPanelX(var6, var8, var12);
            float var17 = this.getThemeCreatorPanelY(var7, var12);
            float var18 = var16 + 5.0F * var12;
            float var19 = var17 + 5.0F * var12;
            if (var5 == 0 && id_5162.id_4027(var1, var3, var18, var19, 112.0F * var12, 17.0F * var12)) {
                this.Cls_702 = true;
                this.id_10573 = 0;
                return true;
            }

            float var20 = var17 + 27.0F * var12;
            if (var5 == 0 && id_5162.id_4027(var1, var3, var16 + 5.0F * var12, var20, 54.0F * var12, 23.0F * var12)) {
                this.activateThemeColor(1);
                return true;
            }

            if (var5 == 0 && id_5162.id_4027(var1, var3, var16 + 63.0F * var12, var20, 54.0F * var12, 23.0F * var12)) {
                this.activateThemeColor(2);
                return true;
            }

            if (var5 == 0 && id_5162.id_4027(var1, var3, var16 + 5.0F * var12, var17 + 60.0F * var12, 112.0F * var12, 17.0F * var12)) {
                this.createThemeFromDraft();
                return true;
            }

            if (this.id_10573 != 0 && this.id_8479.id_5323() > 0.85F) {
                float var21 = this.getThemeColorPickerX(var16, var12);
                float var22 = this.getThemeColorPickerY(var17, var12);
                float var23 = 184.0F * var12;
                int var24 = this.getColorPickerControl(var1, var3, var21, var22, var23, var12);
                if (var5 == 0 && var24 >= 0) {
                    this.id_2812 = var24;
                    this.updateThemeColorFromMouse((float)var1, (float)var3, var21, var22, var23, var12);
                    return true;
                }
            }
        }

        this.Cls_702 = false;
        float var25 = var14 + 35.0F * var12;
        float var26 = 8.0F * var12;
        float var27 = 7.0F * var12;
        float var28 = (var15 - var26) / 2.0F;
        float var29 = 49.0F * var12;
        List var30 = this.getVisibleThemes();

        for (int var31 = 0; var31 < var30.size(); var31++) {
            float var32 = var13 + var31 % 2 * (var28 + var26);
            float var33 = var25 + this.Cls_425 + var31 / 2 * (var29 + var27);
            if (id_5162.id_4027(var1, var3, var32, var33, var28, var29)) {
                if (var5 == 0) {
                    Cls_126.getInstance().getThemeManager().id_1641((Cls_431)var30.get(var31));
                    Cls_580.id_2662(Cls_580.id_9254);
                } else if (var5 == 1) {
                    this.deleteTheme((Cls_431)var30.get(var31));
                }

                return true;
            }
        }

        return true;
    }

    private static float getColorPickerTrackWidth(float var0, float var1) {
        return Math.max(1.0F, var0 - 16.0F * var1);
    }

    private String normalizeUuid(String var1) {
        if (var1 != null && !var1.isBlank()) {
            String var2 = var1.trim().replace("{", "").replace("}", "");
            if (var2.length() == 32 && var2.indexOf(45) < 0) {
                var2 = var2.substring(0, 8)
                    + "-"
                    + var2.substring(8, 12)
                    + "-"
                    + var2.substring(12, 16)
                    + "-"
                    + var2.substring(16, 20)
                    + "-"
                    + var2.substring(20);
            }

            try {
                return UUID.fromString(var2).toString();
            } catch (IllegalArgumentException var4) {
                return var2;
            }
        } else {
            return "";
        }
    }

    private void updateHsbFromMouse(float[] var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
        float var9 = getColorPickerSquareX(var5, var8);
        float var10 = getColorPickerTrackWidth(var7, var8);
        if (var2 == 0) {
            float var11 = getColorPickerSquareY(var6, var8);
            float var12 = 62.0F * var8;
            var1[1] = class_3532.method_15363((var3 - var9) / var10, 0.0F, 1.0F);
            var1[2] = 1.0F - class_3532.method_15363((var4 - var11) / var12, 0.0F, 1.0F);
        } else if (var2 == 1) {
            var1[0] = class_3532.method_15363((var3 - var9) / var10, 0.0F, 1.0F);
        }
    }

    private void renderContent(class_332 var1, int var2, int var3, float var4) {
        this.updateAnimations();
        Cls_431 var5 = Cls_126.getInstance().getThemeManager().Cls_138();
        this.id_5738 = var5 == null ? Cls_259.id_4219 : var5.Cls_140();
        float var6 = Math.max(0.0F, this.id_2465.id_5323());
        float var7 = class_3532.method_15363(var6, 0.0F, 1.0F);
        int var8 = this.field_22789;
        int var9 = this.field_22790;
        float var10 = var8 * 0.9F / 760.0F;
        float var11 = var9 * 0.9F / 452.0F;
        float var12 = Math.min(0.85F, Math.min(var10, var11));
        float var13 = var12 * this.getClickGuiAnimationScale();
        float var14 = 760.0F * var13;
        float var15 = 452.0F * var13;
        float var16 = 135.0F * var13;
        float var17 = 56.0F * var13;
        float var18 = var8 / 2.0F - var14 / 2.0F;
        float var19 = var9 / 2.0F - var15 / 2.0F;
        Cls_108 var20 = Cls_108.of(var1);
        this.id_0347 = null;
        Cls_358.id_6286(var1.method_51448(), var18, var19, var14, var15, 27.0F * var7 * var13, Cls_549.all(27.0F * var13), new Cls_259(255, 255, 255, var7 * 255.0F));
        Cls_259 var21 = new Cls_259(0, 0, 0, (int)(var7 * 0.85F * 255.0F));
        Cls_358.id_2236(var1.method_51448(), var18, var19, var14, var15, Cls_549.all(27.0F * var13), var21);
        Cls_259 var22 = new Cls_259(18, 18, 18, (int)(var7 * 255.0F));
        Cls_358.id_2236(var1.method_51448(), var18, var19, var14, var17, new Cls_549(27.0F * var13, 27.0F * var13, 0.0F, 0.0F), var22);
        Cls_358.id_2236(var1.method_51448(), var18, var19 + var17 - 1.0F * var13, var14, 1.0F * var13, Cls_549.id_6336, new Cls_259(33, 33, 33, (int)(var7 * 120.0F)));
        Cls_358.id_2236(var1.method_51448(), var18, var19 + var17, var16, var15 - var17, new Cls_549(0.0F, 0.0F, 0.0F, 27.0F * var13), var22);
        Cls_358.id_2236(
            var1.method_51448(), var18 + var16 - 1.0F * var13, var19 + var17, 1.0F * var13, var15 - var17, Cls_549.id_6336, new Cls_259(33, 33, 33, (int)(var7 * 120.0F))
        );
        float var23 = id_5619.id_9586.id_10598("Moondlc", 16.0F * var13);
        float var24 = id_5619.id_10599.id_10598("Version:", 10.0F * var13);
        float var25 = 3.0F * var13;
        float var26 = id_5619.id_10599.id_10598("CrackedByLunex", 10.0F * var13);
        float var27 = Math.max(var23, var24 + var25 + var26);
        float var28 = 8.0F * var13;
        float var29 = var19 + 14.0F * var13;
        float var30 = 24.0F * var13;
        float var31 = var30 + var28 + var27;
        float var32 = var18 + (var16 - var31) / 2.0F;
        float var33 = var32 + var30 + var28;
        var20.drawTexture(id_10595, var32, var29, var30, var30, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
        var20.drawText(id_5619.id_9586.id_9674(16.0F * var13), "Moondlc", var33, var29 - 2.0F * var13, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
        var20.drawText(id_5619.id_10599.id_9674(10.0F * var13), "Version:", var33, var29 + 14.0F * var13, new Cls_259(103, 103, 103, (int)(var7 * 255.0F)));
        var20.drawText(id_5619.id_10599.id_9674(10.0F * var13), "CrackedByLunex", var33 + var24 + var25, var29 + 14.0F * var13, this.themeAccent(var7 * 255.0F));
        this.renderSidebarTabs(var20, var18, var19, var15, var16, var17, var2, var3, var7, var13);
        float var34 = 44.0F * var13;
        float var35 = var19 + var15 - var34;
        Cls_358.id_2236(var1.method_51448(), var18, var35, var16, var34, new Cls_549(0.0F, 0.0F, 0.0F, 27.0F * var13), new Cls_259(18, 18, 18, (int)(var7 * 255.0F)));
        Cls_358.id_2236(var1.method_51448(), var18, var35, var16, 1.0F * var13, Cls_549.id_6336, new Cls_259(33, 33, 33, (int)(var7 * 120.0F)));
        Cls_834 var36 = Cls_834.id_4767();
        String var37 = var36.id_4768().isEmpty() ? "Username" : var36.id_4768();
        String var38;
        if (var36.id_7616() >= 0L) {
            var38 = "Uid: #" + var36.id_7616();
        } else {
            String var39 = this.resolveLauncherUuid(var36);
            var38 = var39.isEmpty() ? "Uid: #---" : "UUID: " + var39;
        }

        float var56 = 18.0F * var13;
        class_2960 var40 = Cls_530.id_1678();
        boolean var41 = false;
        float var42 = var18 + 12.0F * var13;
        float var43 = var35 + (var34 - var56) / 2.0F;
        float var44 = var42 + var56 + 9.0F * var13;
        float var45 = var16 - 24.0F * var13 - var56 - 9.0F * var13;
        String var46 = this.ellipsizeEnd(var37, id_5619.id_9586, 12.0F * var13, var45);
        String var47 = this.ellipsizeEnd(var38, id_5619.id_9266, 8.25F * var13, var45);
        if (var40 != null) {
            var20.drawTexture(var40, (int)var42, (int)var43, (int)var56, (int)var56, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
            var41 = true;
        }

        if (!var41) {
            Cls_358.id_2236(var1.method_51448(), var42, var43, var56, var56, Cls_549.all(var56 / 2.0F), this.themeAccent(var7 * 255.0F));
            String var48 = var37.isEmpty() ? "M" : String.valueOf(var37.charAt(0)).toUpperCase();
            float var49 = id_5619.id_9586.id_10598(var48, 10.0F * var13);
            var20.drawText(
                id_5619.id_9586.id_9674(10.0F * var13), var48, var42 + (var56 - var49) / 2.0F, var43 + 4.0F * var13, new Cls_259(255, 255, 255, (int)(var7 * 255.0F))
            );
        }

        var20.drawText(id_5619.id_9586.id_9674(12.0F * var13), var46, var44, var35 + 9.0F * var13, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
        var20.drawText(id_5619.id_9266.id_9674(8.25F * var13), var47, var44, var35 + 24.0F * var13, new Cls_259(122, 122, 122, (int)(var7 * 255.0F)));
        float var57 = var18 + var14 - 130.0F * var13;
        float var58 = var19 + 18.0F * var13;
        float var50 = var18 + var16 + 16.0F * var13;
        float var51 = var19 + 18.0F * var13;
        if (this.id_3676 == Cls_750.id_7914) {
            int var52 = Moondlc.getInstance().getFriendManager().id_1107().size();
            var20.drawText(id_5619.id_9596.id_9674(14.0F * var13), "2", var50, var51 + 1.0F * var13, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
            float var53 = id_5619.id_9596.id_10598("2", 14.0F * var13);
            var20.drawText(id_5619.id_9586.id_9674(14.0F * var13), "Friends", var50 + var53 + 6.0F * var13, var51, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
            float var54 = id_5619.id_9586.id_10598("Friends", 14.0F * var13);
            String var55 = "•  Total friends " + var52;
            var20.drawText(
                id_5619.id_10599.id_9674(12.0F * var13),
                var55,
                var50 + var53 + 6.0F * var13 + var54 + 10.0F * var13,
                var51 + 1.5F * var13,
                new Cls_259(140, 140, 140, (int)(var7 * 255.0F))
            );
        } else {
            var20.drawText(id_5619.id_10601.id_9674(12.0F * var13), "\uf002", var57, var58 + 3.0F * var13, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
            String var59 = this.id_10564.isEmpty()
                ? (this.id_10565 ? "Search" + this.animatedSearchDots() : "Search...")
                : this.id_10564 + (this.id_10565 ? this.animatedSearchDots() : "");
            var59 = this.fitTextFromEnd(var59, id_5619.id_10599, 12.0F * var13, 100.0F * var13);
            Cls_259 var61 = this.id_10564.isEmpty() && !this.id_10565 ? new Cls_259(103, 103, 103, (int)(var7 * 255.0F)) : new Cls_259(255, 255, 255, (int)(var7 * 255.0F));
            var20.drawText(id_5619.id_10599.id_9674(12.0F * var13), var59, var57 + 18.0F * var13, var58 + 3.0F * var13, var61);
        }

        if (this.id_3676 == Cls_750.id_10207 && this.BlockHighlightModule) {
            this.renderThemesTab(var20, var18, var19, var14, var15, var16, var17, var2, var3, var7, var13);
        } else if (this.id_3676 == Cls_750.id_10207) {
            this.renderConfigsTab(var20, var18, var19, var14, var15, var16, var17, var2, var3, var7, var13);
        } else if (this.id_3676 == Cls_750.id_7914) {
            this.renderFriendsTab(var20, var18, var19, var14, var15, var16, var17, var2, var3, var7, var13);
        } else {
            this.renderModules(var20, var18, var19, var14, var15, var16, var17, var2, var3, var7, var13);
        }

        this.renderBlockPicker(var20, var18, var19, var17, var2, var3, var7, var13);
        this.renderOpenDropdownOverlay(var20, var7, var13);
        if (this.id_3715.id_5323() > 0.001F) {
            this.renderAddFriendModal(var20, var8, var9, var2, var3, var7, var13);
        }
    }

    private void renderModules(Cls_108 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11) {
        float var12 = var2 + var6 + 16.0F * var11;
        float var13 = var3 + var7 + 12.0F * var11;
        float var14 = var4 - var6 - 32.0F * var11;
        float var15 = var5 - var7 - 24.0F * var11;
        var1.method_44379((int)var12, (int)var13, (int)(var12 + var14), (int)(var13 + var15));
        List var16 = this.getVisibleModules();
        byte var17 = 12;
        boolean var18 = var4 >= 600.0F * var11;
        float var19 = var18 ? (var14 - var17 * var11) / 2.0F : var14;
        float var20 = var13 + this.Cls_425;
        float var21 = var13 + this.Cls_425;

        for (int var22 = 0; var22 < var16.size(); var22++) {
            Cls_513 var23 = (Cls_513)var16.get(var22);
            boolean var24 = !var18 || var20 <= var21;
            float var25 = var24 ? var12 : var12 + var19 + var17 * var11;
            float var26 = var24 ? var20 : var21;
            float var27 = this.renderModuleCard(var1, var25, var26, var19, var23, var8, var9, var10, var11);
            if (var24) {
                var20 += var27 + var17 * var11;
            } else {
                var21 += var27 + var17 * var11;
            }
        }

        float var28 = -(Math.max(var20, var21) - this.Cls_425 - var15);
        if (var28 > 0.0F) {
            var28 = 0.0F;
        }

        this.id_10562 = class_3532.method_15363(this.id_10562, var28, 0.0F);
        this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
        this.rememberCurrentScroll();
        var1.method_44380();
    }

    private void renderThemesTab(Cls_108 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11) {
        float var12 = var2 + var6 + 16.0F * var11;
        float var13 = var3 + var7 + 12.0F * var11;
        float var14 = var4 - var6 - 32.0F * var11;
        float var15 = var5 - var7 - 24.0F * var11;
        float var16 = 22.0F * var11;
        boolean var17 = id_5162.id_4027(var8, var9, var12, var13, var14, var16);
        Cls_358.id_2236(
            var1.method_51448(),
            var12,
            var13,
            var14,
            var16,
            Cls_549.all(4.0F * var11),
            var17 ? new Cls_259(24, 24, 24, (int)(var10 * 255.0F)) : new Cls_259(18, 18, 18, (int)(var10 * 255.0F))
        );
        float var18 = id_5619.id_9586.id_10598("Click to create new theme!", 11.0F * var11);
        var1.drawText(
            id_5619.id_9586.id_9674(11.0F * var11),
            "Click to create new theme!",
            var12 + (var14 - var18) / 2.0F,
            var13 + 6.0F * var11,
            new Cls_259(255, 255, 255, (int)(var10 * 255.0F))
        );
        float var19 = var13 + 35.0F * var11;
        float var20 = var15 - 35.0F * var11;
        float var21 = 8.0F * var11;
        float var22 = 7.0F * var11;
        float var23 = (var14 - var21) / 2.0F;
        float var24 = 49.0F * var11;
        List var25 = this.getVisibleThemes();
        var1.method_44379((int)var12, (int)var19, (int)(var12 + var14), (int)(var19 + var20));

        for (int var26 = 0; var26 < var25.size(); var26++) {
            Cls_431 var27 = (Cls_431)var25.get(var26);
            int var28 = var26 % 2;
            int var29 = var26 / 2;
            float var30 = var12 + var28 * (var23 + var21);
            float var31 = var19 + this.Cls_425 + var29 * (var24 + var22);
            if (!(var31 + var24 < var19) && !(var31 > var19 + var20)) {
                this.drawThemeCard(var1, var27, var30, var31, var23, var24, var10, var11);
            }
        }

        var1.method_44380();
        int var32 = (var25.size() + 1) / 2;
        float var33 = var32 == 0 ? 0.0F : var32 * var24 + Math.max(0, var32 - 1) * var22;
        float var34 = Math.min(0.0F, var20 - var33);
        this.id_10562 = class_3532.method_15363(this.id_10562, var34, 0.0F);
        this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
        this.rememberCurrentScroll();
        if (this.id_8943.id_5323() > 0.01F) {
            this.renderThemeCreatorPanel(var1, var2, var3, var4, var8, var9, var10, var11);
        }
    }

    private float themePreviewWave(float var1) {
        var1 = class_3532.method_15363(var1, 0.0F, 1.0F);
        if (var1 < 0.28F) {
            float var5 = var1 / 0.28F;
            return this.cubicWavePoint(0.08F, 0.5F, 0.76F, 0.72F, var5);
        } else if (var1 < 0.56F) {
            float var4 = (var1 - 0.28F) / 0.28F;
            return this.cubicWavePoint(0.72F, 0.68F, 0.52F, 0.52F, var4);
        } else {
            float var2 = (var1 - 0.56F) / 0.44F;
            return this.cubicWavePoint(0.52F, 0.52F, 0.74F, 0.98F, var2);
        }
    }

    private void activateThemeColor(int var1) {
        this.id_10573 = var1;
        this.id_10574 = var1;
        this.id_2812 = -1;
        this.Cls_702 = false;
        int var2 = var1 == 1 ? this.id_10572 : this.id_6267;
        Color var3 = new Color(var2, true);
        Color.RGBtoHSB(var3.getRed(), var3.getGreen(), var3.getBlue(), this.id_2739);
        Cls_580.id_2662(Cls_580.id_9254);
    }

    private void selectCategory(Cls_750 var1) {
        if (var1 != null && var1 != this.id_3676) {
            this.rememberCurrentScroll();
            this.id_3676 = var1;
            this.Cls_425 = this.id_3011.getOrDefault(var1, 0.0F);
            this.id_10562 = this.id_10563.getOrDefault(var1, this.Cls_425);
        }
    }

    private void renderSetting(Cls_108 var1, float var2, float var3, float var4, Cls_211 var5, int var6, int var7, float var8, float var9) {
        float var10 = var2 + 14.0F * var9;
        float var11 = var4 + (var5 instanceof Cls_207 ? 5.0F : 4.0F) * var9;
        var1.drawText(id_5619.id_9266.id_9674(13.0F * var9), var5.getName(), var10, var11, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
        float var12 = 120.0F * var9;
        float var13 = 16.0F * var9;
        float var14 = var2 + var3 - 14.0F * var9 - var12;
        if (var5 instanceof Cls_414 var15) {
            Cls_323 var16 = (Cls_323)this.id_10578.get(var5);
            float var17 = var16 != null ? var16.id_5323() : (var15.id_6175() ? 1.0F : 0.0F);
            float var18 = var2 + var3 - 36.0F * var9;
            float var19 = var4 + 2.0F * var9;
            float var20 = 24.0F * var9;
            float var21 = 15.0F * var9;
            Cls_259 var22 = Cls_424.id_7188(new Cls_259(103, 103, 103, (int)(var8 * 255.0F)), this.themeAccent(var8 * 255.0F), var17);
            Cls_358.id_2236(var1.method_51448(), var18, var19, var20, var21, Cls_549.all(7.5F * var9), var22);
            float var23 = 11.0F * var9;
            float var24 = var18 + 2.0F * var9 + 9.0F * var9 * var17;
            Cls_358.id_2236(var1.method_51448(), var24, var4 + 4.0F * var9, var23, var23, Cls_549.all(5.5F * var9), new Cls_259(18, 18, 18, (int)(var8 * 255.0F)));
        } else if (var5 instanceof Cls_136 var28) {
            float var36 = (var28.id_2626() - var28.id_2746()) / (var28.id_2751() - var28.id_2746());
            float var46 = 84.0F * var9;
            float var54 = 6.0F * var9;
            float var61 = var4 + 7.0F * var9;
            Cls_358.id_2236(var1.method_51448(), var14, var61, var46, var54, Cls_549.all(3.0F * var9), new Cls_259(34, 34, 34, (int)(var8 * 255.0F)));
            float var68 = var46 * var36;
            float var74 = class_3532.method_15363(var68 + 3.0F * var9, 0.0F, var46);
            Cls_358.id_2236(var1.method_51448(), var14, var61, var74, var54, Cls_549.all(3.0F * var9), this.themeAccent(var8 * 255.0F));
            float var77 = 4.0F * var9;
            float var80 = class_3532.method_15363(var14 + var68 - 1.5F * var9, var14 + var77 / 2.0F, var14 + var46 - var77 / 2.0F);
            Cls_358.id_2236(
                var1.method_51448(),
                var80 - var77 / 2.0F,
                var61 + 1.0F * var9,
                var77,
                var77,
                Cls_549.all(var77 / 2.0F),
                new Cls_259(255, 255, 255, (int)(var8 * 255.0F))
            );
            String var82 = String.format(Locale.US, "%.1f", var28.id_2626());
            float var25 = id_5619.id_9586.id_10598(var82, 10.0F * var9);
            var1.drawText(
                id_5619.id_9586.id_9674(10.0F * var9), var82, var2 + var3 - 14.0F * var9 - var25, var4 + 5.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F))
            );
        } else if (var5 instanceof Cls_109 var29) {
            float var37 = (var29.id_2245() - var29.id_2247()) / (var29.id_2253() - var29.id_2247());
            float var47 = (var29.id_2249() - var29.id_2247()) / (var29.id_2253() - var29.id_2247());
            float var55 = 66.0F * var9;
            float var62 = 6.0F * var9;
            float var69 = var4 + 7.0F * var9;
            Cls_358.id_2236(var1.method_51448(), var14, var69, var55, var62, Cls_549.all(3.0F * var9), new Cls_259(34, 34, 34, (int)(var8 * 255.0F)));
            float var75 = Math.max(var14, var14 + var55 * var37 - 3.0F * var9);
            float var78 = Math.min(var14 + var55, var14 + var55 * var47 + 3.0F * var9);
            Cls_358.id_2236(var1.method_51448(), var75, var69, var78 - var75, var62, Cls_549.all(3.0F * var9), this.themeAccent(var8 * 255.0F));
            float var81 = 4.0F * var9;
            float var83 = class_3532.method_15363(var14 + var55 * var37 - 1.5F * var9, var14 + var81 / 2.0F, var14 + var55 - var81 / 2.0F);
            float var84 = class_3532.method_15363(var14 + var55 * var47 - 1.5F * var9, var14 + var81 / 2.0F, var14 + var55 - var81 / 2.0F);
            Cls_358.id_2236(
                var1.method_51448(),
                var83 - var81 / 2.0F,
                var69 + 1.0F * var9,
                var81,
                var81,
                Cls_549.all(var81 / 2.0F),
                new Cls_259(255, 255, 255, (int)(var8 * 255.0F))
            );
            Cls_358.id_2236(
                var1.method_51448(),
                var84 - var81 / 2.0F,
                var69 + 1.0F * var9,
                var81,
                var81,
                Cls_549.all(var81 / 2.0F),
                new Cls_259(255, 255, 255, (int)(var8 * 255.0F))
            );
            String var26 = String.format(Locale.US, "%.1f-%.1f", var29.id_2245(), var29.id_2249());
            float var27 = id_5619.id_9586.id_10598(var26, 10.0F * var9);
            var1.drawText(
                id_5619.id_9586.id_9674(10.0F * var9), var26, var2 + var3 - 14.0F * var9 - var27, var4 + 5.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F))
            );
        } else if (var5 instanceof Cls_615 var30) {
            float var38 = 110.0F * var9;
            float var48 = var2 + var3 - 14.0F * var9 - var38;
            Cls_358.id_2236(var1.method_51448(), var48, var4 + 2.0F * var9, var38, var13, Cls_549.all(4.0F * var9), new Cls_259(32, 32, 32, (int)(var8 * 255.0F)));
            Cls_358.id_2236(var1.method_51448(), var48, var4 + 2.0F * var9, var38, var13, Cls_549.all(4.0F * var9), new Cls_259(22, 22, 22, (int)(var8 * 120.0F)));
            var1.drawText(id_5619.id_9266.id_9674(12.0F * var9), var30.id_1219(), var48 + 8.0F * var9, var4 + 5.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
            String var56 = var30.id_9547() ? "u" : "d";
            var1.drawText(id_5619.id_9596.id_9674(10.0F * var9), var56, var48 + var38 - 16.0F * var9, var4 + 6.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
            float var63 = var30.Cls_060().id_5323();
            if (var63 > 0.01F) {
                this.id_0347 = var30;
                this.id_10480 = (int)var48;
                this.id_6725 = (int)(var4 + 20.0F * var9);
                this.id_10597 = (int)var38;
            }
        } else if (var5 instanceof Cls_329 var31) {
            float var39 = var10;
            float var49 = var4 + 20.0F * var9;

            for (Cls_375 var64 : var31.id_3175()) {
                boolean var70 = var64.Cls_128();
                Cls_259 var76 = var70 ? this.themeAccent(var8 * 255.0F) : new Cls_259(103, 103, 103, (int)(var8 * 255.0F));
                float var79 = id_5619.id_10599.id_10598(var64.getName(), 10.0F * var9) + 12.0F * var9;
                if (var39 > var10 && var39 + var79 > var2 + var3 - 14.0F * var9) {
                    var39 = var10;
                    var49 += 20.0F * var9;
                }

                Cls_358.id_2236(var1.method_51448(), var39, var49, var79, 16.0F * var9, Cls_549.all(4.0F * var9), var76);
                var1.drawText(
                    id_5619.id_10599.id_9674(10.0F * var9), var64.getName(), var39 + 6.0F * var9, var49 + 4.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F))
                );
                var39 += var79 + 6.0F * var9;
            }
        } else if (var5 instanceof Cls_207 var32) {
            float var40 = 110.0F * var9;
            float var50 = var2 + var3 - 14.0F * var9 - var40;
            if (this.id_9379 == var32) {
                Cls_358.id_2236(
                    var1.method_51448(),
                    var50 - 4.0F * var9,
                    var4 + 1.0F * var9,
                    var40 + 4.0F * var9,
                    22.0F * var9,
                    Cls_549.all(4.0F * var9),
                    new Cls_259(32, 32, 32, (int)(var8 * 255.0F))
                );
            }

            Cls_259 var58 = new Cls_259(var32.id_4147().id_2231());
            Cls_358.id_2236(
                var1.method_51448(),
                var50 + var40 - 20.0F * var9,
                var4 + 2.0F * var9,
                20.0F * var9,
                20.0F * var9,
                Cls_549.all(4.0F * var9),
                var58.id_5167((int)(var8 * 255.0F))
            );
            Cls_358.id_2240(
                var1.method_51448(),
                var50 + var40 - 20.0F * var9,
                var4 + 2.0F * var9,
                20.0F * var9,
                20.0F * var9,
                0.6F * var9,
                Cls_549.all(4.0F * var9),
                new Cls_259(255, 255, 255, (int)(var8 * 75.0F))
            );
            String var65 = String.format("#%06X", 16777215 & var32.id_4147().id_2231());
            var1.drawText(id_5619.id_9586.id_9674(12.0F * var9), var65, var50 + var40 - 85.0F * var9, var4 + 7.0F * var9, new Cls_259(103, 103, 103, (int)(var8 * 255.0F)));
            float var71 = this.getModuleColorPickerProgress(var32);
            if (var71 > 0.01F) {
                this.positionEmbeddedModuleColorPicker(var2, var3, var4, var9);
                this.renderHsvColorPicker(var1, this.id_10579, this.id_10580, this.id_3085, this.id_8409, var32.id_4145(), var32.getName(), var8, var9, var71);
            }
        } else if (var5 instanceof Cls_515 var33) {
            float var41 = 110.0F * var9;
            float var51 = var2 + var3 - 14.0F * var9 - var41;
            Cls_358.id_2236(var1.method_51448(), var51, var4 + 2.0F * var9, var41, var13, Cls_549.all(4.0F * var9), this.themeAccent(var8 * 255.0F));
            var1.drawText(id_5619.id_9266.id_9674(12.0F * var9), "Configure...", var51 + 8.0F * var9, var4 + 5.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
        } else if (var5 instanceof Cls_519 var34) {
            String var42 = var34.id_6886();
            if (var42 == null || var42.isEmpty() || var42.equalsIgnoreCase("none")) {
                var42 = "NONE";
            }

            var42 = var42.toUpperCase();
            if (this.id_10582 == var34) {
                var42 = this.animatedSearchDots();
            }

            float var52 = id_5619.id_9586.id_10598(var42, 12.0F * var9);
            float var59 = Math.max(36.0F * var9, var52 + 12.0F * var9);
            float var66 = var2 + var3 - 14.0F * var9 - var59;
            Cls_259 var72 = this.id_10582 == var34 ? this.themeAccent(var8 * 255.0F) : new Cls_259(59, 59, 59, (int)(var8 * 255.0F));
            Cls_358.id_2236(var1.method_51448(), var66, var4 + 2.0F * var9, var59, 18.0F * var9, Cls_549.all(4.0F * var9), var72);
            var1.drawText(id_5619.id_9586.id_9674(12.0F * var9), var42, var66 + (var59 - var52) / 2.0F, var4 + 5.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
        } else if (var5 instanceof Cls_651 var35) {
            String var44 = var35.id_6665();
            boolean var53 = this.id_10583 == var35;
            if (var53) {
                var44 = var44 + this.animatedSearchDots();
            }

            float var60 = 120.0F * var9;
            float var67 = var2 + var3 - 14.0F * var9 - var60;
            var44 = this.fitTextFromEnd(var44, id_5619.id_10599, 12.0F * var9, var60 - 16.0F * var9);
            Cls_259 var73 = var53 ? this.themeAccent(var8 * 255.0F) : new Cls_259(44, 44, 44, (int)(var8 * 255.0F));
            Cls_358.id_2236(var1.method_51448(), var67, var4 + 2.0F * var9, var60, 18.0F * var9, Cls_549.all(4.0F * var9), var73);
            var1.drawText(id_5619.id_10599.id_9674(12.0F * var9), var44, var67 + 8.0F * var9, var4 + 5.0F * var9, new Cls_259(255, 255, 255, (int)(var8 * 255.0F)));
        }
    }

    private String ellipsizeEnd(String var1, id_3563 var2, float var3, float var4) {
        if (var1 != null && !var1.isEmpty() && !(var4 <= 0.0F)) {
            if (var2.id_10598(var1, var3) <= var4) {
                return var1;
            }

            String var5 = "...";
            float var6 = var2.id_10598(var5, var3);
            if (var6 > var4) {
                return "";
            }

            int var7 = 0;
            int var8 = var1.length();

            while (var7 < var8) {
                int var9 = var7 + var8 + 1 >>> 1;
                if (var2.id_10598(var1.substring(0, var9), var3) + var6 <= var4) {
                    var7 = var9;
                } else {
                    var8 = var9 - 1;
                }
            }

            return var1.substring(0, var7) + var5;
        } else {
            return "";
        }
    }

    private float getSettingHeight(Cls_211 var1, float var2) {
        if (var1 instanceof Cls_207 var11) {
            return 24.0F + 126.0F * this.getModuleColorPickerProgress(var11);
        } else if (!(var1 instanceof Cls_329 var3)) {
            return 24.0F;
        } else {
            int var4 = 1;
            float var5 = 0.0F;
            float var6 = Math.max(40.0F, var2 - 28.0F);

            for (Cls_375 var8 : var3.id_3175()) {
                float var9 = id_5619.id_10599.id_10598(var8.getName(), 10.0F) + 12.0F;
                float var10 = var5 == 0.0F ? var9 : var5 + 6.0F + var9;
                if (var5 > 0.0F && var10 > var6) {
                    var4++;
                    var5 = var9;
                } else {
                    var5 = var10;
                }
            }

            return 20.0F + var4 * 20.0F;
        }
    }

    private String fitTextFromEnd(String var1, id_3563 var2, float var3, float var4) {
        if (var1 != null && !var1.isEmpty() && !(var4 <= 0.0F)) {
            if (var2.id_10598(var1, var3) <= var4) {
                return var1;
            }

            String var5 = "...";
            float var6 = var2.id_10598(var5, var3);
            if (var6 > var4) {
                return "";
            }

            int var7 = 0;
            int var8 = var1.length();

            while (var7 < var8) {
                int var9 = var7 + var8 + 1 >>> 1;
                String var10 = var1.substring(var1.length() - var9);
                if (var6 + var2.id_10598(var10, var3) <= var4) {
                    var7 = var9;
                } else {
                    var8 = var9 - 1;
                }
            }

            return var5 + var1.substring(var1.length() - var7);
        } else {
            return "";
        }
    }

    private void renderConfigsTab(
        Cls_108 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11
    ) {
        float var12 = var2 + var6 + 16.0F * var11;
        float var13 = var3 + var7 + 12.0F * var11;
        float var14 = var4 - var6 - 32.0F * var11;
        float var15 = var5 - var7 - 24.0F * var11;
        float var16 = var12 + var14 - 150.0F * var11;
        float var17 = 68.0F * var11;
        float var18 = var12 + (var14 - var17) / 2.0F;
        float var19 = var18 - var12 - 8.0F * var11;
        float var20 = 34.0F * var11;
        Cls_358.id_2236(var1.method_51448(), var12, var13, var19, var20, Cls_549.all(6.0F * var11), new Cls_259(18, 18, 18, (int)(var10 * 255.0F)));
        var1.drawText(id_5619.id_10601.id_9674(12.0F * var11), "\uf002", var12 + 10.0F * var11, var13 + 11.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
        String var21 = this.id_1348.isEmpty()
            ? (this.id_10566 ? "Search" + this.animatedSearchDots() : "Search...")
            : this.id_1348 + (this.id_10566 ? this.animatedSearchDots() : "");
        var21 = this.fitTextFromEnd(var21, id_5619.id_10599, 12.0F * var11, var19 - 40.0F * var11);
        Cls_259 var22 = this.id_1348.isEmpty() && !this.id_10566 ? new Cls_259(103, 103, 103, (int)(var10 * 255.0F)) : new Cls_259(255, 255, 255, (int)(var10 * 255.0F));
        var1.drawText(id_5619.id_10599.id_9674(12.0F * var11), var21, var12 + 28.0F * var11, var13 + 11.0F * var11, var22);
        boolean var23 = id_5162.id_4027(var8, var9, var18, var13, var17, var20);
        Cls_358.id_2236(
            var1.method_51448(),
            var18,
            var13,
            var17,
            var20,
            Cls_549.all(6.0F * var11),
            var23 ? this.themeAccent(var10 * 255.0F) : new Cls_259(18, 18, 18, (int)(var10 * 255.0F))
        );
        float var24 = id_5619.id_9586.id_10598("Themes", 11.0F * var11);
        var1.drawText(
            id_5619.id_9586.id_9674(11.0F * var11), "Themes", var18 + (var17 - var24) / 2.0F, var13 + 11.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F))
        );

        for (int var25 = 0; var25 < 4; var25++) {
            float var26 = var16 + var25 * 40.0F * var11;
            boolean var27 = id_5162.id_4027(var8, var9, var26, var13, 34.0F * var11, 34.0F * var11);
            Cls_259 var28 = var27 ? this.themeAccent(var10 * 255.0F) : new Cls_259(18, 18, 18, (int)(var10 * 255.0F));
            Cls_259 var29 = new Cls_259(255, 255, 255, (int)(var10 * 255.0F));
            Cls_358.id_2236(var1.method_51448(), var26, var13, 34.0F * var11, 34.0F * var11, Cls_549.all(6.0F * var11), var28);
            String var30 = "";
            if (var25 == 0) {
                var30 = "\ue31f";
            } else if (var25 == 1) {
                var30 = "\ue247";
            } else if (var25 == 2) {
                var30 = "\ue423";
            } else if (var25 == 3) {
                var30 = "\ue0dd";
            }

            float var31 = 14.0F * var11;
            float var32 = id_5619.id_0429.id_10598(var30, var31);
            float var33 = var26 + 34.0F * var11 / 2.0F - var32 / 2.0F + 1.0F * var11;
            float var34 = var13 + 15.0F * var11;
            var1.drawText(id_5619.id_0429.id_9674(var31), var30, var33, var34, var29);
        }

        ArrayList<String> var62 = new ArrayList<>(Cls_067.id_0873().id_1392());
        if (!this.id_1348.isEmpty()) {
            var62.removeIf(this::deobf_lambda_renderConfigsTab_8);
        }

        var62.sort(this::deobf_lambda_renderConfigsTab_9);
        float var63 = var13 + 46.0F * var11;
        float var64 = var15 - 46.0F * var11;
        var1.method_44379((int)var12, (int)var63, (int)(var12 + var14), (int)(var63 + var64));
        byte var65 = 13;
        boolean var66 = var4 >= 600.0F * var11;
        float var67 = var66 ? (var14 - var65 * var11) / 2.0F : var14;
        float var68 = 64.0F * var11;
        float var69 = var63 + this.Cls_425;
        float var70 = var63 + this.Cls_425;
        String var71 = Cls_067.id_0873().id_1378();

        for (int var35 = 0; var35 < var62.size(); var35++) {
            String var36 = (String)var62.get(var35);
            boolean var37 = !var66 || var69 <= var70;
            float var38 = var37 ? var12 : var12 + var67 + var65 * var11;
            float var39 = var37 ? var69 : var70;
            if (var39 + var68 >= var63 && var39 <= var63 + var64) {
                boolean var40 = var36.equalsIgnoreCase(var71);
                boolean var41 = id_5162.id_4027(var8, var9, var38, var39, var67, var68);
                Cls_358.id_2236(var1.method_51448(), var38, var39, var67, var68, Cls_549.all(8.0F * var11), new Cls_259(18, 18, 18, (int)(var10 * 255.0F)));
                if (!var40 && var41) {
                    Cls_358.id_2240(var1.method_51448(), var38, var39, var67, var68, 0.75F * var11, Cls_549.all(8.0F * var11), new Cls_259(112, 112, 112, (int)(var10 * 140.0F)));
                }

                float var42 = 44.0F * var11;
                float var43 = var38 + 10.0F * var11;
                float var44 = var39 + 10.0F * var11;
                Cls_803 var45 = Cls_067.id_0873().id_1412(var36);
                this.drawConfigServerIcon(var1, var43, var44, var42, var45, var10, var11);
                String var46 = this.ellipsizeEnd(var36, id_5619.id_9586, 14.0F * var11, var67 - 96.0F * var11);
                var1.drawText(id_5619.id_9586.id_9674(14.0F * var11), var46, var38 + 64.0F * var11, var39 + 10.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
                String var47 = new SimpleDateFormat("dd.MM.yyyy").format(new Date(var45.createdAt()));
                var1.drawText(id_5619.id_10599.id_9674(9.0F * var11), var47, var38 + 64.0F * var11, var39 + 26.0F * var11, new Cls_259(103, 103, 103, (int)(var10 * 255.0F)));
                String[] var48 = new String[]{"\ue45a", "\ue51f", "\ue666"};

                for (int var49 = 0; var49 < 3; var49++) {
                    float var50 = var38 + 64.0F * var11 + var49 * 24.0F * var11;
                    float var51 = var39 + 42.0F * var11;
                    float var52 = 18.0F * var11;
                    float var53 = 14.0F * var11;
                    boolean var54 = id_5162.id_4027(var8, var9, var50, var51, var52, var53);
                    Cls_259 var55 = var54 ? this.themeAccent(var10 * 255.0F) : new Cls_259(48, 48, 48, (int)(var10 * 255.0F));
                    Cls_358.id_2236(var1.method_51448(), var50, var51, var52, var53, Cls_549.all(3.0F * var11), var55);
                    Cls_259 var56 = new Cls_259(255, 255, 255, (int)(var10 * 255.0F));
                    float var57 = 10.0F * var11;
                    float var58 = id_5619.id_0429.id_10598(var48[var49], var57);
                    float var59 = var50 + var52 / 2.0F - var58 / 2.0F + 0.8F * var11;
                    float var60 = var51 + 5.5F * var11;
                    var1.drawText(id_5619.id_0429.id_9674(var57), var48[var49], var59, var60, var56);
                }

                float var92 = 12.0F * var11;
                float var93 = var38 + var67 - 20.0F * var11;
                float var94 = var39 + 10.0F * var11;
                Cls_259 var95 = var40 ? this.themeAccent(var10 * 255.0F).id_5178(0.22F) : new Cls_259(48, 48, 48, (int)(var10 * 255.0F));
                Cls_259 var96 = var40 ? this.themeAccent(var10 * 255.0F) : new Cls_259(117, 117, 117, (int)(var10 * 255.0F));
                Cls_358.id_2236(var1.method_51448(), var93, var94, var92, var92, Cls_549.all(var92 / 2.0F), var95);
                Cls_358.id_2236(
                    var1.method_51448(),
                    var93 + 2.0F * var11,
                    var94 + 2.0F * var11,
                    var92 - 4.0F * var11,
                    var92 - 4.0F * var11,
                    Cls_549.all((var92 - 4.0F * var11) / 2.0F),
                    var96
                );
            }

            if (var37) {
                var69 += var68 + var65 * var11;
            } else {
                var70 += var68 + var65 * var11;
            }
        }

        float var72 = -(Math.max(var69, var70) - this.Cls_425 - var64 - var63);
        if (var72 > 0.0F) {
            var72 = 0.0F;
        }

        this.id_10562 = class_3532.method_15363(this.id_10562, var72, 0.0F);
        this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
        this.rememberCurrentScroll();
        var1.method_44380();
        if (this.id_10567) {
            float var73 = 108.0F * var11;
            float var75 = 80.0F * var11;
            float var77 = var16 + 120.0F * var11 - var73 + 34.0F * var11;
            float var79 = var13 + 38.0F * var11;
            Cls_358.id_2236(var1.method_51448(), var77, var79, var73, var75, Cls_549.all(6.0F * var11), new Cls_259(21, 21, 21, (int)(var10 * 255.0F)));
            String[] var81 = new String[]{"Sort for A-Z", "Sort for Z-A", "Sort for Oldest", "Sort for Newest"};

            for (int var83 = 0; var83 < 4; var83++) {
                boolean var87 = this.id_10568 == var83;
                float var89 = var79 + (4.0F + var83 * 17.0F) * var11;
                if (var87) {
                    Cls_358.id_2236(
                        var1.method_51448(), var77 + 3.0F * var11, var89, 102.0F * var11, 17.0F * var11, Cls_549.all(4.0F * var11), this.themeAccent(var10 * 255.0F)
                    );
                }

                Cls_259 var91 = var87 ? new Cls_259(255, 255, 255, (int)(var10 * 255.0F)) : new Cls_259(180, 180, 180, (int)(var10 * 255.0F));
                var1.drawText(id_5619.id_9586.id_9674(12.0F * var11), var81[var83], var77 + 8.0F * var11, var89 + 4.0F * var11, var91);
            }
        }

        if (this.id_10569) {
            float var74 = 110.0F * var11;
            float var76 = 57.0F * var11;
            float var78 = var16;
            float var80 = var13 + 38.0F * var11;
            Cls_358.id_2236(var1.method_51448(), var78, var80, var74, var76, Cls_549.all(6.0F * var11), new Cls_259(21, 21, 21, (int)(var10 * 255.0F)));
            float var82 = var80 + 10.0F * var11;
            Cls_358.id_2236(
                var1.method_51448(),
                var78 + 8.0F * var11,
                var82,
                94.0F * var11,
                19.0F * var11,
                Cls_549.all(4.0F * var11),
                new Cls_259(27, 27, 27, (int)(var10 * 255.0F))
            );
            if (this.Cls_736.isEmpty() && !this.id_10570) {
                var1.drawText(
                    id_5619.id_9586.id_9674(10.0F * var11), "Enter Name...", var78 + 12.0F * var11, var82 + 5.0F * var11, new Cls_259(103, 103, 103, (int)(var10 * 255.0F))
                );
            } else {
                String var84 = this.Cls_736 + (this.id_10570 ? this.animatedSearchDots() : "");
                var84 = this.fitTextFromEnd(var84, id_5619.id_9586, 10.0F * var11, 86.0F * var11);
                var1.drawText(id_5619.id_9586.id_9674(10.0F * var11), var84, var78 + 12.0F * var11, var82 + 5.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
            }

            float var86 = var80 + 35.0F * var11;
            boolean var88 = id_5162.id_4027(var8, var9, var78 + 8.0F * var11, var86, 94.0F * var11, 13.0F * var11);
            Cls_259 var90 = var88 ? this.themeAccent(var10 * 255.0F) : new Cls_259(27, 27, 27, (int)(var10 * 255.0F));
            Cls_358.id_2236(var1.method_51448(), var78 + 8.0F * var11, var86, 94.0F * var11, 13.0F * var11, Cls_549.all(3.0F * var11), var90);
            var1.drawText(id_5619.id_9596.id_9674(8.0F * var11), "s", var78 + 18.0F * var11, var86 + 3.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
            var1.drawText(id_5619.id_9586.id_9674(10.0F * var11), "Confirm", var78 + 32.0F * var11, var86 + 3.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
        }
    }

    private String formatThemeColor(int var1) {
        return String.format(Locale.ROOT, "#%06X", var1 & 16777215);
    }

    private void deleteTheme(Cls_431 var1) {
        if (var1 != null && !this.isBuiltInTheme(var1.getName())) {
            String var2 = var1.getName();
            Cls_082 var3 = Cls_126.getInstance().getThemeManager();
            Cls_431 var4 = var3.Cls_138();
            boolean var5 = var4 != null && var4.getName().equalsIgnoreCase(var2);
            Cls_464 var6 = Cls_464.id_1642();
            boolean var7 = var6.id_3886(var2);
            boolean var8 = Cls_411.id_1619().id_1620().removeIf(t -> Cls_716.deobf_lambda_deleteTheme_7(var2, t));
            if (!var7 && !var8) {
                Moondlc.id_0872.warn("Could not remove theme '{}' because it was not found", var2);
            } else {
                if (!var7) {
                    Moondlc.id_0872.warn("Theme '{}' was removed from the UI, but its file could not be deleted", var2);
                }

                if (var5) {
                    Cls_411 var9 = Cls_411.id_1619();
                    var9.id_1644(var9.id_7047());
                    var9.id_1645(true);
                }

                var3.id_1622();
                if (var5) {
                    var3.id_1641(var3.SlotLockerModule());
                }

                Cls_580.id_2662(Cls_580.id_0632);
            }
        }
    }

    private void drawThemeCard(Cls_108 var1, Cls_431 var2, float var3, float var4, float var5, float var6, float var7, float var8) {
        Cls_358.id_2236(var1.method_51448(), var3, var4, var5, var6, Cls_549.all(4.0F * var8), new Cls_259(18, 18, 18, (int)(var7 * 255.0F)));
        String var9 = this.ellipsizeEnd(var2.getName(), id_5619.id_9586, 11.0F * var8, var5 - 20.0F * var8);
        var1.drawText(id_5619.id_9586.id_9674(11.0F * var8), var9, var3 + 10.0F * var8, var4 + 4.5F * var8, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
        String var10 = this.formatThemeColor(var2.id_1630()) + " - " + this.formatThemeColor(var2.id_1631());
        var1.drawText(id_5619.id_9586.id_9674(7.75F * var8), var10, var3 + 10.0F * var8, var4 + 15.0F * var8, new Cls_259(103, 103, 103, (int)(var7 * 255.0F)));
        float var11 = var3 + 10.0F * var8;
        float var12 = var4 + 23.5F * var8;
        float var13 = var5 - 20.0F * var8;
        float var14 = var6 - 28.0F * var8;
        this.drawThemeWave(var1, var11, var12, var13, var14, var2.id_1630(), var2.id_1631(), var7, var8);
    }

    private boolean hasVisibleSettings(Cls_513 var1) {
        for (Cls_211 var3 : var1.getSettings()) {
            if (var3.Cls_008()) {
                return true;
            }
        }

        return false;
    }

    private static float getColorPickerHueY(float var0, float var1) {
        return var0 + 99.0F * var1;
    }

    private float cubicWavePoint(float var1, float var2, float var3, float var4, float var5) {
        float var6 = 1.0F - var5;
        return var6 * var6 * var6 * var1 + 3.0F * var6 * var6 * var5 * var2 + 3.0F * var6 * var5 * var5 * var3 + var5 * var5 * var5 * var4;
    }

    private String uniqueThemeName(String var1) {
        String var2 = var1.isBlank() ? "Custom" : var1;
        HashSet var3 = new HashSet();

        for (Cls_431 var5 : Cls_126.getInstance().getThemeManager().id_1623()) {
            var3.add(var5.getName().toLowerCase(Locale.ROOT));
        }

        String var6 = var2;
        int var7 = 2;

        while (var3.contains(var6.toLowerCase(Locale.ROOT))) {
            var6 = var2 + " " + var7++;
        }

        return var6;
    }

    private void playTypingSound(char var1) {
        if (var1 == ' ') {
            Cls_580.id_9286(0.8F);
        } else {
            int var2 = Math.floorMod(Character.toLowerCase(var1) * '%', 401);
            Cls_580.id_9286(0.8F + var2 / 1000.0F);
        }
    }

    private void renderFriendsTab(
        Cls_108 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11
    ) {
        float var12 = var2 + var6 + 16.0F * var11;
        float var13 = var3 + var7 + 12.0F * var11;
        float var14 = var4 - var6 - 32.0F * var11;
        float var15 = var5 - var7 - 24.0F * var11;
        List var16 = Moondlc.getInstance().getFriendManager().id_1107();
        float var17 = var13;
        float var18 = var15;
        if (var16.isEmpty()) {
            float var19 = var12 + var14 / 2.0F;
            float var20 = var13 + var15 / 2.0F - 10.0F * var11;
            float var21 = id_5619.id_9596.id_10598("2", 32.0F * var11);
            var1.drawText(id_5619.id_9596.id_9674(32.0F * var11), "2", var19 - var21 / 2.0F, var20 - 25.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
            String var22 = "SpeedModule friends.";
            float var23 = id_5619.id_9486.id_10598(var22, 20.0F * var11);
            var1.drawText(id_5619.id_9486.id_9674(20.0F * var11), var22, var19 - var23 / 2.0F, var20 + 12.0F * var11, new Cls_259(255, 255, 255, (int)(var10 * 255.0F)));
            String var24 = "You don't have any friends right now! Click to add.";
            float var25 = id_5619.id_10599.id_10598(var24, 11.0F * var11);
            var1.drawText(id_5619.id_10599.id_9674(11.0F * var11), var24, var19 - var25 / 2.0F, var20 + 38.0F * var11, new Cls_259(130, 130, 130, (int)(var10 * 255.0F)));
        } else {
            var1.method_44379((int)var12, (int)var17, (int)(var12 + var14), (int)(var17 + var18));
            float var36 = (var14 - 12.0F * var11) / 2.0F;
            float var37 = 32.0F * var11;
            float var38 = 12.0F * var11;
            float var39 = 8.0F * var11;
            float var40 = var17 + this.Cls_425;

            for (int var41 = 0; var41 < var16.size(); var41++) {
                String var43 = (String)var16.get(var41);
                int var26 = var41 % 2;
                int var27 = var41 / 2;
                float var28 = var12 + var26 * (var36 + var38);
                float var29 = var40 + var27 * (var37 + var39);
                if (!(var29 + var37 < var17) && !(var29 > var17 + var18)) {
                    boolean var30 = id_5162.id_4027(var8, var9, var28, var29, var36, var37);
                    Cls_259 var31 = var30 ? new Cls_259(24, 24, 26, (int)(var10 * 255.0F)) : new Cls_259(18, 18, 19, (int)(var10 * 255.0F));
                    Cls_358.id_2236(var1.method_51448(), var28, var29, var36, var37, Cls_549.all(6.0F * var11), var31);
                    Cls_358.id_2236(var1.method_51448(), var28, var29, var36, var37, Cls_549.all(6.0F * var11), new Cls_259(35, 35, 38, (int)(var10 * 100.0F)));
                    float var32 = 20.0F * var11;
                    float var33 = var28 + 6.0F * var11;
                    float var34 = var29 + (var37 - var32) / 2.0F;
                    this.drawPlayerHead(var1, var43, var33, var34, var32);
                    float var35 = var28 + 32.0F * var11;
                    var1.drawText(
                        id_5619.id_9586.id_9674(11.5F * var11), var43, var35, var29 + (var37 - 11.5F * var11) / 2.0F, new Cls_259(255, 255, 255, (int)(var10 * 255.0F))
                    );
                }
            }

            int var42 = (var16.size() + 1) / 2;
            float var44 = var42 * var37 + Math.max(0, var42 - 1) * var39;
            float var45 = Math.min(0.0F, var18 - var44);
            this.id_10562 = class_3532.method_15363(this.id_10562, var45, 0.0F);
            this.Cls_425 = this.Cls_425 + (this.id_10562 - this.Cls_425) * 0.15F;
            var1.method_44380();
        }
    }

    private Cls_259 themeAccent(float var1) {
        float var2 = class_3532.method_15363(var1, 0.0F, 255.0F);
        return this.id_5738.id_5177(var2);
    }

    private String animatedSearchDots() {
        int var1 = (int)(System.currentTimeMillis() / 220L % 4L);
        return ".".repeat(var1);
    }

    private void renderBlockPicker(Cls_108 var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
        float var9 = this.id_10575.id_5323();
        if (!(var9 < 0.01F) && this.id_3364 != null) {
            float var10 = 236.0F * var8;
            float var11 = 312.0F * var8;
            float var12 = var2 - (var10 + 10.0F * var8) * var9;
            float var13 = var3 + var4 + 10.0F * var8;
            Cls_358.id_6286(var1.method_51448(), var12, var13, var10, var11, 27.0F * var7 * var9 * var8, Cls_549.all(27.0F * var8), new Cls_259(255, 255, 255, var7 * 255.0F));
            Cls_358.id_2236(var1.method_51448(), var12, var13, var10, var11, Cls_549.all(27.0F * var8), new Cls_259(0, 0, 0, (int)(var7 * var9 * 0.85F * 255.0F)));
            float var14 = var12 + 8.0F * var8;
            float var15 = var13 + 8.0F * var8;
            float var16 = var10 - 16.0F * var8;
            float var17 = var11 - 16.0F * var8;
            Cls_358.id_2236(var1.method_51448(), var14, var15, var16, var17, Cls_549.all(15.0F * var8), new Cls_259(18, 18, 18, (int)(var7 * 255.0F)));
            float var18 = var15 + 8.0F * var8;
            Cls_358.id_2236(var1.method_51448(), var14 + 8.0F * var8, var18, var16 - 16.0F * var8, 20.0F * var8, Cls_549.all(4.0F * var8), this.themeAccent(var7 * 255.0F));
            var1.drawText(id_5619.id_10601.id_9674(10.0F * var8), "\uf002", var14 + 14.0F * var8, var18 + 5.0F * var8, new Cls_259(255, 255, 255, (int)(var7 * 180.0F)));
            String var19 = this.id_10576.isEmpty()
                ? (this.id_8695 ? "Search" + this.animatedSearchDots() : "Search...")
                : this.id_10576 + (this.id_8695 ? this.animatedSearchDots() : "");
            var19 = this.fitTextFromEnd(var19, id_5619.id_9586, 12.0F * var8, var16 - 48.0F * var8);
            var1.drawText(
                id_5619.id_9586.id_9674(12.0F * var8),
                var19,
                var14 + 28.0F * var8,
                var18 + 4.0F * var8,
                new Cls_259(255, 255, 255, (int)(var7 * (this.id_10576.isEmpty() ? 180.0F : 255.0F)))
            );
            float var20 = var18 + 28.0F * var8;
            float var21 = var17 - 45.0F * var8;
            var1.method_44379((int)var14, (int)var20, (int)(var14 + var16), (int)(var20 + var21));
            float var22 = -(this.id_9451.size() * 26.0F * var8 - var21);
            if (var22 > 0.0F) {
                var22 = 0.0F;
            }

            this.id_0566 = class_3532.method_15363(this.id_0566, var22, 0.0F);
            this.id_5310 = this.id_5310 + (this.id_0566 - this.id_5310) * 0.15F;
            Cls_108 var23 = var1;

            for (int var24 = 0; var24 < this.id_9451.size(); var24++) {
                class_2248 var25 = (class_2248)this.id_9451.get(var24);
                float var26 = var20 + var24 * 26.0F * var8 + this.id_5310;
                if (!(var26 + 22.0F * var8 < var20) && !(var26 > var20 + var21)) {
                    boolean var27 = this.id_3364.id_2719(var25);
                    Cls_259 var28 = var27 ? new Cls_259(32, 32, 32, (int)(var7 * 255.0F)) : new Cls_259(24, 24, 24, (int)(var7 * 80.0F));
                    Cls_358.id_2236(var1.method_51448(), var14 + 8.0F * var8, var26, var16 - 16.0F * var8, 22.0F * var8, Cls_549.all(4.0F * var8), var28);
                    class_1799 var29 = new class_1799(var25);
                    var1.method_51448().method_22903();
                    var1.method_51448().method_46416(var14 + 12.0F * var8, var26 + 3.0F * var8, 0.0F);
                    var1.method_51448().method_22905(var8, var8, 1.0F);
                    var23.method_51427(var29, 0, 0);
                    var1.method_51448().method_22909();
                    String var30 = var25.method_9518().getString();
                    var1.drawText(id_5619.id_9586.id_9674(12.0F * var8), var30, var14 + 34.0F * var8, var26 + 6.0F * var8, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
                    float var31 = var14 + var16 - 24.0F * var8;
                    Cls_259 var32 = var27 ? this.themeAccent(var7 * 255.0F) : new Cls_259(117, 117, 117, (int)(var7 * 255.0F));
                    Cls_358.id_2236(var1.method_51448(), var31, var26 + 3.0F * var8, 16.0F * var8, 16.0F * var8, Cls_549.all(4.0F * var8), var32);
                    String var33 = var27 ? "s" : "x";
                    var1.drawText(id_5619.id_9596.id_9674(8.0F * var8), var33, var31 + 4.0F * var8, var26 + 8.0F * var8, new Cls_259(255, 255, 255, (int)(var7 * 255.0F)));
                }
            }

            var1.method_44380();
        }
    }

    private float renderModuleCard(Cls_108 var1, float var2, float var3, float var4, Cls_513 var5, int var6, int var7, float var8, float var9) {
        Cls_323 var10 = (Cls_323)this.id_5289.get(var5);
        float var11 = var10.id_5323();
        float var12 = 0.0F;
        if (var11 > 0.01F) {
            for (Cls_211 var14 : var5.getSettings()) {
                if (var14.Cls_008()) {
                    var12 += (this.getSettingHeight(var14, var4 / var9) + 12.0F) * var9;
                }
            }

            if (var12 > 0.0F) {
                var12 += 8.0F * var9;
            }
        }

        float var37 = 50.0F * var9;
        float var38 = var37 + var12 * var11;
        Cls_358.id_2236(var1.method_51448(), var2, var3, var4, var38, Cls_549.all(10.0F * var9), new Cls_259(18, 18, 19, (int)(var8 * 255.0F)));
        Cls_358.id_2236(var1.method_51448(), var2, var3, var4, var38, Cls_549.all(10.0F * var9), new Cls_259(33, 33, 33, (int)(var8 * 60.0F)));
        Cls_259 var15 = var5.isEnabled() ? new Cls_259(255, 255, 255, (int)(var8 * 255.0F)) : new Cls_259(200, 200, 200, (int)(var8 * 255.0F));
        var1.drawText(id_5619.id_9266.id_9674(15.0F * var9), var5.getName(), var2 + 14.0F * var9, var3 + 11.0F * var9, var15);
        String var16 = class_1074.method_4662(var5.getInfo().description(), new Object[0]);
        if (var16.startsWith("modules.description") || var16.contains("modules.description")) {
            var16 = "SpeedModule description available.";
        }

        boolean var17 = var5 == this.id_8254 && System.currentTimeMillis() < this.id_6702;
        if (var17) {
            var16 = "SpeedModule settings available";
        }

        String var18 = this.formatBindName(var5.getKeyCode());
        if (this.id_0326 == var5 && this.id_10582 == null) {
            var18 = this.animatedSearchDots();
        }

        float var19 = id_5619.id_9586.id_10598(var18, 11.0F * var9);
        float var20 = Math.max(32.0F * var9, var19 + 10.0F * var9);
        float var21 = 18.0F * var9;
        float var22 = var2 + var4 - 14.0F * var9 - 24.0F * var9 - 8.0F * var9 - var20;
        float var23 = var3 + 16.0F * var9;
        float var24 = Math.max(0.0F, var22 - var2 - 22.0F * var9);
        var16 = this.ellipsizeEnd(var16, id_5619.id_10599, 10.0F * var9, var24);
        var1.drawText(
            id_5619.id_10599.id_9674(10.0F * var9),
            var16,
            var2 + 14.0F * var9,
            var3 + 28.0F * var9,
            var17 ? this.themeAccent(var8 * 255.0F) : new Cls_259(103, 103, 103, (int)(var8 * 255.0F))
        );
        Cls_358.id_2236(var1.method_51448(), var22, var23, var20, var21, Cls_549.all(4.0F * var9), new Cls_259(217, 217, 217, (int)(var8 * 255.0F)));
        var1.drawText(id_5619.id_9586.id_9674(11.0F * var9), var18, var22 + (var20 - var19) / 2.0F, var23 + 4.0F * var9, new Cls_259(0, 0, 0, (int)(var8 * 255.0F)));
        float var25 = var2 + var4 - 36.0F * var9;
        float var26 = var3 + 17.0F * var9;
        float var27 = 24.0F * var9;
        float var28 = 15.0F * var9;
        Cls_323 var29 = (Cls_323)this.id_10577.get(var5);
        float var30 = var29 != null ? var29.id_5323() : (var5.isEnabled() ? 1.0F : 0.0F);
        Cls_259 var31 = Cls_424.id_7188(new Cls_259(103, 103, 103, (int)(var8 * 255.0F)), this.themeAccent(var8 * 255.0F), var30);
        Cls_358.id_2236(var1.method_51448(), var25, var26, var27, var28, Cls_549.all(7.5F * var9), var31);
        float var32 = 11.0F * var9;
        float var33 = var25 + 2.0F * var9 + 9.0F * var9 * var30;
        Cls_358.id_2236(var1.method_51448(), var33, var26 + 2.0F * var9, var32, var32, Cls_549.all(5.5F * var9), new Cls_259(18, 18, 18, (int)(var8 * 255.0F)));
        if (var11 > 0.01F) {
            var1.method_44379((int)var2, (int)(var3 + var37), (int)(var2 + var4), (int)(var3 + var38));
            float var34 = var3 + var37 + 4.0F * var9;
            Cls_358.id_2236(
                var1.method_51448(),
                var2 + 14.0F * var9,
                var3 + var37 - 1.0F * var9,
                var4 - 28.0F * var9,
                1.0F * var9,
                Cls_549.id_6336,
                new Cls_259(33, 33, 33, (int)(var8 * 255.0F * var11))
            );

            for (Cls_211 var36 : var5.getSettings()) {
                if (var36.Cls_008()) {
                    this.renderSetting(var1, var2, var4, var34, var36, var6, var7, var8 * var11, var9);
                    var34 += (this.getSettingHeight(var36, var4 / var9) + 12.0F) * var9;
                }
            }

            var1.method_44380();
        }

        return var38;
    }

    private List getVisibleThemes() {
        String var1 = this.id_10564.trim().toLowerCase(Locale.ROOT);
        List<Cls_431> var2 = Cls_126.getInstance().getThemeManager().id_1623();
        if (!var1.isEmpty()) {
            var2.removeIf(t -> Cls_716.deobf_lambda_getVisibleThemes_6(var1, t));
        }

        return var2;
    }

    private void drawPlayerHead(Cls_108 var1, String var2, float var3, float var4, float var5) {
        class_745 var6 = this.getOrCreatePreviewPlayer(var2);
        if (var6 != null) {
            try {
                Cls_058.id_1196.id_5646(var1.method_51448(), var6, var3, var4, var5, var5, 0.0F, 4.0F, Color.WHITE);
            } catch (Exception var8) {
            }
        }
    }

    private void renderSidebarTabs(Cls_108 var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10) {
        float var11 = var3 + var6 + 18.0F * var10;
        var1.drawText(id_5619.id_9486.id_9674(9.0F * var10), "FEATURES", var2 + 12.0F * var10, var11, new Cls_259(103, 103, 103, (int)(var9 * 255.0F)));
        var11 += 14.0F * var10;
        float var12 = this.id_10561.id_5323();
        float var13;
        if (var12 <= 4.0F) {
            var13 = var3 + var6 + 32.0F * var10 + var12 * 32.0F * var10;
        } else {
            var13 = var3 + var4 - 136.0F * var10 + (var12 - 5.0F) * 32.0F * var10;
        }

        Cls_358.id_2236(var1.method_51448(), var2 + 8.0F * var10, var13, var5 - 16.0F * var10, 26.0F * var10, Cls_549.all(6.0F * var10), this.themeAccent(var9 * 255.0F));
        Cls_750[] var14 = new Cls_750[]{Cls_750.id_4796, Cls_750.id_8500, Cls_750.id_8501, Cls_750.id_2421, Cls_750.id_8499};

        for (Cls_750 var18 : var14) {
            boolean var19 = class_3532.method_15340(var7, (int)var2, (int)(var2 + var5)) == var7
                && class_3532.method_15340(var8, (int)var11, (int)(var11 + 26.0F * var10)) == var8;
            boolean var20 = this.id_3676 == var18;
            Cls_259 var21 = var20
                ? new Cls_259(255, 255, 255, (int)(var9 * 255.0F))
                : (var19 ? new Cls_259(200, 200, 200, (int)(var9 * 255.0F)) : new Cls_259(180, 180, 180, (int)(var9 * 255.0F)));
            String var22 = this.getCategoryIcon(var18);
            id_3563 var23 = this.getCategoryIconFont(var18);
            float var24 = var23 == id_5619.id_0429 ? 14.5F * var10 : 12.0F * var10;
            float var25 = var23.id_10598(var22, var24);
            float var26 = var2 + 18.0F * var10 - var25 / 2.0F;
            if (var18 == Cls_750.id_4796) {
                var26 += 1.0F * var10;
            }

            float var27 = var23 == id_5619.id_0429 ? var11 + 7.0F * var10 + 0.5F * var10 : var11 + 7.0F * var10;
            var1.drawText(var23.id_9674(var24), var22, var26, var27, var21);
            String var28 = var18.getName();
            if (var18 == Cls_750.id_2421) {
                var28 = "Visuals";
            }

            if (var18 == Cls_750.id_8499) {
                var28 = "Others";
            }

            var1.drawText(id_5619.id_9266.id_9674(12.0F * var10), var28, var2 + 36.0F * var10, var11 + 7.0F * var10, var21);
            var11 += 32.0F * var10;
        }

        var11 = var3 + var4 - 150.0F * var10;
        var1.drawText(id_5619.id_9486.id_9674(9.0F * var10), "OTHERS", var2 + 12.0F * var10, var11, new Cls_259(103, 103, 103, (int)(var9 * 255.0F)));
        var11 += 14.0F * var10;
        Cls_750[] var32 = new Cls_750[]{Cls_750.id_7914, Cls_750.id_10207};

        for (Cls_750 var36 : var32) {
            boolean var37 = class_3532.method_15340(var7, (int)var2, (int)(var2 + var5)) == var7
                && class_3532.method_15340(var8, (int)var11, (int)(var11 + 26.0F * var10)) == var8;
            boolean var38 = this.id_3676 == var36;
            Cls_259 var39 = var38
                ? new Cls_259(255, 255, 255, (int)(var9 * 255.0F))
                : (var37 ? new Cls_259(200, 200, 200, (int)(var9 * 255.0F)) : new Cls_259(180, 180, 180, (int)(var9 * 255.0F)));
            String var40 = this.getCategoryIcon(var36);
            id_3563 var41 = this.getCategoryIconFont(var36);
            float var42 = var41 == id_5619.id_0429 ? 14.5F * var10 : 12.0F * var10;
            float var43 = var41.id_10598(var40, var42);
            float var44 = var2 + 18.0F * var10 - var43 / 2.0F;
            float var45 = var41 == id_5619.id_0429 ? var11 + 7.0F * var10 + 0.5F * var10 : var11 + 7.0F * var10;
            var1.drawText(var41.id_9674(var42), var40, var44, var45, var39);
            var1.drawText(id_5619.id_9266.id_9674(12.0F * var10), var36.getName(), var2 + 36.0F * var10, var11 + 7.0F * var10, var39);
            var11 += 32.0F * var10;
        }
    }

    private void filterBlocks() {
        this.id_9451.clear();
        String var1 = this.id_10576.toLowerCase();

        for (class_2248 var3 : this.id_7166) {
            if (var3.method_9518().getString().toLowerCase().contains(var1)) {
                this.id_9451.add(var3);
            }
        }
    }

    private void playSliderSound() {
        long var1 = System.currentTimeMillis();
        if (var1 - this.id_8355 >= 40L) {
            this.id_8355 = var1;
            Cls_580.id_2662(Cls_580.id_9259);
        }
    }

    private String formatBindName(int var1) {
        if (var1 == -1) {
            return "NONE";
        } else if (var1 >= 0 && var1 <= 4) {
            return "MOUSE" + (var1 + 1);
        } else {
            String var2 = GLFW.glfwGetKeyName(var1, 0);
            if (var2 != null && !var2.isBlank()) {
                return var2.toUpperCase(Locale.ROOT);
            } else {
                String var3 = Cls_322.getKeyName(var1);
                if (var3 != null && !var3.isBlank() && !var3.equalsIgnoreCase("NONE")) {
                    return var3.toUpperCase(Locale.ROOT);
                } else {
                    return var1 == 256 ? "ESC" : "KEY_" + var1;
                }
            }
        }
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private List getVisibleModules() {
        String var1 = this.id_10564.trim().toLowerCase(Locale.ROOT);
        boolean var2 = !var1.isEmpty();
        ArrayList var3 = new ArrayList();

        for (Cls_513 var5 : Cls_126.getInstance().getModuleManager().id_6390()) {
            boolean var6 = switch (id_7072.id_3505[var5.getCategory().ordinal()]) {
                case 1, 2, 3, 4, 5 -> true;
                default -> false;
            };
            if (var6 && (var2 || var5.getCategory() == this.id_3676) && (!var2 || var5.getName().toLowerCase(Locale.ROOT).contains(var1))) {
                var3.add(var5);
            }
        }

        return var3;
    }

    private boolean isBuiltInTheme(String var1) {
        return var1 == null || var1.equalsIgnoreCase("MoonDLC") || var1.equalsIgnoreCase("Dark") || var1.equalsIgnoreCase("Light");
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private String getCategoryIcon(Cls_750 var1) {
        switch (id_7072.id_3505[var1.ordinal()]) {
            case 1:
                return "\ue65e";
            case 2:
                return "1";
            case 3:
                return "2";
            case 4:
                return "3";
            case 5:
                return "\ue0d7";
            case 6:
                return "2";
            case 7:
                return "\ue247";
            default:
                return "4";
        }
    }

    private void updateAnimations() {
        this.id_2465.id_3209(this.Cls_077 ? us.m0vy.moondlc.m0vyguard.Cls_086.id_1733 : us.m0vy.moondlc.m0vyguard.Cls_086.Cls_060);
        this.id_2465.id_1625(!this.Cls_077);
        this.id_10575.id_1625(this.id_3364 != null);
        this.id_10561.id_1640(this.getCategoryIndex(this.id_3676));
        this.id_3715.id_3209(this.id_8860 ? us.m0vy.moondlc.m0vyguard.Cls_086.id_1732 : us.m0vy.moondlc.m0vyguard.Cls_086.id_1733);
        this.id_3715.id_1625(this.id_8860);
        this.id_8943.id_3209(this.id_10571 ? us.m0vy.moondlc.m0vyguard.Cls_086.id_1732 : us.m0vy.moondlc.m0vyguard.Cls_086.id_1733);
        this.id_8943.id_1625(this.id_10571);
        this.id_8479.id_3209(this.id_10571 && this.id_10573 != 0 ? us.m0vy.moondlc.m0vyguard.Cls_086.id_1732 : us.m0vy.moondlc.m0vyguard.Cls_086.id_1733);
        this.id_8479.id_1625(this.id_10571 && this.id_10573 != 0);
        this.id_10581.id_3209(this.id_0071 && this.id_9379 != null ? us.m0vy.moondlc.m0vyguard.Cls_086.id_1732 : us.m0vy.moondlc.m0vyguard.Cls_086.id_1733);
        this.id_10581.id_1625(this.id_0071 && this.id_9379 != null);
        if (!this.id_0071 && this.id_10581.id_5323() <= 0.001F) {
            this.id_9379 = null;
        }

        for (Cls_513 var3 : Cls_126.getInstance().getModuleManager().id_6390()) {
            Cls_323 var4 = this.id_5289.computeIfAbsent(var3, Cls_716::deobf_lambda_updateAnimations_1);
            boolean var5 = this.id_0367.computeIfAbsent(var3, Cls_716::deobf_lambda_updateAnimations_2);
            var4.id_1625(var5);
            Cls_323 var6 = this.id_10577.computeIfAbsent(var3, Cls_716::deobf_lambda_updateAnimations_3);
            var6.id_1625(var3.isEnabled());
            var3.refreshAnimations();

            for (Cls_211 var8 : var3.getSettings()) {
                if (var8 instanceof Cls_414) {
                    Cls_323 var9 = this.id_10578.computeIfAbsent(var8, Cls_716::deobf_lambda_updateAnimations_4);
                    var9.id_1625(((Cls_414)var8).id_6175());
                }
            }
        }
    }

    private void drawThemeWave(Cls_108 var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
        Matrix4f var10 = var1.method_51448().method_23760().method_23761();
        Cls_259 var11 = new Cls_259(var6);
        Cls_259 var12 = new Cls_259(var7);
        short var13 = 256;
        float[] var14 = new float[var13 + 1];
        float[] var15 = new float[var13 + 1];
        float[] var16 = new float[var13 + 1];
        float[] var17 = new float[var13 + 1];

        for (int var18 = 0; var18 <= var13; var18++) {
            float var19 = (float)var18 / var13;
            var14[var18] = var2 + var4 * var19;
            var15[var18] = var3 + var5 * (1.0F - this.themePreviewWave(var19));
        }

        for (int var35 = 0; var35 <= var13; var35++) {
            int var37 = Math.max(0, var35 - 1);
            int var20 = Math.min(var13, var35 + 1);
            float var21 = var14[var20] - var14[var37];
            float var22 = var15[var20] - var15[var37];
            float var23 = Math.max(1.0E-4F, (float)Math.sqrt(var21 * var21 + var22 * var22));
            var16[var35] = -var22 / var23;
            var17[var35] = var21 / var23;
        }

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53876);
        Cls_259 var36 = var11.id_5177(var8 * 225.0F);
        Cls_259 var38 = var12.id_5177(var8 * 225.0F);
        class_287 var39 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27379, class_290.field_1576);

        for (int var40 = 0; var40 < var13; var40++) {
            float var41 = (float)var40 / var13;
            float var42 = (float)(var40 + 1) / var13;
            Cls_259 var24 = Cls_259.id_5180(var36, var38, var41);
            Cls_259 var25 = Cls_259.id_5180(var36, var38, var42);
            float var26 = var14[var40];
            float var27 = var15[var40];
            float var28 = var14[var40 + 1];
            float var29 = var15[var40 + 1];
            float var30 = 0.58F * var9;
            float var31 = var26 + var16[var40] * var30;
            float var32 = var27 + var17[var40] * var30;
            float var33 = var28 + var16[var40 + 1] * var30;
            float var34 = var29 + var17[var40 + 1] * var30;
            var39.method_22918(var10, var26, var3 + var5, 0.0F).method_39415(var24.id_2231());
            var39.method_22918(var10, var28, var3 + var5, 0.0F).method_39415(var25.id_2231());
            var39.method_22918(var10, var33, var34, 0.0F).method_39415(var25.id_2231());
            var39.method_22918(var10, var26, var3 + var5, 0.0F).method_39415(var24.id_2231());
            var39.method_22918(var10, var33, var34, 0.0F).method_39415(var25.id_2231());
            var39.method_22918(var10, var31, var32, 0.0F).method_39415(var24.id_2231());
        }

        class_286.method_43433(var39.method_60800());
        this.drawThemeWaveFeather(var10, var14, var15, var16, var17, var11, var12, var9, var8);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void updateRangeSettingFromMouse(Cls_109 var1, float var2, float var3, float var4) {
        if (!(var4 <= 0.0F) && !(var1.id_2253() <= var1.id_2247())) {
            double var5 = class_3532.method_15350((var2 - var3) / var4, 0.0, 1.0);
            float var7 = (float)(var1.id_2247() + var5 * (var1.id_2253() - var1.id_2247()));
            float var8 = this.id_0125 ? var1.id_2245() : var1.id_2249();
            if (this.id_0125) {
                var1.id_2251(Math.min(var7, var1.id_2249()));
            } else {
                var1.id_2255(Math.max(var7, var1.id_2245()));
            }

            float var9 = this.id_0125 ? var1.id_2245() : var1.id_2249();
            if (Float.compare(var8, var9) != 0) {
                this.playSliderSound();
            }
        }
    }

    private float getModuleColorPickerProgress(Cls_207 var1) {
        return this.id_9379 == var1 ? this.id_10581.id_5323() : 0.0F;
    }

    private void positionEmbeddedModuleColorPicker(float var1, float var2, float var3, float var4) {
        this.id_3085 = Math.max(144.0F * var4, var2 - 28.0F * var4);
        this.id_10579 = var1 + (var2 - this.id_3085) / 2.0F;
        this.id_10580 = var3 + 28.0F * var4;
    }

    private class_745 deobf_lambda_getOrCreatePreviewPlayer_10(String var1, String var2) {
        UUID var3 = UUID.nameUUIDFromBytes(("OfflinePlayer:" + var1).getBytes(StandardCharsets.UTF_8));
        GameProfile var4 = new GameProfile(var3, var1);
        return new class_745(this.field_22787.field_1687, var4);
    }

    private boolean handleModuleColorPickerClick(double var1, double var3, int var5, float var6) {
        if (this.id_9379 == null) {
            return false;
        }

        float var7 = 118.0F * var6;
        if (!id_5162.id_4027(var1, var3, this.id_10579, this.id_10580, this.id_3085, var7)) {
            return false;
        }

        if (var5 != 0) {
            return true;
        }

        int var8 = this.getColorPickerControl(var1, var3, this.id_10579, this.id_10580, this.id_3085, var6);
        if (var8 >= 0) {
            this.Cls_294 = var8;
            this.updateModuleColorFromMouse((float)var1, (float)var3, var6);
        }

        return true;
    }

    private void updateNumberSettingFromMouse(Cls_136 var1, float var2, float var3, float var4) {
        if (!(var4 <= 0.0F) && !(var1.id_2751() <= var1.id_2746())) {
            float var5 = var1.id_2626();
            double var6 = class_3532.method_15350((var2 - var3) / var4, 0.0, 1.0);
            var1.id_2627((float)(var1.id_2746() + var6 * (var1.id_2751() - var1.id_2746())));
            if (Float.compare(var5, var1.id_2626()) != 0) {
                this.playSliderSound();
            }
        }
    }

    private void renderAddFriendModal(Cls_108 var1, float var2, float var3, int var4, int var5, float var6, float var7) {
        float var8 = this.id_3715.id_5323();
        if (!(var8 <= 0.001F)) {
            float var9 = 110.0F * var7;
            float var10 = 57.0F * var7;
            float var11 = this.id_7465;
            float var12 = this.id_8306;
            if (var11 + var9 > var2 - 10.0F * var7) {
                var11 = var2 - var9 - 10.0F * var7;
            }

            if (var12 + var10 > var3 - 10.0F * var7) {
                var12 = var3 - var10 - 10.0F * var7;
            }

            Cls_358.id_2236(var1.method_51448(), var11, var12, var9, var10, Cls_549.all(6.0F * var7), new Cls_259(21, 21, 21, (int)(var6 * 255.0F * var8)));
            float var13 = var12 + 10.0F * var7;
            Cls_358.id_2236(
                var1.method_51448(),
                var11 + 8.0F * var7,
                var13,
                94.0F * var7,
                19.0F * var7,
                Cls_549.all(4.0F * var7),
                new Cls_259(27, 27, 27, (int)(var6 * 255.0F * var8))
            );
            if (this.id_10121.isEmpty() && !this.id_6934) {
                var1.drawText(
                    id_5619.id_9586.id_9674(10.0F * var7), "Enter Name...", var11 + 12.0F * var7, var13 + 5.0F * var7, new Cls_259(103, 103, 103, (int)(var6 * 255.0F * var8))
                );
            } else {
                String var14 = this.id_10121 + (this.id_6934 ? this.animatedSearchDots() : "");
                var14 = this.fitTextFromEnd(var14, id_5619.id_9586, 10.0F * var7, 86.0F * var7);
                var1.drawText(id_5619.id_9586.id_9674(10.0F * var7), var14, var11 + 12.0F * var7, var13 + 5.0F * var7, new Cls_259(255, 255, 255, (int)(var6 * 255.0F * var8)));
            }

            float var18 = var12 + 35.0F * var7;
            boolean var15 = id_5162.id_4027(var4, var5, var11 + 8.0F * var7, var18, 94.0F * var7, 13.0F * var7);
            Cls_259 var16 = var15 ? this.themeAccent(var6 * 255.0F * var8) : new Cls_259(27, 27, 27, (int)(var6 * 255.0F * var8));
            Cls_358.id_2236(var1.method_51448(), var11 + 8.0F * var7, var18, 94.0F * var7, 13.0F * var7, Cls_549.all(3.0F * var7), var16);
            var1.drawText(id_5619.id_9596.id_9674(8.0F * var7), "s", var11 + 18.0F * var7, var18 + 3.0F * var7, new Cls_259(255, 255, 255, (int)(var6 * 255.0F * var8)));
            var1.drawText(id_5619.id_9586.id_9674(10.0F * var7), "Confirm", var11 + 32.0F * var7, var18 + 3.0F * var7, new Cls_259(255, 255, 255, (int)(var6 * 255.0F * var8)));
        }
    }

    private void deobf_lambda_render_5(class_332 var1, int var2, int var3, float var4) {
        this.renderContent(var1, var2, var3, var4);
    }

    public void startClosing() {
        if (!this.Cls_077) {
            this.Cls_077 = true;
            this.id_2465.id_3209(us.m0vy.moondlc.m0vyguard.Cls_086.id_1733);
            this.id_2465.id_1625(false);
            Cls_580.id_2662(Cls_580.id_0632);
        }
    }
}
