package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Scaffold", category = ModuleCategory.id_2773, desc = "Places blocks under you while moving")
public class ScaffoldModule extends ModuleBase {
    private static final double REACH_SQUARED = 4.5 * 4.5;

    private final Cls_214 rotate = new Cls_214(this, "Rotate").id_0305(true);
    private final Cls_214 autoSwitch = new Cls_214(this, "Auto Switch").id_0305(true);
    private final Cls_214 switchBack = new Cls_214(this, "Switch Back").id_0305(true);
    private final Cls_214 tower = new Cls_214(this, "Tower").id_0305(true);
    private final Cls_214 swing = new Cls_214(this, "Swing").id_0305(true);
    private final Cls_366 delay = new Cls_366(this, "Delay")
        .id_0154(0.0F)
        .id_0155(5.0F)
        .id_0156(1.0F)
        .id_0157(0.0F);
    private final Cls_255<Cls_024> onTick = this::handleTick;

    private int cooldown;
    private int floorY;

    @Override
    public void nt() {
        this.cooldown = 0;
        if (mc.field_1724 != null) {
            this.floorY = mc.field_1724.method_31478() - 1;
        }
    }

    private void handleTick(Cls_024 event) {
        if (mc.field_1724 == null || mc.field_1687 == null || mc.field_1761 == null || mc.field_1755 != null) {
            return;
        }

        int below = mc.field_1724.method_31478() - 1;
        boolean towering = this.tower.id_0179() && mc.field_1690.field_1903.method_1434() && !this.isMoving();
        if (mc.field_1724.method_24828() || towering || below < this.floorY) {
            this.floorY = below;
        }

        if (this.cooldown > 0) {
            this.cooldown--;
            return;
        }

        class_2338 target = new class_2338(mc.field_1724.method_31477(), this.floorY, mc.field_1724.method_31479());
        if (!this.isReplaceable(target)) {
            return;
        }

        class_3965 hit = this.findPlacement(target);
        int slot = this.findBlockSlot();
        if (hit != null && slot != -1) {
            this.place(hit, slot);
        }
    }

    private void place(class_3965 hit, int slot) {
        if (this.rotate.id_0179()) {
            class_243 delta = hit.method_17784().method_1020(mc.field_1724.method_33571());
            double horizontal = Math.sqrt(delta.field_1352 * delta.field_1352 + delta.field_1350 * delta.field_1350);
            float yaw = (float)Math.toDegrees(Math.atan2(delta.field_1350, delta.field_1352)) - 90.0F;
            float pitch = (float)-Math.toDegrees(Math.atan2(delta.field_1351, horizontal));
            Moondlc.getInstance()
                .getRotationHandler()
                .id_3495(new Cls_772(yaw, pitch), Cls_299.id_3496, 180.0F, 180.0F, 180.0F, Cls_294.id_3497);
        }

        int previous = mc.field_1724.method_31548().field_7545;
        mc.field_1724.method_31548().field_7545 = slot;
        boolean placed = mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, hit).method_23665();
        if (placed) {
            if (this.swing.id_0179()) {
                mc.field_1724.method_6104(class_1268.field_5808);
            }
            this.cooldown = Math.round(this.delay.id_0175());
        }
        if (this.switchBack.id_0179() || !placed) {
            mc.field_1724.method_31548().field_7545 = previous;
        }
    }

    /** Finds a face to place against for the target, or for a neighbour that would connect to it. */
    private class_3965 findPlacement(class_2338 target) {
        class_3965 direct = this.supportFor(target);
        if (direct != null) {
            return direct;
        }

        class_3965 best = null;
        double bestDistance = Double.MAX_VALUE;
        for (class_2350 side : class_2350.values()) {
            class_2338 step = target.method_10093(side);
            if (side == class_2350.field_11036 || !this.isReplaceable(step)) {
                continue;
            }
            class_3965 hit = this.supportFor(step);
            if (hit != null) {
                double distance = mc.field_1724.method_33571().method_1025(hit.method_17784());
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = hit;
                }
            }
        }
        return best;
    }

    private class_3965 supportFor(class_2338 pos) {
        for (class_2350 side : class_2350.values()) {
            class_2338 support = pos.method_10093(side);
            class_2680 state = mc.field_1687.method_8320(support);
            // Block entities (chests, furnaces...) would open instead of being placed against.
            if (state.method_45474() || state.method_31709() || state.method_26220(mc.field_1687, support).method_1110()) {
                continue;
            }
            class_2350 face = side.method_10153();
            class_243 point = class_243.method_24953(support)
                .method_1031(face.method_10148() * 0.5, face.method_10164() * 0.5, face.method_10165() * 0.5);
            if (mc.field_1724.method_33571().method_1025(point) <= REACH_SQUARED) {
                return new class_3965(point, face, support, false);
            }
        }
        return null;
    }

    private int findBlockSlot() {
        int selected = mc.field_1724.method_31548().field_7545;
        if (this.isUsableBlock(mc.field_1724.method_31548().method_5438(selected))) {
            return selected;
        }
        if (this.autoSwitch.id_0179()) {
            for (int slot = 0; slot < 9; slot++) {
                if (this.isUsableBlock(mc.field_1724.method_31548().method_5438(slot))) {
                    return slot;
                }
            }
        }
        return -1;
    }

    private boolean isUsableBlock(class_1799 stack) {
        return !stack.method_7960()
            && stack.method_7909() instanceof class_1747 item
            && !(item.method_7711() instanceof class_2346)
            && !item.method_7711().method_9564().method_31709()
            && item.method_7711().method_9564().method_26234(mc.field_1687, class_2338.field_10980);
    }

    private boolean isReplaceable(class_2338 pos) {
        return mc.field_1687.method_8320(pos).method_45474();
    }

    private boolean isMoving() {
        return mc.field_1724.field_3913.field_3905 != 0.0F || mc.field_1724.field_3913.field_3907 != 0.0F;
    }
}
