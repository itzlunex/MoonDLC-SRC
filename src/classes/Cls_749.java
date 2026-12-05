package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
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
import java.util.Map.Entry;
import net.minecraft.class_10142;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public class Cls_749 extends Cls_248 {
    private static final float id_5879 = 84.0F;
    private static final float id_2541 = 6.4F;
    private static final float id_0796 = 11.5F;
    private final Map<String, Float> id_2293 = new HashMap<>();
    private float id_5904 = -1.0F;
    private float id_4527 = -1.0F;
    private float id_10824 = 1.0F;
    private final Cls_619 id_10825 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_10826 = new Cls_619("Sort By", List.of("Time", "Level", "Name"), "Time");
    private final Cls_454 id_5442 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int fwxexgq = -1890974050;
    private static final int b2m9ujbo = -2093011387;

    @Override
    public String getName() {
        return "Moondlc Potions";
    }

    public Cls_749() {
        super(370.0F, 32.0F);
        this.id_5442.id_1769(varF -> this.id_8136((Float)varF));
        this.id_1771(this.id_10825);
        this.id_1771(this.id_10826);
        this.id_1771(this.id_5442);
    }



    private void id_4793(class_4587 var1, class_2960 var2, float var3, float var4, float var5, float var6, Color var7) {
        if (var2 != null) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderTexture(0, var2);
            Matrix4f var8 = var1.method_23760().method_23761();
            class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            int var10 = var7.getRGB();
            var9.method_22918(var8, var3, var4, 0.0F).method_22913(0.0F, 0.0F).method_39415(var10);
            var9.method_22918(var8, var3, var4 + var6, 0.0F).method_22913(0.0F, 1.0F).method_39415(var10);
            var9.method_22918(var8, var3 + var5, var4 + var6, 0.0F).method_22913(1.0F, 1.0F).method_39415(var10);
            var9.method_22918(var8, var3 + var5, var4, 0.0F).method_22913(1.0F, 0.0F).method_39415(var10);
            class_286.method_43433(var9.method_60800());
            RenderSystem.disableBlend();
        }
    }

    private boolean id_1423(List<class_1293> var1, float var2, Entry<String, Float> var3) {
        return var1.stream().noneMatch(varE -> id_10827(var3, varE)) && this.id_1776(var3.getValue(), 0.0F, var2, 10.0F) < 0.02F;
    }

    @Override
    public void id_1772(class_4587 var1) {
        if (mc.field_1724 != null) {
            float var2 = this.id_1773();
            List<class_1293> var3 = this.id_2588(var2);
            boolean var4 = var3.isEmpty() && !this.Cls_412();
            float var5 = this.id_1775(!var4, var2);
            if (!var4 || this.id_0232()) {
                if (this.id_5904 < 0.0F) {
                    this.id_5904 = 84.0F;
                }

                this.id_5904 = this.id_1776(this.id_5904, this.id_9861(var3), var2, 12.0F);
                float var6 = this.id_1778(this.id_5904);
                float var7 = this.id_1778(this.id_1768().getX());
                float var8 = this.id_1778(this.id_1768().getY());
                float var9 = 0.0F;

                for (class_1293 var11 : var3) {
                    var9 += 11.5F * this.id_2293.getOrDefault(var11.method_5586(), 0.0F);
                }

                float var27 = 17.0F + var9 + 10.0F - 3.0F;
                if (this.id_4527 < 0.0F) {
                    this.id_4527 = var27;
                }

                this.id_4527 = this.id_1776(this.id_4527, var27, var2, 24.0F);
                var1.method_22903();
                float var28 = var5;
                var1.method_46416(var7 + var6 / 2.0F, var8 + this.id_4527 / 2.0F, 0.0F);
                var1.method_22905(var28, var28, 1.0F);
                var1.method_46416(-(var7 + var6 / 2.0F), -(var8 + this.id_4527 / 2.0F), 0.0F);
                Cls_373.id_1779(var1, var7, var8, var6, this.id_4527, var5);
                Cls_373.id_0044(var1, var7, var8, var6, 16.0F, Cls_373.id_1780, 0.35F, var5);
                Cls_373.id_1781(var1, var7 + 1.0F, var8 + 16.0F, var6 - 2.0F, var5);
                this.id_10824 = this.id_1776(this.id_10824, this.id_10825.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
                Cls_373.id_1783(var1, var7, var8, var6, "PotionsList", "P", Cls_121.Cls_517, var5, this.id_10824);
                float var12 = 0.0F;

                for (class_1293 var14 : var3) {
                    float var15 = this.id_2293.getOrDefault(var14.method_5586(), 0.0F) * var5;
                    if (!(var15 < 0.05F)) {
                        float var16 = var8 + 19.6F + var12;
                        float var17 = 8.0F;
                        float var18 = var7 + 6.0F;
                        float var19 = var16 + (11.5F - var17) / 2.0F - 0.5F;
                        String var20 = var14.method_5579().method_40230().map(Cls_749::id_5474).orElse("");
                        if (!var20.isEmpty()) {
                            class_2960 var21 = class_2960.method_60655("minecraft", "textures/mob_effect/" + var20 + ".png");
                            this.id_4793(var1, var21, var18, var19, var17, var17, new Color(255, 255, 255, Math.round(255.0F * var15)));
                        }

                        float var29 = var18 + var17 + 3.5F;
                        String var22 = var14.method_48559() ? "**:**" : this.id_4987(var14.method_5584());
                        float var23 = this.id_1786().id_1795(var22, 6.4F);
                        float var24 = var7 + var6 - 6.0F - var23;
                        float var25 = var24 - var29 - 4.0F;
                        String var26 = this.id_1785(this.id_1786(), this.id_10828(var14), 6.4F, var25);
                        this.id_1786().id_1789(var1, var26, var29, var16 + 5.75F - 3.8400002F, 6.4F, Cls_373.id_1788(var15), 0.0F);
                        this.id_1786().id_1789(var1, var22, var24, var16 + 5.75F - 3.8400002F, 6.4F, Cls_373.id_1793(var15), 0.0F);
                        var12 += 11.5F * this.id_2293.getOrDefault(var14.method_5586(), 0.0F);
                    }
                }

                var1.method_22909();
                this.id_1768().setWidth(var6);
                this.id_1768().setHeight(this.id_4527);
            }
        }
    }

    private void id_8136(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private static boolean id_10431(Entry var0, class_1293 var1) {
        return var1.method_5586().equals(var0.getKey());
    }

    private float id_9861(List<class_1293> var1) {
        float var2 = Math.max(84.0F, Cls_373.id_1794("PotionsList", "P"));

        for (class_1293 var4 : var1) {
            String var5 = var4.method_48559() ? "**:**" : this.id_4987(var4.method_5584());
            float var6 = 17.5F + this.id_1786().id_1795(this.id_10828(var4), 6.4F) + 7.0F + this.id_1786().id_1795(var5, 6.4F) + 6.0F;
            var2 = Math.max(var2, var6);
        }

        return Math.min(var2, this.id_10829());
    }

    private static String id_5474(class_5321 var0) {
        return var0.method_29177().method_12832();
    }

    @Override
    protected String id_4987(int var1) {
        int var2 = var1 / 20;
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format("%d:%02d", var3, var4);
    }

    private List<class_1293> id_2588(float var1) {
        ArrayList<class_1293> var2 = new ArrayList<>(mc.field_1724.method_6088().values());

        for (class_1293 var4 : var2) {
            String var5 = var4.method_5586();
            this.id_2293.put(var5, this.id_1776(this.id_2293.getOrDefault(var5, 0.0F), 1.0F, var1, 18.0F));
        }

        this.id_2293.entrySet().removeIf(varE -> this.id_1423(var2, var1, varE));

        for (Entry<String, Float> var7 : new ArrayList<>(this.id_2293.entrySet())) {
            boolean var8 = var2.stream().anyMatch(varE -> id_10431(var7, varE));
            if (!var8) {
                this.id_2293.put(var7.getKey(), this.id_1776(var7.getValue(), 0.0F, var1, 10.0F));
            }
        }

        if (this.id_10826.id_1782("Level")) {
            var2.sort(Cls_749::id_10830);
        } else if (this.id_10826.id_1782("Name")) {
            var2.sort(Comparator.comparing(this::id_10828, String.CASE_INSENSITIVE_ORDER));
        } else {
            var2.sort(Comparator.comparingInt(class_1293::method_5584));
        }

        return var2;
    }

    private static int id_10830(class_1293 var0, class_1293 var1) {
        return Integer.compare(var1.method_5578(), var0.method_5578());
    }

    private String id_10828(class_1293 var1) {
        class_6880 var2 = var1.method_5579();
        String var3 = class_2561.method_43471(((class_1291)var2.comp_349()).method_5567()).getString();
        int var4 = var1.method_5578();
        return var4 <= 0 ? var3 : var3 + " " + (var4 + 1);
    }

    private static boolean id_10827(Entry var0, class_1293 var1) {
        return var1.method_5586().equals(var0.getKey());
    }

    private float id_10829() {
        return mc.method_22683() == null ? 180.0F : Math.max(84.0F, mc.method_22683().method_4486() - this.id_1768().getX() - 8.0F);
    }

    private static CallSite u92cyc27pn8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ fwxexgq ^ var1.hashCode()) + var5 + b2m9ujbo + var8 ^ fwxexgq, 10) + b2m9ujbo);
            }

            String[] var9 = e3jb7ta78muayi(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] e3jb7ta78muayi(String var0) {
        return var0.split("\b\u001f", -1);
    }
}
