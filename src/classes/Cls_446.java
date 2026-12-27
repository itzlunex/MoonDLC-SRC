package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class Cls_446 implements Cls_595, Cls_144 {
    public static final float id_5674 = 0.5F;
    public static Cls_603 id_4032;
    private static Cls_603 id_7748;
    private static Cls_603 id_2814;
    private static Cls_603 id_6303;
    private static Cls_603 id_7749;
    private static Cls_603 id_4521;
    private static Cls_603 id_7750;
    private static Cls_603 id_7751;
    public static Cls_293 id_6549;
    private static Cls_788 id_7752;

    public static synchronized void id_7509() {
        if (id_4032 == null || id_7751 == null) {
            id_4032 = new Cls_603(Identifier.of("moondlc", "rectangle/data"), VertexFormats.POSITION_COLOR);
            id_7748 = new Cls_603(Identifier.of("moondlc", "squircle/data"), VertexFormats.POSITION_COLOR);
            id_6303 = new Cls_603(Identifier.of("moondlc", "squircle_texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            id_2814 = new Cls_603(Identifier.of("moondlc", "texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
            id_7749 = new Cls_603(Identifier.of("moondlc", "border/data"), VertexFormats.POSITION_COLOR);
            id_4521 = new Cls_603(Identifier.of("moondlc", "loading/data"), VertexFormats.POSITION_COLOR);
            id_7750 = new Cls_603(Identifier.of("moondlc", "rect/liquidglass"), VertexFormats.POSITION_TEXTURE_COLOR);
            id_7751 = new Cls_603(Identifier.of("moondlc", "gradient_rectangle/data"), VertexFormats.POSITION_COLOR);
            id_6549 = new Cls_293();
            id_6549.id_5511();
        }
    }

    public static void id_2309(MatrixStack var0, LivingEntity var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_097.id_1964(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6));
    }

    public static Cls_603 id_7754() {
        return id_7748;
    }

    public static void id_2310(MatrixStack var0, AbstractClientPlayerEntity var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_097.id_1986(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6));
    }

    public static void id_2321(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1973(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    private static Cls_080 id_7644(Cls_752 var0) {
        return var0 == null ? null : Cls_080.id_1609(id_7753(var0.id_7755()), id_7753(var0.id_7756()), id_7753(var0.id_7757()), id_7753(var0.id_7758()));
    }

    public static void id_0492(
        MatrixStack var0,
        float var1,
        float var2,
        float var3,
        float var4,
        Cls_146 var5,
        Cls_574 var6,
        float var7,
        float var8,
        Cls_574 var9,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float var14,
        boolean var15
    ) {
        Cls_097.id_1981(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6), var7, var8, id_7753(var9), var10, var11, var12, var13, var14, var15);
    }

    private static Cls_691 id_7022(Cls_146 var0) {
        return var0 == null ? null : new Cls_691(var0.topLeftRadius(), var0.topRightRadius(), var0.bottomRightRadius(), var0.bottomLeftRadius());
    }

    public static void id_2299(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_097.id_1298(var0, var1, var2, var3, var4, var5, id_7753(var6));
    }

    public static void id_2306(MatrixStack var0, Cls_111 var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_097.id_1985(var0, id_7759(var1), var2, var3, var4, var5, id_7753(var6));
    }

    public static void id_0572() {
        Cls_358.id_4176();
    }

    public static void id_2317(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, float var6, Cls_146 var7, Cls_574 var8) {
        Cls_097.id_1957(var0, var1, var2, var3, var4, var5, var6, id_7022(var7), id_7753(var8));
    }

    public static void id_0903(
        MatrixStack var0,
        float var1,
        float var2,
        float var3,
        float var4,
        Cls_146 var5,
        Cls_574 var6,
        float var7,
        int var8,
        Cls_574 var9,
        float var10,
        boolean var11,
        float var12,
        float var13,
        float var14,
        boolean var15
    ) {
        Cls_097.id_1981(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6), var7, var8, id_7753(var9), var10, var11, var12, var13, var14, var15);
    }

    public static void id_2316(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1980(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    private static Cls_349 id_7753(Cls_574 var0) {
        return var0 == null ? null : Cls_349.id_1261(var0.id_2304());
    }

    public static void id_7760() {
        Cls_358.id_6285();
    }

    public static void id_2319(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1969(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    public static void id_2320(MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, Cls_146 var6) {
        Cls_097.id_1987(var0, var1, var2, var3, var4, var5, id_7022(var6));
    }

    public static void id_2296(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_097.id_1970(var0, var1, var2, var3, var4, id_7022(var5), id_7753(var6));
    }

    private static Cls_225 id_7759(Cls_111 var0) {
        return var0 == null ? null : Cls_225.valueOf(var0.name());
    }

    public static void id_2297(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_146 var5, Cls_752 var6) {
        Cls_097.id_1974(var0, var1, var2, var3, var4, id_7022(var5), id_7644(var6));
    }

    public static void id_2300(
        MatrixStack var0, Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_574 var10
    ) {
        Cls_097.Cls_161(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, id_7753(var10));
    }

    public static void id_2308(MatrixStack var0, float var1, float var2, float var3, float var4, Cls_574 var5) {
        Cls_097.id_1268(var0, var1, var2, var3, var4, id_7753(var5));
    }

    public static void id_2312(MatrixStack var0, Vec2f var1, Vec2f var2, Vec2f var3, Vec2f var4, Cls_574 var5, int var6) {
        Cls_097.id_1978(var0, var1, var2, var3, var4, id_7753(var5), var6);
    }

    private static String[] prvh35zol(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static void id_2325(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1989(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    public static void id_2307(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_0477(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }

    public static void id_2311(MatrixStack var0, Vec2f var1, Vec2f var2, Cls_574 var3) {
        Cls_097.id_1976(var0, var1, var2, id_7753(var3));
    }

    public static void id_2324(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_097.id_1977(var0, var1, var2, var3, var4, var5, id_7022(var6), id_7753(var7));
    }
}
