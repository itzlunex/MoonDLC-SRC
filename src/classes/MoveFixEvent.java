package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

public class MoveFixEvent extends Event implements ClientAccess {
    private float forward;
    private float strafe;
    private boolean jump;
    private boolean sneak;
    private boolean sprint;
    private double id_7057;

    public MoveFixEvent(float forward, float strafe, boolean jump, boolean sneak, boolean sprint) {
        this.forward = forward;
        this.strafe = strafe;
        this.jump = jump;
        this.sneak = sneak;
        this.sprint = sprint;
        this.id_7057 = 0.3;
    }

    public void correctMovement(float targetYaw, float playerYaw) {
        float forward = 0.0F;
        float strafe = 0.0F;
        double var5 = 0.0;
        float forward2 = 0.0F;
        float strafe2 = 0.0F;
        float var9 = 0.0F;
        float forward3 = 0.0F;
        float strafe3 = 0.0F;
        double var12 = 0.0;
        double var14 = 0.0;

        block1: {
            forward = this.getForward();
            strafe = this.getStrafe();
            var5 = MathHelper.wrapDegrees(Math.toDegrees(PlayerUtil.getMovementDirection(playerYaw, forward, strafe)));
            if (forward == 0.0F) {
                if (strafe == 0.0F) {
                    break block1;
                }
            }

            forward2 = 0.0F;
            strafe2 = 0.0F;
            var9 = 3.4028235E38F;
            forward3 = -1.0F;
            while (forward3 <= 1.0F) {
                strafe3 = -1.0F;
                loop3:
                while (strafe3 <= 1.0F) {
                    block2: {
                        if (strafe3 == 0.0F) {
                            if (forward3 == 0.0F) {
                                break block2;
                            }
                        }

                        var12 = MathHelper.wrapDegrees(Math.toDegrees(PlayerUtil.getMovementDirection(targetYaw, forward3, strafe3)));
                        var14 = Math.abs(var5 - var12);
                        if (var14 < var9) {
                            var9 = (float)var14;
                            forward2 = forward3;
                            strafe2 = strafe3;
                            strafe3++;
                            continue loop3;
                        }
                    }

                    strafe3++;
                }
                forward3++;
            }
            this.setForward(forward2);
            this.setStrafe(strafe2);
        }
    }

    public void correctMovement(float targetYaw) {
        if (mc.player != null) {
            this.correctMovement(targetYaw, mc.player.getYaw());
        }
    }

    public void setSprint(boolean sprint) {
        this.sprint = sprint;
    }

    public void setForward(float forward) {
        this.forward = forward;
    }

    public void setStrafe(float strafe) {
        this.strafe = strafe;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }

    public void setSneak(boolean sneak) {
        this.sneak = sneak;
    }

    public void id_6993(double var1) {
        this.id_7057 = var1;
    }

    public float getForward() {
        return this.forward;
    }

    public float getStrafe() {
        return this.strafe;
    }

    public double id_6997() {
        return this.id_7057;
    }

    public boolean isJump() {
        return this.jump;
    }

    public boolean isSneak() {
        return this.sneak;
    }

    public boolean isSprint() {
        return this.sprint;
    }
}
