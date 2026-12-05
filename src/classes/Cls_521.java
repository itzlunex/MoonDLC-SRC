package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_4587;

public final class Cls_521 implements Cls_595 {
    private static Cls_521 Cls_056 = new Cls_521();
    private static final float id_7704 = 96.0F;
    private static final float id_8096 = 154.0F;
    private static final float Cls_471 = 11.0F;
    private static final float id_8530 = 6.5F;
    private static final float id_5582 = 17.0F;
    private static final float id_8531 = 7.0F;
    private static final float id_4829 = 8.4F;
    private static final float id_8532 = 2.2F;
    private static final float id_6951 = 5.0F;
    private static final float id_8533 = 6.0F;
    private static final String id_8534 = "HUD Elements";
    private final List<id_7459> id_8535 = new ArrayList<>();
    private final Cls_462 id_6850 = new Cls_462(300L, 0.0F, Cls_195.id_3844);
    private float id_8377;
    private float id_8536;
    private float id_2060;
    private float id_7017;
    private float id_7857 = 96.0F;
    private float id_8537;
    private float id_8538;
    private float id_8539;
    private float id_4881;
    private float id_6445;
    private boolean id_6462;
    private boolean Cls_085 = true;
    private boolean id_4377;
    private static final int c6c5ocqslh = -711057714;
    private static final int yhm0k3jjcr = -1148229389;

    private Cls_521() {
    }



    private void id_7538() {
        this.id_8535.clear();

        for (Cls_658 var2 : HUDModule.id_1874().id_4076.id_0533()) {
            this.id_8535.add(new id_7459(this, var2));
        }
    }

