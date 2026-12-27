package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public final class ServerUtil implements ClientAccess {
    public static boolean id_3784;
    public static int id_4869;
    public static int id_4870;
    private static final int id_4871 = 732626635;
    private static final int id_4872 = -742700177;

    private ServerUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static boolean id_4875() {
        return isFunTime() || isSpooky() || isFunSky();
    }

    public static boolean isOnServer() {
        return isOnServer("sunw");
    }

    public static boolean id_3048() {
        return isOnServer("mineblaze") || isOnServer("dexland");
    }

    private static void id_4883(ArrayList priceMatches, String orig) {
        priceMatches.add(createPriceMatch(orig));
    }

    public static boolean id_4885() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return isOnServer("sunmc");
        }
    }

    public static boolean id_4887() {
        return isOnServer("holy")
            || isOnServer("holly")
            || isOnServer("playhw");
    }

    public static boolean isFunSky() {
        return isOnServer("funsky");
    }

    public static boolean id_4890() {
        int var4 = isOnServer("cherry.pizza") ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 27400;
        }

        return var4 != 0;
    }

    public static boolean id_4893() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return isFunTime() || id_4882() || isFunSky();
        }
    }

    public static boolean isOnServer(String address) {
        return getServerAddress().toLowerCase().contains(address.toLowerCase());
    }

    private static String detectAnticheat(String serverAddress, boolean var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        serverAddress = serverAddress.replace("-", "");
        ArrayList<PriceMatch> priceMatches = new ArrayList<>();
        String[] parts = new String[22];
        parts[0] = "legacy";
        parts[1] = "bars";
        parts[2] = "world";
        parts[3] = "best";
        parts[4] = "times";
        parts[5] = "time";
        parts[6] = "shine";
        parts[7] = "sky";
        parts[8] = "lands";
        parts[9] = "land";
        parts[10] = "trainer";
        parts[11] = "server";
        parts[12] = "blaze";
        parts[13] = "mine";
        parts[14] = "lord";
        parts[15] = "cube";
        parts[16] = "grief";
        parts[17] = "craft";
        parts[18] = "rise";
        parts[19] = "force";
        parts[20] = "project";
        parts[21] = "lite";
        String[] parts2 = parts;
        Arrays.stream(parts2).forEach(s -> id_4883(priceMatches, s));
        Arrays.stream(new PriceMatch[]{new PriceMatch("mc", "MC", "-MC"), new PriceMatch("hvh", "HVH", "-HVH"), new PriceMatch("pvp", "PVP", "PVP")}).forEach(priceMatches::add);
        if (mc.isInSingleplayer() && !var1) {
            serverAddress = "LocalHost";
        }

        if (id_4885()) {
            serverAddress = var1 ? "SR" : "SunRise";
        }

        if (id_4903()) {
            serverAddress = var1 ? "S-X" : "SaturnX";
        }

        if (isOnServer()) {
            serverAddress = var1 ? "SW" : "SunWay";
        }

        for (PriceMatch priceMatch : priceMatches) {
            if (serverAddress.contains(priceMatch.orig)) {
                if (var1) {
                    serverAddress = serverAddress.substring(0, 1).toUpperCase() + priceMatch.small;
                } else {
                    serverAddress = serverAddress.replace(priceMatch.orig, priceMatch.big);
                    serverAddress = serverAddress.substring(0, 1).toUpperCase() + serverAddress.substring(1);
                }

                return serverAddress;
            }
        }

        return serverAddress.substring(0, 1).toUpperCase() + serverAddress.substring(1);
    }

    public static String getServerAddress() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return mc.player != null && mc.player.networkHandler.getServerInfo() != null
                ? mc.player.networkHandler.getServerInfo().address
                : "single";
        }
    }

    public static boolean id_4910() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            BlockPos blockPos = mc.player.getBlockPos();
            Block block = mc.world.getBlockState(blockPos.down(1)).getBlock();
            Block block2 = mc.world.getBlockState(new BlockPos(blockPos.getX(), 0, blockPos.getZ())).getBlock();
            if (isFunTime() && mc.world.getDifficulty() == Difficulty.NORMAL) {
                return false;
            } else if (!isFunTime() && !isSpooky()) {
                return mc.world.getRegistryKey() != World.OVERWORLD ? false : block2 == Blocks.BEDROCK || block == Blocks.BEDROCK;
            } else {
                return block == Blocks.AIR || block2 == Blocks.AIR;
            }
        } else {
            return false;
        }
    }

    private static PriceMatch createPriceMatch(String orig) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return new PriceMatch(orig, orig.substring(0, 1).toUpperCase() + orig.substring(1), orig.substring(0, 1).toUpperCase());
    }

    public static boolean isFunTime() {
        return isOnServer("funtime") || isOnServer("playft");
    }

    public static boolean isSpooky() {
        return isOnServer("spooky");
    }

    public static String id_1029(boolean var0) {
        String serverAddress = getServerAddress();
        String[] parts = serverAddress.split("\\.");
        if (mc.isInSingleplayer()) {
            return detectAnticheat(serverAddress, var0);
        } else if (parts.length == 3) {
            return detectAnticheat(parts[1], var0);
        } else if (parts.length == 2) {
            return detectAnticheat(parts[0], var0);
        } else {
            return serverAddress.contains(":")
                ? serverAddress.split(":")[0]
                : serverAddress;
        }
    }

    public static boolean id_4903() {
        return isOnServer("saturn");
    }

    public static boolean id_4882() {
        int var4 = !isOnServer("reallyworld") && !isOnServer("playrw") ? 0 : 1;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 64521;
        }

        return var4 != 0;
    }

    public static void id_4919(int var0) {
        id_4869 = var0;
    }

    public static void id_4920(boolean var0) {
        id_3784 = var0;
    }
}
