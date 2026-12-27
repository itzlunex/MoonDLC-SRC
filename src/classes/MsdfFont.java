package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.text.Text;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public final class MsdfFont {
    private final String name;
    private final AbstractTexture abstractTexture;
    private final MsdfAtlasInfo msdfAtlasInfo;
    private final MsdfFontMetrics msdfFontMetrics;
    private final Map map2;
    private final Map map3;
    private final ConcurrentHashMap map = new ConcurrentHashMap();
    private static final int id_5131 = 1229787787;
    private static final int id_5132 = 458561302;

    public String getName() {
        return this.name;
    }

    public static MsdfFont fallback(String name) {
        return new MsdfFont(name, null, new MsdfAtlasInfo(), null, new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public MsdfFont(String name, AbstractTexture texture, MsdfAtlasInfo msdfAtlasInfo, MsdfFontMetrics metrics, Map map, Map map2) {
        this.name = name;
        this.abstractTexture = texture;
        this.msdfAtlasInfo = msdfAtlasInfo;
        this.msdfFontMetrics = metrics;
        this.map2 = map;
        this.map3 = map2;
    }

    public void clearMap() {
        this.map.clear();
    }

    public MsdfAtlasInfo getMsdfAtlasInfo() {
        return this.msdfAtlasInfo;
    }

    public SizedFont withSize(float size) {
        return new SizedFont(this, size);
    }

    private static long id_0734(String text, float size, boolean module2) {
        int var3 = text.hashCode();
        return var3 & 4294967295L
            ^ (long)Float.floatToIntBits(size) << 32
            ^ (module2 ? -7046029254386353131L : 0L);
    }

    public MsdfFontMetrics getMsdfFontMetrics() {
        return this.msdfFontMetrics;
    }

    public float getWidth(String text, float size) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        text = text.replace("і", "i")
            .replace("І", "I");
        NameProtectModule module = (NameProtectModule)Moondlc.getInstance().getModuleManager().getModule(NameProtectModule.class);
        boolean module2 = module.isEnabled();
        if (module2) {
            text = module.id_5145(text);
        }

        long var5 = id_0734(text, size, module2);
        Float map = (Float)this.map.get(var5);
        if (map != null) {
            return map;
        }

        float var8 = this.id_5141(text, size);
        this.map.put(var5, var8);
        return var8;
    }

    public float getWidth(Text text, float size) {
        return this.getWidth(text.getString(), size);
    }

    public static MsdfFontBuilder createMsdfFontBuilder() {
        return new MsdfFontBuilder();
    }

    public int getGlId() {
        if (this.abstractTexture == null) {
            return 0;
        }

        return this.abstractTexture.getGlId();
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
                FontGlyph map2 = (FontGlyph)this.map2.get(Integer.valueOf(var14));
                if (map2 != null) {
                    Map map3 = (Map)this.map3.get(var11);
                    if (map3 != null) {
                        x += ((Number)map3.getOrDefault(Integer.valueOf(var14), (Float)0.0F)).floatValue() * size;
                    }

                    x += map2.id_0898(matrix, buffer, size, x, y, z, argb) + var5 + var6;
                    var11 = var14;
                }
            }
        }
    }

    public float id_5141(String text, float size) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        text = text.replace("і", "i").replace("І", "I");
        int var3 = -1;
        float var4 = 0.0F;
        boolean var5 = false;
        NameProtectModule module = (NameProtectModule)Moondlc.getInstance().getModuleManager().getModule(NameProtectModule.class);
        if (module != null && module.isEnabled()) {
            text = module.id_5145(text);
        }

        if (this.abstractTexture == null) {
            return us.movy.moondlc.RenderFallback.textWidth(text, size);
        }

        float var7 = 0.025F * size;

        for (int i = 0; i < text.length(); i++) {
            char var9 = text.charAt(i);
            if (var5) {
                var5 = false;
            } else if (var9 == 167) {
                var5 = true;
            } else {
                FontGlyph map2 = (FontGlyph)this.map2.get((Integer)((int)var9));
                if (map2 != null) {
                    Map map3 = (Map)this.map3.get(var3);
                    if (map3 != null) {
                        var4 += ((Number)map3.getOrDefault((Integer)((int)var9), (Float)0.0F)).floatValue() * size;
                    }

                    var4 += map2.id_0897(size) + var7;
                    var3 = var9;
                }
            }
        }

        return var4;
    }
}
