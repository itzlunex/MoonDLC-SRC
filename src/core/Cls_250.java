package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class Cls_250 {
    private final List<IModule> id_3679 = new ArrayList<>();
    private final Map<Class<?>, IModule> Cls_078 = new HashMap<>();
    private final Cls_255<Cls_024> id_5035;
    private final Cls_255<Cls_021> id_5036;
    private final Cls_255<Cls_757> Cls_422 = this::id_5037;
    private final Cls_255<Cls_548> id_5038 = this::id_5039;
    private static final int id_5040 = -1600718107;
    private static final int id_5041 = 886034505;

    public Cls_250(Cls_255 var1, Cls_255 var2) {
        this.id_5035 = var1;
        this.id_5036 = var2;
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    public Cls_255 id_5044() {
        return this.id_5038;
    }

    public void Cls_222() {
        this.id_5045(new ToggleSoundsModule());
        this.id_5045(new CriticalsModule());
        this.id_5045(AuraModule.id_4217());
        this.id_5045(new HitboxModule());
        this.id_5045(AutoTrapModule.id_4671());
        this.id_5045(AutoWebModule.id_5046());
        this.id_5045(new ScaffoldModule());
        id_5047(this, AutoTotemModule.nbo());
        this.id_5045(new AutoArmorModule());
        id_5048(this, new AutoGAppleModule());
        id_5049(this, new AimAssistModule());
        id_5050(this, new BacktrackModule());
        this.id_5045(new CrystalTapModule());
        this.id_5045(new AnchorTapModule());
        this.id_5045(new VelocityModule());
        this.id_5045(new CrystalOptimizerModule());
        this.id_5045(new NukerModule());
        id_3349(this, new ReplacerModule());
        id_5051(this, new AutoPotionModule());
        id_1199(this, new TriggerBotModule());
        this.id_5045(new ShiftTapModule());
        this.id_5045(new NoPushModule());
        this.id_5045(new NoDelayModule());
        id_0616(this, new SprintModule());
        id_2591(this, new StrafeModule());
        this.id_5045(new InventoryMoveModule());
        this.id_5045(new AirJumpModule());
        this.id_5045(new AirStuckModule());
        id_5052(this, new NoWebModule());
        this.id_5045(new JesusModule());
        this.id_5045(new NoSlowModule());
        this.id_5045(new HighJumpModule());
        this.id_5045(new NoFallModule());
        this.id_5045(new FlyModule());
        id_5053(this, new SpeedModule());
        this.id_5045(new DashModule());
        id_5054(this, new SpiderModule());
        this.id_5045(new NoClipModule());
        id_5055(this, new TargetStrafeModule());
        this.id_5045(new AuraModule());
        id_5056(this, new ElytraBoosterModule());
        this.id_5045(new ElytraHelperModule());
        id_5057(this, new ElytraMotionModule());
        this.id_5045(new TridentBoostModule());
        this.id_5045(new VehicleControlModule());
        this.id_5045(new VehicleBoostModule());
        id_5058(this, new BoatTpModule());
        id_5059(this, new TimerModule());
        this.id_5045(new AutoToolModule());
        this.id_5045(new MultiTaskModule());
        this.id_5045(new AutoLeaveModule());
        id_5060(this, new SlotLockerModule());
        id_5061(this, new BlinkModule());
        this.id_5045(new FakeLagModule());
        this.id_5045(new ClickPearlModule());
        this.id_5045(new ElytraSwapModule());
        this.id_5045(new NoDesyncModule());
        this.id_5045(new UpwardPearlModule());
        id_5062(this, new FakePlayerModule());
        id_5063(this, new PacketLoggerModule());
        this.id_5045(new PhysicsAuditorModule());
        this.id_5045(new AutoRespawnModule());
        id_5064(this, new ChestStealerModule());
        this.id_5045(new FastBreakModule());
        id_5065(this, new AutoMessageModule());
        this.id_5045(new TapeMouseModule());
        this.id_5045(new DeathCoordsModule());
        this.id_5045(new NoServerPackModule());
        this.id_5045(new NightVisionModule());
        id_5066(this, new NoHurtCamModule());
        Cls_035(this, new CameraClipModule());
        this.id_5045(new ExtraTabModule());
        this.id_5045(new FreeCamModule());
        this.id_5045(new FreeLookModule());
        id_5067(this, new AspectRatioModule());
        this.id_5045(new SeeInvisiblesModule());
        this.id_5045(new ViewModelModule());
        id_5068(this, new HitSoundModule());
        id_5069(this, new KillSoundModule());
        this.id_5045(new F5ControllerModule());
        id_1466(this, new DamageMarkersModule());
        this.id_5045(new AnimationModule());
        id_5070(this, new ItemPhysicModule());
        this.id_5045(new SmoothTabModule());
        this.id_5045(new SmoothCameraModule());
        id_5071(this, new StreamSpoofModule());
        this.id_5045(new VisualRangeModule());
        id_5072(this, new TracersModule());
        this.id_5045(new LogoutSpotModule());
        this.id_5045(new CrossHairModule());
        this.id_5045(new HatModule());
        this.id_5045(new HitMarkerModule());
        this.id_5045(new InventorySorterModule());
        this.id_5045(new HitParticlesModule());
        this.id_5045(new HitBubblesModule());
        this.id_5045(new BlockESPModule());
        this.id_5045(new BlockHighlightModule());
        this.id_5045(new ESPModule());
        this.id_5045(new JumpCirclesModule());
        this.id_5045(new FriendRenderModule());
        this.id_5045(new OutlinesModule());
        this.id_5045(TargetEspModule.Cls_479());
        this.id_5045(new PredictionsModule());
        this.id_5045(new SkyShaderModule());
        this.id_5045(new PearlParticlesModule());
        this.id_5045(new HitColorModule());
        this.id_5045(new ArrowsModule());
        this.id_5045(new AmbienceModule());
        this.id_5045(new CustomFogModule());
        this.id_5045(new MotionBlurModule());
        this.id_5045(new NametagsModule());
        this.id_5045(new RemovalsModule());
        this.id_5045(new SwingAnimationModule());
        this.id_5045(new XRayModule());
        this.id_5045(new ClickEffectModule());
        this.id_5045(new TotemParticleModule());
        this.id_5045(new FireFlyModule());
        this.id_5045(new ClickGUIModule());
        this.id_5045(new ModernClickGUIModule());
        this.id_5045(new ChamsModule());
        this.id_5045(new ItemChamsModule());
        this.id_5045(new EchoHandModule());
        this.id_5045(new FlameHandsModule());
        this.id_5045(new JumpEffectModule());
        this.id_5045(new TotemAnimationModule());
        this.id_5045(new PositionRenderModule());
        this.id_5045(new KillEffectsModule());
        this.id_5045(new TrailsModule());
        this.id_5045(new DashTrailModule());
        this.id_5045(new CapesModule());
        this.id_5045(new AntiTrapModule());
        this.id_5045(new IgnoreEntityModule());
        this.id_5045(new NitroFireworkModule());
        this.id_5045(new HUDModule());
        this.id_5045(new M3DCubeModule());
        this.id_5045(new FallingStarsModule());
        this.id_5045(new WorldParticlesModule());
        this.id_5045(new CometsModule());
        this.id_5045(new FireworkESPModule());
        this.id_5045(new FragEffectsModule());
        this.id_5045(new ItemESPModule());
        this.id_5045(new LineGlyphsModule());
        this.id_5045(new WaypointsModule());
        this.id_5045(new WingsModule());
        this.id_5045(new OptimizationModule());
        this.id_5045(new MouseTweaksModule());
        this.id_5045(new ClickFriendModule());
        this.id_5045(new ProtectModule());
        this.id_5045(new AnticheatDetectModule());
        this.id_5045(new AntiBotModule());
        this.id_5045(new DisablerModule());
        this.id_5045(new TrapEscaperModule());
        this.id_5045(SwordReplaceModule.id_5073());
    }

    public void id_5074() {
        for (IModule var2 : this.id_3679) {
            if (var2.id_2792().enabledByDefault()) {
                var2.Cls_149();
            }
        }
    }

    private static void id_5068(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    public IModule id_0006(Class var1) {
        return this.id_3679.stream().filter(m -> id_5075(var1, m)).findFirst().orElseGet(() -> this.id_2207(var1));
    }

    private void id_5037(Cls_757 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (MinecraftClient.getInstance().currentScreen == null) {
            for (IModule var3 : this.id_1400()) {
                if (var3.id_2791() == var1.id_2836() && var3.id_2791() != -1 && var3.id_2791() != 0) {
                    if (var3.id_1408()) {
                        if (var1.id_2835() == 1) {
                            var3.Cls_368(true);
                        } else if (var1.id_2835() == 0) {
                            var3.Cls_368(false);
                        }
                    } else if (var1.id_2835() == 1) {
                        var3.id_3000();
                    }
                }
            }
        }
    }

    private void id_5039(Cls_548 var1) {
        if (MinecraftClient.getInstance().currentScreen == null) {
            int var2 = var1.id_5076();
            int var3 = var2 >= 0 && var2 <= 7 ? var2 - (100) : var2;

            for (IModule var5 : this.id_1400()) {
                int var6 = var5.id_2791();
                if ((var6 == var3 || var6 == var2 || var6 == var2 - (100)) && var6 != -1 && var6 != 0) {
                    if (var5.id_1408()) {
                        if (var1.id_5077() == 1) {
                            var5.Cls_368(true);
                        } else if (var1.id_5077() == 0) {
                            var5.Cls_368(false);
                        }
                    } else if (var1.id_5077() == 1) {
                        var5.id_3000();
                    }
                }
            }
        }
    }

    private static Cls_062 id_5078(String var0) {
        return new Cls_062(var0);
    }

    private static boolean id_5080(String var0, IModule var1) {
        return var1.getName().replace(" ", "").equalsIgnoreCase(var0.replace(" ", "")) || var1.getName().equalsIgnoreCase(var0);
    }

    public void id_5045(ModuleBase var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 != null) {
            this.id_3679.add(var1);
        }
    }

    private static boolean id_5075(Class var0, IModule var1) {
        return var1.getClass().equals(var0);
    }

    public List<IModule> id_1400() {
        return this.id_3679;
    }

    public Cls_255 id_5081() {
        return this.id_5035;
    }

    private static IModule id_5082(Class var0) {
        try {
            return (IModule)var0.getDeclaredConstructor().newInstance();
        } catch (Exception var4) {
            throw new Cls_062(var0.getSimpleName());
        }
    }

    private static String Cls_679(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -2062519197) + var2 ^ var5 * 676130077) ^ id_5040) + id_5041);
        }

        return new String(var4);
    }

    public Cls_255 id_5083() {
        return this.Cls_422;
    }

    public Cls_255 id_5084() {
        return this.id_5036;
    }

    public IModule id_2811(String var1) {
        return this.id_3679.stream().filter(m -> id_5080(var1, m)).findFirst().orElseThrow(() -> id_5078(var1));
    }

    private IModule id_2207(Class var1) {
        return this.Cls_078.computeIfAbsent(var1, Cls_250::id_5082);
    }

    private static void id_2591(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5061(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5056(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5064(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5069(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_1466(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5067(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5048(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5053(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5052(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5049(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5065(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5062(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5072(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5060(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5055(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5070(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static String[] id_4279(String var0) {
        return var0.split("\u0001\u000f", -1);
    }

    private static String[] z3y95um2lm(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_5051(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5066(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void Cls_035(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5071(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5054(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_1199(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5059(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5063(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_3349(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5050(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_0616(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5057(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5058(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }

    private static void id_5047(Cls_250 var0, ModuleBase var1) {
        var0.id_5045(var1);
    }
}
