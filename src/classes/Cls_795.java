package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class Cls_795 extends Cls_493 {
    private final List<id_1090> id_10250 = new ArrayList<>();
    private float id_7650 = 0.0F;
    private long id_11318 = 0L;
    private class_1297 id_4955 = null;
    private class_1309 id_11319 = null;

    private static boolean OutlinesModule() {
        return Cls_834.id_0021();
    }

    private Color id_0913(class_1309 var1) {
        Color var2 = TargetEspModule.Cls_479().id_1505();
        if (var1.field_6235 > 0) {
            Color var3 = new Color(255, 50, 50, 255);
            float var4 = var1.field_6235 / 10.0F;
            int var5 = (int)(var3.getRed() * var4 + var2.getRed() * (1.0F - var4));
            int var6 = (int)(var3.getGreen() * var4 + var2.getGreen() * (1.0F - var4));
            int var7 = (int)(var3.getBlue() * var4 + var2.getBlue() * (1.0F - var4));
            return new Color(var5, var6, var7, 255);
        } else {
            return var2;
        }
    }

    @Override
    public void id_0448() {
        this.id_3804();
        if (this.id_1493() == null) {
            this.id_10250.clear();
            this.id_11319 = null;
        } else {
            if (this.id_1493() != this.id_11319) {
                this.id_11319 = this.id_1493();
                this.id_11321(this.id_11319);
                this.id_4955 = this.id_11319;
            }
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (this.id_1493() != null && !(this.id_1494() <= 0.0F)) {
            class_1309 var2 = this.id_1493();
            if (this.id_10250.isEmpty() || var2 != this.id_11319) {
                this.id_11321(var2);
                this.id_11319 = var2;
            }

            class_4587 var3 = var1.id_0335();
            float var4 = this.id_1494();
            float var5 = mc.method_61966().method_60637(false);
            float var6 = class_3532.method_15363((var2.field_6235 - var5) / 20.0F, 0.0F, 1.0F);
            RenderSystem.enableDepthTest();
            class_243 var7 = this.id_1500(var2);
            var7 = var7.method_1020(mc.field_1773.method_19418().method_19326());
            TargetEspModule var8 = TargetEspModule.Cls_479();
            this.id_7650 = (this.id_7650 + 0.5F * var8.id_2508().id_0175()) % 360.0F;
            float var9 = class_3532.method_15363(var6, 0.0F, 1.0F);
            var9 *= var9;
            long var10 = System.currentTimeMillis() - this.id_11318;
            var3.method_22903();
            var3.method_22904(var7.field_1352, var7.field_1351, var7.field_1350);
            float var12 = this.id_1501(var1.id_0333());
            float var13 = var8.id_1940().id_0175() * var12;
            var3.method_22905(var13, var13, var13);
            var3.method_22907(class_7833.field_40716.rotationDegrees(this.id_7650));
            class_4184 var14 = mc.field_1773.method_19418();
            int var15 = this.id_0913(var2).getRGB();

            for (id_1090 var17 : this.id_10250) {
                var17.id_11322(var3, var4, var15, var9, var14, this.id_7650, var10);
            }

            var3.method_22909();
            RenderSystem.enableDepthTest();
        }
    }

    private void id_11321(class_1297 var1) {
        if (!OutlinesModule()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_10250.clear();
        int var2 = 0;
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.6,
                        1.2,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        -0.6,
                        1.2,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        1.2,
                        0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        1.2,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.68, 1.75, 0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        -0.68,
                        1.75,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.2,
                        1.75,
                        0.68
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        -0.2,
                        1.75,
                        0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        1.75,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.68,
                        0.65,
                        0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        -0.68,
                        0.65,
                        -0.0
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.2,
                        0.65,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        -0.2,
                        0.65,
                        -0.6
                    ),
                    var2++
                )
            );
        this.id_10250
            .add(
                new id_1090(
                    new class_243(
                        0.0,
                        0.65,
                        0.72
                    ),
                    var2++
                )
            );
        this.id_11318 = System.currentTimeMillis();
    }

    private static String[] id_11325(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
