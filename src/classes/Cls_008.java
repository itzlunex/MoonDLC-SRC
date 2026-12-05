package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_437;

public class Cls_008 extends Cls_797 implements Cls_412 {
    public static Cls_008 id_0194;
    private final HashMap id_0195 = new HashMap();
    private final List<Cls_053> id_0196 = new ArrayList<>();
    private final Cls_481 id_0197;
    private String id_0198 = "";
    private String id_0199 = "";
    private final Cls_740 id_0200 = new Cls_740(300L, 0.0F, Cls_546.id_0201);
    private boolean Cls_436;
    private final Cls_740 id_0202 = new Cls_740(300L, 0.0F, Cls_546.Cls_561);
    private int id_0203;
    private Cls_076 id_0204;
    private float Cls_177 = 0.0F;
    private float id_0205 = 0.0F;
    private int id_0206 = -1;
    private long id_0207 = 0L;
    private int id_0208 = 0;
    private final Cls_447 id_0209 = new Cls_447();
    private String id_0210 = "";
    private String id_0211 = "";
    private Map<String, Object> id_0212 = new HashMap<>();
    private String id_0213 = "";
    private float id_0214;
    private final Cls_447 id_0215 = new Cls_447();
    private float id_0216 = 1.0F;
    private Cls_349 id_0217 = Cls_349.Cls_121;
    private static final int vtlaa1htf5q = -1508665095;
    private static final int zty42sg18ml = -185649000;

    public Cls_008(Cls_481 var1) {
        this.id_0197 = var1;
    }



    public void id_0218(String var1) {
        if (var1 != null) {
            for (char var5 : var1.toCharArray()) {
                this.id_0219(var5);
            }
        }
    }

    private String id_0220() {
        StringBuilder var1 = new StringBuilder();
        boolean var2 = false;

        for (Cls_053 var4 : this.id_0196) {
            if (this.id_0196.indexOf(var4) == this.id_0204.id_0221()) {
                var2 = true;
            }

            if (this.id_0196.indexOf(var4) == this.id_0204.id_0222()) {
                var2 = false;
            }

            if (var2) {
                var1.append(var4.Cls_068);
            }
        }

        return var1.toString();
    }

    private void id_0223() {
        if (this.id_0204 != null) {
            for (Cls_053 var2 : this.id_0224()) {
                var2.id_0225 = true;
            }

            this.id_0203 = this.id_0204.id_0221();
            this.id_0204 = null;
        }
    }

    private static boolean id_0226(Cls_053 var0) {
        return var0.id_0227.id_0228() == 0.0F && var0.id_0225;
    }

    public void id_0219(char var1) {
        this.id_0223();
        this.id_0196.add((int)class_3532.method_53062(this.id_0203, 0L, Math.max(0, this.id_0196.size())), new Cls_053(var1));
        this.id_0229(1);
        id_0194 = this;
    }

    @Override
    public void id_0230(double var1, double var3, Cls_402 var5) {
        if (this.id_0231(var1, var3)) {
            if (var5 == Cls_402.id_0232) {
                long var6 = System.currentTimeMillis();
                if (var6 - this.id_0207 < 500L) {
                    this.id_0208++;
                } else {
                    this.id_0208 = 1;
                }

                this.id_0207 = var6;
                this.Cls_436 = true;
                float var8 = 0.0F;
                int var9 = this.id_0196.size();

                for (Cls_053 var11 : this.id_0196) {
                    String var12 = String.valueOf(var11.Cls_068);
                    if (var1 < this.id_0233 + this.id_0214 + var8 + this.id_0197.id_0234(var12) + this.id_0197.id_0234(var12) / 2.0F) {
                        var9 = this.id_0196.indexOf(var11);
                        break;
                    }

                    var8 += this.id_0197.id_0234(var12);
                }

                this.id_0203 = var9;
                if (this.id_0208 == 2) {
                    this.id_0235();
                    this.id_0206 = -1;
                } else {
                    this.id_0204 = null;
                    this.id_0206 = this.id_0203;
                }
            }
        } else {
            this.Cls_436 = false;
        }
    }

