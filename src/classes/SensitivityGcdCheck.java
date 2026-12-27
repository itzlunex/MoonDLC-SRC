package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public class SensitivityGcdCheck {
    private final Deque<Float> queue = new ArrayDeque<>();
    private final Deque queue2 = new ArrayDeque();
    public float y = 0.0F;
    public float y2 = 0.0F;
    public float id_1400 = 0.0F;
    private static final int Cls_651 = -360956533;
    private static final int id_2941 = -1075476423;

    public List id_0009(MinecraftClient mc, float var2, float var3, String text) {
        ArrayList list = new ArrayList();
        float var6 = Math.abs(var2);
        float var7 = Math.abs(var3);
        if (var6 < 0.05F && var7 < 0.05F) {
            return list;
        }

        if (var6 >= 0.05F) {
            this.queue.add((Float)var6);
            if (this.queue.size() > 30) {
                this.queue.removeFirst();
            }
        }

        if (var7 >= 0.05F) {
            this.queue2.add((Float)var7);
            if (this.queue2.size() > 30) {
                this.queue2.removeFirst();
            }
        }

        double mouseSensitivity = (Double)mc.options.getMouseSensitivity().getValue();
        if (mouseSensitivity <= 0.0) {
            return list;
        }

        float var10 = (float)mouseSensitivity * 0.6F + 0.2F;
        float var11 = var10 * var10 * var10 * 1.2F * 0.15F;
        this.id_1400 = var11;
        float var12 = var6 % var11;
        float var13 = var7 % var11;
        float var14 = Math.min(var12, var11 - var12) / var11;
        float var15 = Math.min(var13, var11 - var13) / var11;
        float y = Math.max(var6 >= 0.05F ? var14 : 0.0F, var7 >= 0.05F ? var15 : 0.0F);
        this.y = y;
        String text2 = text;
        byte var20 = -1;
        switch (text2.hashCode()) {
            case -1808119063:
                if (text2.equals("Strict")) {
                    var20 = 1;
                }
                break;
            case 1727163223:
                if (text2.equals("Lenient")) {
                    var20 = 2;
                }
                break;
            case 1838807491:
                if (text2.equals("Polar Enterprise")) {
                    var20 = 0;
                }
        }
        double var17 = switch (var20) {
            case 0 -> 0.06;
            case 1 -> 0.1;
            case 2 -> 0.25;
            default -> 0.15;
        };
        if (y > var17 && (var6 > 0.35F || var7 > 0.35F)) {
            float var26 = MathHelper.clamp(
                (float)(y / (var17 * 2.0)),
                0.6F,
                0.99F
            );
            list.add(
                new AuditorViolation(
                    ViolationSeverity.VIOLATION_SEVERITY6,
                    "POLAR-AIM-D",
                    "Non-GCD Quantization Residual",
                    var26,
                    String.format(
                        "Angle deltas violate mouse sensitivity grid (Error: %.1f%% > Max: %.1f%%, GCD: %.6f)",
                        (Float)(y * 100.0F),
                        var17 * 100.0,
                        var11
                    ),
                    y,
                    var17,
                    "Quantize rotation deltas to exact sensitivity multiples using GCDFixer / MouseSensitivityQuantizer."
                )
            );
        }

        if (this.queue.size() >= 15) {
            int var27 = 0;

            for (float var21 : this.queue) {
                float var22 = var21 % var11;
                float var23 = Math.min(var22, var11 - var22) / var11;
                if (var23 > 0.12F) {
                    var27++;
                }
            }

            double y2 = (double)var27 / this.queue.size();
            if (y2 > 0.1
                && y2 < 0.45
                && text.equals("Polar Enterprise")) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY6,
                        "POLAR-AIM-D-BREAK",
                        "Synthetic GCD Break Noise Pattern",
                        0.84F,
                        String.format(
                            "Detected periodic GCD disruption noise (Break ratio: %.1f%%)",
                            y2 * 100.0
                        ),
                        y2,
                        0.1,
                        "Disable synthetic GCD-break noise injection; Polar flags artificial grid deviations."
                    )
                );
            }
        }

        if (this.queue.size() >= 12) {
            float y2 = this.id_9947(this.queue);
            this.y2 = y2;
            if (y2 > 1.0E-4F && Math.abs(y2 - var11) > var11 * 0.35F) {
                list.add(
                    new AuditorViolation(
                        ViolationSeverity.VIOLATION_SEVERITY6,
                        "POLAR-AIM-D-DERIV",
                        "Derived Sensitivity Mismatch",
                        0.76F,
                        String.format("Empirical GCD (%.6f) does not match client sensitivity settings GCD (%.6f)", new Object[]{y2, var11}),
                        y2,
                        var11,
                        "Synchronize rotation step math with Minecraft client mouse sensitivity settings."
                    )
                );
            }
        }

        return list;
    }

    public void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.queue.clear();
        this.queue2.clear();
        this.y = 0.0F;
        this.y2 = 0.0F;
        this.id_1400 = 0.0F;
    }

    private float id_9947(Deque queue) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ArrayList list = new ArrayList(queue);
        if (list.isEmpty()) {
            return 0.0F;
        }

        float list2 = (Float)list.get(0);

        for (int i = 1; i < list.size(); i++) {
            list2 = this.id_7951(list2, (Float)list.get(i));
            if (list2 < 1.0E-4F) {
                break;
            }
        }

        return list2;
    }

    private float id_7951(float list2, float list) {
        if (list2 < list) {
            float list3 = list2;
            list2 = list;
            list = list3;
        }

        int var7 = 0;

        while (Math.abs(list) > 1.0E-4F && var7++ < 10) {
            float list3 = list2 % list;
            list2 = list;
            list = list3;
        }

        return list2;
    }
}
