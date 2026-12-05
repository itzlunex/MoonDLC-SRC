package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_410 implements Cls_107 {
    id_0523(new Cls_349(255.0F, 255.0F, 255.0F), new Cls_349(12.0F, 12.0F, 12.0F), new Cls_349(24.0F, 24.0F, 27.0F), new Cls_349(32.0F, 32.0F, 32.0F), Cls_349.id_2368),
    id_7018(new Cls_349(10.0F, 10.0F, 10.0F), new Cls_349(229.0F, 229.0F, 229.0F), new Cls_349(255.0F, 255.0F, 255.0F), new Cls_349(32.0F, 32.0F, 32.0F), Cls_349.Cls_121);

    private Cls_349 id_7019;
    private Cls_349 id_7020;
    private Cls_349 id_7021;
    private Cls_349 id_7022;
    private Cls_349 id_3373;
    private Cls_349 id_5893 = new Cls_349(151.0F, 71.0F, 255.0F);
    private Cls_349 id_7023 = Cls_349.Cls_121;
    private Cls_349 id_5557 = Cls_349.Cls_121;
    private final boolean id_7024 = true;
    private final float id_7025 = 4.0F;
    private final float id_2697 = 20.0F;
    private final float id_5643 = 80.0F;
    private final float id_7026 = 2.0F;
    private final float id_3521 = 7.0F;
    private final float id_3911 = 0.5F;
    private final float id_7027 = 0.8F;
    private final float id_5716 = 0.2F;
    private final float id_5243 = 25.0F;
    private final float id_7028 = 0.08F;
    private final float id_7029 = 2.0F;
    private final float id_7030 = 1.0F;
    private final float Cls_466 = 1.0F;
    private static final Cls_410[] id_7031 = $values();
    private static final int be28l3j1 = -1729753108;
    private static final int olsozilxfmg = -1139096727;

    Cls_410(Cls_349 var3, Cls_349 var4, Cls_349 var5, Cls_349 var6, Cls_349 var7) {
        this.id_7019 = var3;
        this.id_7020 = var4;
        this.id_7021 = var5;
        this.id_7022 = var6;
        this.id_3373 = var7;
    }

    private static Cls_410[] $values() {
        return new Cls_410[]{id_0523, id_7018};
    }

    @Override
    public Cls_349 getOutlineColor() {
        return this.id_7022;
    }

    @Override
    public Cls_349 getAccentColor() {
        return this.id_5893;
    }

    @Override
    public float getAlbumColor() {
        return 1.0F;
    }

    @Override
    public float getEnabledOffset() {
        return 2.0F;
    }

    public void setAdditionalColor(Cls_349 var1) {
        this.id_7021 = var1;
    }

    @Override
    public float getHudAlpha() {
        return 0.8F;
    }

    @Override
    public Cls_349 getAdditionalColor() {
        return this.id_7021;
    }

    public void setIconsColor(Cls_349 var1) {
        this.id_7023 = var1;
    }

    @Override
    public float getBlurStrength() {
        return 4.0F;
    }

    @Override
    public float getGlassStrength() {
        return 0.08F;
    }

    @Override
    public boolean isSeparators() {
        return true;
    }

    @Override
    public float getGlassPower() {
        return 25.0F;
    }

    public void setAccentColor(Cls_349 var1) {
        this.id_5893 = var1;
    }

    public void setOutlineColor(Cls_349 var1) {
        this.id_7022 = var1;
    }

    @Override
    public Cls_349 getIconsColor() {
        return this.id_7023;
    }

    public void setBackgroundColor(Cls_349 var1) {
        this.id_7020 = var1;
    }

    public void setTextColor(Cls_349 var1) {
        this.id_7019 = var1;
    }

    @Override
    public Cls_349 getTextColor() {
        return this.id_7019;
    }

    @Override
    public float getGlassOpacity() {
        return 20.0F;
    }

    @Override
    public float getSplitters() {
        return 1.0F;
    }

    @Override
    public float getHudRounding() {
        return 7.0F;
    }

    @Override
    public float getBlurOffset() {
        return 0.5F;
    }

    @Override
    public Cls_349 getBackgroundColor() {
        return this.id_7020;
    }

    public void setFlatColor(Cls_349 var1) {
        this.id_3373 = var1;
    }

    @Override
    public Cls_349 getFlatColor() {
        return this.id_3373;
    }

    @Override
    public float getDisableAlphaGlass() {
        return 0.2F;
    }

    @Override
    public float getMinimalismOpacity() {
        return 80.0F;
    }

    @Override
    public Cls_349 getEnabledModulesColor() {
        return this.id_5557;
    }

    public void setEnabledModulesColor(Cls_349 var1) {
        this.id_5557 = var1;
    }

    @Override
    public float getPadding() {
        return 2.0F;
    }

    private static CallSite hygo4uwd(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ be28l3j1 ^ var1.hashCode()) + var5 + olsozilxfmg + var8 ^ be28l3j1, 25) + olsozilxfmg
                );
            }

            String[] var9 = w1g00q3m(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] w1g00q3m(String var0) {
        return var0.split("\u0004\u0018", -1);
    }

    @Override
    public boolean isDark() {
        return this == id_0523;
    }
}
