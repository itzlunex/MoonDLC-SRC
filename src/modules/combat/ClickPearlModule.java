package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.ClientPlayerInteractionManagerAccessor;

@ModuleInfo(name = "Click Pearl", category = ModuleCategory.id_2772, desc = "Throws an ender pearl instantly from a bind")
public class ClickPearlModule extends ModuleBase {
    private final Cls_095 id_10663 = new Cls_095(this, "Throw Key");
    private final Cls_214 id_11192 = new Cls_214(this, "Legit").id_0305(false);
    private Cls_809 id_5926 = Cls_809.id_11193;
    private boolean Cls_406;
    private boolean id_6121;
    private int id_5856 = -1;
    private int id_6446 = -1;
    private int id_1069 = -1;
    private final Cls_255<Cls_024> id_10223 = this::id_9696;
    private final Cls_255<Cls_055> id_11194 = this::id_0656;
    private static final int id_4360 = -1395775532;
    private static final int id_9935 = 1777760156;

    @Override
    public void nt() {
        this.Cls_406 = false;
        this.id_5396();
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            id_11197();
        }

        this.id_11196();
        this.Cls_406 = false;
    }

    private void id_9696(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
            boolean var2 = this.id_10663.id_1934() != -1 && Cls_119.id_0080(this.id_10663.id_1934());
            if (var2 && !this.Cls_406 && this.id_5926 == Cls_809.id_11193 && mc.field_1755 == null) {
                this.id_10230();
            }

            this.Cls_406 = var2;
        } else {
            this.id_11196();
        }
    }

    private void id_0656(Cls_055 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_5926 != Cls_809.id_11193) {
            if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
                switch (this.id_5926) {
                    case id_11199:
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        this.id_6121 = true;
                        this.id_5926 = Cls_809.id_9399;
                        break;
                    case id_9399:
                        this.id_9147();
                        if (this.id_11192.id_0179()) {
                            this.id_5926 = Cls_809.id_11200;
                        } else {
                            this.id_11201();
                        }
                        break;
                    case id_11200:
                        this.id_11201();
                        break;
                    case id_0460:
                        this.id_7090();
                        this.id_5926 = this.id_6121 ? Cls_809.id_8053 : Cls_809.id_11193;
                        if (this.id_5926 == Cls_809.id_11193) {
                            this.id_5396();
                        }
                        break;
                    case id_8053:
                        id_3873.id_5955(this.id_1069, this.id_6446);
                        this.id_5396();
                        break;
                    default:
                        this.id_5396();
                }
            } else {
                this.id_11196();
            }
        }
    }

    private void id_10230() {
        int var1 = this.id_0380();
        if (var1 != -1) {
            this.id_5856 = id_8913(mc.field_1724).field_7545;
            if (var1 == (45)) {
                this.id_6446 = 45;
                this.id_5926 = Cls_809.id_11200;
            } else if (var1 < 9) {
                this.id_6446 = var1;
                this.id_5926 = var1 == this.id_5856 ? Cls_809.id_11200 : Cls_809.id_9399;
            } else {
                int var2 = id_11202(this);
                if (var2 == -1) {
                    id_11203(this);
                } else {
                    this.id_1069 = var1;
                    this.id_6446 = var2;
                    this.id_5926 = Cls_809.id_11199;
                }
            }
        }
    }

    private void id_9147() {
        if (this.id_6446 >= 0) {
            if (this.id_6446 <= (8)) {
                if (this.id_6446 != this.id_5856) {
                    if (this.id_11192.id_0179()) {
                        id_0432.id_3491(this.id_6446);
                    } else {
                        id_11204(this.id_6446);
                    }

                    return;
                }
            }
        }
    }

    private void id_11201() {
        class_1268 var1 = this.id_6446 == 45 ? class_1268.field_5810 : class_1268.field_5808;
        if (!this.id_11205(var1)) {
            id_11206(this);
        } else {
            Cls_772 var2 = id_6367().getRotationHandler().Cls_820();
            float var3 = id_11207(var2);
            float var4 = var2.id_0029();
            boolean var5 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                ((ClientPlayerInteractionManagerAccessor)mc.field_1761).invokeSendSequencedPacket(mc.field_1687, varSeq -> ClickPearlModule.id_4103(var1, var3, var4, varSeq));
                mc.field_1724.method_6104(var1);
            } finally {
                Cls_768.id_4385 = var5;
            }

            if (this.id_6446 != (45) && this.id_6446 != this.id_5856) {
                this.id_5926 = Cls_809.id_0460;
            } else if (this.id_6121) {
                this.id_5926 = Cls_809.id_8053;
            } else {
                this.id_5396();
            }
        }
    }

    private boolean id_11205(class_1268 var1) {
        if (var1 == class_1268.field_5810) {
            int var6 = id_3654(mc.field_1724.method_6079(), class_1802.field_8634) ? 1 : 0;
            if (id_6781() == 0) {
                var6 ^= 3492;
            }

            return var6 != 0;
        } else {
            return this.id_6446 >= 0
                && this.id_6446 < (9)
                && mc.field_1724.method_31548().method_5438(this.id_6446).method_31574(class_1802.field_8634);
        }
    }

    private static class_2596 id_4103(class_1268 var0, float var1, float var2, int var3) {
        return new class_2886(var0, var3, var1, var2);
    }

    private int id_0380() {
        int var1 = 0;
        int var2 = 0;

        block1: {
            if (mc.field_1724.method_6079().method_31574(class_1802.field_8634)) {
                var2 = Cls_345(1474560, 17);
            } else {
                var1 = 0;
                while (var1 < (36)) {
                    if (!id_0958(id_11208(mc.field_1724), var1).method_31574(class_1802.field_8634)) {
                        var1++;
                    } else {
                        var2 = var1;
                        break block1;
                    }
                }
                var2 = -1;
            }
        }

        return var2;
    }

    private int id_11209() {
        for (int var1 = 0; var1 < 9; var1++) {
            if (id_0615(id_8448(mc.field_1724), var1).method_7960()) {
                return var1;
            }
        }

        for (int var5 = 0; var5 < 9; var5++) {
            if (var5 != this.id_5856) {
                return var5;
            }
        }

        return this.id_5856;
    }

    private void id_7090() {
        if (this.id_5856 >= 0 && this.id_5856 <= 8 && mc.field_1724 != null) {
            if (this.id_11192.id_0179()) {
                id_7496(this.id_5856);
            } else {
                id_7766(this.id_5856);
            }
        }
    }

    private void id_11196() {
        if (this.id_5926 == Cls_809.id_11193) {
            this.id_5396();
            return;
        }

        if (mc.field_1724 != null) {
            if (mc.field_1761 != null) {
                this.id_7090();
                if (this.id_6121) {
                    if (this.id_1069 >= (9)) {
                        if (this.id_1069 < (36)) {
                            if (this.id_6446 >= 0) {
                                if (!(this.id_6446 >= 9)) {
                                    id_3873.id_5955(this.id_1069, this.id_6446);
                                }
                            }
                        }
                    }
                }
            }
        }

        id_9216(this);
    }

    private static void id_7496(int var0) {
    }

    private static void id_9216(ClickPearlModule var0) {
        var0.id_5396();
    }

    private static void id_7766(int var0) {
    }

    private static void id_11203(ClickPearlModule var0) {
        var0.id_5396();
    }

    private static int id_6781() {
        return Cls_834.id_0661();
    }

    private static class_1799 id_0615(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static String[] id_11198(String var0) {
        return var0.split("\u0004\u0010", -1);
    }

    private static Moondlc id_6367() {
        return Moondlc.getInstance();
    }

    private static boolean id_3654(class_1799 var0, class_1792 var1) {
        return var0.method_31574(var1);
    }

    private static String id_11210(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 586091558) + var2 ^ var5 * -664031525) ^ id_4360) + id_9935);
        }

        return new String(var4);
    }

    private static class_1661 id_8913(class_746 var0) {
        return var0.method_31548();
    }

    private static void id_11197() {
        Cls_834.id_0022();
    }

    private static void id_11206(ClickPearlModule var0) {
        var0.id_11196();
    }

    private static int Cls_345(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static class_1799 id_0958(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private void id_5396() {
        this.id_5926 = Cls_809.id_11193;
        this.id_6121 = false;
        this.id_5856 = -1;
        this.id_6446 = -1;
        this.id_1069 = -1;
    }

    private static int id_11202(ClickPearlModule var0) {
        return var0.id_11209();
    }

    private static void id_11204(int var0) {
    }

    private static float id_11207(Cls_772 var0) {
        return var0.id_0036();
    }

    private static class_1661 id_11208(class_746 var0) {
        return var0.method_31548();
    }

    private static String[] f5r880rwo1k(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private static class_1661 id_8448(class_746 var0) {
        return var0.method_31548();
    }
}