    public void id_0236(boolean var1) {
        this.Cls_436 = var1;
    }

    private void id_0229(int var1) {
        this.id_0203 = class_3532.method_15340(this.id_0203 + var1, 0, this.id_0196.size());
        this.id_0209.id_0237();
    }

    @Override
    protected void Cls_332(Cls_128 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = this.id_0238 / 2.0F - this.id_0197.id_0239() / 2.0F;
        float var6 = this.id_0197.id_0239() / 8.0F;
        this.id_0196.removeIf(Cls_008::id_0226);
        this.id_0200.id_0240(this.Cls_436);
        if (this.id_0204 != null && this.id_0204.id_0221() == this.id_0204.id_0222()) {
            this.id_0204 = null;
        }

        if (this.id_0206 != -1) {
            this.id_0209.id_0237();
            int var7 = -1;
            float var8 = 0.0F;

            for (Cls_053 var10 : this.id_0196) {
                String var11 = String.valueOf(var10.Cls_068);
                if (var1.getMouseX() < this.id_0233 + this.id_0214 + var8 + this.id_0197.id_0234(var11) + this.id_0197.id_0234(var11) / 2.0F) {
                    var7 = this.id_0196.indexOf(var10);
                    break;
                }

                var8 += this.id_0197.id_0234(var11);
            }

            if (var7 == -1) {
                var7 = this.id_0196.size();
            }

            if (var7 != this.id_0206) {
                this.id_0204 = new Cls_076(var7 > this.id_0206, Math.min(this.id_0206, var7), Math.max(this.id_0206, var7));
                this.id_0203 = var7;
            } else {
                if (this.id_0204 != null) {
                    this.id_0203 = this.id_0204.id_0221();
                }

                this.id_0204 = null;
            }
        }

        if (this.id_0241(var1)) {
            Cls_636.id_0015(Cls_224.id_0242);
        }

        this.id_0243();
        Cls_074.id_0244(var1.getContext(), this.id_0233, this.id_0245, this.id_0246, this.id_0238);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, this.id_0216);
        var1.drawRect(
            this.id_0233 + this.id_0214 + var5 + this.Cls_177,
            this.id_0245 + var5 - 1.0F,
            this.id_0205 - this.Cls_177,
            this.id_0197.id_0239() + 2.0F,
            Cls_349.id_0247.id_0248(new Cls_349(76.0F, 99.0F, 122.0F), 0.7F).id_0249(255.0F * this.id_0200.id_0228() * this.id_0216)
        );
        this.Cls_177 = 0.0F;
        this.id_0205 = 0.0F;
        Cls_057 var13 = new Cls_057(class_290.field_1575, this.id_0197.id_0250());
        if (this.id_0196.isEmpty()) {
            var1.drawText(
                this.id_0197, this.id_0210, this.id_0233 + var2 + var5, this.id_0245 + var5 - 2.0F * this.id_0200.id_0228(), this.id_0217.id_0251(0.75F * (1.0F - this.id_0200.id_0228()) * this.id_0216)
            );
        }

        if (!this.id_0213.isEmpty() && this.id_0213.toLowerCase().startsWith(this.id_0199.toLowerCase()) && !this.id_0199.isEmpty()) {
            var1.drawText(
                this.id_0197,
                this.id_0199 + this.id_0213.substring(this.id_0199.length()),
                this.id_0233 + var2 + var5,
                this.id_0245 + var5,
                this.id_0217.id_0249(150.0F * this.id_0200.id_0228() * this.id_0216)
            );
        }

