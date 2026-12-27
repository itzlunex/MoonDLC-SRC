package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

@ModuleInfo(name = "Vehicle Control", category = ModuleCategory.MOVEMENT, desc = "Control your vehicle with increased speed and glide options")
public class VehicleControlModule extends ModuleBase {
    public final SliderSetting baseHorizontal = new SliderSetting(this, "Base Horizontal")
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(0.5F);
    public final SliderSetting baseVertical = new SliderSetting(this, "Base Vertical")
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(0.35F);
    public final BooleanSetting sprintSpeed = new BooleanSetting(this, "Sprint Speed").defaultValue(true);
    public final SliderSetting sprintHorizontal = new SliderSetting(this, "Sprint Horizontal", this::id_3616)
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(5.0F);
    public final SliderSetting sprintVertical = new SliderSetting(this, "Sprint Vertical", this::id_10627)
        .min(0.1F)
        .max(10.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    public final SliderSetting glide = new SliderSetting(this, "Glide")
        .min(-0.3F)
        .max(0.3F)
        .step(0.01F)
        .defaultValue(-0.15F);
    public final BooleanSetting mouseControl = new BooleanSetting(this, "Mouse Control").defaultValue(false);
    public final BooleanSetting noGlideOnSprint = new BooleanSetting(this, "No Glide On Sprint").defaultValue(false);
    public final BooleanSetting rehook = new BooleanSetting(this, "Rehook").defaultValue(false);
    public final SliderSetting unhookAfter = new SliderSetting(this, "Unhook After", this::id_10629)
        .min(1.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(4.0F);
    public final SliderSetting hookAfter = new SliderSetting(this, "Hook After", this::id_10630)
        .min(1.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(2.0F);
    private boolean id_10488 = false;
    private int id = -1;
    private boolean id_10631 = false;
    private int id_4000 = 0;
    private int id_10632 = 0;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_2310 = 281561645;
    private static final int id_10634 = 580829122;

    public VehicleControlModule() {
        PlayerInputHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler<MovementInputEvent>(1, this::updateId));
    }

    @Override
    public void onEnable() {
        ChatUtil.sendMessage(
            Text.of(
                "§e[VehicleControl] Use Shift Key to go down, Jump Key to go up."
            )
        );
        this.id_10488 = false;
        this.id = -1;
        this.id_4000 = 0;
        this.id_10632 = 0;
        this.id_10631 = false;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        this.id = -1;
        super.onDisable();
    }

    private boolean id_3616() {
        return !this.sprintSpeed.isEnabled();
    }

    private boolean id_10627() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.sprintSpeed.isEnabled();
        }
    }

    private void updateId(MovementInputEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.isEnabled()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                Entity vehicle = client.player.getVehicle();
                if (vehicle != null || this.id >= 0) {
                    boolean var4 = vehicle != null && (vehicle.isOnGround() || vehicle.isTouchingWater());
                    event.id_1468(event.id_5287() && var4);
                    if (event.id_5287()) {
                        this.id = -1;
                    }
                }
            }
        }
    }

    private boolean id_10630() {
        return !this.rehook.isEnabled();
    }

    private boolean id_10629() {
        return !this.rehook.isEnabled();
    }

    private void onTick(TickEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (mc.player != null && mc.world != null) {
            Entity vehicle = mc.player.getVehicle();
            if (vehicle == null) {
                this.id_10488 = false;
                this.tickRehook();
            } else {
                if (!this.id_10488) {
                    this.id_10488 = true;
                    ChatUtil.sendMessage(Text.of("§e[VehicleControl] Controlling vehicle: " + vehicle.getType().getName().getString()));
                }

                boolean var3 = mc.options.sprintKey.isPressed() && this.sprintSpeed.isEnabled();
                double var4 = var3 ? this.sprintHorizontal.getValue() : this.baseHorizontal.getValue();
                double y2 = var3 ? this.sprintVertical.getValue() : this.baseVertical.getValue();
                double var8 = mc.player.forwardSpeed == 0.0F && mc.player.sidewaysSpeed == 0.0F ? 0.0 : var4;
                if (this.mouseControl.isEnabled()) {
                    vehicle.setYaw(mc.player.getYaw());
                }

                boolean var10 = mc.options.sneakKey.isPressed()
                    || KeyNameUtil.isPressed(341)
                    || KeyNameUtil.isPressed(345);
                double y = 0.0;
                if (mc.options.jumpKey.isPressed()) {
                    y = y2;
                } else if (var10) {
                    y = -y2;
                } else if (!vehicle.isTouchingWater() && (!var3 || !this.noGlideOnSprint.isEnabled())) {
                    y = this.glide.getValue();
                }

                float movementForward = mc.player.input.movementForward;
                float movementSideways = mc.player.input.movementSideways;
                float var15 = this.mouseControl.isEnabled() ? mc.player.getYaw() : vehicle.getYaw();
                if (movementForward == 0.0F && movementSideways == 0.0F) {
                    vehicle.setVelocity(0.0, y, 0.0);
                } else {
                    if (movementForward != 0.0F) {
                        if (movementSideways > 0.0F) {
                            var15 += movementForward > 0.0F
                                ? -45.0F
                                : 45.0F;
                        } else if (movementSideways < 0.0F) {
                            var15 += movementForward > 0.0F
                                ? 45.0F
                                : -45.0F;
                        }

                        movementSideways = 0.0F;
                        movementForward = movementForward > 0.0F ? 1.0F : -1.0F;
                    }

                    double var16 = Math.sin(Math.toRadians(var15 + 90.0F));
                    double var18 = Math.cos(Math.toRadians(var15 + 90.0F));
                    double x = movementForward * var8 * var18 + movementSideways * var8 * var16;
                    double z = movementForward * var8 * var16 - movementSideways * var8 * var18;
                    vehicle.setVelocity(x, y, z);
                }

                this.tickRehook();
            }
        } else {
            this.id_10488 = false;
        }
    }

    private void tickRehook() {
        if (!this.rehook.isEnabled()) {
            this.id_4000 = 0;
            this.id_10632 = 0;
            this.id = -1;
            this.id_10631 = false;
        } else {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && client.world != null) {
                Entity vehicle = client.player.getVehicle();
                if (vehicle != null) {
                    this.id_4000++;
                    this.id_10632 = 0;
                    this.id_10631 = false;
                    if (this.id_4000 >= (int)this.unhookAfter.getValue()) {
                        this.id = vehicle.getId();
                        client.player.stopRiding();
                        this.id_4000 = 0;
                    }
                } else if (this.id != -1) {
                    this.id_10632++;
                    this.id_4000 = 0;
                    if (this.id_10632 >= (int)this.hookAfter.getValue()) {
                        Entity entity = client.world.getEntityById(this.id);
                        if (entity != null && !entity.isRemoved()) {
                            double var4 = client.player.squaredDistanceTo(entity);
                            double entityInteractionRange = client.player.getEntityInteractionRange();
                            if (var4 <= entityInteractionRange * entityInteractionRange) {
                                if (!this.id_10631) {
                                    client.interactionManager.interactEntity(client.player, entity, Hand.MAIN_HAND);
                                    this.id_10631 = true;
                                } else {
                                    client.player.startRiding(entity, true);
                                    this.id = -1;
                                }
                            } else {
                                ChatUtil.sendMessage(
                                    Text.of("§c[VehicleControl] Rehook failed: Vehicle too far away.")
                                );
                                this.id = -1;
                            }
                        } else {
                            ChatUtil.sendMessage(Text.of("§c[VehicleControl] Rehook failed: Vehicle is gone."));
                            this.id = -1;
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
}
