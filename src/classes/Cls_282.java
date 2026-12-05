package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;
import net.minecraft.class_4587;

public class Cls_282 extends Cls_248 {
    private static Set id_5467 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Map<String, Float> id_5468 = new HashMap<>();
    private final Map Cls_776 = new HashMap();
    private float id_5469 = -1.0F;
    private float id_4003 = -1.0F;
    private float id_1587 = 1.0F;
    private final Cls_619 id_1219 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_5470 = new Cls_619("Items", List.of("Combat", "All"), "Combat");
    private final Cls_454 id_5471 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int yzq3wjsk = -484445316;
    private static final int ht8500k8lo = -1087619176;

    @Override
    public String getName() {
        return "Moondlc Cooldowns";
    }

    public Cls_282() {
        super(490.0F, 32.0F);
        this.id_5471.id_1769(v -> this.id_5472((Float)v));
        this.id_1771(this.id_1219);
        this.id_1771(this.id_5470);
        this.id_1771(this.id_5471);
    }



    @Override
    public void id_1772(Cls_822 var1) {
        this.id_5473(var1.matrixStack(), () -> this.id_5474(var1));
    }

    @Override
    public void id_1772(class_4587 var1) {
    }

    private void id_5474(Cls_822 var1) {
        this.id_5475(var1.matrixStack(), var1.context());
    }

    private List<id_0898> Cls_294(float var1) {
        LinkedHashMap<String, id_0898> var2 = new LinkedHashMap<>();
        class_1796 var3 = mc.field_1724.method_7357();
        boolean var4 = this.id_5470.id_1782("Combat");

        for (int var5 = 0; var5 < mc.field_1724.method_31548().method_5439(); var5++) {
            class_1799 var6 = mc.field_1724.method_31548().method_5438(var5);
            if (!var6.method_7960() && (!var4 || id_5467.contains(var6.method_7909())) && var3.method_7904(var6)) {
                String var7 = var6.method_7964().getString();
                if (!var2.containsKey(var7)) {
                    long var8 = System.currentTimeMillis();
                    this.Cls_776.putIfAbsent(var7, var8);
                    float var10 = var3.method_7905(var6, 0.0F);
                    float var11 = var10 * 3.0F;
                    var2.put(var7, new id_0898(var7, var6, var11));
                }
            }
        }

        for (String var14 : var2.keySet()) {
            this.id_5468.put(var14, this.id_1776(this.id_5468.getOrDefault(var14, 0.0F), 1.0F, var1, 18.0F));
        }

        this.id_5468.entrySet().removeIf(entry -> this.id_5476(var2, var1, entry));

        for (Entry<String, Float> var15 : new ArrayList<>(this.id_5468.entrySet())) {
            if (!var2.containsKey(var15.getKey())) {
                this.id_5468.put((String)var15.getKey(), this.id_1776((Float)var15.getValue(), 0.0F, var1, 10.0F));
            }
        }

        return new ArrayList<>(var2.values());
    }

    private boolean id_5476(Map var1, float var2, Entry var3) {
        return !var1.containsKey(var3.getKey()) && this.id_1776((Float)var3.getValue(), 0.0F, var2, 10.0F) < 0.02F;
    }

    private void id_5472(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void id_5475(class_4587 var1, class_332 var2) {
        if (mc.field_1724 != null) {
            float var3 = this.id_1773();
            List<id_0898> var4 = this.Cls_294(var3);
            boolean var5 = var4.isEmpty() && !this.Cls_412();
            float var6 = this.id_1775(!var5, var3);
            if (!var5 || this.id_0232()) {
                if (this.id_5469 < 0.0F) {
                    this.id_5469 = 80.0F;
                }

                this.id_5469 = this.id_1776(this.id_5469, 84.0F, var3, 12.0F);
                float var7 = this.id_1778(this.id_5469);
                float var8 = this.id_1778(this.id_1768().getX());
                float var9 = this.id_1778(this.id_1768().getY());
                float var10 = 0.0F;

                for (id_0898 var12 : var4) {
                    var10 += 11.5F * this.id_5468.getOrDefault(var12.name(), 0.0F);
                }

                float var27 = 17.0F + var10 + 10.0F - 3.0F;
                if (this.id_4003 < 0.0F) {
                    this.id_4003 = var27;
                }

                this.id_4003 = this.id_1776(this.id_4003, var27, var3, 24.0F);
                var1.method_22903();
                float var28 = var6;
                var1.method_46416(var8 + var7 / 2.0F, var9 + this.id_4003 / 2.0F, 0.0F);
                var1.method_22905(var28, var28, 1.0F);
                var1.method_46416(-(var8 + var7 / 2.0F), -(var9 + this.id_4003 / 2.0F), 0.0F);
                Cls_373.id_1779(var1, var8, var9, var7, this.id_4003, var6);
                Cls_373.id_0044(var1, var8, var9, var7, 16.0F, Cls_373.id_1780, 0.35F, var6);
                Cls_373.id_1781(var1, var8 + 1.0F, var9 + 16.0F, var7 - 2.0F, var6);
                this.id_1587 = this.id_1776(this.id_1587, this.id_1219.id_1782("Right") ? 1.0F : 0.0F, var3, 12.0F);
                Cls_373.id_1783(var1, var8, var9, var7, "Cooldowns", "i", Cls_121.id_2593, var6, this.id_1587);
                float var13 = 0.0F;

                for (id_0898 var15 : var4) {
                    float var16 = this.id_5468.getOrDefault(var15.name(), 0.0F) * var6;
                    if (!(var16 < 0.05F)) {
                        float var17 = var9 + 19.6F + var13;
                        float var18 = 11.5F;
                        float var19 = 8.0F;
                        float var20 = var8 + 6.0F;
                        float var21 = var17 + (var18 - var19) / 2.0F;
                        var1.method_22903();
                        var1.method_46416(var20, var21, 0.0F);
                        var1.method_22905(0.5F, 0.5F, 1.0F);
                        var2.method_51427(var15.stack(), 0, 0);
                        var1.method_22909();
                        float var22 = var20 + var19 + 3.2F;
                        float var23 = var17 + (var18 - this.id_1786().id_2731(6.4F)) / 2.0F - 0.4F;
                        String var24 = this.id_1785(this.id_1786(), var15.name(), 6.4F, var7 - 40.0F);
                        this.id_1786().id_1789(var1, var24, var22, var23, 6.4F, Cls_373.id_1788(var16), 0.0F);
                        String var25 = String.format("%.1fs", var15.remainingSeconds());
                        float var26 = this.id_1786().id_1795(var25, 6.4F);
                        this.id_1786().id_1789(var1, var25, var8 + var7 - 6.0F - var26, var23, 6.4F, Cls_373.id_1793(var16), 0.0F);
                        var13 += var18 * this.id_5468.getOrDefault(var15.name(), 0.0F);
                    }
                }

                var1.method_22909();
                this.id_1768().setWidth(var7);
                this.id_1768().setHeight(this.id_4003);
            }
        }
    }

    private static String[] cjdlesdm1ek(String var0) {
        return var0.split("\u0002\u000f", -1);
    }

    private static CallSite cn571mrivqjosa(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ yzq3wjsk ^ var1.hashCode()) + var5 + ht8500k8lo + var8 ^ yzq3wjsk, 15) + ht8500k8lo
                );
            }

            String[] var9 = cjdlesdm1ek(new String(var7));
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
}
