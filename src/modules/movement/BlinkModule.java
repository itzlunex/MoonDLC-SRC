package us.m0vy.moondlc.m0vyguard;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_2846;
import net.minecraft.class_2851;
import net.minecraft.class_2868;
import net.minecraft.class_287;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_293.class_5596;

@ModuleInfo(name = "Blink", category = ModuleCategory.id_2773, desc = "Queues movement packets and releases them later")
public class BlinkModule extends ModuleBase {
    private final Cls_575 id_4712 = new Cls_575(this, "Release");
    private final Cls_743 id_4713 = new Cls_743(this.id_4712, "Manual");
    private final Cls_743 id_4714 = new Cls_743(this.id_4712, "Pulse");
    private final Cls_366 id_3163 = new Cls_366(this, "Pulse Delay", this::id_4715)
        .id_0154(50.0F)
        .id_0155(5000.0F)
        .id_0156(50.0F)
        .id_0157(750.0F);
    private final Cls_366 id_4716 = new Cls_366(this, "Packet Limit")
        .id_0154(20.0F)
        .id_0155(1000.0F)
        .id_0156(10.0F)
        .id_0157(250.0F);
    private final Cls_214 id_4717 = new Cls_214(this, "Move Only").id_0305(true);
    private final Cls_214 id_4718 = new Cls_214(this, "Actions", this::Cls_337).id_0305(false);
    private final Cls_214 id_4719 = new Cls_214(this, "Hurt Release").id_0305(true);
    private final Cls_214 Cls_827 = new Cls_214(this, "Render").id_0305(true);
    private final Cls_208 id_4720 = new Cls_208(this, "Color", this::id_4721).id_0303(Cls_312.id_4282);
    private final Queue id_4722 = new ConcurrentLinkedQueue();
    private final Cls_447 Cls_083 = new Cls_447();
    private class_238 id_4723;
    private class_243 id_4724 = class_243.field_1353;
    private boolean id_4725;
    private int id_4726;
    private final Cls_255<Cls_729> id_4727 = this::id_4728;
    private final Cls_255<Cls_024> id_4729 = this::id_4730;
    private final Cls_255<Cls_657> id_4731 = this::id_4732;
    private static final int id_2641 = -1389110377;
    private static final int id_4733 = -314412348;

    @Override
    public void nt() {
        this.id_4722.clear();
        this.Cls_083.id_0237();
        id_4736(this);
        this.id_4726 = mc.field_1724 != null ? mc.field_1724.field_6235 : 0;
    }

    @Override
    public void nc() {
        if (id_4737()) {
            this.id_4738();
            this.id_4722.clear();
            this.id_4723 = null;
            this.id_4724 = class_243.field_1353;
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private static void id_4739(Cls_447 var0) {
        var0.id_0237();
    }

    private boolean id_4740(class_2596 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            boolean var2 = var1 instanceof class_2828 || var1 instanceof class_2851 || var1 instanceof class_2833;
            if (id_2780(this.id_4717)) {
                return var2;
            } else {
                return var2
                    ? true
                    : this.id_4718.id_0179()
                        && (
                            var1 instanceof class_2846
                                || var1 instanceof class_2885
                                || var1 instanceof class_2824
                                || var1 instanceof class_2886
                                || var1 instanceof class_2879
                                || var1 instanceof class_2868
                                || var1 instanceof class_2813
                        );
            }
        }
    }

    private boolean id_4715() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.id_4712.id_0172(this.id_4714);
    }

