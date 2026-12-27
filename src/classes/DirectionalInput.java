package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.PlayerInput;
import net.minecraft.client.input.Input;

public final class DirectionalInput {
    private boolean forward;
    private boolean backward;
    private boolean left;
    private boolean right;
    public static final DirectionalInput DIRECTIONAL_INPUT = new DirectionalInput(false, false, false, false);
    public static final DirectionalInput DIRECTIONAL_INPUT2 = new DirectionalInput(true, false, false, false);
    public static final DirectionalInput DIRECTIONAL_INPUT3 = new DirectionalInput(false, true, false, false);
    public static final DirectionalInput DIRECTIONAL_INPUT4 = new DirectionalInput(false, false, true, false);
    public static final DirectionalInput DIRECTIONAL_INPUT5 = new DirectionalInput(false, false, false, true);

    public DirectionalInput(float var1, float var2) {
        this(var1 > 0.0F, var1 < 0.0F, var2 > 0.0F, var2 < 0.0F);
    }

    public DirectionalInput(PlayerInput playerInput) {
        this(playerInput.forward(), playerInput.backward(), playerInput.left(), playerInput.right());
    }

    public DirectionalInput(Input input) {
        this(((PlayerInputConvertible)input).id_5538());
    }

    public DirectionalInput(boolean forward, boolean backward, boolean left, boolean right) {
        this.forward = forward;
        this.backward = backward;
        this.left = left;
        this.right = right;
    }

    public boolean id_5539(Object object) {
        if (this == object) {
            int var9 = 1;
            if (LauncherSession.getStateCode() == 0) {
                var9 = 1 ^ '謠';
            }

            return var9 != 0;
        } else {
            return !(object instanceof DirectionalInput directionalInput) ? false : this.forward == directionalInput.forward && this.backward == directionalInput.backward && this.left == directionalInput.left && this.right == directionalInput.right;
        }
    }

    public boolean isLeft() {
        return this.left;
    }

    public int id_5540() {
        int var1 = Boolean.hashCode(this.forward);
        var1 = 31 * var1 + Boolean.hashCode(this.backward);
        var1 = 31 * var1 + Boolean.hashCode(this.left);
        var1 = 31 * var1 + Boolean.hashCode(this.right);
        int var9 = var1;
        if (LauncherSession.getStateCode() == 0) {
            var9 = var1 ^ 8968;
        }

        return var9;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public boolean isRight() {
        return this.right;
    }

    public void setForward(boolean forward) {
        this.forward = forward;
    }

    public boolean id_3899() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return this.forward || this.backward || this.left || this.right;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public boolean isBackward() {
        return this.backward;
    }

    public void setBackward(boolean backward) {
        this.backward = backward;
    }

    public boolean isForward() {
        return this.forward;
    }
}
