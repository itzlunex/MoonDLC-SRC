package us.m0vy.moondlc.m0vyguard;

import java.util.NoSuchElementException;
import net.minecraft.class_1041;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1819;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2846;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2846.class_2847;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Aura", category = ModuleCategory.id_2772, desc = "Automatically attacks nearby entities")
public class AuraModule extends ModuleBase {
    private static AuraModule id_7626;
    private long moondlc$lastDebugLog;

    public AuraModule() {
        id_7626 = this;
    }
    public final Cls_575 id_6227 = new Cls_016(this, this, "Rotation");
    public final Cls_743 id_7627 = new Cls_743(this.id_6227, "HolyWorld").id_1416();
    public final Cls_743 id_7628 = new Cls_743(this.id_6227, "Sloth");
    public final Cls_743 id_5714 = new Cls_743(this.id_6227, "FunTime");
    public final Cls_743 id_7629 = new Cls_743(this.id_6227, "Polar");
    public final Cls_743 id_7630 = new Cls_743(this.id_6227, "Matrix");
    public final Cls_743 id_4231 = new Cls_743(this.id_6227, "Neuro");
    public final Cls_743 id_7631 = new Cls_743(this.id_6227, "Legit");
    public final Cls_743 id_7632 = new Cls_743(this.id_6227, "Smooth");
    public final Cls_575 id_4064 = new Cls_017(this, this, "Aura Mode");
    public final Cls_743 id_7633 = new Cls_743(this.id_4064, "Blatant").id_1416();
    public final Cls_743 id_7634 = new Cls_743(this.id_4064, "Normal");
    public final Cls_575 id_7635 = new Cls_575(this, "Combat Version");
    public final Cls_743 id_7636 = new Cls_743(this.id_7635, "1.9+").id_1416();
    public final Cls_743 Cls_614 = new Cls_743(this.id_7635, "1.8");
    public final Cls_366 id_7637 = new Cls_366(this, "Attack Range")
        .id_0154(2.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(3.0F);
    public final Cls_366 id_7638 = new Cls_366(this, "Aim Range")
        .id_0154(0.0F)
        .id_0155(9.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    public final Cls_366 id_7639 = new Cls_366(this, "FOV")
        .id_0154(30.0F)
        .id_0155(360.0F)
        .id_0156(5.0F)
        .id_0157(360.0F);
    public final Cls_019 id_7640 = new Cls_019(this, "Targets");
    public final Cls_658 id_4884 = new Cls_658(this.id_7640, "Players").id_0577();
    public final Cls_658 id_6408 = new Cls_658(this.id_7640, "Mobs");
    public final Cls_658 id_3101 = new Cls_658(this.id_7640, "Animals");
    public final Cls_658 Cls_351 = new Cls_658(this.id_7640, "Invisibles").id_0577();
    public final Cls_658 id_7641 = new Cls_658(this.id_7640, "Naked Players").id_0577();
    public final Cls_575 id_7642 = new Cls_575(this, "Criticals");
    public final Cls_743 id_7643 = new Cls_743(this.id_7642, "Adaptive").id_1416();
    public final Cls_743 id_7644 = new Cls_743(this.id_7642, "Always");
    public final Cls_743 id_7645 = new Cls_743(this.id_7642, "None");
    public final Cls_575 id_7646 = new Cls_575(this, "Aim Point");
    public final Cls_743 id_7318 = new Cls_743(this.id_7646, "Nearest").id_1416();
    public final Cls_743 id_7647 = new Cls_743(this.id_7646, "Center");
    public final Cls_743 id_7648 = new Cls_743(this.id_7646, "Multipoint");
    public final Cls_743 id_7649 = new Cls_743(this.id_7646, "Head");
    public final Cls_743 id_5172 = new Cls_743(this.id_7646, "Body");
    public final Cls_214 id_3082 = new Cls_214(this, "Predict").id_0305(true);
    public final Cls_366 id_3592 = new Cls_366(this, "Predict Value", this::id_7650)
        .id_0154(0.0F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    public final Cls_366 id_7651 = new Cls_366(this, "Reach Buffer")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.2F);
    public final Cls_214 id_7652 = new Cls_214(this, "Rotation ETA").id_0305(true);
    public final Cls_214 id_7653 = new Cls_214(this, "Entity Raycast").id_0305(true);
    public final Cls_214 id_3360 = new Cls_214(this, "Dynamic Safe Reach").id_0305(true);
    public final Cls_214 id_7654 = new Cls_214(this, "Predict Criticals", this::id_7655).id_0305(true);
    public final Cls_214 id_7656 = new Cls_214(this, "Randomize Timing", this::id_7657).id_0305(true);
    public final Cls_575 id_0495 = new Cls_575(this, "Sprint Mode");
    public final Cls_743 id_0498 = new Cls_743(this.id_0495, "Legit").id_1416();
    public final Cls_743 id_0496 = new Cls_743(this.id_0495, "Keep Sprint");
    public final Cls_743 id_7658 = new Cls_743(this.id_0495, "None");
    public final Cls_019 id_7659 = new Cls_019(this, "Utils");
    public final Cls_658 id_7660 = new Cls_658(this.id_7659, "Through Walls");
    public final Cls_658 id_7661 = new Cls_658(this.id_7659, "Wall Bypass");
    public final Cls_658 Cls_123 = new Cls_658(this.id_7659, "Shield Breaker").id_0577();
    public final Cls_658 id_7662 = new Cls_658(this.id_7659, "Shield Unpress");
    public final Cls_658 id_7663 = new Cls_658(this.id_7659, "Raycast").id_0577();
    public final Cls_658 id_7664 = new Cls_658(this.id_7659, "TPS Sync").id_0577();
    public final Cls_019 id_7665 = new Cls_019(this, "SpeedModule Attack When");
    public final Cls_658 id_7666 = new Cls_658(this.id_7665, "Eating").id_0577();
    public final Cls_658 id_7667 = new Cls_658(this.id_7665, "Breaking");
    public final Cls_658 id_7668 = new Cls_658(this.id_7665, "Placing");
    public final Cls_658 id_7669 = new Cls_658(this.id_7665, "In Inventory");
    public final Cls_658 id_5352 = new Cls_658(this.id_7665, "In Lava");
    public final Cls_658 id_7670 = new Cls_658(this.id_7665, "In Web");
    public final Cls_658 Cls_579 = new Cls_658(this.id_7665, "In Water");
    public final Cls_575 id_0501 = new Cls_575(this, "Move Fix");
    public final Cls_743 id_4862 = new Cls_743(this.id_0501, "Silent").id_1416();
    public final Cls_743 Cls_780 = new Cls_743(this.id_0501, "Targeted");
    public final Cls_743 id_4864 = new Cls_743(this.id_0501, "Free");
    public final Cls_743 id_0502 = new Cls_743(this.id_0501, "None");
    public final Cls_366 id_7671 = new Cls_366(this, "Min CPS", this::id_7672)
        .id_0154(4.0F)
        .id_0155(16.0F)
        .id_0156(0.5F)
        .id_0157(8.0F);
    public final Cls_366 id_7673 = new Cls_366(this, "Max CPS", this::id_7674)
        .id_0154(4.0F)
        .id_0155(16.0F)
        .id_0156(0.5F)
        .id_0157(11.0F);
    public final Cls_214 id_7675 = new Cls_214(this, "Auto Jump").id_0305(false);
    public final Cls_214 id_1445 = new Cls_214(this, "Smart Aim (Visibility)").id_0305(true);
    public final Cls_214 id_7676 = new Cls_214(this, "Focus Target").id_0305(true);
    public final Cls_575 id_2840 = new Cls_575(this, "Sort Mode");
    public final Cls_743 id_5559 = new Cls_743(this.id_2840, "Distance").id_1416();
    public final Cls_743 id_7677 = new Cls_743(this.id_2840, "Health");
    public final Cls_743 id_7678 = new Cls_743(this.id_2840, "FOV");
    public final Cls_743 id_7679 = new Cls_743(this.id_2840, "Armor");
    public final Cls_214 id_7680 = new Cls_214(this, "Deliberate Miss").id_0305(false);
    public final Cls_366 id_7681 = new Cls_366(this, "Miss Threshold", this::id_3051)
        .id_0154(10.0F)
        .id_0155(80.0F)
        .id_0156(1.0F)
        .id_0157(40.0F);
    private final Cls_621 id_4830 = new Cls_621();
    public final Cls_216 id_0492 = new Cls_216();
    private final Cls_004 id_7682 = new Cls_004();
    private final Cls_288 id_7683 = new Cls_200();
    private final Cls_288 id_5494 = new Cls_068();
    private final Cls_288 id_7684 = new Cls_344();
    private final Cls_288 id_6161 = new Cls_105();
    private final Cls_288 id_6477 = new Cls_400();
    private final Cls_288 id_7685 = new Cls_718();
    private final Cls_010 id_0027 = new Cls_010();
    private final Cls_398 id_2323 = new Cls_398();
    public class_1309 id_0491;
    private class_1309 id_4407;
    private Cls_288 id_7296;
    public static boolean id_4446;
    private final Cls_336 Cls_338 = new Cls_336();
    private float id_7686 = 0.0F;
    private float id_7687 = 0.0F;
    private long id_7688 = 0L;
    private int Cls_211 = -775558891 - 1371924757;
    private double id_6103 = 1.0;
    private boolean id_1510;
    private int Cls_423;
    private boolean id_7689;
    private static final float id_7690 = 1.25F;
    private static final float id_6826 = 0.35F;
    private static final double id_7691 = 0.25;
    private final Cls_255<Cls_024> id_7692 = this::id_7693;
    private final Cls_255<Cls_517> id_5412 = new Cls_018(this);



    @Override
    public void nt() {
        if (!Cls_834.id_0021()) {
            id_7697();
        }
        this.id_0492.id_4502();
        this.id_4830.id_7698();
        this.id_7682.id_0020();
        id_7167.id_0602();
        this.id_0491 = null;
        this.id_4407 = null;
        this.id_7296 = null;
        id_4446 = false;
        this.id_7686 = 0.0F;
        this.id_7687 = 0.0F;
        this.id_7688 = 0L;
        this.Cls_211 = Integer.MIN_VALUE;
        this.id_6103 = 1.0;
        this.id_7526();
    }

    @Override
    public void nc() {
        if (!Cls_489()) {
            Cls_834.id_0022();
            throw null;
        }
        this.id_0492.id_4445(mc.field_1724);
        this.id_0492.id_4501();
        id_7492(this.id_4830);
        this.id_7682.id_0020();
        id_7167.id_0602();
        if (this.id_7296 != null) {
            this.id_7296.id_0401();
            this.id_7296 = null;
        }
        this.id_0491 = null;
        this.id_4407 = null;
        id_4446 = false;
        this.id_7686 = 0.0F;
        this.id_7687 = 0.0F;
        this.id_7688 = 0L;
        this.Cls_211 = Integer.MIN_VALUE;
        this.id_6103 = 1.0;
        EchoHandModule(this);
        Moondlc.getInstance().getTargetManager().id_7699();
        HitParticlesModule().getRotationHandler().id_7700();
    }




    private static boolean id_2774(class_304 var0) {
        int var1 = 335450700;
        var1 = Integer.rotateLeft(var1 * -682984941, 12) ^ 1992998860;
        int var2 = var1 ^ 552113873;
        if ((var2 ^ var1) != 552113873) {
            int var10000 = (857080989 ^ var1) - -914983122;
        }

        return var0.method_1434();
    }

    private boolean id_7701() {
        int var1 = Cls_537.id_7702(-1402304066);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ 3294544;
        if ((var2 ^ var1) != 3294544) {
            int var10000 = Integer.rotateRight(-1403466514 ^ var1, 8) - -484544499;
        }

        return this.id_7635.id_0172(this.Cls_614);
    }

    public boolean id_4806() {
        int var1 = Cls_537.id_7702(-860594897);
        int var2 = var1 ^ 1732856036;
        if ((var2 ^ var1) != 1732856036) {
            int var10000 = Integer.rotateRight(-1409477173 ^ var1, 8) + -670874928;
        }

        return this.id_0007() && this.id_7662.id_0525() && mc.field_1724 != null ? this.id_1510 || this.Cls_423 > 0 : false;
    }


    private static boolean id_7704(Cls_658 var0) {
        int var1 = Cls_537.id_7702(-1888681291);
        int var2 = var1 ^ -127612047;
        if ((var2 ^ var1) != -127612047) {
            int var10000 = Integer.rotateLeft(1997130180 ^ var1, 17) - 1854737911;
        }

        return var0.id_0525();
    }

    private boolean id_6348() {
        int var1 = 1613520202;
        var1 = Integer.rotateLeft(var1 * -442134485, 6) ^ 114799917;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -448777097;
        if ((var2 ^ var1) != -448777097) {
            int var10000 = (-2056492739 ^ var1) - -1088559294;
        }

        return id_7704(this.id_7666);
    }

    private boolean Cls_599() {
        int var1 = 1642372721;
        var1 = Integer.rotateLeft(var1 * -501178919, 14) ^ 1797721317;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1051130361;
        if ((var2 ^ var1) != -1051130361) {
            int var10000 = (-1598187402 ^ var1) + 1636724644;
        }

        return this.id_7664.id_0525();
    }

    private boolean id_3547() {
        int var1 = Cls_537.id_7702(10131038);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 213874629;
        if ((var2 ^ var1) != 213874629) {
            int var10000 = (Integer.rotateRight(203809179 ^ var1, 4) + 2096361728) * 203809179;
        }

        if (mc.field_1724 == null || mc.field_1687 == null) {
            return true;
        } else if (AutoTrapModule.id_4670() || AutoWebModule.id_4451()) {
            return true;
        } else if (id_7705(this.id_7666) && id_2373.id_4448()) {
            return true;
        } else if (this.id_7667.id_0525() && this.id_7706()) {
            return true;
        } else if (this.id_7668.id_0525() && this.Cls_164()) {
            return true;
        } else if (id_7707(this.id_7669) && mc.field_1755 != null) {
            return true;
        } else if (this.id_5352.id_0525() && mc.field_1724.method_5771()) {
            return true;
        } else {
            return this.id_7670.id_0525() && id_2373.id_4439() ? true : this.Cls_579.id_0525() && (mc.field_1724.method_5799() || mc.field_1724.method_5869());
        }
    }

    private boolean Cls_114() {
        int var1 = Cls_537.id_7702(902479403);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1527281180;
        if ((var2 ^ var1) != 1527281180) {
            int var10000 = (Integer.rotateRight(1858258999 ^ var1, 16) - 1844698596) * 1858258999;
        }

        return this.id_7660.id_0525();
    }

    private boolean id_7708() {
        int var1 = Cls_537.id_7702(-1717117383);
        int var2 = var1 ^ -109935568;
        if ((var2 ^ var1) != -109935568) {
            int var10000 = Integer.rotateLeft(1624529417 ^ var1, 15) + -1105951150;
            var10000 = (int)(-6744434887096997041L ^ var1 ^ 1520109022697023772L);
        }

        return id_7709(this.id_7661);
    }

    private boolean id_7424() {
        return this.id_7663.id_0525();
    }

    private boolean id_7710() {
        int var1 = -504309573;
        var1 = Integer.rotateLeft(var1 * 112418947, 20) ^ 1269370700;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 153347364;
        if ((var2 ^ var1) != 153347364) {
            int var10000 = (-388809313 ^ var1) - 1932080454;
        }

        return this.Cls_123.id_0525();
    }

    private boolean Cls_164() {
        int var1 = 2139041789;
        var1 = Integer.rotateLeft(var1 * 1492994897, 21) ^ -1853873869;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 2114895965;
        if ((var2 ^ var1) != 2114895965) {
            int var10000 = (24244128 ^ var1) + -1430647640;
        }

        return mc.field_1690 != null && mc.field_1690.field_1904.method_1434()
            ? mc.field_1724.method_6047().method_7909() instanceof class_1747 || mc.field_1724.method_6079().method_7909() instanceof class_1747
            : false;
    }

    private boolean id_7706() {
        int var1 = Cls_537.id_7702(1807277462);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 574727827;
        if ((var2 ^ var1) != 574727827) {
            int var10000 = Integer.rotateLeft(1241086725 ^ var1, 12) - -107772714;
            var10000 = (int)(-8409393442021119153L ^ var1 ^ 6269154829759200070L);
        }

        if (!id_3658()) {
            Cls_834.id_0022();
        }

        return mc.field_1761 != null && mc.field_1761.method_2923()
            ? true
            : mc.field_1690 != null && mc.field_1690.field_1886.method_1434() && mc.field_1765 != null && mc.field_1765.method_17783() == class_240.field_1332;
    }

    private Cls_288 id_7711() {
        if (this.id_6227.id_0172(this.id_7627)) {
            return this.id_7683;
        } else if (this.id_6227.id_0172(this.id_7628)) {
            return this.id_5494;
        } else if (this.id_6227.id_0172(this.id_5714)) {
            return this.id_7684;
        } else if (this.id_6227.id_0172(this.id_7629)) {
            return this.id_6161;
        } else if (this.id_6227.id_0172(this.id_7630)) {
            return this.id_6477;
        } else if (this.id_6227.id_0172(this.id_4231)) {
            return this.id_7685;
        } else if (this.id_6227.id_0172(this.id_7631)) {
            return this.id_0027;
        } else if (this.id_6227.id_0172(this.id_7632)) {
            return this.id_2323;
        } else {
            return this.id_7683;
        }
    }

    private Cls_173 id_7712(class_1309 var1, boolean var2) {
        int var30 = 1870414262;
        var30 = Integer.rotateLeft(var30 * 1924203399, 17) ^ 990722934;
        var30 = System.identityHashCode(this) ^ var30;
        var30 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var30;
        int var31 = var30 ^ 1393850968;
        if ((var31 ^ var30) != 1393850968) {
            int var10000 = (1013464046 ^ var30) + -1182529929;
        }

        double var3 = this.id_7637.id_1840() + this.id_7638.id_1840();
        boolean var5 = this.id_7296 == this.id_7685 || this.id_7296 == this.id_0027 || this.id_7296 == this.id_2323;
        boolean var6 = this.id_7296 == this.id_0027 || this.id_7296 == this.id_2323;
        boolean var7 = this.id_7296 == this.id_0027 && this.id_3082.id_0179() && !var2;
        class_243 var8 = var7 ? id_6063.id_6932(var1, this.id_1473()) : (this.id_3082.id_0179() && !var2 && !var5 ? id_6063.id_6932(var1, this.id_7713()) : var1.method_19538());
        class_238 var9 = var1.method_5829();
        double var10 = var8.field_1352 - var1.method_23317();
        double var12 = var8.field_1351 - var1.method_23318();
        double var14 = var8.field_1350 - var1.method_23321();
        class_238 var16 = var9.method_989(var10, var12, var14);
        class_243 var17;
        if (!var5 && !this.id_7647.id_0328() && (!this.id_4064.id_0172(this.id_7634) || this.id_7649.id_0328() || this.id_5172.id_0328() || this.id_7648.id_0328())) {
            if (this.id_7648.id_0328()) {
                var17 = id_7167.id_1148(var1, var16, var3);
            } else if (this.id_7649.id_0328()) {
                var17 = new class_243(
                    var16.method_1005().field_1352,
                    var16.field_1322 + var16.method_17940() * 0.78,
                    var16.method_1005().field_1350
                );
            } else if (this.id_5172.id_0328()) {
                var17 = new class_243(
                    var16.method_1005().field_1352,
                    var16.field_1322 + var16.method_17940() * 0.55,
                    var16.method_1005().field_1350
                );
            } else {
                var17 = id_7167.id_4554(var16);
            }
        } else {
            var17 = new class_243(
                var16.method_1005().field_1352,
                var16.field_1322 + var16.method_17940() * 0.6,
                var16.method_1005().field_1350
            );
        }

        if (var2 && var6) {
            var17 = this.Cls_215(var1, var16, var17);
        }

        boolean var18 = !var2 && (this.id_4064.id_0172(this.id_7634) || var6) && (!var5 || var6) && (!var6 || !this.id_7714(var1));
        if (var18) {
            float var19 = var6 ? 0.032F : 0.012F;
            double var20 = var1.method_17681()
                * (
                    var6
                        ? 0.24
                        : 0.15
                );
            double var22 = var1.method_17682()
                * (
                    var6
                        ? 0.16
                        : 0.12
                );
            this.id_7687 += var19;
            double var24 = this.Cls_338.id_6035(this.id_7687, 120.0, 0.0) * var20;
            double var26 = this.Cls_338.id_6035(0.0, this.id_7687, 240.0) * var22;
            double var28 = this.Cls_338.id_6035(0.0, 120.0, this.id_7687) * var20;
            var17 = this.id_6118(var17.method_1031(var24, var26, var28), var16);
        }

        if (this.id_1445.id_0179() && !this.Cls_114() && !this.id_7708()) {
            var17 = id_7167.id_7715(var16, var17, var3);
        }

        return new Cls_173(var17, var16);
    }

    private class_243 Cls_215(class_1309 var1, class_238 var2, class_243 var3) {
        if (mc.field_1724 == null || var1 == null || var2 == null) {
            return var3;
        }
        class_243 var4 = var1.method_18798();
        class_243 var5 = mc.field_1724.method_18798();
        double var6 = var1.method_23317() - var1.field_6014;
        double var8 = var1.method_23318() - var1.field_6036;
        double var10 = var1.method_23321() - var1.field_5969;
        double var12 = var6 * 0.7 + var4.field_1352 * 0.3 - var5.field_1352;
        double var14 = var8 * 0.7 + var4.field_1351 * 0.3 - var5.field_1351;
        double var16 = var10 * 0.7 + var4.field_1350 * 0.3 - var5.field_1350;
        double var18 = Math.min(0.08, var2.method_17939() * 0.25);
        double var20 = Math.min(0.08, var2.method_17941() * 0.25);
        double var22 = Math.min(0.12, var2.method_17940() * 0.12);
        double var24 = var2.method_17939() * 0.22;
        double var26 = var2.method_17941() * 0.22;
        double var28 = var2.method_17940() * 0.1;
        class_243 var30 = var2.method_1005();
        double var31 = class_3532.method_15350(var30.field_1352 + class_3532.method_15350(var12 * 0.65, -var24, var24), var2.field_1323 + var18, var2.field_1320 - var18);
        double var33 = class_3532.method_15350(var30.field_1351 + class_3532.method_15350(var14 * 0.45, -var28, var28), var2.field_1322 + var22, var2.field_1325 - var22);
        double var35 = class_3532.method_15350(var30.field_1350 + class_3532.method_15350(var16 * 0.65, -var26, var26), var2.field_1321 + var20, var2.field_1324 - var20);
        return new class_243(var31, var33, var35);
    }

    private void id_7716(class_1309 var1) {
        int var12 = 397658940;
        var12 = Integer.rotateLeft(var12 * 1033397453, 13) ^ 1099100921;
        var12 = Integer.rotateLeft(System.identityHashCode(this) ^ var12, 14);
        var12 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var12;
        int var13 = var12 ^ -526886346;
        if ((var13 ^ var12) != -526886346) {
            int var10000 = (-148139766 ^ var12) + -680543262;
        }

        if (mc.field_1724 != null && mc.field_1687 != null && var1 != null) {
            class_243 var2 = mc.field_1724.method_33571();
            class_243 var3 = var1.method_33571();
            class_243 var4 = var3.method_1020(var2);
            double var5 = var4.method_1033();
            if (!(var5 < 0.01)) {
                class_243 var7 = var4.method_1029();

                for (double var8 = 0.5;
                    var8 < var5;
                    var8 += 0.5
                ) {
                    class_243 var10 = var2.method_1019(var7.method_1021(var8));
                    class_2338 var11 = new class_2338((int)Math.floor(var10.field_1352), (int)Math.floor(var10.field_1351), (int)Math.floor(var10.field_1350));
                    if (!mc.field_1687.method_22347(var11)) {
                        Cls_430.Cls_598(new class_2846(class_2847.field_12968, var11, class_2350.field_11036));
                        Cls_430.Cls_598(new class_2846(class_2847.field_12971, var11, class_2350.field_11036));
                    }
                }
            }
        }
    }

    private double id_7713() {
        double var1 = 1.0;
        if (this.Cls_599() && Moondlc.getInstance().getTpsHandler() != null) {
            float var3 = Moondlc.getInstance().getTpsHandler().id_4495();
            if (Float.isFinite(var3) && var3 > 0.0F) {
                var1 = 20.0 / class_3532.method_15363(var3, 10.0F, 20.0F);
            }
        }

        return class_3532.method_15350(this.id_3592.id_1840() * var1, 0.0, 4.0);
    }

    private double id_1473() {
        return class_3532.method_15350(Math.max(1.0, this.id_7713()) + 1.0, 1.0, 3.0);
    }

    private boolean id_7714(class_1309 var1) {
        int var16 = 254904388;
        var16 = Integer.rotateLeft(var16 * -336854081, 23) ^ -1420428566;
        var16 = Integer.rotateRight(System.identityHashCode(this) ^ var16, 12);
        int var17 = var16 ^ 1420495566;
        if ((var17 ^ var16) != 1420495566) {
            int var10000 = (1536852618 ^ var16) - -2103451189;
        }

        if (var1 != null && mc.field_1724 != null) {
            class_243 var2 = var1.method_18798();
            class_243 var3 = mc.field_1724.method_18798();
            double var4 = var1.method_23317() - var1.field_6014;
            double var6 = var1.method_23321() - var1.field_5969;
            double var8 = var4 * 0.7
                + var2.field_1352 * 0.3;
            double var10 = var6 * 0.7
                + var2.field_1350 * 0.3;
            double var12 = var8 - var3.field_1352;
            double var14 = var10 - var3.field_1350;
            return var12 * var12 + var14 * var14 >= 0.0025;
        } else {
            return false;
        }
    }

    private double id_6513() {
        int var1 = mc.field_1724.field_6012;
        if (this.Cls_211 == -2147483648 || var1 < this.Cls_211 || var1 - this.Cls_211 >= 20) {
            double var2 = 1.0;
            if (mc.method_1562() != null) {
                class_640 var4 = mc.method_1562().method_2871(mc.field_1724.method_5667());
                if (var4 != null) {
                    var2 = var4.method_2959() / 50.0;
                }
            }

            this.id_6103 = class_3532.method_15350(var2, 0.5, 3.0);
            this.Cls_211 = var1;
        }

        return this.id_6103;
    }

    private class_243 id_6118(class_243 var1, class_238 var2) {
        int var5 = Cls_537.id_7702(-1914587765);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ 1775021545;
        if ((var6 ^ var5) != 1775021545) {
            int var10000 = Integer.rotateRight(-466806686 ^ var5, 15) + -1512860903;
        }

        double var3 = 0.001;
        return new class_243(
            class_3532.method_15350(var1.field_1352, var2.field_1323 + var3, var2.field_1320 - var3),
            class_3532.method_15350(var1.field_1351, var2.field_1322 + var3, var2.field_1325 - var3),
            class_3532.method_15350(var1.field_1350, var2.field_1321 + var3, var2.field_1324 - var3)
        );
    }

    private double id_7717(class_1309 var1) {

        double var2 = Math.max(0.0, this.id_7637.id_1840() - this.id_7651.id_1840());
        if (this.id_3360.id_0179() && mc.field_1724 != null && var1 != null) {
            class_238 var4 = var1.method_5829();
            double var5 = (var4.field_1323 + var4.field_1320) * 0.5
                - mc.field_1724.method_23317();
            double var7 = (var4.field_1321 + var4.field_1324) * 0.5
                - mc.field_1724.method_23321();
            double var9 = var5 * var5 + var7 * var7;
            if (var9 <= 1e-06) {
                return var2;
            }

            double var11 = 1.0 / Math.sqrt(var9);
            var5 *= var11;
            var7 *= var11;
            class_243 var13 = mc.field_1724.method_18798();
            class_243 var14 = var1.method_18798();
            double var15 = Math.abs((var14.field_1352 - var13.field_1352) * var5 + (var14.field_1350 - var13.field_1350) * var7);
            double var17 = this.id_4064.id_0172(this.id_7633)
                ? 0.15
                : 0.4;
            double var19 = var15 * this.id_6513() * var17;
            double var21 = this.id_4064.id_0172(this.id_7633)
                ? 0.08
                : 0.25;
            double var23 = class_3532.method_15350(var19, 0.0, var21);
            return Math.max(0.0, var2 - var23);
        } else {
            return var2;
        }
    }

    private Cls_307 id_7718() {
        if (this.id_7642.id_0172(this.id_7643)) {
            return Cls_307.id_4486;
        } else {
            return this.id_7642.id_0172(this.id_7644) ? Cls_307.id_4485 : Cls_307.id_4456;
        }
    }

    private Cls_830 id_7719() {
        if (this.id_0495.id_0172(this.id_0496)) {
            return Cls_830.id_4451;
        } else if (this.id_0495.id_0172(this.id_7658)) {
            return Cls_830.id_4454;
        } else {
            return Cls_830.id_3091;
        }
    }

    public class_1309 id_4673() {
        int var1 = 1461409796;
        var1 = Integer.rotateLeft(var1 * -346207245, 26) ^ 563634426;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -628161272;
        if ((var2 ^ var1) != -628161272) {
            int var10000 = (-1919656692 ^ var1) - 1697064340;
        }

        return this.id_0491;
    }

    private Cls_299 id_7720() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }
        if (this.id_0501.id_0172(this.Cls_780)) {
            return Cls_299.id_3499;
        } else if (!this.id_0501.id_0172(this.id_4862) && !this.id_0501.id_0172(this.id_4864)) {
            return Cls_299.id_2450;
        } else {
            return Cls_299.id_3496;
        }
    }

