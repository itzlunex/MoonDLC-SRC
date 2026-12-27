package us.m0vy.moondlc.m0vyguard;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.mixin.accessors.PlayerListEntryAccessor;

public class SkinCommand {
    public static Supplier supplier;
    public static boolean id_0917;
    private static final int Cls_811 = -2065077904;
    private static final int id_6053 = -1638331420;

    public static Supplier getSupplier() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return id_0917 ? supplier : null;
        }
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.create("skin", SkinCommand::id_10011).argument("action", p -> computeParameterBuilder((ParameterBuilder)p)).argument("name", p -> id_10013((ParameterBuilder)p)).handler(this::execute).build();
    }

    private void execute(CommandContext commandContext) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        String arguments = (String)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        if ("off".equalsIgnoreCase(arguments)) {
            if (!id_0917) {
                ChatUtil.sendMessage(Text.of("Skin already reset!"));
            } else {
                supplier = null;
                id_0917 = false;
                SkinStorage.getInstance().save(null);
                ChatUtil.sendMessage(Text.of("Skin successfully reset!"));
            }
        } else if ("set".equalsIgnoreCase(arguments)) {
            if (arguments2 == null || arguments2.trim().isEmpty()) {
                ChatUtil.addMessage(Text.of("Please specify a skin name!"));
                return;
            }

            try {
                supplier = computeSupplier(arguments2);
                id_0917 = true;
                SkinStorage.getInstance().save(arguments2);
                ChatUtil.sendMessage(Text.of("Skin set: " + arguments2));
            } catch (Exception exception) {
                ChatUtil.addMessage(
                    Text.of(
                        "Failed to set skin"
                    )
                );
            }
        }
    }

    private static void id_10013(ParameterBuilder p) {
        p.optional();
    }

    private static void id_10011(CommandBuilder commandBuilder) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        commandBuilder.description("Manage custom skin");
    }

    private static void computeParameterBuilder(ParameterBuilder p) {
        p.computeParameterBuilder("off", "set");
    }

    public static Supplier computeSupplier(String name) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        UUID uuid = new OfflineUuidUtil().uuidByName(name);
        if (uuid == null) {
            uuid = OfflinePlayerUuid.nameUUIDFromBytes(name);
        }

        MinecraftClient client = MinecraftClient.getInstance();
        ProfileResult profile = client.getSessionService().fetchProfile(uuid, false);
        GameProfile profile2 = profile == null ? null : profile.profile();
        if (profile2 == null) {
            profile2 = new GameProfile(uuid, name);
        }

        return PlayerListEntryAccessor.callTexturesSupplier(profile2);
    }
}
