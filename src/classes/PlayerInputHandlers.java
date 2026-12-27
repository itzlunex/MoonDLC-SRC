package us.m0vy.moondlc.m0vyguard;

public class PlayerInputHandlers extends HandlerList {
    private static final PlayerInputHandlers PLAYER_INPUT_HANDLERS = new PlayerInputHandlers();

    public static PlayerInputHandlers getInstance() {
        return PLAYER_INPUT_HANDLERS;
    }
}