    private static class_1799 Cls_120(class_746 var0) {
        int var1 = 1314570661;
        var1 = Integer.rotateLeft(var1 * -1819504447, 5) ^ 819373854;
        int var2 = var1 ^ -536005069;
        if ((var2 ^ var1) != -536005069) {
            int var10000 = (-1369966698 ^ var1) + 481773735;
        }

        return var0.method_6030();
    }

    private static double id_2965(class_746 var0) {
        int var1 = 372543795;
        var1 = Integer.rotateLeft(var1 * 1739683955, 28) ^ -580464953;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -787284865;
        if ((var2 ^ var1) != -787284865) {
            int var10000 = (-953782964 ^ var1) + 723342654;
        }

        return var0.method_23321();
    }

    private static void EchoHandModule(AuraModule var0) {
        int var1 = -1900918257;
        var1 = Integer.rotateLeft(var1 * 1243876795, 7) ^ 74597789;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 1664329293;
        if ((var2 ^ var1) != 1664329293) {
            int var10000 = (-310252478 ^ var1) + 315292738;
        }

        var0.id_7526();
    }

    private static boolean id_4302(class_746 var0) {
        int var1 = -848675060;
        var1 = Integer.rotateLeft(var1 * 647827335, 11) ^ -31600560;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 1967991097;
        if ((var2 ^ var1) != 1967991097) {
            int var10000 = (-1205397963 ^ var1) - -258332305;
        }

        return var0.method_5715();
    }