    private static CallSite drmf7x51omjut(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ c6c5ocqslh ^ var1.hashCode() ^ var5 + yhm0k3jjcr + var8 * -641912735) + c6c5ocqslh) ^ yhm0k3jjcr
                );
            }

            String[] var9 = fxwj5z6qxmn8(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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

    private static String[] fxwj5z6qxmn8(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_8540(float var1, float var2) {
        boolean var3 = this.Cls_085 || !this.id_4377;
        this.id_7538();
        this.id_6462 = true;
        this.Cls_085 = false;
        this.id_4881 = 0.0F;
        this.id_6445 = 0.0F;
        this.id_2060 = var1;
        this.id_7017 = var2;
        if (var3) {
            this.id_4377 = false;
        }

        this.id_8541();
    }

    private boolean id_8542(float var1, float var2, int var3) {
        if (var3 != 0 && var3 != 1) {
            return false;
        }

        float var4 = this.id_8536 + 19.6F;
        if (!Cls_009.id_0290(var1, var2, this.id_8377, var4, this.id_7857, this.id_8538)) {
            return false;
        }

        for (id_7459 var6 : this.id_8535) {
            if (var6.id_2042(var1, var2)) {
                return true;
            }
        }

        return false;
    }

    private void id_8541() {
        this.id_7857 = this.id_8543();
        this.id_8539 = this.id_8535.size() * 11.0F;
        float var1 = 17.0F + this.id_8539 + 7.0F;
        float var2 = mc.method_22683().method_4486();
        float var3 = mc.method_22683().method_4502();
        float var4 = Math.max(57.0F, var3 - 10.0F);
        this.id_8537 = Math.min(var1, var4);
        this.id_8538 = Math.max(11.0F, this.id_8537 - 17.0F - 7.0F);
        this.id_2060 = class_3532.method_15363(this.id_2060, 5.0F, Math.max(5.0F, var2 - this.id_7857 - 5.0F));
        this.id_7017 = class_3532.method_15363(this.id_7017, 5.0F, Math.max(5.0F, var3 - this.id_8537 - 5.0F));
        if (!this.id_4377) {
            this.id_8377 = this.id_2060;
            this.id_8536 = this.id_7017;
            this.id_4377 = true;
        } else {
            this.id_8377 = this.id_8377 + (this.id_2060 - this.id_8377) * 0.26F;
            this.id_8536 = this.id_8536 + (this.id_7017 - this.id_8536) * 0.26F;
            if (Math.abs(this.id_2060 - this.id_8377) < 0.08F) {
                this.id_8377 = this.id_2060;
            }

            if (Math.abs(this.id_7017 - this.id_8536) < 0.08F) {
                this.id_8536 = this.id_7017;
            }
        }
    }

    private void id_8544() {
        float var1 = Math.max(0.0F, this.id_8539 - this.id_8538);
        this.id_4881 = class_3532.method_15363(this.id_4881, 0.0F, var1);
        this.id_6445 = class_3532.method_15363(this.id_6445, 0.0F, var1);
    }

    private float id_8545() {
        return (float)(mc.field_1729.method_1604() / mc.method_22683().method_4495());
    }

    private boolean id_8546() {
        return mc.field_1724 != null && mc.field_1687 != null && mc.field_1755 instanceof class_408 && HUDModule.id_1874().id_0007();
    }

    private float id_8543() {
        float var1 = Math.max(96.0F, 18.0F + Cls_121.id_2586.id_1795("HUD Elements", 6.5F));

        for (id_7459 var3 : this.id_8535) {
            float var4 = 6.0F + Cls_121.id_2587.id_1795(var3.id_8547.getName(), 6.5F) + 6.0F + this.id_0968() + 6.0F;
            var1 = Math.max(var1, var4);
        }

        return Math.min(154.0F, var1);
    }

    private int id_8548(float var1) {
        return Math.max(0, Math.min(255, Math.round(var1)));
    }

    private String id_1804(String var1, float var2) {
        if (Cls_121.id_2587.id_1795(var1, 6.5F) <= var2) {
            return var1;
        }

        String var3 = "...";
        float var4 = Cls_121.id_2587.id_1795(var3, 6.5F);
        StringBuilder var5 = new StringBuilder();

        for (int var6 = 0; var6 < var1.length(); var6++) {
            String var7 = "" + var5 + var1.charAt(var6);
            if (Cls_121.id_2587.id_1795(var7, 6.5F) + var4 > var2) {
                break;
            }

            var5.append(var1.charAt(var6));
        }

        return var5 + var3;
    }

    public boolean id_8549(int var1, int var2) {
        if (var2 != 1) {
            return false;
        }

        if (!this.id_8546()) {
            this.id_6899();
            return false;
        }

        float var3 = this.id_2491();
        float var4 = this.id_8545();
        if (!this.Cls_085 && this.id_6462) {
            if (this.id_5204(var3, var4)) {
                return this.id_8542(var3, var4, var1) || var1 == 0 || var1 == 1;
            }

            if (var1 == 0) {
                this.id_6899();
                return true;
            }
        }

        if (var1 == 1) {
            this.id_8540(var3, var4);
            return true;
        } else {
            return false;
        }
    }

    private void Cls_465(class_4587 var1, float var2) {
        if (!(this.id_8539 <= this.id_8538 + 0.5F)) {
            float var3 = Math.max(18.0F, this.id_8538 * (this.id_8538 / this.id_8539));
            float var4 = Math.max(1.0F, this.id_8539 - this.id_8538);
            float var5 = this.id_8377 + this.id_7857 - 3.2F;
            float var6 = this.id_8536 + 19.6F + (this.id_8538 - var3) * (this.id_6445 / var4);
            Cls_058.id_1192.id_1790(var1, var5, this.id_8536 + 19.6F, 1.2F, this.id_8538, 0.8F, new Color(255, 255, 255, this.id_8548(10.0F * var2)));
            Cls_058.id_1192.id_1790(var1, var5, var6, 1.2F, var3, 0.8F, Cls_373.id_1793(0.45F * var2));
        }
    }

    private boolean id_5204(float var1, float var2) {
        return Cls_009.id_0126(var1, var2, this.id_8377, this.id_8536, this.id_7857, this.id_8537, 5.0F);
    }

    private float id_2491() {
        return (float)(mc.field_1729.method_1603() / mc.method_22683().method_4495());
    }

    public boolean id_8550(double var1, double var3) {
        if (!this.Cls_085 && this.id_6462 && this.id_8546() && this.id_5204(this.id_2491(), this.id_8545())) {
            this.id_4881 -= (float)var3 * 22.0F;
            this.id_8544();
            return true;
        } else {
            return false;
        }
    }

    private float id_0968() {
        return 12.5F;
    }

    public static Cls_521 id_5374() {
        return Cls_056;
    }

    public void id_6247(class_4587 var1) {
        if (!this.Cls_085) {
            if (!this.id_8546()) {
                this.id_6899();
            }

            this.id_6850.id_3998(this.id_6462);
            float var2 = this.id_6850.id_2732();
            float var3 = class_3532.method_15363(var2, 0.0F, 1.0F);
            if (!this.id_6462 && var3 <= 0.02F && this.id_6850.id_6788()) {
                this.Cls_085 = true;
                this.id_4377 = false;
                this.id_8535.clear();
            } else if (!(var3 <= 0.001F)) {
                this.id_8541();
                this.id_8544();
                this.id_6445 = this.id_6445 + (this.id_4881 - this.id_6445) * 0.22F;
                float var4 = class_3532.method_15363(0.5F + var2 * 0.5F, 0.5F, 1.06F);
                var1.method_22903();
                var1.method_46416(0.0F, 0.0F, 2000.0F);
                Cls_058.id_1197.id_3724(var1, this.id_8377 + this.id_7857 / 6.0F, this.id_8536 + this.id_8537 / 6.0F, var4);

                try {
                    Cls_373.id_1779(var1, this.id_8377, this.id_8536, this.id_7857, this.id_8537, var3);
                    Cls_373.Cls_550(var1, this.id_8377, this.id_8536, this.id_7857, this.id_8537, 5.0F, 0.35F, var3);
                    Cls_373.id_1781(var1, this.id_8377 + 1.0F, this.id_8536 + 16.0F, this.id_7857 - 2.0F, var3);
                    Cls_121.id_2586.id_1789(var1, "HUD Elements", this.id_8377 + 9.0F, this.id_8536 + 5.05F, 6.5F, Cls_373.id_1788(var3), 0.0F);
                    float var5 = this.id_8377;
                    float var6 = this.id_8536 + 19.6F;
                    float var7 = this.id_7857;
                    float var8 = this.id_8538;
                    float var9 = var6 - this.id_6445;
                    Cls_506.id_2733(var1, var5, var6, var7, var8);

                    try {
                        for (id_7459 var11 : this.id_8535) {
                            var11.id_8551(var5, var9, var7, 11.0F);
                            if (var9 + 11.0F >= var6 - 1.0F && var9 <= var6 + var8 + 1.0F) {
                                var11.id_8552(var1, this.id_2491(), this.id_8545(), var3);
                            }

                            var9 += 11.0F;
                        }
                    } finally {
                        Cls_506.id_2735(var1);
                    }

                    this.Cls_465(var1, var3);
                } finally {
                    Cls_058.id_1197.id_3304(var1);
                    var1.method_22909();
                }
            }
        }
    }

    public void id_6899() {
        this.id_6462 = false;
    }
}
