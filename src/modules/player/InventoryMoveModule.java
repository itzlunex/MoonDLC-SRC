package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.util.InputUtil.Key;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "InventoryMove", category = ModuleCategory.id_2774, desc = "Lets you move while inventory screens are open")
public class InventoryMoveModule extends ModuleBase {
    private final Cls_214 id_3803 = new Cls_214(this, "Move In Inventory").id_0305(true);
    private final Cls_214 id_1872 = new Cls_214(this, "Move In Click GUI").id_0305(true);
    private final Deque Cls_778 = new ArrayDeque();
    private Cls_064 id_8976 = Cls_064.id_1316;
    private KeyBinding[] id_1377;
    private static InventoryMoveModule id_8977;
    private final Cls_255<Cls_024> id_8978 = this::id_8979;
    private final Cls_255<Cls_729> id_6172 = this::id_8980;
    private static final int id_0999 = -1368039688;
    private static final int id_7103 = 1343052403;

    public InventoryMoveModule() {
        id_8977 = this;
    }

    @Override
    public void nt() {
        if (!Cls_834.id_0025()) {
            this.Cls_778.clear();
            this.id_8976 = Cls_064.id_1316;
            this.id_8983();
            return;
        }

        throw null;
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_8984();
        this.id_8976 = Cls_064.id_1316;
        id_8562(this);
    }

    private static boolean id_8985(Cls_214 var0) {
        return var0.id_0179();
    }

    public boolean id_1277() {
        return false;
    }

    private void id_8980(Cls_729 var1) {
        if (mc.player != null && var1.id_2280() instanceof ClickSlotC2SPacket var2) {
            if (this.id_8986() && (this.id_7321() || this.id_8976 != Cls_064.id_1316)) {
                this.Cls_778.addLast(var2);
                var1.id_4322();
                this.id_8976 = Cls_064.Cls_102;
                this.id_8983();
            }
        }
    }

    private void id_8979(Cls_024 var1) {
        if (mc.player != null) {
            if (mc.world != null) {
                if (!this.id_8986()) {
                    if (!this.Cls_778.isEmpty()) {
                        this.id_8984();
                        this.id_8976 = Cls_064.id_1316;
                    }
                }

                if (this.id_8976 == Cls_064.Cls_102) {
                    this.id_8983();
                    this.id_8976 = Cls_064.Cls_168;
                    return;
                }

                if (this.id_8976 == Cls_064.Cls_168) {
                    this.id_8984();
                    this.id_8976 = Cls_064.id_1316;
                }

                if (!this.id_6405()) {
                    if (mc.currentScreen != null) {
                        this.id_8983();
                    }
                } else {
                    this.id_8989();
                }

                return;
            }
        }

        this.Cls_778.clear();
        this.id_8976 = Cls_064.id_1316;
        this.id_8983();
    }

    public static InventoryMoveModule id_3545() {
        return id_8977;
    }

    private boolean id_7321() {
        if (!id_8079()) {
            Cls_834.id_0022();
        }

        return mc.player != null
            && mc.player.input != null
            && (mc.player.input.movementForward != 0.0F || mc.player.input.movementSideways != 0.0F);
    }

    private boolean id_8986() {
        return mc.currentScreen instanceof HandledScreen && !(mc.currentScreen instanceof CreativeInventoryScreen) && !(mc.currentScreen instanceof AnvilScreen);
    }

    private void id_8983() {
        this.id_8990();
        if (this.id_1377 != null) {
            for (KeyBinding var4 : this.id_1377) {
                var4.setPressed(false);
            }
        }
    }

    private void id_8990() {
        if (this.id_1377 == null) {
            if (mc.options != null) {
                KeyBinding[] var10001 = new KeyBinding[6];
                var10001[0] = mc.options.forwardKey;
                var10001[1] = mc.options.backKey;
                var10001[2] = mc.options.leftKey;
                var10001[3] = mc.options.rightKey;
                var10001[4] = mc.options.jumpKey;
                var10001[5] = mc.options.sprintKey;
                this.id_1377 = var10001;
            }
        }
    }

    private void id_8989() {
        this.id_8990();
        if (this.id_1377 != null) {
            long var1 = mc.getWindow().getHandle();

            for (KeyBinding var6 : this.id_1377) {
                var6.setPressed(InputUtil.isKeyPressed(var1, id_8991(var6).getCode()));
            }
        }
    }

    private void id_8984() {
        if (!this.Cls_778.isEmpty()) {
            if (mc.getNetworkHandler() == null) {
                this.Cls_778.clear();
                Moondlc.id_0872
                    .warn(
                        id_7566(
                            "糽昹ଘⱡ텼渚龫肃ꗥ亸珗ᔯ㸉⌝쑮\ue94b銭럀墒緼曛ࠡⴱ혂id_8992鱚膺\uaafa侅热ᗄ㻕‼씄\uee78錂둟妱䊌柧id_8993ⷋ휶\uf84a鵱虴ꭒ䳮熇᫥㿯\u20c5쨢\uef16途딶幙䎩撍ঞ㋹\ud7c9蘆\ue27e蜐ꡣ䴋皷᮳㲕⇹쫇\uec28鄴먒彨䁉教",
                            902592005,
                            838986768,
                            id_8719(1653102055, 28)
                        )
                    );
            } else {
                ClickSlotC2SPacket var1;
                while ((var1 = (ClickSlotC2SPacket)this.Cls_778.pollFirst()) != null) {
                    id_8666(this, var1);
                }
            }
        }
    }

    private void id_8994(Packet var1) {
        if (mc.getNetworkHandler() != null) {
            boolean var2 = Cls_768.id_4385;
            Cls_768.id_4385 = true;

            try {
                mc.getNetworkHandler().sendPacket(var1);
            } catch (RuntimeException var9) {
                Moondlc.id_0872.error("Failed to send a delayed inventory packet", var9);
            } finally {
                Cls_768.id_4385 = var2;
            }
        }
    }

    private static boolean id_8079() {
        return Cls_834.id_0021();
    }

    private static void id_8562(InventoryMoveModule var0) {
        var0.id_8983();
    }

    private static String id_7566(String var0, int var1, int var2, int var3) {
        return id_8995(var0, var1, var2, var3);
    }

    private static String id_7249(String var0, int var1, int var2, int var3) {
        return id_8995(var0, var1, var2, var3);
    }

    private static Key id_8991(KeyBinding var0) {
        return var0.getDefaultKey();
    }

    private static boolean id_5006(Cls_214 var0) {
        return var0.id_0179();
    }

    private static int id_8719(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_8666(InventoryMoveModule var0, Packet var1) {
        var0.id_8994(var1);
    }

    private static String id_8995(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -656298541 ^ var2 - var5) + id_7103, 11) ^ id_0999 + var5 * -1749228263);
        }

        return new String(var4);
    }

    private boolean id_6405() {
        if (mc.currentScreen != null && !(mc.currentScreen instanceof ChatScreen) && !(mc.currentScreen instanceof SignEditScreen) && !(mc.currentScreen instanceof AnvilScreen)) {
            boolean var1 = this.id_8986() && id_8985(this.id_3803);
            boolean var2 = mc.currentScreen instanceof Cls_716 && id_5006(this.id_1872);
            return var1 || var2;
        } else {
            return false;
        }
    }

    private static String[] bvpmxikjiqn7d(String var0) {
        return var0.split("\u0006\u0014", -1);
    }
}