    private static float id_7721(Cls_517 var0) {
        int var1 = -1138306045;
        var1 = Integer.rotateLeft(var1 * 1429239801, 15) ^ 1864444495;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1125053914;
        if ((var2 ^ var1) != -1125053914) {
            int var10000 = (14147109 ^ var1) + -489579037;
        }

        return var0.id_0506();
    }

    private static int id_7722() {
        int var0 = 363061380;
        var0 = Integer.rotateLeft(var0 * 1413450749, 26) ^ 1281497845;
        int var1 = var0 ^ -1453370744;
        if ((var1 ^ var0) != -1453370744) {
            int var10000 = (-1124290036 ^ var0) + 1237261489;
        }

        return Cls_834.id_0661();
    }

    private static double id_2689(class_1309 var0) {
        int var1 = -1309542902;
        var1 = Integer.rotateLeft(var1 * -2092743745, 16) ^ -796204274;
        int var2 = var1 ^ 1446518434;
        if ((var2 ^ var1) != 1446518434) {
            int var10000 = (-406198104 ^ var1) + -1435587559;
        }

        return var0.method_23317();
    }

    private static float id_7723(Cls_517 var0) {
        int var1 = -469482419;
        var1 = Integer.rotateLeft(var1 * -636605573, 8) ^ 1361267017;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -2046460622;
        if ((var2 ^ var1) != -2046460622) {
            int var10000 = (1644247423 ^ var1) - 485658866;
        }

        return var0.id_0506();
    }

