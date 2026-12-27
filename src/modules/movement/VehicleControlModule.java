package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "Vehicle Control", category = ModuleCategory.id_2773, desc = "Control your vehicle with increased speed and glide options")
public class VehicleControlModule extends ModuleBase {
    public final Cls_366 Cls_212 = new Cls_366(this, "Base Horizontal")
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(0.5F);
    public final Cls_366 id_10625 = new Cls_366(this, "Base Vertical")
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(0.35F);
    public final Cls_214 Cls_535 = new Cls_214(this, "Sprint Speed").id_0305(true);
    public final Cls_366 id_10626 = new Cls_366(this, "Sprint Horizontal", this::id_3616)
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(5.0F);
    public final Cls_366 id_5495 = new Cls_366(this, "Sprint Vertical", this::id_10627)
        .id_0154(0.1F)
        .id_0155(10.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    public final Cls_366 Cls_057 = new Cls_366(this, "Glide")
        .id_0154(-0.3F)
        .id_0155(0.3F)
        .id_0156(0.01F)
        .id_0157(-0.15F);
    public final Cls_214 id_8733 = new Cls_214(this, "Mouse Control").id_0305(false);
    public final Cls_214 id_10628 = new Cls_214(this, "SpeedModule Glide On Sprint").id_0305(false);
    public final Cls_214 Cls_372 = new Cls_214(this, "Rehook").id_0305(false);
    public final Cls_366 Cls_676 = new Cls_366(this, "Unhook After", this::id_10629)
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(4.0F);
    public final Cls_366 id_5668 = new Cls_366(this, "Hook After", this::id_10630)
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(2.0F);
    private boolean id_10488 = false;
    private int id_7953 = -1;
    private boolean id_10631 = false;
    private int id_4000 = 0;
    private int id_10632 = 0;
    private final Cls_255<Cls_024> Cls_684 = this::id_10633;
    private static final int id_2310 = 281561645;
    private static final int id_10634 = 580829122;

    public VehicleControlModule() {
        Cls_508.id_8485().id_2266(new Cls_775<Cls_270>(1, this::id_9365));
    }

    @Override
    public void nt() {
        id_0847.id_0848(
            Text.of(
                id_10636(
                    id_10637(
                        "澙\ud900请䑍㘧\ue0e1劙ཛྷ金ꯈ摗혬胤犅⽊餈䯂ш\uf67cꃞኁ콜륀毼⑾阴䃢㊇\uef1a太்쑮",
                        id_0964(174481375, 10),
                        -1087284824,
                        id_10638(-2099794505, 25)
                    ),
                    " to go down, Jump Key to go up."
                )
            )
        );
        this.id_10488 = false;
        this.id_7953 = -1;
        this.id_4000 = 0;
        this.id_10632 = 0;
        this.id_10631 = false;
        super.nt();
    }

    @Override
    public void nc() {
        this.id_7953 = -1;
        super.nc();
    }

    private static Text id_10632(String var0) {
        return Text.of(var0);
    }

    private boolean id_3616() {
        return !this.Cls_535.id_0179();
    }

    private boolean id_10627() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.Cls_535.id_0179();
        }
    }

    private void id_9365(Cls_270 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (this.id_0007()) {
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2.player != null) {
                Entity var3 = var2.player.getVehicle();
                if (var3 != null || this.id_7953 >= 0) {
                    boolean var4 = var3 != null && (var3.isOnGround() || var3.isTouchingWater());
                    var1.id_1468(var1.id_5287() && var4);
                    if (var1.id_5287()) {
                        this.id_7953 = -1;
                    }
                }
            }
        }
    }

    private boolean id_10630() {
        return !this.Cls_372.id_0179();
    }

    private static String id_10636(String var0, String var1) {
        return var0.concat(var1);
    }

    private boolean id_10629() {
        return !this.Cls_372.id_0179();
    }

    private void id_10633(Cls_024 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            Entity var2 = mc.player.getVehicle();
            if (var2 == null) {
                this.id_10488 = false;
                this.Cls_381();
            } else {
                if (!this.id_10488) {
                    this.id_10488 = true;
                    id_0847.id_0848(Text.of("§e[VehicleControl] Controlling vehicle: " + var2.getType().getName().getString()));
                }

                boolean var3 = mc.options.sprintKey.isPressed() && this.Cls_535.id_0179();
                double var4 = var3 ? this.id_10626.id_0175() : this.Cls_212.id_0175();
                double var6 = var3 ? this.id_5495.id_0175() : this.id_10625.id_0175();
                double var8 = mc.player.forwardSpeed == 0.0F && mc.player.sidewaysSpeed == 0.0F ? 0.0 : var4;
                if (this.id_8733.id_0179()) {
                    var2.setYaw(mc.player.getYaw());
                }

                boolean var10 = mc.options.sneakKey.isPressed()
                    || Cls_119.id_0080(341)
                    || Cls_119.id_0080(345);
                double var11 = 0.0;
                if (mc.options.jumpKey.isPressed()) {
                    var11 = var6;
                } else if (var10) {
                    var11 = -var6;
                } else if (!var2.isTouchingWater() && (!var3 || !this.id_10628.id_0179())) {
                    var11 = this.Cls_057.id_0175();
                }

                float var13 = mc.player.input.movementForward;
                float var14 = mc.player.input.movementSideways;
                float var15 = this.id_8733.id_0179() ? mc.player.getYaw() : var2.getYaw();
                if (var13 == 0.0F && var14 == 0.0F) {
                    var2.setVelocity(0.0, var11, 0.0);
                } else {
                    if (var13 != 0.0F) {
                        if (var14 > 0.0F) {
                            var15 += var13 > 0.0F
                                ? -45.0F
                                : 45.0F;
                        } else if (var14 < 0.0F) {
                            var15 += var13 > 0.0F
                                ? 45.0F
                                : -45.0F;
                        }

                        var14 = 0.0F;
                        var13 = var13 > 0.0F ? 1.0F : -1.0F;
                    }

                    double var16 = Math.sin(Math.toRadians(var15 + 90.0F));
                    double var18 = Math.cos(Math.toRadians(var15 + 90.0F));
                    double var20 = var13 * var8 * var18 + var14 * var8 * var16;
                    double var22 = var13 * var8 * var16 - var14 * var8 * var18;
                    var2.setVelocity(var20, var11, var22);
                }

                this.Cls_381();
            }
        } else {
            this.id_10488 = false;
        }
    }

    private static int id_0964(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private void Cls_381() {
        if (!this.Cls_372.id_0179()) {
            this.id_4000 = 0;
            this.id_10632 = 0;
            this.id_7953 = -1;
            this.id_10631 = false;
        } else {
            MinecraftClient var1 = MinecraftClient.getInstance();
            if (var1.player != null && var1.world != null) {
                Entity var2 = var1.player.getVehicle();
                if (var2 != null) {
                    this.id_4000++;
                    this.id_10632 = 0;
                    this.id_10631 = false;
                    if (this.id_4000 >= (int)this.Cls_676.id_0175()) {
                        this.id_7953 = var2.getId();
                        var1.player.stopRiding();
                        this.id_4000 = 0;
                    }
                } else if (this.id_7953 != -1) {
                    this.id_10632++;
                    this.id_4000 = 0;
                    if (this.id_10632 >= (int)this.id_5668.id_0175()) {
                        Entity var3 = var1.world.getEntityById(this.id_7953);
                        if (var3 != null && !var3.isRemoved()) {
                            double var4 = var1.player.squaredDistanceTo(var3);
                            double var6 = id_10641(var1.player);
                            if (var4 <= var6 * var6) {
                                if (!this.id_10631) {
                                    var1.interactionManager.interactEntity(var1.player, var3, Hand.MAIN_HAND);
                                    this.id_10631 = true;
                                } else {
                                    var1.player.startRiding(var3, true);
                                    this.id_7953 = -1;
                                }
                            } else {
                                id_0847.id_0848(
                                    id_10642(
                                        "§c[VehicleControl] Rehook failed: V"
                                            .concat(
                                                id_7631(
                                                    "壷\ueea1뱩珔Ƃ흀敼㣧캥鱮厘\ue189띇䔯ᢴ꺪籵㏘솉霉",
                                                    907963461,
                                                    -2068725731,
                                                    id_10286(1300281032, 29)
                                                )
                                            )
                                    )
                                );
                                this.id_7953 = -1;
                            }
                        } else {
                            id_0847.id_0848(id_10632("§c[VehicleControl] Rehook failed: Vehicle is gone."));
                            this.id_7953 = -1;
                        }
                    }
                } else {
                    this.id_4000 = 0;
                    this.id_10632 = 0;
                    this.id_10631 = false;
                }
            }
        }
    }

    private static int id_10638(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_10637(String var0, int var1, int var2, int var3) {
        return id_7631(var0, var1, var2, var3);
    }

    private static double id_10641(ClientPlayerEntity var0) {
        return var0.getEntityInteractionRange();
    }

    private static int id_10286(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static Text id_10642(String var0) {
        return Text.of(var0);
    }

    private static String id_6236(String var0, int var1, int var2, int var3) {
        return id_7631(var0, var1, var2, var3);
    }

    private static String[] id_10640(String var0) {
        return var0.split("\u0001\u001b", -1);
    }

    private static String id_7631(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1262396107 ^ var2 - var5) + id_10634, 16) ^ id_2310 + var5 * 1149153865);
        }

        return new String(var4);
    }
}
