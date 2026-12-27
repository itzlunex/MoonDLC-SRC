package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public final class UserAvatar {
    private static Identifier avatarTexture = Identifier.of("moondlc", "textures/images/avatar.png");
    private static Identifier identifier;

    private UserAvatar() {
    }

    public static void id_7652() {
    }

    public static Identifier getIdentifier() {
        return identifier != null ? identifier : avatarTexture;
    }

    public static void setIdentifier(Identifier localProfileAvatarTexture) {
        identifier = localProfileAvatarTexture;
    }

    public static boolean id_8618() {
        return true;
    }
}