    private static void id_7697() {
        int var0 = Cls_537.id_7702(887643770);
        int var1 = var0 ^ 1009027321;
        if ((var1 ^ var0) != 1009027321) {
            int var10000 = Integer.rotateRight(147641987 ^ var0, 4) + 355178776;
        }

        Cls_834.id_0022();
    }

    private static boolean Cls_489() {
        int var0 = -1364086350;
        var0 = Integer.rotateLeft(var0 * -380839443, 19) ^ 1206610697;
        int var1 = var0 ^ -220976162;
        if ((var1 ^ var0) != -220976162) {
            int var10000 = (1550162540 ^ var0) - 1571250263;
        }

        return Cls_834.id_0021();
    }

    private static void id_0045(Cls_517 var0, float var1) {
        int var2 = -1469229466;
        var2 = Integer.rotateLeft(var2 * -868009685, 16) ^ 1702596312;
        int var3 = var2 ^ 23192315;
        if ((var3 ^ var2) != 23192315) {
            int var10000 = (-1458785123 ^ var2) - -1789908890;
        }

        var0.id_4860(var1);
    }

    private static Moondlc HitParticlesModule() {
        int var0 = Cls_537.id_7702(1444981777);
        int var1 = var0 ^ 12945807;
        if ((var1 ^ var0) != 12945807) {
            int var10000 = (Integer.rotateRight(1457857950 ^ var0, 13) - -1977799331) * 1457857951;
        }

        return Moondlc.getInstance();
    }

