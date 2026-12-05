package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import us.movy.moondlc.Moondlc;

public class Cls_353 {
    private static final Cls_353 id_6238 = new Cls_353();
    private final List<Cls_541> id_6239 = new ArrayList<>();
    private final Cls_255<Cls_021> id_6240 = this::id_1680;
    private static final int att1czyar3b = -315007833;
    private static final int lja45g345 = -841516187;



    public void id_6241() {
        this.id_6242(new Cls_231(), new Cls_087(), new Cls_749(), new Cls_282(), new Cls_698(), new Cls_304(), new Cls_571(), new Cls_390(), new Cls_475(), new Cls_351(), new Cls_543(), new Cls_332(), new Cls_347());
        Cls_133.id_1797().id_2703();
        Cls_784.id_0998().id_1586();
        HUDModule.id_1874().id_4119();
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private static boolean id_4569(Cls_369 var0, Cls_541 var1) {
        return var1.id_1768() == var0;
    }

    private void id_1680(Cls_021 var1) {
        HUDModule var2 = HUDModule.id_1874();
        Cls_822 var3 = new Cls_822(var1.id_0821(), var1.id_0821().method_51448(), var1.Cls_077());
        boolean var4 = var2 != null && var2.id_0007();

        for (Cls_541 var6 : this.id_6239) {
            var6.id_6243(var3, var4 && this.id_6244(var6));
        }

        if (var4) {
            class_310 var7 = class_310.method_1551();
            if (var7.field_1755 instanceof class_408) {
                this.id_6245(var3.matrixStack());
                Cls_133.id_1797().id_2692().forEach((k, v) -> id_6246(var3, (String)k, (Cls_369)v));
            }

            Cls_521.id_5374().id_6247(var3.matrixStack());
            Cls_394.id_6248().id_1043(var3.matrixStack());
        }
    }

    public Cls_255 id_1321() {
        return this.id_6240;
    }

    private void id_6246(Cls_822 var1, String var2, Cls_369 var3) {
        if (var3.getModule().id_0007()) {
            if (this.id_6249(var3)) {
                var3.onDraw();
                this.id_6250(var1.matrixStack(), var3);
            } else if (var3.isActive()) {
                var3.onRelease(0);
            }
        }
    }

    private boolean id_6244(Cls_541 var1) {
        return var1.Cls_361();
    }

    private void id_6245(class_4587 var1) {
        Cls_369 var2 = Cls_133.id_1797().id_2715();
        if (var2 != null && this.id_6249(var2)) {
            class_310 var3 = class_310.method_1551();
            float var4 = var3.method_22683().method_4486();
            float var5 = var3.method_22683().method_4502();
            float var6 = 20.0F;

            for (float var7 = 0.0F; var7 <= var4; var7 += var6) {
                int var8 = (int)var7 % 100 == 0 ? 42 : 22;
                Cls_058.id_1192.id_4074(var1, var7, 0.0F, var7, var5, new Color(255, 255, 255, var8), 0.45F);
            }

            for (float var10 = 0.0F; var10 <= var5; var10 += var6) {
                int var12 = (int)var10 % 100 == 0 ? 42 : 22;
                Cls_058.id_1192.id_4074(var1, 0.0F, var10, var4, var10, new Color(255, 255, 255, var12), 0.45F);
            }

            float var11 = var2.getX() + var2.getScaledWidth() / 2.0F;
            float var13 = var2.getY() + var2.getScaledHeight() / 2.0F;
            Color var9 = Cls_217.id_1787(150);
            Cls_058.id_1192.id_4074(var1, var11, 0.0F, var11, var5, var9, 0.9F);
            Cls_058.id_1192.id_4074(var1, 0.0F, var13, var4, var13, var9, 0.9F);
            Cls_058.id_0474.id_1888(var1, var2.getX(), var2.getY(), var2.getScaledWidth(), var2.getScaledHeight(), 2.0F, 0.9F, var9);
        }
    }

    public boolean id_6249(Cls_369 var1) {
        HUDModule var2 = HUDModule.id_1874();
        return var1 != null && var2.id_0007() ? this.id_6239.stream().filter(s -> id_4569(var1, s)).findFirst().map(this::id_6244).orElse(false) : false;
    }

    public static Cls_353 id_6251() {
        return id_6238;
    }

    private void id_6250(class_4587 var1, Cls_369 var2) {
        if (!(var2.getScaledWidth() <= 0.0F) && !(var2.getScaledHeight() <= 0.0F)) {
            float var3 = var2.getResizeHandleSize();
            float var4 = var2.getX() + var2.getScaledWidth() - var3;
            float var5 = var2.getY() + var2.getScaledHeight() - var3;
            Color var6 = !var2.isResizing() && !var2.isResizeHovering() ? Cls_217.id_1787(90) : Cls_217.id_1787(145);
            Color var7 = new Color(255, 255, 255, !var2.isResizing() && !var2.isResizeHovering() ? 120 : 190);
            Cls_058.id_1192.id_1790(var1, var4, var5, var3, var3, 2.0F, var6);
            Cls_058.id_1192.id_4074(var1, var4 + 2.0F, var5 + var3 - 2.0F, var4 + var3 - 2.0F, var5 + var3 - 2.0F, var7, 0.8F);
            Cls_058.id_1192.id_4074(var1, var4 + var3 - 2.0F, var5 + 2.0F, var4 + var3 - 2.0F, var5 + var3 - 2.0F, var7, 0.8F);
        }
    }

    public List<Cls_541> id_6252() {
        return this.id_6239;
    }

    public void id_6242(Cls_541... var1) {
        this.id_6239.addAll(List.of(var1));
    }

    private static CallSite d12hnnynh0va(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ att1czyar3b ^ var1.hashCode()) + var5 + lja45g345 + var8 ^ att1czyar3b, 5) + lja45g345
                );
            }

            String[] var9 = nwbm5rrawypck9(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] nwbm5rrawypck9(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