        for (Cls_053 var16 : this.id_0196) {
            String var18 = String.valueOf(var16.Cls_068);
            var16.id_0227.id_0252(200L);
            var16.id_0227.id_0240(!var16.id_0225);
            var1.drawText(
                this.id_0197,
                var18,
                this.id_0233 + var2 + var5 + this.id_0214,
                this.id_0245 + var5 + 2.0F - 2.0F * var16.id_0227.id_0228(),
                this.id_0217.id_0249(255.0F * var16.id_0227.id_0228() * this.id_0216)
            );
            var2 += this.id_0197.id_0234(var18) * var16.id_0227.id_0228();
            var3 += this.id_0197.id_0234(var18);
            if (this.id_0196.indexOf(var16) == this.id_0203 - 1) {
                var4 = var3;
            }

            if (this.id_0204 != null) {
                if (this.id_0196.indexOf(var16) == this.id_0204.id_0221() - 1) {
                    this.Cls_177 = var3;
                }

                if (this.id_0196.indexOf(var16) == this.id_0204.id_0222() - 1) {
                    this.id_0205 = var3;
                }
            }
        }

        var13.id_0253();
        var4 += this.id_0203 == this.id_0196.size() ? 1.0F : 0.0F;
        if (this.id_0215.Cls_363(10L)) {
            for (Cls_053 var17 : this.id_0196) {
                String var19 = String.valueOf(var17.Cls_068);
                if (var4 + var5 + this.id_0214 > this.id_0246 - 5.0F) {
                    this.id_0214 = this.id_0214 - this.id_0197.id_0234(var19);
                    this.id_0215.id_0237();
                    break;
                }

                if (var4 + var5 + this.id_0214 < 5.0F) {
                    this.id_0214 = this.id_0214 + this.id_0197.id_0234(var19);
                    this.id_0215.id_0237();
                    break;
                }
            }

            if (this.id_0197.id_0234(this.id_0199) < this.id_0246 - 10.0F) {
                this.id_0214 = 0.0F;
            }
        }

