package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.text.Text;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public final class MenuFont {
    private final String name;
    private final AbstractTexture abstractTexture;
    private final MenuAtlasInfo menuAtlasInfo;
    private final MenuFontMetrics menuFontMetrics;
    private final Map map2;
    private final Map map3;
    private final ConcurrentHashMap map = new ConcurrentHashMap();

    public String getName() {
        return this.name;
    }

    public static MenuFont fallback(String name) {
        return new MenuFont(name, null, new MenuAtlasInfo(), null, new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public MenuFont(String name, AbstractTexture texture, MenuAtlasInfo menuAtlasInfo, MenuFontMetrics metrics, Map map, Map map2) {
        this.name = name;
        this.abstractTexture = texture;
        this.menuAtlasInfo = menuAtlasInfo;
        this.menuFontMetrics = metrics;
        this.map2 = map;
        this.map3 = map2;
    }

    public float getWidth(String text, float size) {
        text = text.replace("і", "i").replace("І", "I");
        boolean var3 = false;
        long var4 = id_2333(text, size, var3);
        Float map = (Float)this.map.get(var4);
        if (map != null) {
            return map;
        }

        float var7 = this.id_10385(text, size);
        this.map.put(var4, var7);
        return var7;
    }

    public MenuFontMetrics getMenuFontMetrics() {
        return this.menuFontMetrics;
    }

    public int getGlId() {
        return this.abstractTexture != null ? this.abstractTexture.getGlId() : 0;
    }

    public void appendText(Matrix4f matrix, VertexConsumer buffer, String text, float size, float var5, float var6, float x, float y, float z, int argb) {
        if (this.abstractTexture == null) {
            return;
        }
        int var11 = -1;
        boolean var12 = false;

        for (int i = 0; i < text.length(); i++) {
            char var14 = text.charAt(i);
            if (var12) {
                var12 = false;
            } else if (var14 == 167) {
                var12 = true;
            } else {
                MenuFontGlyph map2 = (MenuFontGlyph)this.map2.get(Integer.valueOf(var14));
                if (map2 != null) {
                    Map<Integer, Float> map3 = (Map<Integer, Float>)this.map3.get(var11);
                    if (map3 != null) {
                        x += map3.getOrDefault(Integer.valueOf(var14), 0.0F) * size;
                    }

                    x += map2.id_9303(matrix, buffer, size, x, y, z, argb) + var5 + var6;
                    var11 = var14;
                }
            }
        }
    }

    public MenuSizedFont createMenuSizedFont(float size) {
        return new MenuSizedFont(this, size);
    }

    public static MenuFontBuilder createMenuFontBuilder() {
        return new MenuFontBuilder();
    }

    public float id_10385(String text, float size) {
        if (this.abstractTexture == null) {
            return us.movy.moondlc.RenderFallback.textWidth(text, size);
        }
        text = text.replace("і", "i").replace("І", "I");
        int var3 = -1;
        float var4 = 0.0F;
        boolean var5 = false;

        for (int i = 0; i < text.length(); i++) {
            char var7 = text.charAt(i);
            if (var5) {
                var5 = false;
            } else if (var7 == 167) {
                var5 = true;
            } else {
                MenuFontGlyph map2 = (MenuFontGlyph)this.map2.get(Integer.valueOf(var7));
                if (map2 != null) {
                    Map<Integer, Float> map3 = (Map<Integer, Float>)this.map3.get(var3);
                    if (map3 != null) {
                        var4 += map3.getOrDefault(Integer.valueOf(var7), 0.0F) * size;
                    }

                    var4 += map2.id_9302(size) + 0.25F;
                    var3 = var7;
                }
            }
        }

        return var4;
    }

    private static long id_2333(String text, float size, boolean var2) {
        int var3 = text.hashCode();
        return var3 & 4294967295L ^ (long)Float.floatToIntBits(size) << 32 ^ (var2 ? -7046029254386353131L : 0L);
    }

    public void clearMap() {
        this.map.clear();
    }

    public float getWidth(Text text, float size) {
        return this.getWidth(text.getString(), size);
    }

    public MenuAtlasInfo getMenuAtlasInfo() {
        return this.menuAtlasInfo;
    }
}