    private static boolean id_3658() {
        int var0 = 1166003949;
        var0 = Integer.rotateLeft(var0 * -1269167283, 4) ^ 823283169;
        int var1 = var0 ^ 1606515251;
        if ((var1 ^ var0) != 1606515251) {
            int var10000 = (448705758 ^ var0) - -1915424130;
        }

        return Cls_834.id_0021();
    }

    private static String[] id_7724(String var0) {
        int var1 = -829575553;
        var1 = Integer.rotateLeft(var1 * -1755781749, 26) ^ 1133839552;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 339464262;
        if ((var2 ^ var1) != 339464262) {
            int var10000 = (-625574343 ^ var1) + -532789427;
        }

        return var0.split("\u0006\u001f", -1);
    }

    private static int id_1273() {
        int var0 = Cls_537.id_7702(267824150);
        int var1 = var0 ^ 30911056;
        if ((var1 ^ var0) != 30911056) {
            int var10000 = Integer.rotateRight(237045318 ^ var0, 4) - -1168285259;
        }

        return Cls_834.id_0661();
    }

    private static boolean id_7725() {
        int var0 = -297859393;
        var0 = Integer.rotateLeft(var0 * 1555624619, 8) ^ -1851029045;
        int var1 = var0 ^ -514248442;
        if ((var1 ^ var0) != -514248442) {
            int var10000 = (258357177 ^ var0) - -1320272272;
        }

        return Cls_834.id_0025();
    }

    private static void id_3845(class_636 var0, class_1657 var1) {
        int var2 = 1597478149;
        var2 = Integer.rotateLeft(var2 * -1282906331, 23) ^ -133525362;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ 1095410205;
        if ((var3 ^ var2) != 1095410205) {
            int var10000 = (511522584 ^ var2) - -1594326238;
        }

        var0.method_2897(var1);
    }

    private static boolean id_7709(Cls_658 var0) {
        int var1 = Cls_537.id_7702(-830631925);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 22);
        int var2 = var1 ^ 1031486714;
        if ((var2 ^ var1) != 1031486714) {
            int var10000 = (Integer.rotateLeft(-217666319 ^ var1, 17) + 1915523178) * -217666319;
            var10000 = (int)(3581490679531236175L ^ var1 ^ -511014409247011143L);
        }