        this.id_0202.id_0254(Cls_546.Cls_453);
        this.id_0202.id_0255(var4);
        Cls_653.Cls_640(
            var1.getContext(),
            this.id_0233 + var5 + this.id_0214 + this.id_0202.id_0228() + var6 / 2.0F,
            this.id_0245 + var5 - 1.0F,
            class_3532.method_15363(var4 - this.id_0202.id_0228(), -20.0F, 20.0F)
        );
        var1.drawRect(
            this.id_0233 + var5 + this.id_0202.id_0228() + this.id_0214,
            this.id_0245 + var5 - 1.0F,
            var6,
            this.id_0197.id_0239() + 2.0F,
            this.id_0217.id_0249((float)(200.0F * this.id_0200.id_0228() * this.id_0216 * (!this.id_0209.Cls_363(300L) ? 3.0 : Cls_478.id_0256(System.currentTimeMillis() / 200.0) + 2.0) / 3.0))
        );
        Cls_653.id_0257(var1.getContext());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        Cls_074.id_0258();
    }

    public String id_0259() {
        return this.id_0199;
    }

    public void id_0260(String var1) {
        this.id_0210 = var1;
    }

    public void id_0261(String var1) {
        this.id_0211 = var1;
    }

    private void id_0235() {
        if (!this.id_0196.isEmpty()) {
            int var1 = this.id_0203;
            int var2 = this.id_0203;

            for (int var3 = this.id_0203 - 1; var3 >= 0; var1 = var3--) {
                Cls_053 var4 = (Cls_053)this.id_0196.get(var3);
                if (var4.id_0225 || var4.Cls_068 == ' ' || !Character.isLetterOrDigit(var4.Cls_068)) {
                    break;
                }
            }

            for (int var5 = this.id_0203; var5 < this.id_0196.size(); var5++) {
                Cls_053 var6 = (Cls_053)this.id_0196.get(var5);
                if (var6.id_0225 || var6.Cls_068 == ' ' || !Character.isLetterOrDigit(var6.Cls_068)) {
                    break;
                }

                var2 = var5 + 1;
            }

            if (var1 != var2) {
                this.id_0204 = new Cls_076(true, var1, var2);
                this.id_0203 = var2;
            }
        }
    }

    @Override
    public boolean id_0262(char var1, int var2) {
        if (!this.Cls_436) {
            return false;
        }

        if (var1 == ' ') {
            Cls_582.id_0263.play(0.3F, 0.8F);
        } else {
            if (!this.id_0195.containsKey(var1)) {
                this.id_0195.put(var1, Cls_478.id_0264(0.8, 1.2));
            }

            Cls_582.id_0263.play(0.3F, (Float)this.id_0195.get(var1));
        }

        this.id_0219(var1);
        return true;
    }

    public void id_0265(Map var1) {
        this.id_0212 = var1;
    }

    public void Cls_144(Cls_349 var1) {
        this.id_0217 = var1;
    }

    public boolean id_0266() {
        return this.Cls_436;
    }

    public void id_0267(float var1) {
        this.id_0216 = var1;
    }

    public void id_0268() {
        this.id_0196.clear();
        this.id_0199 = "";
    }

    @Override
    public void Cls_125(int var1, int var2, int var3) {
        if (this.Cls_436) {
            if ((var1 == 259 || var1 == 261) && this.id_0204 != null) {
                this.id_0223();
                Cls_582.id_0263.play(0.3F, 1.2F);
                this.id_0229(0);
            } else if (var1 == 259 && this.id_0203 > 0) {
                int var13 = class_437.method_25441() ? Math.max(1, this.id_0269(false)) : 1;

                for (int var16 = 0; var16 < var13; var16++) {
                    this.id_0229(-1);
                    Cls_053 var17 = null;

                    for (Cls_053 var8 : this.id_0196) {
                        if (!var8.id_0225) {
                            var17 = var8;
                        }

                        if (this.id_0196.indexOf(var8) == this.id_0203) {
                            break;
                        }
                    }

                    if (var17 != null) {
                        var17.id_0225 = true;
                    }
                }

                Cls_582.id_0263.play(0.3F, 1.2F);
            } else if (var1 == 261 && this.id_0203 < this.id_0196.size()) {
                int var12 = class_437.method_25441() ? Math.max(1, this.id_0269(true)) : 1;

                for (int var15 = 0; var15 < var12 && this.id_0203 < this.id_0196.size(); var15++) {
                    for (int var6 = this.id_0203; var6 < this.id_0196.size(); var6++) {
                        Cls_053 var7 = (Cls_053)this.id_0196.get(var6);
                        if (!var7.id_0225) {
                            var7.id_0225 = true;
                            break;
                        }
                    }
                }

                this.id_0229(0);
                Cls_582.id_0263.play(0.3F, 1.2F);
            } else if (var1 == 263) {
                Cls_582.id_0263.play(0.3F, 1.3F);
                int var4 = class_437.method_25441() ? Math.max(1, this.id_0269(false)) : 1;
                if (class_437.method_25442()) {
                    this.id_0270(-var4);
                } else if (this.id_0204 != null) {
                    this.id_0203 = this.id_0204.id_0221();
                    this.id_0204 = null;
                    return;
                }

                this.id_0229(-var4);
            } else if (var1 == 262) {
                Cls_582.id_0263.play(0.3F, 1.3F);
                int var9 = class_437.method_25441() ? Math.max(1, this.id_0269(true)) : 1;
                if (class_437.method_25442()) {
                    this.id_0270(var9);
                } else if (this.id_0204 != null) {
                    this.id_0203 = this.id_0204.id_0222();
                    this.id_0204 = null;
                    return;
                }

                this.id_0229(var9);
            } else if (class_437.method_25439(var1)) {
                this.id_0204 = new Cls_076(true, 0, this.id_0196.size());
            } else if (class_437.method_25438(var1)) {
                if (this.id_0204 != null) {
                    mc.field_1774.method_1455(this.id_0220());
                    return;
                }

                mc.field_1774.method_1455(this.id_0199);
            } else if (class_437.method_25436(var1)) {
                if (this.id_0204 != null) {
                    mc.field_1774.method_1455(this.id_0220());
                    this.id_0223();
                    this.id_0229(0);
                    return;
                }

                mc.field_1774.method_1455(this.id_0199);

                for (Cls_053 var5 : this.id_0196) {
                    var5.id_0225 = true;
                }

                this.id_0199 = "";
            } else if (class_437.method_25437(var1)) {
                this.id_0218(mc.field_1774.method_1460());
            } else if (var1 == 258 || var1 == 257) {
                for (Entry var14 : this.id_0212.entrySet()) {
                    if (((String)var14.getKey()).toLowerCase().startsWith(this.id_0199.toLowerCase()) && !this.id_0199.isEmpty() && var14.getValue() != null) {
                        this.id_0268();
                        if (var1 == 257) {
                            ((Cls_188)var14.getValue()).id_0271().run();
                        } else {
                            ((Cls_188)var14.getValue()).id_0272().run();
                        }

                        this.Cls_436 = false;
                        return;
                    }
                }

                if (var1 == 257) {
                    this.Cls_436 = false;
                }
            } else if (var1 == 259 && this.id_0196.isEmpty()) {
                this.Cls_436 = false;
            }
        }
    }

    @Override
    public void Cls_373(double var1, double var3, Cls_402 var5) {
        this.id_0206 = -1;
    }

    private static CallSite uvc33vy52wh1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ vtlaa1htf5q ^ var1.hashCode() ^ var5 + zty42sg18ml ^ var8 * 1712463269 ^ vtlaa1htf5q, 24)
                        ^ zty42sg18ml
                );
            }

            String[] var9 = p2bv4d2e8dg2(new String(var7));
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

    private static String[] p2bv4d2e8dg2(String var0) {
        return var0.split("\u0003\u001a", -1);
    }

    private void id_0243() {
        this.id_0198 = this.id_0199;
        StringBuilder var1 = new StringBuilder();

        for (Cls_053 var3 : this.id_0196) {
            var1.append(var3.Cls_068);
        }

        this.id_0199 = var1.toString();
        if (!this.id_0198.equals(this.id_0199)) {
            this.id_0213 = "";

            for (String var5 : this.id_0212.keySet()) {
                if (var5.toLowerCase().startsWith(this.id_0199.toLowerCase()) && !this.id_0199.isEmpty()) {
                    this.id_0213 = var5;
                }
            }
        }
    }

    private List<Cls_053> id_0224() {
        ArrayList var1 = new ArrayList();
        boolean var2 = false;

        for (Cls_053 var4 : this.id_0196) {
            if (this.id_0196.indexOf(var4) == this.id_0204.id_0221()) {
                var2 = true;
            }

            if (this.id_0196.indexOf(var4) == this.id_0204.id_0222()) {
                var2 = false;
            }

            if (var2) {
                var1.add(var4);
            }
        }

        return var1;
    }

    private void id_0270(int var1) {
        if (this.id_0204 == null) {
            this.id_0204 = new Cls_076(var1 > 0, this.id_0203, this.id_0203);
        }

        if (!this.id_0204.id_0273) {
            this.id_0204.id_0274 = class_3532.method_15340(this.id_0204.id_0221() + var1, 0, this.id_0196.size());
        } else {
            this.id_0204.id_0275 = class_3532.method_15340(this.id_0204.id_0222() + var1, 0, this.id_0196.size());
        }
    }

    public String id_0276() {
        return this.id_0210;
    }

    public int id_0269(boolean var1) {
        int var2 = 0;
        if (var1) {
            for (int var3 = this.id_0203; var3 < this.id_0196.size(); var3++) {
                Cls_053 var4 = (Cls_053)this.id_0196.get(var3);
                if (var4.id_0225 || var4.Cls_068 == ' ') {
                    break;
                }

                var2++;
            }
        } else {
            for (int var5 = this.id_0203 - 1; var5 >= 0; var5--) {
                Cls_053 var6 = (Cls_053)this.id_0196.get(var5);
                if (var6.id_0225 || var6.Cls_068 == ' ') {
                    break;
                }

                var2++;
            }
        }

        return var2;
    }

    public Cls_349 id_0277() {
        return this.id_0217;
    }

    public String id_0278() {
        return this.id_0211;
    }

    public String id_0279() {
        return this.id_0213;
    }
}
