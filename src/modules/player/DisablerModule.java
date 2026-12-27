package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1304;
import net.minecraft.class_1656;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2879;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_2848.class_2849;

@ModuleInfo(name = "Disabler", category = ModuleCategory.id_2774, desc = "Packet and movement spoofs for specific anticheats")
public class DisablerModule extends ModuleBase {
    private final Cls_214 Cls_695 = new Cls_214(this, "FunSky").id_0305(false);
    private final Cls_214 Cls_050 = new Cls_214(this, "CancelHandSwing").id_0305(false);
    private final Cls_214 id_8713 = new Cls_214(this, "CancelPlayerAction").id_0305(false);
    private final Cls_214 id_8714 = new Cls_214(this, "NoSprint").id_0305(false);
    private final Cls_214 id_8715 = new Cls_214(this, "PingSpoof").id_0305(false);
    private final Cls_366 id_8716 = new Cls_366(this, "Delay", this::id_7253)
        .id_0154(100.0F)
        .id_0155(4000.0F)
        .id_0156(50.0F)
        .id_0157(1000.0F);
    private final Cls_214 id_8717 = new Cls_214(this, "RoyalPixels").id_0305(false);
    private final Cls_214 id_4089 = new Cls_214(this, "NoRotationDisabler").id_0305(false);
    private final Cls_575 id_0736 = new Cls_575(this, "RotMode", this::id_7026);
    private final Cls_743 id_8718 = new Cls_743(this.id_0736, "Zero");
    private final Cls_743 id_8719 = new Cls_743(this.id_0736, "OffsetYaw");
    private final Cls_366 id_0090 = new Cls_366(this, "OffsetAmount", this::id_8720)
        .id_0154(-180.0F)
        .id_0155(180.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_214 id_8721 = new Cls_214(this, "MatrixElytraSpoofs").id_0305(false);
    private final Cls_214 id_8722 = new Cls_214(this, "HAC").id_0305(false);
    private final Cls_214 id_8723 = new Cls_214(this, "AAC5").id_0305(false);
    private final List<id_0672> id_3833 = new ArrayList<>();
    private long id_0786;
    private long id_8709;
    private long id_3165;
    private boolean id_6374;
    private boolean id_8724;
    private final Cls_255<Cls_261> id_1116 = this::id_8725;
    private final Cls_255<Cls_729> id_8726 = this::Cls_070;
    private final Cls_255<Cls_024> id_8727 = this::id_8728;
    private static final int id_8729 = 1193948338;
    private static final int id_8730 = 430810823;

    @Override
    public void nt() {
        if (!id_8596()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_3833.clear();
        this.id_0786 = 0L;
        this.id_8709 = 0L;
        this.id_3165 = 0L;
        if (mc.field_1724 != null) {
            this.id_6374 = id_8732(mc.field_1724).field_7478;
            this.id_8724 = mc.field_1724.method_31549().field_7479;
        }
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        id_8733(this);
        if (mc.field_1724 != null) {
            id_8734(mc.field_1724).field_7478 = this.id_6374;
            Cls_703(mc.field_1724).field_7479 = this.id_8724;
        }
    }

    private static void id_8733(DisablerModule var0) {
        var0.id_3289();
    }

    private boolean id_8720() {
        int var5 = this.id_4089.id_0179() && this.id_8719.id_0328() ? 0 : 1;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 12397;
        }

        return var5 != 0;
    }

    private boolean id_7026() {
        return !this.id_4089.id_0179();
    }

    private class_2596 id_8735(class_2828 var1) {
        float var2 = this.id_8719.id_0328() ? var1.method_12271(mc.field_1724.method_36454()) + this.id_0090.id_0175() : 0.0F;
        float var3 = this.id_8719.id_0328() ? var1.method_12270(mc.field_1724.method_36455()) : 0.0F;
        return (class_2596)(var1.method_36171()
            ? new class_2830(
                var1.method_12269(mc.field_1724.method_23317()),
                var1.method_12268(mc.field_1724.method_23318()),
                var1.method_12274(mc.field_1724.method_23321()),
                var2,
                var3,
                var1.method_12273(),
                mc.field_1724.field_5976
            )
            : new class_2831(var2, var3, var1.method_12273(), mc.field_1724.field_5976));
    }

    private static class_1656 Cls_703(class_746 var0) {
        return var0.method_31549();
    }

    private void id_8736() {
        if (!id_5623()) {
            Cls_834.id_0022();
            throw null;
        }

        if (!id_0467(this.id_8715)) {
            id_8737(this);
        } else {
            long var1 = id_7589();
            Iterator var3 = this.id_3833.iterator();

            while (var3.hasNext()) {
                id_0672 var4 = (id_0672)var3.next();
                if (var1 >= var4.id_8738) {
                    if (id_3747(mc) != null) {
                        id_8739(id_8740(mc), new class_6374(var4.id_8741));
                    }

                    var3.remove();
                }
            }
        }
    }

    private boolean id_7253() {
        return !this.id_8715.id_0179();
    }

    private void id_8728(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.Cls_695.id_0179() && mc.field_1724.method_24828()) {
                double var2 = Math.floor(mc.field_1724.method_23317()) + 0.5;
                double var4 = Math.floor(mc.field_1724.method_23321()) + 0.5;
                mc.field_1724.method_5814(var2, mc.field_1724.method_23318(), var4);
            }

            if (this.id_8717.id_0179()) {
                mc.field_1724.method_31549().field_7478 = true;
            }

            if (this.id_8721.id_0179()
                && mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                && !mc.field_1724.method_24828()
                && System.currentTimeMillis() - this.id_0786 >= (250L)) {
                if (mc.method_1562() != null) {
                    mc.method_1562().method_52787(new class_2848(mc.field_1724, class_2849.field_12982));
                }

                this.id_0786 = System.currentTimeMillis();
            }

            if (this.id_8722.id_0179() && System.currentTimeMillis() - this.id_8709 >= (200L)) {
                if (mc.method_1562() != null) {
                    mc.method_1562()
                        .method_52787(
                            new class_2829(
                                mc.field_1724.method_23317(),
                                mc.field_1724.method_23318() - 0.05,
                                mc.field_1724.method_23321(),
                                false,
                                mc.field_1724.field_5976
                            )
                        );
                }

                this.id_8709 = System.currentTimeMillis();
            }

            if (this.id_8723.id_0179() && System.currentTimeMillis() - this.id_3165 >= (450L)) {
                if (mc.method_1562() != null) {
                    mc.method_1562()
                        .method_52787(
                            new class_2829(
                                mc.field_1724.method_23317(),
                                mc.field_1724.method_23318() + 0.03,
                                mc.field_1724.method_23321(),
                                false,
                                mc.field_1724.field_5976
                            )
                        );
                    mc.method_1562()
                        .method_52787(
                            new class_2829(
                                mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321(), false, mc.field_1724.field_5976
                            )
                        );
                }

                this.id_3165 = System.currentTimeMillis();
            }

            this.id_8736();
        } else {
            this.id_3833.clear();
        }
    }

    private void id_8725(Cls_261 var1) {
        if (!var1.id_4319() && mc.field_1724 != null) {
            if (this.id_8715.id_0179() && var1.id_1704() instanceof class_6373 var3) {
                BacktrackModule var4 = BacktrackModule.id_4392();
                if (var4.id_0007() && (var4.id_4372() || var4.id_4332())) {
                    return;
                }

                this.id_3833.add(new id_0672(var3.method_36950(), System.currentTimeMillis() + (long)this.id_8716.id_0175()));
                var1.id_4322();
            }
        }
    }

    private void Cls_070(Cls_729 var1) {
        if (mc.field_1724 != null) {
            class_2596 var2 = var1.id_2280();
            if (this.Cls_050.id_0179() && var2 instanceof class_2879) {
                var1.id_4322();
            } else if (this.id_8713.id_0179() && var2 instanceof class_2846) {
                var1.id_4322();
            } else if (this.id_8714.id_0179() && var2 instanceof class_2848 var3 && var3.method_12365() == class_2849.field_12981) {
                var1.id_4322();
            } else {
                if (this.id_4089.id_0179() && var2 instanceof class_2828 var6 && var6.method_36172()) {
                    var1.id_4322();
                    if (mc.method_1562() != null) {
                        mc.method_1562().method_52787(this.id_8735(var6));
                    }
                }
            }
        }
    }

    private static boolean id_0467(Cls_214 var0) {
        return var0.id_0179();
    }

    private static long id_7589() {
        return System.currentTimeMillis();
    }

    private static class_634 id_3747(class_310 var0) {
        return var0.method_1562();
    }

    private static class_1656 id_8734(class_746 var0) {
        return var0.method_31549();
    }

    private static String[] ju0jg2er(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_3289() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        for (id_0672 var2 : this.id_3833) {
            if (mc.method_1562() != null) {
                id_3612(mc).method_52787(new class_6374(var2.id_8741));
            }
        }

        this.id_3833.clear();
    }

    private static class_634 id_3612(class_310 var0) {
        return var0.method_1562();
    }

    private static String id_8743(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1479123347) + id_8729 ^ Integer.reverse(var2 + var5 * -2037864099), 16) - id_8730);
        }

        return new String(var4);
    }

    private static class_634 id_8740(class_310 var0) {
        return var0.method_1562();
    }

    private static void id_8737(DisablerModule var0) {
        var0.id_3289();
    }

    private static String[] id_8742(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_1656 id_8732(class_746 var0) {
        return var0.method_31549();
    }

    private static boolean id_5623() {
        return Cls_834.id_0021();
    }

    private static boolean id_8596() {
        return Cls_834.id_0021();
    }

    private static void id_8739(class_634 var0, class_2596 var1) {
        var0.method_52787(var1);
    }
}