        return var0.id_0525();
    }

    private static boolean id_7726(class_746 var0) {
        int var1 = -1805380974;
        var1 = Integer.rotateLeft(var1 * -2114780929, 12) ^ -1442057400;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ 193049406;
        if ((var2 ^ var1) != 193049406) {
            int var10000 = (-1612340820 ^ var1) - -571422845;
        }

        return var0.method_5869();
    }

    private static float id_7727(float var0) {
        int var1 = 1558814759;
        var1 = Integer.rotateLeft(var1 * -676863911, 15) ^ 593475305;
        int var2 = var1 ^ 1118446427;
        if ((var2 ^ var1) != 1118446427) {
            int var10000 = (507741052 ^ var1) + 885226592;
        }

        return class_3532.method_15393(var0);
    }

    private void id_0225(class_1309 var1) {
        int var2 = Cls_537.id_7702(1690037095);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 28);
        int var3 = var2 ^ 717781633;
        if ((var3 ^ var2) != 717781633) {
            int var10000 = Integer.rotateRight(1316196838 ^ var2, 12) - -2074326507;
        }

        this.id_7716(var1);
    }

    private static void id_7728(class_304 var0, boolean var1) {
        int var2 = -792116847;
        var2 = Integer.rotateLeft(var2 * -96946923, 15) ^ -806838751;
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 5);
        int var3 = var2 ^ -637444613;
        if ((var3 ^ var2) != -637444613) {
            int var10000 = (180886634 ^ var2) + -138293358;
        }

        var0.method_23481(var1);
    }

    private static void id_7729(class_304 var0, boolean var1) {
        int var2 = Cls_537.id_7702(1818938048);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ 147576566;
        if ((var3 ^ var2) != 147576566) {
            int var10000 = (Integer.rotateRight(1688280118 ^ var2, 15) - 870320581) * 1688280119;
        }

        var0.method_23481(var1);
    }

    private static void id_7492(Cls_621 var0) {
        int var1 = 499798940;
        var1 = Integer.rotateLeft(var1 * -1147608865, 22) ^ -2120912353;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ -1578421807;
        if ((var2 ^ var1) != -1578421807) {
            int var10000 = (-1138662835 ^ var1) + 1691820413;
        }

        var0.id_7698();
    }

    private static boolean id_7705(Cls_658 var0) {
        int var1 = 1526369410;
        var1 = Integer.rotateLeft(var1 * 744388463, 7) ^ -50233867;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1609713833;
        if ((var2 ^ var1) != 1609713833) {
            int var10000 = (84460587 ^ var1) + -1394204715;
        }

        return var0.id_0525();
    }

    private static void id_7730(AuraModule var0) {
        int var1 = 262800411;
        var1 = Integer.rotateLeft(var1 * -1213734959, 6) ^ 407041873;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 817630659;
        if ((var2 ^ var1) != 817630659) {
            int var10000 = (1058408920 ^ var1) + -1593820354;
        }

        var0.id_7604();
    }

    private static double id_6752(class_1309 var0) {
        int var1 = -1222191621;
        var1 = Integer.rotateLeft(var1 * -472400531, 24) ^ 1447201427;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 979859342;
        if ((var2 ^ var1) != 979859342) {
            int var10000 = (-1925078411 ^ var1) - 1456885382;
        }

        return var0.method_23321();
    }

    private static boolean id_7731(class_746 var0) {
        int var1 = 1927988173;
        var1 = Integer.rotateLeft(var1 * -1173646419, 3) ^ 633270963;
        int var2 = var1 ^ -1159250862;
        if ((var2 ^ var1) != -1159250862) {
            int var10000 = (-938606689 ^ var1) + 1637026946;
        }

        return var0.method_6115();
    }

    private static class_1041 Cls_284(class_310 var0) {
        int var1 = -354559938;
        var1 = Integer.rotateLeft(var1 * -1041424097, 5) ^ 2131148500;
        int var2 = var1 ^ 321278731;
        if ((var2 ^ var1) != 321278731) {
            int var10000 = (-100955339 ^ var1) - -1479610341;
        }

        return var0.method_22683();
    }

    private static boolean id_7707(Cls_658 var0) {
        int var1 = -2052497311;
        var1 = Integer.rotateLeft(var1 * -492452203, 14) ^ -481941044;
        int var2 = var1 ^ -1193789477;
        if ((var2 ^ var1) != -1193789477) {
            int var10000 = (1030838202 ^ var1) - 119657245;
        }

        return var0.id_0525();
    }

    private static float id_1525(float var0) {
        int var1 = 66836164;
        var1 = Integer.rotateLeft(var1 * 1402585129, 22) ^ -1305184497;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1808276948;
        if ((var2 ^ var1) != -1808276948) {
            int var10000 = (-1748224792 ^ var1) - -1190855332;
        }

        return class_3532.method_15393(var0);
    }

    private static long id_7732(class_1041 var0) {
        int var1 = 351222758;
        var1 = Integer.rotateLeft(var1 * 1616032465, 7) ^ 218239072;
        int var2 = var1 ^ 332395714;
        if ((var2 ^ var1) != 332395714) {
            int var10000 = (119590692 ^ var1) + -1421371478;
        }

        return var0.method_4490();
    }

    public static AuraModule id_4217() {
        int var0 = -648884453;
        var0 = Integer.rotateLeft(var0 * 1094625655, 18) ^ -1961068594;
        int var1 = var0 ^ -559204564;
        if ((var1 ^ var0) != -559204564) {
            int var10000 = (133822519 ^ var0) + -1930437518;
        }

        return id_7626;
    }


    private boolean id_7650() {

        return !this.id_3082.id_0179();
    }

    private boolean id_7657() {
        int var1 = Cls_537.id_7702(414930850);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -310975831;
        if ((var2 ^ var1) != -310975831) {
            int var10000 = Integer.rotateRight(-171068149 ^ var1, 17) + -934900848;
        }

        return this.id_7635.id_0172(this.Cls_614);
    }

    private boolean id_7655() {
        int var1 = -454492886;
        var1 = Integer.rotateLeft(var1 * -1881154857, 16) ^ 1490826980;
        int var2 = var1 ^ 777409935;
        if ((var2 ^ var1) != 777409935) {
            int var10000 = (-893474651 ^ var1) - 903888297;
        }

        return this.id_7642.id_0172(this.id_7645);
    }

    private boolean id_7674() {
        int var1 = 1890665957;
        var1 = Integer.rotateLeft(var1 * -8747161, 11) ^ -122915949;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -1796405821;
        if ((var2 ^ var1) != -1796405821) {
            int var10000 = (-463716314 ^ var1) - 531956197;
        }
        return !this.id_7635.id_0172(this.Cls_614);
    }

    private boolean id_7672() {
        int var1 = -1153318834;
        var1 = Integer.rotateLeft(var1 * 148501775, 17) ^ 566820246;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1031210898;
        if ((var2 ^ var1) != 1031210898) {
            int var10000 = (-2043230244 ^ var1) - 77817161;
        }

        return !this.id_7635.id_0172(this.Cls_614);
    }

    public boolean id_0499(Cls_517 var1) {

        int var7 = !var1.id_3370() && (mc.field_1690 == null || !mc.field_1690.field_1867.method_1434()) ? 0 : 1;
        if (id_7722() == 0) {
            var7 ^= 42159;
        }

        return var7 != 0;
    }

    public boolean id_0500(Cls_517 var1) {
        int var2 = -1810510389;
        var2 = Integer.rotateLeft(var2 * 1493687145, 24) ^ -1547366646;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2035259964;
        if ((var3 ^ var2) != 2035259964) {
            int var10000 = (-312846345 ^ var2) - 1183699108;
        }

        if (id_7725()) {
            throw null;
        } else {
            return id_7723(var1) > 0.0F && !mc.field_1724.method_5715() && !mc.field_1724.field_5976;
        }
    }

    public boolean id_7734() {
        int var9 = 1147439174;
        var9 = Integer.rotateLeft(var9 * -1653521151, 7) ^ 2119869533;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 9);
        int var10 = var9 ^ -1029004674;
        if ((var10 ^ var9) != -1029004674) {
            int var10000 = (-2033309128 ^ var9) + 115847897;
        }

        if (this.id_0007() && this.id_0501.id_0172(this.Cls_780) && mc.field_1724 != null && mc.field_1724.field_3913 != null && this.id_0491 != null) {
            float var1 = mc.field_1724.field_3913.field_3905;
            float var2 = mc.field_1724.field_3913.field_3907;
            if (!(var1 <= 0.0F) && !(Math.abs(var2) > 0.05F)) {
                double var3 = id_2689(this.id_0491) - mc.field_1724.method_23317();
                double var5 = id_6752(this.id_0491) - id_2965(mc.field_1724);
                float var7 = id_1525((float)Math.toDegrees(Math.atan2(var5, var3)) - 90.0F);
                float var8 = Math.abs(id_7727(var7 - mc.field_1724.method_36454()));
                return var8 <= 15.0F;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private boolean id_3051() {
        int var1 = -1272206292;
        var1 = Integer.rotateLeft(var1 * 926924339, 15) ^ -2068247368;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 206992738;
        if ((var2 ^ var1) != 206992738) {
            int var10000 = (-1199711922 ^ var1) - 1860433909;
        }

        return !this.id_7680.id_0179();
    }

    private void id_7735(Cls_517 var1, float var2) {
        int var3 = Cls_537.id_7702(462571845);
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 20);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 14);
        int var4 = var3 ^ -1888529873;
        if ((var4 ^ var3) != -1888529873) {
            int var10000 = Integer.rotateRight(-1795351702 ^ var3, 5) + 251916561;
        }

        id_0045(var1, var2);
    }

    public boolean id_0497(Cls_517 var1) {
        int var2 = Cls_537.id_7702(398493742);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);
        int var3 = var2 ^ 1117022041;
        if ((var3 ^ var2) != 1117022041) {
            int var10000 = (Integer.rotateRight(1431629687 ^ var2, 13) - 1504091812) * 1431629687;
        }

        int var5 = id_7721(var1) > 0.0F && !id_4302(mc.field_1724) && !mc.field_1724.field_5976 && !mc.field_1724.method_5799() && !id_7726(mc.field_1724) ? 1 : 0;
        if (id_1273() == 0) {
            var5 ^= 58259;
        }

        return var5 != 0;
    }

    public boolean id_7736() {
        int var1 = Cls_537.id_7702(-630880758);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -283484090;
        if ((var2 ^ var1) != -283484090) {
            int var10000 = Integer.rotateLeft(897574476 ^ var1, 9) - 2128249455;
        }

        return false;
    }

    private boolean id_7737(boolean var1) {
        if (!this.id_7662.id_0525()) {
            this.id_7526();
            return false;
        } else if (!var1) {
            this.id_7526();
            return false;
        } else if (this.id_1510) {
            return false;
        } else if (!this.id_7738()) {
            return false;
        } else if (mc.field_1761 != null) {
            id_7730(this);
            id_3845(mc.field_1761, mc.field_1724);
            this.id_1510 = true;
            return true;
        } else {
            return false;
        }
    }

    private void id_0186() {
        if (Cls_834.id_0025()) {
            throw null;
        }
        if (this.id_1510) {
            this.Cls_423 = 1;
        }
        this.id_1510 = false;
        this.id_7739();
    }

    private boolean id_7738() {
        int var1 = 687978432;
        var1 = Integer.rotateLeft(var1 * 1329435111, 21) ^ -879463798;
        int var2 = var1 ^ -163471435;
        if ((var2 ^ var1) != -163471435) {
            int var10000 = (-549443467 ^ var1) - 1669734827;
        }
        return mc.field_1724 != null && id_7731(mc.field_1724) && Cls_120(mc.field_1724).method_7909() instanceof class_1819;
    }

    private void id_7526() {
        int var1 = -2029152900;
        var1 = Integer.rotateLeft(var1 * -967549691, 20) ^ -668604028;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 1278983642;
        if ((var2 ^ var1) != 1278983642) {
            int var10000 = (-885643098 ^ var1) - -739586279;
        }

        this.id_1510 = false;
        this.Cls_423 = 0;
        this.id_7739();
    }

    private boolean id_7740() {
        int var1 = -334715476;
        var1 = Integer.rotateLeft(var1 * -377254691, 26) ^ 654969845;
        int var2 = var1 ^ 484371808;
        if ((var2 ^ var1) != 484371808) {
            int var10000 = (-254654260 ^ var1) + 704605556;
        }

        int var4 = mc.field_1690 != null && id_2774(mc.field_1690.field_1904) ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 14384;
        }

        return var4 != 0;
    }

    private void id_7739() {

        if (this.id_7689 && mc.field_1690 != null) {
            int var1 = this.id_1735();
            boolean var2;
            if (var1 >= 0 && Cls_284(mc) != null) {
                var2 = GLFW.glfwGetMouseButton(id_7732(mc.method_22683()), var1) == 1;
            } else {
                var2 = mc.field_1690.field_1904.method_1434();
            }

            id_7729(mc.field_1690.field_1904, var2);
            this.id_7689 = false;
        } else {
            this.id_7689 = false;
        }
    }

    private void id_7604() {

        if (mc.field_1690 != null) {
            id_7728(mc.field_1690.field_1904, false);
            this.id_7689 = true;
        }
    }

    private int id_1735() {
        if (mc.field_1690 == null) {
            return -1;
        }

        for (int var1 = 0; var1 <= 7; var1++) {
            if (mc.field_1690.field_1904.method_1433(var1)) {
                return var1;
            }
        }

        return -1;
    }

    private void id_7693(Cls_024 var1) {
        int var45 = -1448202431;
        var45 = Integer.rotateLeft(var45 * 1835515813, 27) ^ -322551418;
        var45 = Integer.rotateLeft(System.identityHashCode(this) ^ var45, 23);
        int var46 = var45 ^ -883996226;
        if ((var46 ^ var45) != -883996226) {
            int var10000 = (1658939135 ^ var45) - -1122592394;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.Cls_423 > 0) {
                this.Cls_423--;
            }

            boolean var2 = this.id_4064.id_0172(this.id_7633);
            boolean var3 = this.id_3547();
            boolean var4 = !var3 && this.id_0492.id_4438(mc.field_1724, this.id_7701(), this.Cls_599(), this.id_7656.id_0179(), var2);
            float var5 = this.id_0492.id_4444(mc.field_1724, this.id_7701(), this.Cls_599(), this.id_7656.id_0179(), var2);
            boolean var6 = this.Cls_114() || this.id_7708();
            Cls_720 var7 = new Cls_720(
                this.id_7637.id_1840() + this.id_7638.id_1840(),
                this.id_4884.id_0525(),
                this.id_6408.id_0525(),
                this.id_3101.id_0525(),
                this.Cls_351.id_0525(),
                this.id_7641.id_0525(),
                this.id_7676.id_0179(),
                var6,
                this.id_2840.id_0343().getName(),
                this.id_7639.id_1840()
            );
            this.id_0491 = this.id_4830.id_7741(var7);
            if (System.currentTimeMillis() - this.moondlc$lastDebugLog > 2000L) {
                this.moondlc$lastDebugLog = System.currentTimeMillis();
                Moondlc.id_0872.info("[AuraDebug] target={}, range={}", this.id_0491 != null ? this.id_0491.method_5477().getString() : "null", this.id_7637.id_1840() + this.id_7638.id_1840());
            }
            Cls_802 var8 = Moondlc.getInstance().getRotationHandler();
            Cls_772 var9 = var8.id_0505();
            class_1309 var10 = this.id_4407;
            if (this.id_0491 != var10) {
                if (this.id_7296 != null) {
                    this.id_7296.Cls_787(this.id_0491);
                }

                id_7167.id_0602();
                if (this.id_0491 != null) {
                    this.id_7688 = System.currentTimeMillis();
                    this.id_0492.id_4461();
                } else {
                    var8.id_7700();
                }

                this.id_4407 = this.id_0491;
            }

            if (this.id_0491 == null) {
                this.id_7526();
                id_4446 = false;
                this.id_0492.id_4445(mc.field_1724);
                Moondlc.getInstance().getTargetManager().id_7699();
                this.id_7688 = 0L;
                var8.id_7700();
            } else {
                Cls_288 var11 = this.id_7711();
                if (var11 != this.id_7296) {
                    if (this.id_7296 != null) {
                        this.id_7296.id_0401();
                    }

                    this.id_7296 = var11;
                }

                class_238 var12 = this.id_0491.method_5829();
                double var13 = this.id_7717(this.id_0491);
                boolean var15 = id_4449.id_0578(mc.field_1724, var12) <= var13;
                float var16 = 1.25F;
                if (var15) {
                    class_243 var17 = id_7167.id_4554(var12);
                    Cls_772 var18 = id_0406.id_3326(var17);
                    float var19 = 0.35F;
                    int var20 = var11.id_2215(var9, var18);
                    var16 = Math.max(var16, var20 + var19);
                    var16 = Math.max(var16, var2 ? 1.0F : 4.5F);
                }

                boolean var48 = !var3 && var15 && (var4 || var5 <= var16);
                boolean var49 = var15
                    && this.id_7688 > 0L
                    && System.currentTimeMillis() - this.id_7688
                        < (var2 ? 4045574814801889779L ^ 4045574814801889637L : 5264076858366202132L ^ 5264076858366202080L);
                boolean var50 = var15 && (var2 || var48 || var49);
                Cls_173 var52 = this.id_7712(this.id_0491, var50);
                Cls_772 var21 = id_0406.id_3326(var52.point());
                var50 = id_4449.id_0578(mc.field_1724, var12) <= var13 && (var2 || var48);
                boolean var22 = var50
                    && (
                        var4
                            || var5 <= (var2 ? 0.5F : 1.15F)
                    );
                boolean var23 = this.id_7737(var22);
                boolean var24 = this.id_7296 == this.id_0027;
                boolean var25 = this.id_7296 == this.id_2323;
                if (this.id_7688 > 0L && !var50 && !var24 && !var25) {
                    long var26 = System.currentTimeMillis() - this.id_7688;
                    long var28 = var2 ? 0L : -7301634194485528594L ^ -7301634194485528682L;
                    float var30 = class_3532.method_15363((float)var26 / (float)var28, 0.0F, 1.0F);
                    if (var30 < 1.0F) {
                        float var31 = var9.id_0036() + id_0406.id_1475(var9.id_0036(), var21.id_0036()) * var30;
                        float var32 = var9.id_0029() + (var21.id_0029() - var9.id_0029()) * var30;
                        var21 = new Cls_772(var31, var32);
                    }
                }

                boolean var53 = this.id_7296 == this.id_7685;
                Cls_772 var27 = var8.Cls_820();
                boolean var54 = id_4449.id_4455(mc.field_1724, var12.method_1014(this.id_0491.method_5871()), var27.id_0036(), var27.id_0029(), this.id_7637.id_1840() + 1.0, var6);
                Cls_772 var29 = var11.Cls_830(var9, var21, this.id_0491, var50, var54);
                if (this.id_4064.id_0172(this.id_7633) && !var53 && !var24 && !var25) {
                    this.id_7686 = this.id_7686 + 0.015F;
                    double var56 = this.Cls_338.id_6035(this.id_7686, 0.0, 0.0);
                    double var59 = this.Cls_338.id_6035(0.0, this.id_7686, 0.0);
                    float var34 = var50 ? 0.15F : 1.0F;
                    float var35 = (float)(var56 * 0.119999997317791 * var34);
                    float var36 = (float)(var59 * 0.0799999982118607 * var34);
                    var29.id_7742(var29.id_0036() + var35);
                    var29.id_2410(
                        class_3532.method_15363(
                            var29.id_0029() + var36,
                            -90.0F,
                            90.0F
                        )
                    );
                }

                if (this.id_7680.id_0179()) {
                    this.id_7682.id_0030((int)this.id_7681.id_1840());
                    this.id_7682.Cls_263();
                    if (this.id_7682.id_0034()) {
                        var29 = this.id_7682.id_0024(var29);
                    }
                } else {
                    this.id_7682.id_0020();
                }

                if (var24) {
                    var29 = this.id_0027.id_0399(var9, var29);
                } else if (var25) {
                    var29 = this.id_2323.id_6974(var9, var29);
                } else {
                    var29 = id_1691.id_7743(var9, var29);
                }

                var8.id_7744(
                    var29,
                    this.id_7720(),
                    180.0F,
                    180.0F,
                    45.0F,
                    Cls_294.id_5519
                );
                if (!var23 && !var3 && (!this.id_7680.id_0179() || !this.id_7682.id_0034())) {
                    boolean var57 = this.Cls_114() || this.id_7708();
                    Cls_772 var58 = var8.Cls_820();
                    boolean var60 = id_4449.id_4455(mc.field_1724, var12.method_1014(this.id_0491.method_5871()), var29.id_0036(), var29.id_0029(), var13, var6);
                    Cls_772 var33 = !var2 && !var60 ? var58 : var29;
                    if (var33 == var29 && var58 != null) {
                        var58.id_7742(var29.id_0036());
                        var58.id_2410(var29.id_0029());
                    }

                    boolean var61 = var2 || this.id_7296 == null || var60 || this.id_7296.id_5496(var33, var21, this.id_0491);
                    if (var61) {
                        class_1309 var62 = this.id_0491;
                        class_238 var63 = var12;
                        double var37 = var13;
                        boolean var39 = true;
                        if (this.id_7653.id_0179()) {
                            class_3966 var40 = id_4449.id_7745(mc.field_1724, var33.id_0036(), var33.id_0029(), var13, var57);
                            var39 = false;
                            if (var40 != null && var40.method_17782() instanceof class_1309 var41 && this.id_4830.id_7746(var41, var7)) {
                                double var66 = this.id_7717(var41);
                                class_238 var44 = var41.method_5829();
                                if (id_4449.id_0578(mc.field_1724, var44) <= var66) {
                                    var62 = var41;
                                    var63 = var44;
                                    var37 = var66;
                                    var39 = true;
                                }
                            }
                        }

                        class_1309 var64 = var62;
                        Runnable var65 = this.id_7708() ? () -> this.id_0225(var64) : null;
                        boolean var67 = this.id_0492
                            .id_4447(
                                mc.field_1724,
                                var64,
                                var63,
                                var33.id_0036(),
                                var33.id_0029(),
                                var37,
                                this.Cls_114() || this.id_7708(),
                                this.id_7718(),
                                this.id_7719(),
                                this.id_7710(),
                                this.id_6348(),
                                this.id_7424() && !var57,
                                var39,
                                this.id_7675.id_0179(),
                                this.id_7654.id_0179(),
                                var65,
                                this.id_7701(),
                                this.Cls_599(),
                                this.id_7656.id_0179(),
                                var2,
                                this.id_7671.id_1840(),
                                this.id_7673.id_1840()
                            );
                        this.id_0186();
                        if (var67 && this.id_7680.id_0179()) {
                            this.id_7682.id_0033();
                        }
                    } else {
                        this.id_0186();
                        this.id_0492.id_4445(mc.field_1724);
                    }
                } else if (var3) {
                    this.id_0492.id_4445(mc.field_1724);
                }

                Moondlc.getInstance().getTargetManager().id_7747(this.id_0491);
            }
        }
    }
}
