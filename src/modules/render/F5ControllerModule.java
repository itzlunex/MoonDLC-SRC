package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;
import net.minecraft.class_746;

@ModuleInfo(name = "F5 Controller", category = ModuleCategory.Cls_213, desc = "Smooth third-person camera")
public class F5ControllerModule extends ModuleBase {
    private static F5ControllerModule id_1413;
    private final Cls_575 id_1414 = new Cls_575(this, "Animation Type");
    private final Cls_743 id_1415 = new Cls_743(this.id_1414, "Smooth").id_1416();
    private final Cls_743 id_1417 = new Cls_743(this.id_1414, "Bounce");
    private final Cls_743 id_1418 = new Cls_743(this.id_1414, "Elastic");
    private final Cls_743 id_1419 = new Cls_743(this.id_1414, "EaseOut");
    private final Cls_743 Cls_289 = new Cls_743(this.id_1414, "EaseInOut");
    private final Cls_366 id_1420 = new Cls_366(this, "Distance Speed")
        .id_0154(0.01F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.1F);
    private final Cls_366 id_0289 = new Cls_366(this, "Rotation Smoothness")
        .id_0154(0.01F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.15F);
    private final Cls_366 id_1421 = new Cls_366(this, "Camera Distance")
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(6.0F);
    private final Cls_214 id_1422 = new Cls_214(this, "Smooth Rotation").id_0305(true);
    private final Cls_214 id_1423 = new Cls_214(this, "Smooth Distance").id_0305(true);
    private final Cls_214 id_1424 = new Cls_214(this, "Crouch Animation").id_0305(true);
    private final Cls_366 id_1425 = new Cls_366(this, "Crouch Height", this::id_1426)
        .id_0154(0.1F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(0.5F);
    private final Cls_214 id_1427 = new Cls_214(this, "Jump Animation").id_0305(true);
    private final Cls_366 id_1428 = new Cls_366(this, "Jump Strength", this::Cls_308)
        .id_0154(0.5F)
        .id_0155(5.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_366 id_1429 = new Cls_366(this, "Animation Speed")
        .id_0154(0.01F)
        .id_0155(0.3F)
        .id_0156(0.01F)
        .id_0157(0.1F);
    private float id_1430;
    private float id_1431;
    private float Cls_626;
    private float id_1432;
    private float id_1433;
    private float id_1434;
    private float id_1435;
    private float id_1436;
    private boolean Cls_549;
    private boolean FireFlyModule = true;
    private final Cls_255<Cls_024> id_1437 = this::id_1438;
    private static final int id_1439 = -332590225;
    private static final int id_1440 = 659829590;

    public F5ControllerModule() {
        id_1413 = this;
    }

    @Override
    public void nt() {
        this.FireFlyModule = true;
        this.Cls_549 = false;
        if (mc.field_1724 != null) {
            if (mc.field_1690 != null) {
                if (!mc.field_1690.method_31044().method_31034()) {
                    this.id_1443();
                    this.Cls_549 = true;
                }
            }
        }
    }

    @Override
    public void nc() {
        if (!ItemPhysicModule()) {
            id_1444();
        }

        this.FireFlyModule = true;
        this.id_1435 = 0.0F;
        this.id_1436 = 0.0F;
    }

    private static Cls_743 id_1445(Cls_575 var0) {
        return var0.id_0343();
    }

    public float id_1419(float var1) {
        if (mc.field_1724 == null) {
            return 0.0F;
        } else {
            return id_1447(this.id_1422)
                ? class_3532.method_15363(this.id_1434 + (this.id_1433 - this.id_1434) * var1, -90.0F, 90.0F)
                : mc.field_1724.method_5695(var1);
        }
    }

    public static F5ControllerModule id_1448() {
        return id_1413;
    }

    private boolean Cls_308() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_1427.id_0179();
        }
    }

    public float id_1451(float var1) {
        return this.id_1423.id_0179() ? this.id_1431 + (this.id_1430 - this.id_1431) * var1 : this.id_1421.id_0175();
    }

    public boolean id_0406(boolean var1) {
        if (!Cls_834.id_0021()) {
            id_1452();
        }

        return this.id_0007() && var1 && mc.field_1724 != null && mc.field_1687 != null;
    }

    public float id_1024(float var1) {
        if (mc.field_1724 == null) {
            return 0.0F;
        } else {
            return Cls_298(this.id_1422) ? this.id_1432 + (this.Cls_626 - this.id_1432) * var1 : mc.field_1724.method_5705(var1);
        }
    }

    public float id_1453(float var1) {
        if (!Cls_834.id_0025()) {
            return this.id_1436 + (this.id_1435 - this.id_1436) * var1;
        }

        throw null;
    }

