package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1934;
import net.minecraft.class_268;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_640;
import net.minecraft.class_742;

public class Cls_698 extends Cls_248 {
    private final Cls_456 id_1259 = new Cls_456(false);
    private final Map<String, Float> id_8182 = new HashMap<>();
    private List id_8025 = new ArrayList();
    private float id_0035 = -1.0F;
    private float id_9317 = -1.0F;
    private float id_6040 = 1.0F;
    private final Cls_619 Cls_025 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_10335 = new Cls_619("Player Heads", List.of("Enabled", "Disabled"), "Enabled");
    private final Cls_619 Cls_196 = new Cls_619("Show Offline", List.of("Enabled", "Disabled"), "Disabled");
    private final Cls_454 id_10336 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int chw0xi7 = -1281020125;
    private static final int z9r0878n = 1894259887;

    @Override
    public String getName() {
        return "Moondlc Staffs";
    }

    public Cls_698() {
        super(230.0F, 210.0F);
        this.id_10336.id_1769(varF -> this.id_7664((Float)varF));
        this.id_1771(this.Cls_025);
        this.id_1771(this.id_10335);
        this.id_1771(this.Cls_196);
        this.id_1771(this.id_10336);
    }



    private void id_7664(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private boolean id_7365(List<Cls_608> var1, float var2, Entry<String, Float> var3) {
        return var1.stream().noneMatch(varC -> id_10337(var3, varC)) && this.id_1776(var3.getValue(), 0.0F, var2, 10.0F) < 0.02F;
    }

    @Override
    public void id_1772(class_4587 var1) {
        float var2 = this.id_1773();
        List<Cls_608> var3 = this.id_10338(var2);
        boolean var4 = var3.isEmpty() && !this.Cls_412();
        float var5 = this.id_1775(!var4, var2);
        if (!var4 || this.id_0232()) {
            if (this.id_0035 < 0.0F) {
                this.id_0035 = 80.0F;
            }

            this.id_0035 = this.id_1776(this.id_0035, 84.0F, var2, 12.0F);
            float var6 = this.id_1778(this.id_0035);
            float var7 = this.id_1778(this.id_1768().getX());
            float var8 = this.id_1778(this.id_1768().getY());
            float var9 = 0.0F;

            for (Cls_608 var11 : var3) {
                var9 += 9.5F * this.id_8182.getOrDefault(var11.rawName(), 0.0F);
            }

            float var26 = 17.0F + var9 + 10.0F - 3.0F;
            if (this.id_9317 < 0.0F) {
                this.id_9317 = var26;
            }

            this.id_9317 = this.id_1776(this.id_9317, var26, var2, 24.0F);
            var1.method_22903();
            var1.method_46416(var7 + var6 / 2.0F, var8 + this.id_9317 / 2.0F, 0.0F);
            var1.method_22905(var5, var5, 1.0F);
            var1.method_46416(-(var7 + var6 / 2.0F), -(var8 + this.id_9317 / 2.0F), 0.0F);
            Cls_373.id_1779(var1, var7, var8, var6, this.id_9317, var5);
            Cls_373.id_0044(var1, var7, var8, var6, 16.0F, Cls_373.id_1780, 0.35F, var5);
            Cls_373.id_1781(var1, var7 + 1.0F, var8 + 16.0F, var6 - 2.0F, var5);
            this.id_6040 = this.id_1776(this.id_6040, this.Cls_025.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
            Cls_373.id_1783(var1, var7, var8, var6, "StaffList", "S", Cls_121.Cls_517, var5, this.id_6040);
            boolean var27 = this.id_10335.id_1782("Enabled");
            float var12 = 0.0F;

            for (Cls_608 var14 : var3) {
                float var15 = this.id_8182.getOrDefault(var14.rawName(), 0.0F) * var5;
                if (!(var15 < 0.05F)) {
                    float var16 = var8 + 19.6F + var12;
                    float var17 = var7 + 5.0F;
                    if (var27 && mc.method_1562() != null) {
                        class_640 var18 = mc.method_1562().method_2874(var14.rawName());
                        if (var18 != null) {
                            class_2960 var19 = var18.method_52810().comp_1626();
                            float var20 = 7.5F;
                            float var21 = var17;
                            float var22 = var16 + 0.8F;
                            float var23 = 0.125F;
                            float var24 = 0.625F;
                            Color var25 = new Color(255, 255, 255, Math.round(255.0F * var15));
                            Cls_058.id_1196.id_6396(var1, var21, var22, var20, var20, 1.5F, var25, var23, var23, var23, var23, var19);
                            Cls_058.id_1196.id_6396(var1, var21, var22, var20, var20, 1.5F, var25, var24, var23, var23, var23, var19);
                            var17 += var20 + 3.0F;
                        }
                    }

                    String var28 = this.id_1785(this.id_1786(), var14.name(), 6.5F, var6 - (var17 - var7) - 34.0F);
                    String var29 = var14.status().getLabel();
                    this.id_1786().id_1789(var1, var28, var17, var16 + 1.2F, 6.5F, Cls_373.id_1788(var15), 0.0F);
                    Color var30 = this.id_5796(var14.status(), var15);
                    float var31 = this.id_1786().id_1795(var29, 6.5F);
                    this.id_1786().id_1789(var1, var29, var7 + var6 - 5.0F - var31, var16 + 1.2F, 6.5F, var30, 0.0F);
                    var12 += 9.5F * this.id_8182.getOrDefault(var14.rawName(), 0.0F);
                }
            }

            var1.method_22909();
            this.id_1768().setWidth(var6);
            this.id_1768().setHeight(this.id_9317);
        }
    }

    private List<Cls_608> id_8808() {
        if (mc.field_1724 != null && mc.field_1724.field_3944 != null) {
            this.id_1259.id_7335(15, this::id_10339);
            return this.id_8025;
        } else {
            return List.of();
        }
    }

    private static int id_10340(Cls_608 var0, Cls_608 var1) {
        int var2 = Integer.compare(var0.status().ordinal(), var1.status().ordinal());
        return var2 != 0 ? var2 : String.CASE_INSENSITIVE_ORDER.compare(var0.rawName(), var1.rawName());
    }

    private static boolean id_10337(Entry var0, Cls_608 var1) {
        return var1.rawName().equals(var0.getKey());
    }

    private static String[] i0xqrvdk(String var0) {
        return var0.split("\u0003\u0018", -1);
    }

    private static boolean Cls_490(String var0, class_742 var1) {
        return var1.method_7334().getName().equals(var0);
    }

    private void id_10339() {
        ArrayList<Cls_608> var1 = new ArrayList<>();
        HashSet var2 = new HashSet();

        for (class_640 var4 : mc.field_1724.field_3944.method_2880()) {
            String var5 = var4.method_2966().getName();
            if (Cls_766.id_3208(var5)) {
                class_268 var6 = var4.method_2955();
                String var7 = var6 != null ? Cls_203.id_4064(var6.method_1144().getString()) : "";
                if (Cls_815.id_7862().id_0150(var5) || this.id_9858(var7.toLowerCase())) {
                    var2.add(var5);
                    Cls_388 var8 = Cls_388.id_4819;
                    if (var4.method_2958() == class_1934.field_9219) {
                        var8 = Cls_388.id_6713;
                    } else if (mc.field_1687 != null && mc.field_1687.method_18456().stream().anyMatch(varP -> Cls_490(var5, varP))) {
                        var8 = Cls_388.id_5676;
                    }

                    var1.add(new Cls_608(var7 + var5, var5, var8));
                }
            }
        }

        if (this.Cls_196.id_1782("Enabled")) {
            for (String var10 : (java.util.Collection<String>)Cls_815.id_7862().id_4068()) {
                if (!var2.contains(var10)) {
                    var1.add(new Cls_608(var10, var10, Cls_388.id_6715));
                }
            }
        }

        var1.sort(Cls_698::id_10340);
        this.id_8025 = var1;
    }

    private Color id_5796(Cls_388 var1, float var2) {
        return switch (var1.ordinal()) {
            case 0, 1 -> new Color(94, 255, 69, Math.round(255.0F * var2));
            case 2, 3 -> new Color(255, 82, 82, Math.round(255.0F * var2));
            case 4 -> new Color(130, 130, 130, Math.round(255.0F * var2));
            default -> throw new MatchException(null, null);
        };
    }

    private boolean id_9858(String var1) {
        String var2 = var1.toLowerCase();
        return var2.contains("helper")
            || var2.contains("moder")
            || var2.contains("admin")
            || var2.contains("owner")
            || var2.contains("curator")
            || var2.contains("куратор")
            || var2.contains("модер")
            || var2.contains("админ")
            || var2.contains("хелпер")
            || var2.contains("стажер")
            || var2.contains("staff")
            || var2.contains("developer");
    }

    private List<Cls_608> id_10338(float var1) {
        List<Cls_608> var2 = this.id_8808();

        for (Cls_608 var4 : var2) {
            this.id_8182.put(var4.rawName(), this.id_1776(this.id_8182.getOrDefault(var4.rawName(), 0.0F), 1.0F, var1, 18.0F));
        }

        this.id_8182.entrySet().removeIf(varE -> this.id_7365(var2, var1, varE));

        for (Entry<String, Float> var7 : new ArrayList<>(this.id_8182.entrySet())) {
            boolean var5 = var2.stream().anyMatch(varC -> id_10341(var7, varC));
            if (!var5) {
                this.id_8182.put(var7.getKey(), this.id_1776(var7.getValue(), 0.0F, var1, 10.0F));
            }
        }

        return var2;
    }

    private static boolean id_10341(Entry var0, Cls_608 var1) {
        return var1.rawName().equals(var0.getKey());
    }

    private static CallSite hgq1zropfpova(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ chw0xi7 ^ var1.hashCode()) + var5 + z9r0878n + var8 ^ chw0xi7, 3) + z9r0878n);
            }

            String[] var9 = i0xqrvdk(new String(var7));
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
