package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.PlayerInput;

public class MovementInputEvent {
    private final PlayerInput playerInput;
    private boolean id_5285;
    private boolean id_3756;
    private DirectionalInput directionalInput;

    public MovementInputEvent(PlayerInput playerInput, boolean var2, boolean var3, DirectionalInput directionalInput) {
        this.playerInput = playerInput;
        this.id_5285 = var2;
        this.id_3756 = var3;
        this.directionalInput = directionalInput;
    }

    public boolean id_5287() {
        return this.id_3756;
    }

    public void id_1468(boolean var1) {
        this.id_3756 = var1;
    }

    public DirectionalInput getDirectionalInput() {
        return this.directionalInput;
    }

    public void id_5289(boolean var1) {
        this.id_5285 = var1;
    }

    public boolean id_5290() {
        return this.id_5285;
    }

    public PlayerInput getPlayerInput() {
        return this.playerInput;
    }
}