    private void id_4732(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.Cls_827.id_0179()) {
            if (this.id_4723 != null) {
                if (mc.field_1724 != null) {
                    if (this.id_4724 != class_243.field_1353) {
                        Cls_349 var2 = this.id_4720.id_0337();
                        Cls_349 var3 = var2.id_0249(45.0F);
                        Cls_349 var4 = var2.id_0249(230.0F);
                        Cls_653.id_2174(false);
                        var1.id_0335().method_22903();
                        Cls_653.Cls_510(var1.id_0335());
                        class_289 var5 = class_289.method_1348();
                        class_287 var6 = var5.method_60827(class_5596.field_27382, class_290.field_1576);
                        id_1594.id_2175(var1.id_0335(), var6, this.id_4723, var3);
                        Cls_653.id_2176(var6);
                        class_287 var7 = var5.method_60827(class_5596.field_29344, class_290.field_1576);
                        id_1594.id_2177(var1.id_0335(), var7, this.id_4723, var4);
                        Cls_653.id_2176(var7);
                        var1.id_0335().method_22909();
                        Cls_653.id_2178();
                        return;
                    }
                }
            }
        }
    }

    private void id_4730(Cls_024 var1) {
        if (mc.field_1724 == null) {
            return;
        }

        if (this.id_4719.id_0179()) {
            if (mc.field_1724.field_6235 > this.id_4726) {
                this.id_4738();
            }
        }

        this.id_4726 = mc.field_1724.field_6235;
        if (this.id_4712.id_0172(this.id_4714)) {
            if (this.Cls_083.Cls_363((long)this.id_3163.id_0175())) {
                this.id_4738();
            }
        }
    }

    private boolean Cls_337() {
        return this.id_4717.id_0179();
    }

    private boolean id_4721() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return !this.Cls_827.id_0179();
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void id_4738() {
        if (this.id_4722.isEmpty()) {
            id_4744(this.Cls_083);
            id_4745(this);
        } else {
            this.id_4725 = true;

            while (true) {
                boolean var6 = false /* VF: Semaphore variable */;

                try {
                    var6 = true;
                    class_2596 var1;
                    if ((var1 = (class_2596)this.id_4722.poll()) == null) {
                        var6 = false;
                        break;
                    }

                    this.id_4746(var1);
                } finally {
                    if (var6) {
                        this.id_4725 = false;
                        id_4747(this.Cls_083);
                        id_4748(this);
                    }
                }
            }

            this.id_4725 = false;
            id_4739(this.Cls_083);
            this.id_4749();
        }
    }

    private static boolean id_4737() {
        return Cls_834.id_0021();
    }

    private static void id_4748(BlinkModule var0) {
        var0.id_4749();
    }

    private static class_634 Cls_007(class_310 var0) {
        return var0.method_1562();
    }

    private static void id_4736(BlinkModule var0) {
        var0.id_4749();
    }

    private static String[] id_4741(String var0) {
        return var0.split("\u0002\u000e", -1);
    }

    private static String id_4750(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1079535148) + id_2641 ^ Integer.reverse(var2 + var5 * -807939), 24) - id_4733);
        }

        return new String(var4);
    }

    private void id_4749() {
        if (mc.field_1724 == null) {
            this.id_4723 = null;
            this.id_4724 = class_243.field_1353;
        } else {
            this.id_4723 = mc.field_1724.method_5829();
            this.id_4724 = mc.field_1724.method_19538();
        }
    }

    private static void id_4747(Cls_447 var0) {
        var0.id_0237();
    }

    private static void id_4744(Cls_447 var0) {
        var0.id_0237();
    }

    private static void id_4745(BlinkModule var0) {
        var0.id_4749();
    }

    private void id_4746(class_2596 var1) {
        if (mc.method_1562() != null) {
            boolean var2 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                Cls_007(mc).method_52787(var1);
            } finally {
                Cls_768.id_4385 = var2;
            }
        }
    }

    private static boolean id_2780(Cls_214 var0) {
        return var0.id_0179();
    }

    private void id_4728(Cls_729 var1) {
        if (!this.id_4725 && mc.field_1724 != null && !mc.method_1542()) {
            class_2596 var2 = var1.id_2280();
            if (this.id_4740(var2)) {
                this.id_4722.add(var2);
                var1.id_4322();
                if (this.id_4722.size() >= this.id_4716.id_0175()) {
                    this.id_4738();
                }
            }
        }
    }
}