    private void id_1454() {
        if (mc.field_1724 != null) {
            if (this.FireFlyModule) {
                this.id_1443();
            } else {
                this.id_1432 = this.Cls_626;
                this.id_1434 = this.id_1433;
                this.id_1431 = this.id_1430;
                this.id_1436 = this.id_1435;
                float var1 = this.id_1455(this.id_0289.id_0175());
                if (this.id_1422.id_0179()) {
                    this.Cls_626 = this.Cls_626 + class_3532.method_15393(mc.field_1724.method_36454() - this.Cls_626) * var1;
                    this.id_1433 = class_3532.method_15363(this.id_1433 + (mc.field_1724.method_36455() - this.id_1433) * var1, -90.0F, 90.0F);
                } else {
                    this.Cls_626 = mc.field_1724.method_36454();
                    this.id_1433 = mc.field_1724.method_36455();
                }

                this.id_1430 = this.id_1423.id_0179() ? this.id_1430 + (this.id_1421.id_0175() - this.id_1430) * this.id_1455(this.id_1420.id_0175()) : this.id_1421.id_0175();
                float var2 = 0.0F;
                if (this.id_1424.id_0179() && mc.field_1724.method_5715()) {
                    var2 = -this.id_1425.id_0175();
                }

                if (this.id_1427.id_0179() && !mc.field_1724.method_24828()) {
                    var2 += (float)(-mc.field_1724.method_18798().field_1351 * this.id_1428.id_0175());
                }

                this.id_1435 = this.id_1435 + (var2 - this.id_1435) * this.id_1429.id_0175();
            }
        }
    }

    private void id_1443() {
        if (id_1457()) {
            throw null;
        }

        if (mc.field_1724 != null) {
            this.Cls_626 = this.id_1432 = mc.field_1724.method_36454();
            this.id_1433 = this.id_1434 = id_1456(mc.field_1724);
            this.id_1430 = this.id_1431 = Cls_208(this.id_1421);
            this.id_1435 = 0.0F;
            this.id_1436 = 0.0F;
            this.FireFlyModule = false;
            return;
        }
    }

    private static float Cls_208(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Cls_743 Cls_474(Cls_575 var0) {
        return var0.id_0343();
    }

    private static void id_1444() {
        Cls_834.id_0022();
    }

    private static double id_1459(double var0, double var2) {
        return Math.pow(var0, var2);
    }

    private static void id_1452() {
        Cls_834.id_0022();
    }

    private static String[] id_1450(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_1461(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1392777579) + var5 ^ id_1439, 25) ^ var2 + id_1440);
        }

        return new String(var4);
    }

    private static boolean id_1447(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_1457() {
        return Cls_834.id_0025();
    }

    private static boolean ItemPhysicModule() {
        return Cls_834.id_0021();
    }

    private static boolean Cls_298(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_1462() {
        return Cls_834.id_0021();
    }

    private static float id_1456(class_746 var0) {
        return var0.method_36455();
    }

    private float id_1455(float var1) {
        float var2 = 0.0F;

        if (!id_1462()) {
            Cls_834.id_0022();
            throw null;
        }

        if (id_1445(this.id_1414) == this.id_1417) {
            var2 = Math.min(var1 * 1.5F, 1.0F);
        } else if (this.id_1414.id_0343() != this.id_1418) {
            if (this.id_1414.id_0343() != this.id_1419) {
                if (Cls_474(this.id_1414) != this.Cls_289) {
                    var2 = var1;
                } else if (var1 < 0.5F) {
                    var2 = 2.0F * var1 * var1;
                } else {
                    var2 = 1.0F
                        - (float)Math.pow(-2.0F * var1 + 2.0F, 2.0)
                            / 2.0F;
                }
            } else {
                var2 = (float)(1.0 - id_1459(1.0F - var1, 2.0));
            }
        } else {
            var2 = var1
                * (
                    1.0F
                        + (float)Math.sin(var1 * 3.141592653589793)
                            * 0.1F
                );
        }

        return var2;
    }

    private boolean id_1426() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_1424.id_0179();
        }
    }

    private static String[] f9a8p93ijxupa(String var0) {
        return var0.split("\u0007\u0016", -1);
    }

    private void id_1438(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1690 != null) {
            boolean var2 = !mc.field_1690.method_31044().method_31034();
            if (var2 && !this.Cls_549) {
                this.id_1443();
            }

            if (!var2 && this.Cls_549) {
                this.FireFlyModule = true;
            }

            this.Cls_549 = var2;
            if (var2) {
                this.id_1454();
            }
        }
    }
}
