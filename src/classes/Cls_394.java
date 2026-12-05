package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class Cls_394 implements Cls_595 {
    private static Cls_394 id_6884 = new Cls_394();
    private static final float id_6885 = 126.0F;
    private static final float id_6886 = 6.0F;
    private static final float id_6887 = 19.0F;
    private static final float id_6888 = 4.0F;
    private final Cls_323 id_6889 = new Cls_323(280L, 0.0F, Cls_086.Cls_060);
    private final Map<Object, Float> id_6890 = new HashMap<>();
    private Cls_541 id_3243;
    private float id_6891;
    private float id_4919;
    private float id_0991;
    private float id_1860;
    private float id_6592;
    private boolean id_6892;
    private boolean id_2559 = true;
    private boolean id_2256;
    private Cls_454 id_5313;
    private boolean id_6893;
    private float id_0795;
    private float id_5081;
    private long id_6894 = System.currentTimeMillis();
    private static final int zoxocx6qaxac = 937138876;
    private static final int wz9m2ebr = -560233131;

    private Cls_394() {
    }



    private void id_2930() {
        if (this.id_5313 != null) {
            float var1 = this.id_6467();
            float var2 = this.id_6891 + 6.0F;
            String var3 = this.id_5313.id_5707();
            float var4 = Cls_121.Cls_028.id_1795(var3, 5.8F);
            float var5 = 114.0F - var4 - 5.0F;
            float var6 = (var1 - var2) / var5;
            this.id_5313.id_6774(var6);
        }
    }

    private float id_5939() {
        return (float)(mc.field_1729.method_1604() / mc.method_22683().method_4495());
    }

    public void id_6895() {
        if (this.id_6892) {
            this.id_6892 = false;
            this.id_5313 = null;
            this.id_6893 = false;
            this.id_6889.id_3209(Cls_086.id_1733);
            this.id_6889.id_5864(200L);
            this.id_6889.id_1625(false);
        }
    }

    public boolean id_6896() {
        return !this.id_2559 && this.id_6892 && this.id_3243 != null;
    }

    private boolean id_6897() {
        return mc.field_1724 != null && mc.field_1687 != null && mc.field_1755 instanceof class_408 && HUDModule.id_1874().id_0007();
    }

    public void id_6898(Cls_541 var1, float var2, float var3) {
        if (var1 != null) {
            Cls_521.id_5374().id_6899();
            this.id_3243 = var1;
            this.id_6892 = true;
            this.id_2559 = false;
            this.id_5313 = null;
            this.id_6893 = false;
            this.id_6889.id_3209(Cls_086.Cls_060);
            this.id_6889.id_5864(280L);
            this.id_6889.id_1625(true);
            this.id_6900();
            float var4 = mc.method_22683().method_4486();
            float var5 = mc.method_22683().method_4502();
            this.id_0991 = class_3532.method_15363(var2 - 8.0F, 4.0F, Math.max(4.0F, var4 - 126.0F - 4.0F));
            this.id_1860 = class_3532.method_15363(var3 - 8.0F, 4.0F, Math.max(4.0F, var5 - this.id_6592 - 4.0F));
            if (this.id_2559 || !this.id_2256) {
                this.id_6891 = this.id_0991;
                this.id_4919 = this.id_1860;
                this.id_2256 = true;
            }
        }
    }

    private static CallSite knds51osr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ zoxocx6qaxac ^ var1.hashCode()) + var5 + wz9m2ebr + var8 ^ zoxocx6qaxac, 11) + wz9m2ebr
                );
            }

            String[] var9 = vtyrp9i3(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private Cls_541 id_6901() {
        for (Cls_541 var2 : Cls_353.id_6251().id_6252()) {
            if (var2.Cls_361() && var2.id_1768() != null && var2.id_1768().isHovering()) {
                return var2;
            }
        }

        return null;
    }

    private void id_6902(class_4587 var1, Cls_619 var2, float var3, float var4) {
        float var5 = this.id_6891 + 6.0F;
        float var6 = var3;
        Color var7 = new Color(255, 255, 255, Math.round(235.0F * var4));
        Cls_121.Cls_028.id_1789(var1, var2.getName(), var5, var6, 6.4F, var7, 0.0F);
        float var8 = var3 + 8.5F;
        float var9 = 114.0F;
        List var10 = var2.id_6903();
        int var11 = var10.size();
        float var12 = 3.0F;
        float var13 = (var9 - (var11 - 1) * var12) / var11;
        float var14 = 11.8F;
        float var15 = 2.5F;
        float var16 = this.id_6467();
        float var17 = this.id_5939();

        for (int var18 = 0; var18 < var11; var18++) {
            String var19 = (String)var10.get(var18);
            float var20 = var5 + var18 * (var13 + var12);
            boolean var21 = var2.id_1782(var19);
            boolean var22 = Cls_009.id_0290(var16, var17, var20, var8, var13, var14);
            String var23 = var2.getName() + "_" + var19;
            float var24 = this.id_6890.getOrDefault(var23, 0.0F);
            var24 += (var22 ? 1.0F : 0.0F - var24) * 0.3F;
            this.id_6890.put(var23, var24);
            Color var25;
            Color var26;
            if (var21) {
                Color var27 = Cls_217.id_1905();
                var25 = new Color(var27.getRed(), var27.getGreen(), var27.getBlue(), Math.round(255.0F * var4));
                var26 = new Color(255, 255, 255, Math.round(255.0F * var4));
            } else {
                int var31 = Math.min(42, 20 + Math.round(16.0F * var24));
                var25 = new Color(var31, var31, var31, Math.round(255.0F * var4));
                var26 = new Color(185, 185, 185, Math.round(230.0F * var4));
            }

            Cls_058.id_1192.id_1790(var1, var20, var8, var13, var14, var15, var25);
            float var32 = Cls_121.Cls_028.id_1795(var19, 6.4F);
            float var28 = var20 + (var13 - var32) / 2.0F;
            float var29 = var8 + (var14 - 6.4F) / 2.0F - 0.2F;
            Cls_121.Cls_028.id_1789(var1, var19, var28, var29, 6.4F, var26, 0.0F);
        }
    }

    private void id_6904(class_4587 var1, float var2) {
        Color var3 = Cls_217.id_1905();
        Color var4 = new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), Math.round(255.0F * var2));
        Color var5 = new Color(255, 255, 255, Math.round(255.0F * var2));
        Color var6 = new Color(117, 117, 117, Math.round(220.0F * var2));
        Color var7 = new Color(28, 28, 28, Math.round(255.0F * var2));
        float var8 = 9.5F;
        float var9 = this.id_6891 + 6.0F + 1.0F;
        float var10 = this.id_4919 + (19.0F - var8) / 2.0F;
        if (this.id_3243.id_6905()) {
            Cls_148 var11 = this.id_3243.id_6906();
            String var12 = this.id_3243.id_6907();
            float var13 = var11.id_1795(var12, var8);
            var11.id_1789(var1, var12, var9 + (var8 - var13) / 2.0F, var10 + 0.6F, var8, var4, 0.0F);
        } else {
            class_2960 var18 = this.id_3243.id_6908();
            this.id_5526(var1, var18, var9, var10, var8, var8, var4);
        }

        String var19 = this.id_3243.id_6909();
        float var20 = var9 + var8 + 4.0F;
        float var21 = this.id_4919 + 6.5F;
        float var14 = 7.2F;
        Cls_121.Cls_028.id_1789(var1, var19, var20, var21, var14, var5, 0.0F);
        float var15 = Cls_121.Cls_028.id_1795(var19, var14);
        float var16 = var20 + var15 + 3.0F;
        Cls_121.Cls_028.id_1789(var1, "•", var16, var21 - 0.2F, var14, var6, 0.0F);
        float var17 = var16 + Cls_121.Cls_028.id_1795("•", var14) + 3.0F;
        Cls_121.Cls_028.id_1789(var1, "Settings", var17, var21, var14, var5, 0.0F);
        Cls_058.id_1192.id_1790(var1, this.id_6891 + 6.0F, this.id_4919 + 19.0F - 0.5F, 114.0F, 0.8F, 0.0F, var7);
    }

    private void id_6910(class_4587 var1, Cls_454 var2, float var3, float var4, float var5) {
        float var6 = this.id_6891 + 6.0F;
        float var7 = var3;
        Color var8 = new Color(255, 255, 255, Math.round(235.0F * var4));
        Cls_121.Cls_028.id_1789(var1, var2.getName(), var6, var7, 6.4F, var8, 0.0F);
        String var9 = var2.id_5707();
        float var10 = Cls_121.Cls_028.id_1795(var9, 5.8F);
        float var11 = this.id_6891 + 126.0F - 6.0F - var10;
        float var12 = var3 + 8.5F;
        Cls_121.Cls_028.id_1789(var1, var9, var11, var12 - 0.5F, 5.8F, var8, 0.0F);
        float var13 = var6;
        float var14 = var3 + 9.0F;
        float var15 = 114.0F - var10 - 5.0F;
        float var16 = 3.0F;
        float var17 = 1.5F;
        Cls_058.id_1192.id_1790(var1, var13, var14, var15, var16, var17, new Color(20, 20, 20, Math.round(255.0F * var4)));
        float var18 = var2.id_2481(var5);
        float var19 = Math.max(var16, var15 * var18);
        Color var20 = Cls_217.id_1905();
        Color var21 = new Color(var20.getRed(), var20.getGreen(), var20.getBlue(), Math.round(255.0F * var4));
        Cls_058.id_1192.id_1790(var1, var13, var14, var19, var16, var17, var21);
        float var22 = 5.6F;
        float var23 = var22 / 2.0F;
        float var24 = var13 + var15 * var18 - var23;
        float var25 = var14 + var16 / 2.0F - var23;
        Cls_358.id_2236(var1, var24, var25, var22, var22, Cls_549.all(var23), new Cls_259(225, 225, 225, (int)(255.0F * var4)));
    }

    private void id_6900() {
        if (this.id_3243 == null) {
            this.id_6592 = 70.0F;
        } else {
            float var1 = 21.5F;

            for (Cls_093 var3 : this.id_3243.Cls_066()) {
                if (var3 instanceof Cls_619 || var3 instanceof Cls_650) {
                    var1 += 26.0F;
                } else if (var3 instanceof Cls_442 var4) {
                    int var5 = (var4.id_4160().size() + 1) / 2;
                    var1 += 10.0F + var5 * 14.5F;
                } else if (var3 instanceof Cls_454) {
                    var1 += 21.0F;
                }
            }

            var1 += 4.0F;
            this.id_6592 = var1;
        }
    }

    private void id_6911(float var1, float var2, int var3) {
        if (this.id_3243 != null && var3 == 0) {
            float var4 = this.id_4919 + 19.0F + 2.5F;

            for (Cls_093 var7 : this.id_3243.Cls_066()) {
                if (var7 instanceof Cls_619 var8) {
                    float var25 = var4 + 8.5F;
                    float var28 = 114.0F;
                    List var31 = var8.id_6903();
                    int var34 = var31.size();
                    float var37 = 3.0F;
                    float var40 = (var28 - (var34 - 1) * var37) / var34;
                    float var42 = 11.8F;

                    for (int var43 = 0; var43 < var34; var43++) {
                        float var44 = this.id_6891 + 6.0F + var43 * (var40 + var37);
                        if (Cls_009.id_0290(var1, var2, var44, var25, var40, var42)) {
                            var8.id_1924((String)var31.get(var43));
                            return;
                        }
                    }

                    var4 += 26.0F;
                } else if (!(var7 instanceof Cls_442 var9)) {
                    if (var7 instanceof Cls_454 var10) {
                        float var23 = this.id_6891 + 6.0F;
                        float var26 = var4 + 9.0F;
                        String var29 = var10.id_5707();
                        float var32 = Cls_121.Cls_028.id_1795(var29, 5.8F);
                        float var35 = 114.0F - var32 - 5.0F;
                        float var39 = 7.0F;
                        if (Cls_009.id_0290(var1, var2, var23 - 2.0F, var26 - 2.5F, var35 + 4.0F, var39 + 5.0F)) {
                            this.id_5313 = var10;
                            float var41 = (var1 - var23) / var35;
                            var10.id_6774(var41);
                            return;
                        }

                        var4 += 21.0F;
                    } else if (var7 instanceof Cls_650 var11) {
                        float var24 = var4 + 8.5F;
                        float var27 = 114.0F;
                        float var30 = 3.0F;
                        float var33 = (var27 - var30) / 2.0F;
                        float var36 = 11.8F;
                        if (Cls_009.id_0290(var1, var2, this.id_6891 + 6.0F, var24, var33, var36)) {
                            var11.id_6912(true);
                            return;
                        }

                        if (Cls_009.id_0290(var1, var2, this.id_6891 + 6.0F + var33 + var30, var24, var33, var36)) {
                            var11.id_6912(false);
                            return;
                        }

                        var4 += 26.0F;
                    }
                } else {
                    float var12 = 114.0F;
                    List var13 = var9.id_4160();
                    float var14 = 3.0F;
                    float var15 = (var12 - var14) / 2.0F;
                    float var16 = 11.5F;

                    for (int var17 = 0; var17 < var13.size(); var17++) {
                        int var18 = var17 % 2;
                        int var19 = var17 / 2;
                        String var20 = (String)var13.get(var17);
                        float var21 = this.id_6891 + 6.0F + var18 * (var15 + var14);
                        float var22 = var4 + 8.5F + var19 * (var16 + var14);
                        if (Cls_009.id_0290(var1, var2, var21, var22, var15, var16)) {
                            var9.id_5709(var20);
                            return;
                        }
                    }

                    int var38 = (var13.size() + 1) / 2;
                    var4 += 10.0F + var38 * 14.5F;
                }
            }
        }
    }

    private static String[] vtyrp9i3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_6913(class_4587 var1, Cls_650 var2, float var3, float var4) {
        float var5 = this.id_6891 + 6.0F;
        float var6 = var3;
        Color var7 = new Color(255, 255, 255, Math.round(235.0F * var4));
        Cls_121.Cls_028.id_1789(var1, var2.getName(), var5, var6, 6.4F, var7, 0.0F);
        float var8 = var3 + 8.5F;
        float var9 = 114.0F;
        float var10 = 3.0F;
        float var11 = (var9 - var10) / 2.0F;
        float var12 = 11.8F;
        float var13 = 2.5F;
        String[] var14 = new String[]{"Enabled", "Disabled"};
        boolean[] var15 = new boolean[]{var2.id_4775(), !var2.id_4775()};
        float var16 = this.id_6467();
        float var17 = this.id_5939();

        for (int var18 = 0; var18 < 2; var18++) {
            String var19 = var14[var18];
            boolean var20 = var15[var18];
            float var21 = var5 + var18 * (var11 + var10);
            boolean var22 = Cls_009.id_0290(var16, var17, var21, var8, var11, var12);
            Color var23;
            Color var24;
            if (var20) {
                Color var25 = Cls_217.id_1905();
                var23 = new Color(var25.getRed(), var25.getGreen(), var25.getBlue(), Math.round(255.0F * var4));
                var24 = new Color(255, 255, 255, Math.round(255.0F * var4));
            } else {
                int var28 = var22 ? 34 : 20;
                var23 = new Color(var28, var28, var28, Math.round(255.0F * var4));
                var24 = new Color(185, 185, 185, Math.round(230.0F * var4));
            }

            Cls_058.id_1192.id_1790(var1, var21, var8, var11, var12, var13, var23);
            float var29 = Cls_121.Cls_028.id_1795(var19, 6.4F);
            float var26 = var21 + (var11 - var29) / 2.0F;
            float var27 = var8 + (var12 - 6.4F) / 2.0F - 0.2F;
            Cls_121.Cls_028.id_1789(var1, var19, var26, var27, 6.4F, var24, 0.0F);
        }
    }

    private void id_6914(class_4587 var1, float var2, float var3) {
        Color var4 = new Color(9, 9, 9, Math.round(245.0F * var2));
        float var5 = 6.0F;
        Cls_058.id_1192.id_1790(var1, this.id_6891 - 1.5F, this.id_4919 - 1.5F, 129.0F, this.id_6592 + 3.0F, var5 + 1.5F, new Color(0, 0, 0, Math.round(95.0F * var2)));
        Cls_058.id_1192.id_1790(var1, this.id_6891, this.id_4919, 126.0F, this.id_6592, var5, var4);
        this.id_6904(var1, var2);
        float var6 = this.id_4919 + 19.0F + 2.5F;

        for (Cls_093 var9 : this.id_3243.Cls_066()) {
            if (var9 instanceof Cls_619 var10) {
                this.id_6902(var1, var10, var6, var2);
                var6 += 26.0F;
            } else if (var9 instanceof Cls_442 var11) {
                this.id_6915(var1, var11, var6, var2);
                int var14 = (var11.id_4160().size() + 1) / 2;
                var6 += 10.0F + var14 * 14.5F;
            } else if (var9 instanceof Cls_454 var12) {
                this.id_6910(var1, var12, var6, var2, var3);
                var6 += 21.0F;
            } else if (var9 instanceof Cls_650 var13) {
                this.id_6913(var1, var13, var6, var2);
                var6 += 26.0F;
            }
        }
    }

    private float id_6467() {
        return (float)(mc.field_1729.method_1603() / mc.method_22683().method_4495());
    }

    public void id_1043(class_4587 var1) {
        if (!this.id_2559) {
            if (!this.id_6897() || this.id_3243 == null) {
                this.id_6895();
            }

            long var2 = System.currentTimeMillis();
            float var4 = class_3532.method_15363((float)(var2 - this.id_6894) / 1000.0F, 0.001F, 0.1F);
            this.id_6894 = var2;
            this.id_6889.id_1625(this.id_6892);
            float var5 = this.id_6889.id_5323();
            float var6 = class_3532.method_15363(var5, 0.0F, 1.0F);
            if (!this.id_6892 && var6 <= 0.02F && this.id_6889.id_5858()) {
                this.id_2559 = true;
                this.id_2256 = false;
                this.id_3243 = null;
                this.id_5313 = null;
                this.id_6893 = false;
            } else if (!(var6 <= 0.001F) && this.id_3243 != null) {
                this.id_6900();
                float var7 = mc.method_22683().method_4486();
                float var8 = mc.method_22683().method_4502();
                if (this.id_6893) {
                    this.id_0991 = class_3532.method_15363(this.id_6467() - this.id_0795, 4.0F, Math.max(4.0F, var7 - 126.0F - 4.0F));
                    this.id_1860 = class_3532.method_15363(this.id_5939() - this.id_5081, 4.0F, Math.max(4.0F, var8 - this.id_6592 - 4.0F));
                    this.id_6891 = class_3532.method_16439(var4 * 24.0F, this.id_6891, this.id_0991);
                    this.id_4919 = class_3532.method_16439(var4 * 24.0F, this.id_4919, this.id_1860);
                } else {
                    this.id_0991 = class_3532.method_15363(this.id_0991, 4.0F, Math.max(4.0F, var7 - 126.0F - 4.0F));
                    this.id_1860 = class_3532.method_15363(this.id_1860, 4.0F, Math.max(4.0F, var8 - this.id_6592 - 4.0F));
                    this.id_6891 = class_3532.method_16439(var4 * 18.0F, this.id_6891, this.id_0991);
                    this.id_4919 = class_3532.method_16439(var4 * 18.0F, this.id_4919, this.id_1860);
                    if (Math.abs(this.id_0991 - this.id_6891) < 0.05F) {
                        this.id_6891 = this.id_0991;
                    }

                    if (Math.abs(this.id_1860 - this.id_4919) < 0.05F) {
                        this.id_4919 = this.id_1860;
                    }
                }

                this.id_2930();
                float var9 = class_3532.method_15363(var5, 0.0F, 1.15F);
                float var10 = this.id_6891 + 63.0F;
                float var11 = this.id_4919 + this.id_6592 / 2.0F;
                var1.method_22903();
                var1.method_46416(0.0F, 0.0F, 2500.0F);
                var1.method_46416(var10, var11, 0.0F);
                var1.method_22905(var9, var9, 1.0F);
                var1.method_46416(-var10, -var11, 0.0F);

                try {
                    this.id_6914(var1, var6, var4);
                } finally {
                    var1.method_22909();
                }
            }
        }
    }

    private void id_6915(class_4587 var1, Cls_442 var2, float var3, float var4) {
        float var5 = this.id_6891 + 6.0F;
        float var6 = var3;
        Color var7 = new Color(255, 255, 255, Math.round(235.0F * var4));
        Cls_121.Cls_028.id_1789(var1, var2.getName(), var5, var6, 6.4F, var7, 0.0F);
        float var8 = 114.0F;
        List var9 = var2.id_4160();
        float var10 = 3.0F;
        float var11 = (var8 - var10) / 2.0F;
        float var12 = 11.5F;
        float var13 = 2.5F;
        float var14 = this.id_6467();
        float var15 = this.id_5939();

        for (int var16 = 0; var16 < var9.size(); var16++) {
            int var17 = var16 % 2;
            int var18 = var16 / 2;
            String var19 = (String)var9.get(var16);
            float var20 = var5 + var17 * (var11 + var10);
            float var21 = var3 + 8.5F + var18 * (var12 + var10);
            boolean var22 = var2.id_4769(var19);
            boolean var23 = Cls_009.id_0290(var14, var15, var20, var21, var11, var12);
            Color var24;
            Color var25;
            if (var22) {
                Color var26 = Cls_217.id_1905();
                var24 = new Color(var26.getRed(), var26.getGreen(), var26.getBlue(), Math.round(255.0F * var4));
                var25 = new Color(255, 255, 255, Math.round(255.0F * var4));
            } else {
                int var29 = var23 ? 34 : 20;
                var24 = new Color(var29, var29, var29, Math.round(255.0F * var4));
                var25 = new Color(185, 185, 185, Math.round(230.0F * var4));
            }

            Cls_058.id_1192.id_1790(var1, var20, var21, var11, var12, var13, var24);
            float var30 = Cls_121.Cls_028.id_1795(var19, 6.4F);
            float var27 = var20 + (var11 - var30) / 2.0F;
            float var28 = var21 + (var12 - 6.4F) / 2.0F - 0.2F;
            Cls_121.Cls_028.id_1789(var1, var19, var27, var28, 6.4F, var25, 0.0F);
        }
    }

    public boolean id_6916(int var1, int var2) {
        if (!this.id_6897()) {
            this.id_6895();
            return false;
        }

        float var3 = this.id_6467();
        float var4 = this.id_5939();
        if (var2 == 0) {
            if (this.id_6893) {
                this.id_6893 = false;
                return true;
            }

            if (this.id_5313 != null) {
                this.id_5313 = null;
                Cls_784.id_0998().id_1925();
                return true;
            }
        }

        if (var2 == 1) {
            if (!this.id_2559 && this.id_6892 && this.id_3243 != null) {
                if (this.id_6917(var3, var4)) {
                    if (var1 == 0 && var4 >= this.id_4919 && var4 <= this.id_4919 + 19.0F) {
                        this.id_6893 = true;
                        this.id_0795 = var3 - this.id_6891;
                        this.id_5081 = var4 - this.id_4919;
                        return true;
                    }

                    this.id_6911(var3, var4, var1);
                    return true;
                }

                if (var1 == 1) {
                    Cls_541 var6 = this.id_6901();
                    if (var6 != null) {
                        this.id_6898(var6, var3, var4);
                        return true;
                    }
                }

                if (var1 == 0) {
                    this.id_6895();
                    return false;
                }
            } else if (var1 == 1) {
                Cls_541 var5 = this.id_6901();
                if (var5 != null) {
                    this.id_6898(var5, var3, var4);
                    return true;
                }
            }
        }

        return false;
    }

    public boolean id_6918(double var1, double var3) {
        return !this.id_2559 && this.id_6892 && this.id_6897() && this.id_6917(this.id_6467(), this.id_5939());
    }

    public static Cls_394 id_6248() {
        return id_6884;
    }

    private boolean id_6917(float var1, float var2) {
        return Cls_009.id_0126(var1, var2, this.id_6891, this.id_4919, 126.0F, this.id_6592, 6.0F);
    }

    private void id_5526(class_4587 var1, class_2960 var2, float var3, float var4, float var5, float var6, Color var7) {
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
}
