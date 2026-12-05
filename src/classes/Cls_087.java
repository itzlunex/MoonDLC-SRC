package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_4587;
import us.movy.moondlc.Moondlc;

public class Cls_087 extends Cls_248 {
    private static final float id_1758 = 84.0F;
    private static final float id_1759 = 6.5F;
    private static final float id_1760 = 11.0F;
    private static final float id_1761 = 8.4F;
    private static final float id_1762 = 2.2F;
    private final Map<IModule, Float> id_1763 = new HashMap<>();
    private float id_1714 = -1.0F;
    private float Cls_700 = -1.0F;
    private float id_1764 = 1.0F;
    private final Cls_619 id_1765 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_1766 = new Cls_619("Display Mode", List.of("Always", "Active Only"), "Always");
    private final Cls_454 id_1767 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int nnb01ioo5 = 315450303;
    private static final int y67xikm = 281828148;

    @Override
    public String getName() {
        return "Moondlc Keybinds";
    }

    public Cls_087() {
        super(460.0F, 32.0F);
        this.id_1767.id_1769(v -> this.id_1770((Float)v));
        this.id_1771(this.id_1765);
        this.id_1771(this.id_1766);
        this.id_1771(this.id_1767);
    }



    @Override
    public void id_1772(class_4587 var1) {
        float var2 = this.id_1773();
        List<IModule> var3 = this.id_1774(var2);
        boolean var4 = var3.isEmpty() && !this.Cls_412();
        float var5 = this.id_1775(!var4, var2);
        if (!var4 || this.id_0232()) {
            if (this.id_1714 < 0.0F) {
                this.id_1714 = 84.0F;
            }

            this.id_1714 = this.id_1776(this.id_1714, this.id_1777(var3), var2, 12.0F);
            float var6 = this.id_1778(this.id_1714);
            float var7 = this.id_1778(this.id_1768().getX());
            float var8 = this.id_1778(this.id_1768().getY());
            float var9 = 0.0F;

            for (IModule var11 : var3) {
                var9 += 11.0F * this.id_1763.getOrDefault(var11, 0.0F);
            }

            float var28 = 17.0F + var9 + 10.0F - 3.0F;
            if (this.Cls_700 < 0.0F) {
                this.Cls_700 = var28;
            }

            this.Cls_700 = this.id_1776(this.Cls_700, var28, var2, 24.0F);
            var1.method_22903();
            float var29 = var5;
            var1.method_46416(var7 + var6 / 2.0F, var8 + this.Cls_700 / 2.0F, 0.0F);
            var1.method_22905(var29, var29, 1.0F);
            var1.method_46416(-(var7 + var6 / 2.0F), -(var8 + this.Cls_700 / 2.0F), 0.0F);
            Cls_373.id_1779(var1, var7, var8, var6, this.Cls_700, var5);
            Cls_373.id_0044(var1, var7, var8, var6, 16.0F, Cls_373.id_1780, 0.35F, var5);
            Cls_373.id_1781(var1, var7 + 1.0F, var8 + 16.0F, var6 - 2.0F, var5);
            this.id_1764 = this.id_1776(this.id_1764, this.id_1765.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
            Cls_373.id_1783(var1, var7, var8, var6, "KeyBinds", "K", Cls_121.Cls_517, var5, this.id_1764);
            boolean var12 = this.id_1766.id_1782("Always");
            float var13 = 0.0F;

            for (IModule var15 : var3) {
                float var16 = this.id_1763.getOrDefault(var15, 0.0F) * var5;
                if (!(var16 < 0.05F)) {
                    float var17 = var8 + 19.6F + var13;
                    String var18 = Cls_119.id_0944(var15.id_1407());
                    float var19 = this.id_1784(var18);
                    float var20 = var7 + var6 - 6.0F - var19;
                    float var21 = var17 + 0.45F;
                    float var22 = var7 + 6.0F;
                    float var23 = var20 - var22 - 5.0F;
                    String var24 = this.id_1785(this.id_1786(), var15.getName(), 6.5F, var23);
                    Color var25;
                    if (var12) {
                        var25 = var15.id_0007() ? Cls_217.id_1787(Math.round(255.0F * var16)) : Cls_373.id_1788(var16 * 0.65F);
                    } else {
                        var25 = Cls_373.id_1788(var16);
                    }

                    this.id_1786().id_1789(var1, var24, var22, var17 + 5.5F - 3.9F, 6.5F, var25, 0.0F);
                    Cls_058.id_1192.id_1790(var1, var20, var21, var19, 8.4F, 2.2F, Cls_373.Cls_699(var16));
                    float var26 = var20 + var19 / 2.0F - this.id_1791(var18);
                    float var27 = var21 + 4.2F - 3.9F;
                    this.id_1786().id_1792(var1, var18, var26, var27, 6.5F, Cls_373.id_1793(var16), 0.0F);
                    var13 += 11.0F * this.id_1763.getOrDefault(var15, 0.0F);
                }
            }

            var1.method_22909();
            this.id_1768().setWidth(var6);
            this.id_1768().setHeight(this.Cls_700);
        }
    }

    private float id_1777(List<IModule> var1) {
        float var2 = Math.max(84.0F, Cls_373.id_1794("KeyBinds", "K"));

        for (IModule var4 : var1) {
            String var5 = Cls_119.id_0944(var4.id_1407());
            float var6 = 6.0F + this.id_1786().id_1795(var4.getName(), 6.5F) + 6.0F + this.id_1784(var5) + 6.0F;
            var2 = Math.max(var2, var6);
        }

        return Math.min(var2, this.id_1796());
    }

    private void id_1770(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private float id_1791(String var1) {
        return var1.length() == 1 ? 0.45F : 0.0F;
    }

    private float id_1784(String var1) {
        return Math.max(12.0F, this.id_1786().id_1795(var1, 6.5F) + 7.5F);
    }

    private static String[] oa1bpop7x(String var0) {
        return var0.split("\u0001\u0010", -1);
    }

    private float id_1796() {
        return mc.method_22683() == null ? 180.0F : Math.max(84.0F, mc.method_22683().method_4486() - this.id_1768().getX() - 8.0F);
    }

    private static CallSite j5df0ctu3rcl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ nnb01ioo5 ^ var1.hashCode()) + var5 + y67xikm + var8 ^ nnb01ioo5, 27) + y67xikm);
            }

            String[] var9 = oa1bpop7x(new String(var7));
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

    private List<IModule> id_1774(float var1) {
        ArrayList<IModule> var2 = new ArrayList<>();
        boolean var3 = this.id_1766.id_1782("Always");

        for (IModule var5 : Moondlc.getInstance().getModuleManager().id_1400()) {
            boolean var6 = var5.id_1799() && (var3 || var5.id_0007());
            float var7 = this.id_1763.getOrDefault(var5, 0.0F);
            float var8 = var6 ? 1.0F : 0.0F;
            float var9 = this.id_1776(var7, var8, var1, var6 ? 18.0F : 10.0F);
            if (!(var9 > 0.01F) && !var6) {
                this.id_1763.remove(var5);
            } else {
                this.id_1763.put(var5, var9);
            }

            if (var6 || var9 > 0.1F) {
                var2.add(var5);
            }
        }

        var2.sort(Comparator.comparing(IModule::getName, String.CASE_INSENSITIVE_ORDER));
        return var2;
    }
}
