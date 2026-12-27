package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.text.Text;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public final class Cls_258 {
    private final String id_3371;
    private final AbstractTexture id_5127;
    private final Cls_837 id_5128;
    private final Cls_306 id_1061;
    private final Map id_4732;
    private final Map id_5129;
    private final ConcurrentHashMap id_5130 = new ConcurrentHashMap();
    private static final int id_5131 = 1229787787;
    private static final int id_5132 = 458561302;

    public String getName() {
        return this.id_3371;
    }

    public static Cls_258 fallback(String name) {
        return new Cls_258(name, null, new Cls_837(), null, new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public Cls_258(String var1, AbstractTexture var2, Cls_837 var3, Cls_306 var4, Map var5, Map var6) {
        this.id_3371 = var1;
        this.id_5127 = var2;
        this.id_5128 = var3;
        this.id_1061 = var4;
        this.id_4732 = var5;
        this.id_5129 = var6;
    }

    public void id_5135() {
        this.id_5130.clear();
    }

    public Cls_837 id_1189() {
        return this.id_5128;
    }

    private static Integer id_5136(int var0) {
        return var0;
    }

    private static String id_5137(String var0, CharSequence var1, CharSequence var2) {
        return var0.replace(var1, var2);
    }

    private static String id_5138(String var0, int var1, int var2, int var3) {
        return id_1001(var0, var1, var2, var3);
    }

    private static String[] id_5139(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_5140(Cls_258 var0, String var1, float var2) {
        return var0.id_5141(var1, var2);
    }

    private static Float id_5142(float var0) {
        return var0;
    }

    private static int id_5143(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String[] l44gqyd8cxs0(String var0) {
        return var0.split("\u0007\u0011", -1);
    }

    private static Float id_5144(float var0) {
        return var0;
    }

    public Cls_481 id_1295(float var1) {
        return new Cls_481(this, var1);
    }

    private static long id_0734(String var0, float var1, boolean var2) {
        int var3 = var0.hashCode();
        return var3 & (4294967295L)
            ^ (long)Float.floatToIntBits(var1) << 32
            ^ (var2 ? -7046029254386353131L : 0L);
    }

    public Cls_306 id_1294() {
        return this.id_1061;
    }

    public float id_4633(String var1, float var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var1 = var1.replace("і", "i")
            .replace("І", id_1001("弁", 1468034517, id_5143(577037771, 18), 380009984));
        NameProtectModule var3 = (NameProtectModule)Moondlc.getInstance().getModuleManager().id_0006(NameProtectModule.class);
        boolean var4 = var3.id_0007();
        if (var4) {
            var1 = var3.id_5145(var1);
        }

        long var5 = id_0734(var1, var2, var4);
        Float var7 = (Float)this.id_5130.get(var5);
        if (var7 != null) {
            return var7;
        }

        float var8 = id_5140(this, var1, var2);
        this.id_5130.put(var5, var8);
        return var8;
    }

    private static Integer id_5147(int var0) {
        return var0;
    }

    private static int id_5148(AbstractTexture var0) {
        return var0.getGlId();
    }

    private static boolean id_5149(NameProtectModule var0) {
        return var0.id_0007();
    }

    private static String id_1001(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1191940960) + var2 ^ var5 * 971457001) ^ id_5131) + id_5132);
        }

        return new String(var4);
    }

    public float id_5150(Text var1, float var2) {
        return this.id_4633(var1.getString(), var2);
    }

    public static Cls_153 id_5151() {
        return new Cls_153();
    }

    public int id_1187() {
        if (this.id_5127 == null) {
            return 0;
        }

        return id_5148(this.id_5127);
    }

    public void id_2748(Matrix4f var1, VertexConsumer var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
        if (this.id_5127 == null) {
            return;
        }

        int var11 = -1;
        boolean var12 = false;

        for (int var13 = 0; var13 < var3.length(); var13++) {
            char var14 = var3.charAt(var13);
            if (var12) {
                var12 = false;
            } else if (var14 == (167)) {
                var12 = true;
            } else {
                Cls_030 var15 = (Cls_030)this.id_4732.get(Integer.valueOf(var14));
                if (var15 != null) {
                    Map var16 = (Map)this.id_5129.get(var11);
                    if (var16 != null) {
                        var7 += ((Number)var16.getOrDefault(Integer.valueOf(var14), id_5142(0.0F))).floatValue() * var4;
                    }

                    var7 += var15.id_0898(var1, var2, var4, var7, var8, var9, var10) + var5 + var6;
                    var11 = var14;
                }
            }
        }
    }

    public float id_5141(String var1, float var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var1 = id_5137(var1, "і", "i").replace("І", "I");
        int var3 = -1;
        float var4 = 0.0F;
        boolean var5 = false;
        NameProtectModule var6 = (NameProtectModule)Moondlc.getInstance().getModuleManager().id_0006(NameProtectModule.class);
        if (var6 != null && id_5149(var6)) {
            var1 = var6.id_5145(var1);
        }

        if (this.id_5127 == null) {
            return us.movy.moondlc.RenderFallback.textWidth(var1, var2);
        }

        float var7 = 0.025F * var2;

        for (int var8 = 0; var8 < var1.length(); var8++) {
            char var9 = var1.charAt(var8);
            if (var5) {
                var5 = false;
            } else if (var9 == (167)) {
                var5 = true;
            } else {
                Cls_030 var10 = (Cls_030)this.id_4732.get(id_5136(var9));
                if (var10 != null) {
                    Map var11 = (Map)this.id_5129.get(var3);
                    if (var11 != null) {
                        var4 += ((Number)var11.getOrDefault(id_5147(var9), id_5144(0.0F))).floatValue() * var2;
                    }

                    var4 += var10.id_0897(var2) + var7;
                    var3 = var9;
                }
            }
        }

        return var4;
    }
}
