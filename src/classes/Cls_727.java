package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_310;

public class Cls_727 implements Cls_255<Cls_024> {
    public final AutoWebModule id_9970;

    public Cls_727(AutoWebModule var1) {
        this.id_9970 = var1;
    }

    @Override
    public int getPriority() {
        return 100;
    }

    private static boolean id_4652(class_310 var0, class_2338 var1) {
        return var0.field_1687.method_8320(var1).method_45474();
    }

    public void onEvent(Cls_024 var1) {
        class_310 var2 = class_310.method_1551();
        this.id_9970.id_4317 = false;
        if (var2.field_1724 != null && var2.field_1687 != null) {
            long var3 = var2.field_1687.method_8510();
            if (var3 < this.id_9970.id_3452) {
                this.id_9970.id_3452 = 0L;
            }

            if (!((float)(var3 - this.id_9970.id_3452) < this.id_9970.id_0914.id_0175())) {
                class_1657 var5 = this.id_9970.id_9816();
                if (var5 != null) {
                    ArrayList<class_2338> var6 = new ArrayList<>();
                    ArrayList<class_2338> var7 = new ArrayList<>();
                    this.id_9970.id_9826(var5, var6, var7);
                    List<class_2338> var8 = var6.stream().distinct().filter(varP -> id_10652(var2, varP)).collect(Collectors.toList());
                    List<class_2338> var9 = var7.stream().distinct().filter(varP -> id_4652(var2, varP)).collect(Collectors.toList());
                    var8 = this.id_9970.id_9827(var5, var8);
                    var9 = this.id_9970.id_9827(var5, var9);
                    if (!var8.isEmpty() || !var9.isEmpty()) {
                        boolean var10 = false;
                        if (!var8.isEmpty()) {
                            var10 = this.id_9970.id_3501(var8, List.of(class_2246.field_10343));
                        }

                        boolean var11 = false;
                        if (!var9.isEmpty()) {
                            int var12 = this.id_9970.id_9829();
                            if (var12 != -1) {
                                class_1799 var13 = var2.field_1724.method_31548().method_5438(var12);
                                if (var13.method_7909() instanceof class_1747 var14) {
                                    class_2248 var18 = var14.method_7711();
                                    this.id_9970.id_7939.addAll(var9);
                                    var11 = this.id_9970.id_3501(var9, List.of(var18));
                                }
                            }
                        }

                        this.id_9970.id_4317 = var10 || var11;
                    }
                }
            }
        }
    }

    private static boolean id_10652(class_310 var0, class_2338 var1) {
        return var0.field_1687.method_8320(var1).method_45474();
    }

    private static String[] t4ey8gs92akh(String var0) {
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
