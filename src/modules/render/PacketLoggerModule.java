package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2868;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2828.class_2831;

@ModuleInfo(name = "Packet Logger", category = ModuleCategory.Cls_213, desc = "Logs outgoing packets to chat/console for debugging")
public class PacketLoggerModule extends ModuleBase {
    private long id_8367 = 0L;
    private int id_8368 = 0;
    private final Cls_255<Cls_729> id_8369 = this::id_8370;
    private static final int Cls_049 = 2048053497;
    private static final int id_3739 = -1591532940;

    @Override
    public void nt() {
        id_8373(
            this,
            "Packet Logger Enable"
                .concat(id_8039("횄蔈煌ⷾ首瑘•鳥䢼❿鍿伦㮙鞢䈘㸎\ueae5䚨㕺\ue132巪ৗ\ue5c4", 249925583, 1945732523, id_8374(718701040) ^ 1066981735))
        );
        this.id_8368 = 0;
        this.id_8367 = System.currentTimeMillis();
    }

    private static String[] id_3443(String var0) {
        return var0.split("\u0006\u0010", -1);
    }

    private static String[] nh397gtmjde6xe(String var0) {
        return var0.split("\u0004\u001f", -1);
    }

    private static String id_8039(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -286448997 ^ var2 ^ var5 * 640279335 ^ Cls_049, 25) ^ id_3739);
        }

        return new String(var4);
    }

    private void id_8370(Cls_729 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        class_2596 var2 = var1.id_2280();
        long var3 = System.currentTimeMillis();
        if (var3 - this.id_8367 > (40L)) {
            this.id_8368++;
        }

        this.id_8367 = var3;
        String var5 = null;
        if (var2 instanceof class_2828 var6) {
            String var13 = "Move";
            if (var2 instanceof class_2830) {
                var13 = "Move.Full";
            } else if (var2 instanceof class_2831) {
                var13 = "Move.Look";
            } else if (var2 instanceof class_2829) {
                var13 = "Move.Pos";
            }

            boolean var14 = var6.method_36171();
            boolean var15 = var6.method_36172();
            StringBuilder var16 = new StringBuilder(String.format("[Tick %d] %s -> ", this.id_8368, var13));
            if (var14) {
                var16.append(String.format("Pos(%.4f, %.4f, %.4f) ", var6.method_12269(0.0), var6.method_12268(0.0), var6.method_12274(0.0)));
            }

            if (var15) {
                float var17 = var6.method_12271(0.0F);
                float var18 = var6.method_12270(0.0F);
                float var19 = class_3532.method_15393(var17 - mc.field_1724.field_5982);
                float var20 = var18 - mc.field_1724.field_6004;
                var16.append(String.format("Rot(Y:%.4f, P:%.4f) Delta(dY:%.4f, dP:%.4f) ", var17, var18, var19, var20));
            }

            var16.append(String.format("Ground: %b", var6.method_12273()));
            var5 = var16.toString();
        } else if (var2 instanceof class_2824) {
            var5 = String.format("[Tick %d] INTERACT_ENTITY", this.id_8368);
        } else if (var2 instanceof class_2885 var7) {
            class_3965 var23 = var7.method_12543();
            class_2338 var24 = var23.method_17777();
            String var27 = "[Tick %d] INTERACT_BLOCK -> Pos(%d, %d, %d) Face(%s) Hand(%s)";
            Object[] var10001 = new Object[6];
            var10001[0] = this.id_8368;
            var10001[1] = var24.method_10263();
            var10001[2] = var24.method_10264();
            var10001[3] = var24.method_10260();
            var10001[4] = var23.method_17780().name();
            var10001[5] = var7.method_12546().name();
            var5 = String.format(var27, var10001);
        } else if (var2 instanceof class_2848 var8) {
            var5 = String.format("[Tick %d] COMMAND -> %s", this.id_8368, var8.method_12365().name());
        } else if (var2 instanceof class_2879 var9) {
            var5 = String.format("[Tick %d] SWING -> Hand(%s)", this.id_8368, var9.method_12512().name());
        } else if (var2 instanceof class_2846 var10) {
            var5 = String.format(
                "[Tick %d] ACTION -> %s on Pos(%d, %d, %d)",
                this.id_8368,
                var10.method_12363().name(),
                var10.method_12362().method_10263(),
                var10.method_12362().method_10264(),
                var10.method_12362().method_10260()
            );
        } else if (var2 instanceof class_2886 var11) {
            var5 = String.format("[Tick %d] INTERACT_ITEM -> Hand(%s)", this.id_8368, var11.method_12551().name());
        } else if (var2 instanceof class_2868 var12) {
            var5 = String.format("[Tick %d] HELD_ITEM_CHANGE -> Slot %d", this.id_8368, var12.method_12442());
        }

        if (var5 != null) {
            System.out.println(var5);
            this.id_8376(var5);
        }
    }

    private void id_8376(String var1) {
        if (mc.field_1724 != null) {
            mc.field_1724.method_7353(class_2561.method_30163("§8[§bLogger§8] §f" + var1), false);
        }
    }

    private static String id_8378(String var0, int var1, int var2, int var3) {
        return id_8039(var0, var1, var2, var3);
    }

    private static void id_8373(PacketLoggerModule var0, String var1) {
        var0.id_8376(var1);
    }

    private static int id_8374(int var0) {
        return Integer.reverse(var0);
    }
}
