package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.registry.Registries;

public class Cls_580 {
    private static Identifier id_9234;
    public static SoundEvent id_3823;
    private static Identifier id_5490;
    public static SoundEvent Cls_640;
    private static Identifier id_1363;
    public static SoundEvent id_9235;
    private static Identifier id_9236;
    public static SoundEvent id_9237;
    private static Identifier id_1683;
    public static SoundEvent id_9238;
    private static Identifier id_9239;
    public static SoundEvent id_9240;
    private static Identifier Cls_772;
    public static SoundEvent id_9241;
    private static Identifier id_9242;
    public static SoundEvent id_9243;
    private static Identifier id_3087;
    public static SoundEvent id_1908;
    private static Identifier id_3275;
    public static SoundEvent id_9244;
    private static Identifier id_9245;
    public static SoundEvent id_7291;
    private static Identifier id_8236;
    public static SoundEvent id_1111;
    private static Identifier id_2489;
    public static SoundEvent id_9246;
    private static Identifier id_9247;
    public static SoundEvent id_9248;
    private static Identifier id_7754;
    public static SoundEvent id_8303;
    private static Identifier id_9249;
    public static SoundEvent id_9250;
    private static Identifier id_9251;
    public static SoundEvent id_9252;
    private static Identifier id_7293;
    public static SoundEvent id_2663;
    private static Identifier id_9253;
    public static SoundEvent id_0632;
    private static Identifier id_4940;
    public static SoundEvent id_5195;
    private static Identifier Cls_258;
    public static SoundEvent id_9254;
    private static Identifier id_6544;
    public static SoundEvent id_9255;
    private static Identifier id_7105;
    public static SoundEvent id_2397;
    private static Identifier id_9256;
    public static SoundEvent id_9257;
    private static Identifier id_9258;
    public static SoundEvent id_9259;
    private static Identifier id_9260;
    public static SoundEvent id_9261;
    private static Identifier id_0330;
    public static SoundEvent id_6764;
    private static final int Cls_309 = -60474471;
    private static final int id_9262 = 529922540;

    private static void id_5683(String var0, int var1) {
    }

    private static void id_9266(String var0, int var1) {
    }

    private static void id_9274(String var0, int var1) {
    }

    private static void id_9277(String var0, int var1) {
    }

    private static String id_6279(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 297045749 ^ var2 - var5) + id_9262, 23) ^ Cls_309 + var5 * -1067490795);
        }

        return new String(var4);
    }

    public static void id_9272(SoundEvent var0, float var1, float var2) {
        if (var0 != null) {
            float var3 = ToggleSoundsModule.id_9283() != null && ToggleSoundsModule.id_9283().id_0007() ? ToggleSoundsModule.id_9283().id_8748.id_1840() / 100.0F : 1.0F;
            float var4 = Math.max(0.0F, var3 * Math.max(0.0F, var1));
            int var5 = (int)(var4 * 100.0F);
            if (var0 == id_9250) {
                id_9277("mewoww.wav", Math.max(1, (int)(var5 * 0.4F)));
            } else if (var0 == id_9246) {
                id_9274("module_enable_6.wav", var5);
            } else if (var0 == id_9248) {
            } else if (var0 == id_9261) {
                id_5683(
                    id_6279(
                        "\uf5e2巀㶾ꖰև鹹㈶噔\uf22f\ude2f",
                        Integer.reverse(-1108466457) ^ -1527929836,
                        -1430331736,
                        283722383
                    ),
                    var5
                );
            } else if (var0 == id_9257) {
                id_7638.id_9265("guicolorcl".concat("ose.wav"), var5);
            } else if (var0 == id_6764) {
                id_9266("hit4.wav", var5);
            } else {
                MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.master(var0, Math.max(0.01F, var2), var4));
            }
        }
    }

    public static void id_2662(SoundEvent var0) {
        id_9272(var0, 1.0F, 1.0F);
    }

    public static void id_9286(float var0) {
        id_9272(id_2397, 0.45F, var0);
    }

    public static void id_3035(SoundEvent var0) {
        id_9272(var0, 1.0F, 1.0F);
    }

    public static void Cls_632() {
        id_9286(1.0F);
    }

    public static void id_8885() {
        Registry.register(Registries.SOUND_EVENT, id_9234, id_3823);
        Registry.register(Registries.SOUND_EVENT, id_5490, Cls_640);
        Registry.register(Registries.SOUND_EVENT, id_1363, id_9235);
        Registry.register(Registries.SOUND_EVENT, id_9236, id_9237);
        Registry.register(Registries.SOUND_EVENT, id_1683, id_9238);
        Registry.register(Registries.SOUND_EVENT, id_9239, id_9240);
        Registry.register(Registries.SOUND_EVENT, Cls_772, id_9241);
        Registry.register(Registries.SOUND_EVENT, id_9242, id_9243);
        Registry.register(Registries.SOUND_EVENT, id_3087, id_1908);
        Registry.register(Registries.SOUND_EVENT, id_3275, id_9244);
        Registry.register(Registries.SOUND_EVENT, id_9245, id_7291);
        Registry.register(Registries.SOUND_EVENT, id_8236, id_1111);
        Registry.register(Registries.SOUND_EVENT, id_2489, id_9246);
        Registry.register(Registries.SOUND_EVENT, id_9247, id_9248);
        Registry.register(Registries.SOUND_EVENT, id_7754, id_8303);
        Registry.register(Registries.SOUND_EVENT, id_9249, id_9250);
        Registry.register(Registries.SOUND_EVENT, id_9251, id_9252);
        Registry.register(Registries.SOUND_EVENT, id_7293, id_2663);
        Registry.register(Registries.SOUND_EVENT, id_9253, id_0632);
        Registry.register(Registries.SOUND_EVENT, id_4940, id_5195);
        Registry.register(Registries.SOUND_EVENT, Cls_258, id_9254);
        Registry.register(Registries.SOUND_EVENT, id_6544, id_9255);
        Registry.register(Registries.SOUND_EVENT, id_7105, id_2397);
        Registry.register(Registries.SOUND_EVENT, id_9256, id_9257);
        Registry.register(Registries.SOUND_EVENT, id_9258, id_9259);
        Registry.register(Registries.SOUND_EVENT, id_9260, id_9261);
        Registry.register(Registries.SOUND_EVENT, id_0330, id_6764);
    }
}
