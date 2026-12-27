package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class ModuleManager {
    private final List<IModule> modules = new ArrayList<>();
    private final Map<Class<?>, IModule> moduleMap = new HashMap<>();
    private final EventListener<TickEvent> tickListener;
    private final EventListener<Render2DEvent> render2DListener;
    private final EventListener<KeyEvent> keyListener = this::onKey;
    private final EventListener<MouseButtonEvent> mouseButtonListener = this::onMouseButton;
    private static final int id_5040 = -1600718107;
    private static final int id_5041 = 886034505;

    public ModuleManager(EventListener tickListener, EventListener render2DListener) {
        this.tickListener = tickListener;
        this.render2DListener = render2DListener;
        Moondlc.getInstance().getEventManager().register(this);
    }

    public EventListener getMouseButtonListener() {
        return this.mouseButtonListener;
    }

    public void Cls_222() {
        this.register(new ToggleSoundsModule());
        this.register(new CriticalsModule());
        this.register(AuraModule.getInstance());
        this.register(new HitboxModule());
        this.register(AutoTrapModule.getInstance());
        this.register(AutoWebModule.getInstance());
        this.register(new ScaffoldModule());
        this.register(AutoTotemModule.nbo());
        this.register(new AutoArmorModule());
        this.register(new AutoGAppleModule());
        this.register(new AimAssistModule());
        this.register(new BacktrackModule());
        this.register(new CrystalTapModule());
        this.register(new AnchorTapModule());
        this.register(new VelocityModule());
        this.register(new CrystalOptimizerModule());
        this.register(new NukerModule());
        this.register(new ReplacerModule());
        this.register(new AutoPotionModule());
        this.register(new TriggerBotModule());
        this.register(new ShiftTapModule());
        this.register(new NoPushModule());
        this.register(new NoDelayModule());
        this.register(new SprintModule());
        this.register(new StrafeModule());
        this.register(new InventoryMoveModule());
        this.register(new AirJumpModule());
        this.register(new AirStuckModule());
        this.register(new NoWebModule());
        this.register(new JesusModule());
        this.register(new NoSlowModule());
        this.register(new HighJumpModule());
        this.register(new NoFallModule());
        this.register(new FlyModule());
        this.register(new SpeedModule());
        this.register(new DashModule());
        this.register(new SpiderModule());
        this.register(new NoClipModule());
        this.register(new TargetStrafeModule());
        this.register(new AuraModule());
        this.register(new ElytraBoosterModule());
        this.register(new ElytraHelperModule());
        this.register(new ElytraMotionModule());
        this.register(new TridentBoostModule());
        this.register(new VehicleControlModule());
        this.register(new VehicleBoostModule());
        this.register(new BoatTpModule());
        this.register(new TimerModule());
        this.register(new AutoToolModule());
        this.register(new MultiTaskModule());
        this.register(new AutoLeaveModule());
        this.register(new SlotLockerModule());
        this.register(new BlinkModule());
        this.register(new FakeLagModule());
        this.register(new ClickPearlModule());
        this.register(new ElytraSwapModule());
        this.register(new NoDesyncModule());
        this.register(new UpwardPearlModule());
        this.register(new FakePlayerModule());
        this.register(new PacketLoggerModule());
        this.register(new PhysicsAuditorModule());
        this.register(new AutoRespawnModule());
        this.register(new ChestStealerModule());
        this.register(new FastBreakModule());
        this.register(new AutoMessageModule());
        this.register(new TapeMouseModule());
        this.register(new DeathCoordsModule());
        this.register(new NoServerPackModule());
        this.register(new NightVisionModule());
        this.register(new NoHurtCamModule());
        this.register(new CameraClipModule());
        this.register(new ExtraTabModule());
        this.register(new FreeCamModule());
        this.register(new FreeLookModule());
        this.register(new AspectRatioModule());
        this.register(new SeeInvisiblesModule());
        this.register(new ViewModelModule());
        this.register(new HitSoundModule());
        this.register(new KillSoundModule());
        this.register(new F5ControllerModule());
        this.register(new DamageMarkersModule());
        this.register(new AnimationModule());
        this.register(new ItemPhysicModule());
        this.register(new SmoothTabModule());
        this.register(new SmoothCameraModule());
        this.register(new StreamSpoofModule());
        this.register(new VisualRangeModule());
        this.register(new TracersModule());
        this.register(new LogoutSpotModule());
        this.register(new CrossHairModule());
        this.register(new HatModule());
        this.register(new HitMarkerModule());
        this.register(new InventorySorterModule());
        this.register(new HitParticlesModule());
        this.register(new HitBubblesModule());
        this.register(new BlockESPModule());
        this.register(new BlockHighlightModule());
        this.register(new ESPModule());
        this.register(new JumpCirclesModule());
        this.register(new FriendRenderModule());
        this.register(new OutlinesModule());
        this.register(TargetEspModule.getInstance());
        this.register(new PredictionsModule());
        this.register(new SkyShaderModule());
        this.register(new PearlParticlesModule());
        this.register(new HitColorModule());
        this.register(new ArrowsModule());
        this.register(new AmbienceModule());
        this.register(new CustomFogModule());
        this.register(new MotionBlurModule());
        this.register(new NametagsModule());
        this.register(new RemovalsModule());
        this.register(new SwingAnimationModule());
        this.register(new XRayModule());
        this.register(new ClickEffectModule());
        this.register(new TotemParticleModule());
        this.register(new FireFlyModule());
        this.register(new ClickGUIModule());
        this.register(new ModernClickGUIModule());
        this.register(new ChamsModule());
        this.register(new ItemChamsModule());
        this.register(new EchoHandModule());
        this.register(new FlameHandsModule());
        this.register(new JumpEffectModule());
        this.register(new TotemAnimationModule());
        this.register(new PositionRenderModule());
        this.register(new KillEffectsModule());
        this.register(new TrailsModule());
        this.register(new DashTrailModule());
        this.register(new CapesModule());
        this.register(new AntiTrapModule());
        this.register(new IgnoreEntityModule());
        this.register(new NitroFireworkModule());
        this.register(new HUDModule());
        this.register(new M3DCubeModule());
        this.register(new FallingStarsModule());
        this.register(new WorldParticlesModule());
        this.register(new CometsModule());
        this.register(new FireworkESPModule());
        this.register(new FragEffectsModule());
        this.register(new ItemESPModule());
        this.register(new LineGlyphsModule());
        this.register(new WaypointsModule());
        this.register(new WingsModule());
        this.register(new OptimizationModule());
        this.register(new MouseTweaksModule());
        this.register(new ClickFriendModule());
        this.register(new ProtectModule());
        this.register(new AnticheatDetectModule());
        this.register(new AntiBotModule());
        this.register(new DisablerModule());
        this.register(new TrapEscaperModule());
        this.register(SwordReplaceModule.getInstance());
    }

    public void id_5074() {
        for (IModule module : this.modules) {
            if (module.getInfo().enabledByDefault()) {
                module.enable();
            }
        }
    }

    public IModule getModule(Class moduleClass) {
        return this.modules.stream().filter(m -> id_5075(moduleClass, m)).findFirst().orElseGet(() -> this.id_2207(moduleClass));
    }

    private void onKey(KeyEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (MinecraftClient.getInstance().currentScreen == null) {
            for (IModule module : this.getModules()) {
                if (module.getKey() == event.getKey() && module.getKey() != -1 && module.getKey() != 0) {
                    if (module.id_1408()) {
                        if (event.getAction() == 1) {
                            module.setEnabledSilently(true);
                        } else if (event.getAction() == 0) {
                            module.setEnabledSilently(false);
                        }
                    } else if (event.getAction() == 1) {
                        module.toggle();
                    }
                }
            }
        }
    }

    private void onMouseButton(MouseButtonEvent event) {
        if (MinecraftClient.getInstance().currentScreen == null) {
            int button = event.getButton();
            int var3 = button >= 0 && button <= 7 ? button - 100 : button;

            for (IModule module : this.getModules()) {
                int key = module.getKey();
                if ((key == var3 || key == button || key == button - 100) && key != -1 && key != 0) {
                    if (module.id_1408()) {
                        if (event.getAction() == 1) {
                            module.setEnabledSilently(true);
                        } else if (event.getAction() == 0) {
                            module.setEnabledSilently(false);
                        }
                    } else if (event.getAction() == 1) {
                        module.toggle();
                    }
                }
            }
        }
    }

    private static ModuleNotFoundException createException(String simpleName) {
        return new ModuleNotFoundException(simpleName);
    }

    private static boolean id_5080(String text, IModule m) {
        return m.getName().replace(" ", "").equalsIgnoreCase(text.replace(" ", "")) || m.getName().equalsIgnoreCase(text);
    }

    public void register(ModuleBase module) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (module != null) {
            this.modules.add(module);
        }
    }

    private static boolean id_5075(Class moduleClass, IModule m) {
        return m.getClass().equals(moduleClass);
    }

    public List<IModule> getModules() {
        return this.modules;
    }

    public EventListener getTickListener() {
        return this.tickListener;
    }

    private static IModule computeModule(Class type) {
        try {
            return (IModule)type.getDeclaredConstructor().newInstance();
        } catch (Exception exception) {
            throw new ModuleNotFoundException(type.getSimpleName());
        }
    }

    public EventListener getKeyListener() {
        return this.keyListener;
    }

    public EventListener getRender2DListener() {
        return this.render2DListener;
    }

    public IModule orElseThrow(String simpleName) {
        return this.modules.stream().filter(m -> id_5080(simpleName, m)).findFirst().orElseThrow(() -> createException(simpleName));
    }

    private IModule id_2207(Class moduleClass) {
        return this.moduleMap.computeIfAbsent(moduleClass, ModuleManager::computeModule);
    }
}
