package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_310;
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
    private static final int id_5042 = 541035230;
    private static final int id_5043 = -936659917;
    private static final int imua4zqwxqe = -1067715005;
    private static final int nef0uu6ifv = 2068864989;

    public Cls_250(Cls_255 var1, Cls_255 var2) {
        this.id_5035 = var1;
        this.id_5036 = var2;
        Moondlc.getInstance().getEventManager().id_3618(this);
    }



    public Cls_255 id_5044() {
        return this.id_5038;
    }

    private static CallSite qrzkdfieeeeep(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ imua4zqwxqe ^ var1.hashCode() ^ var5 + nef0uu6ifv ^ var8 * -1781298297 ^ imua4zqwxqe, 7)
                        ^ nef0uu6ifv
                );
            }

            String[] var9 = z3y95um2lm(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public void Cls_222() {
        int var1 = 1248094584;
        var1 = Integer.rotateLeft(var1 * 467634829, 23) ^ 202135445;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 170938024;
        if ((var2 ^ var1) != 170938024) {
            int var10000 = (1079257040 ^ var1) + -1529171832;
        }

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
        int var3 = 1911749454;
        var3 = Integer.rotateLeft(var3 * 473767819, 12) ^ 678602903;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 1714541939;
        if ((var4 ^ var3) != 1714541939) {
            int var10000 = (398667325 ^ var3) + 302307068;
        }

        for (IModule var2 : this.id_3679) {
            if (var2.id_2792().enabledByDefault()) {
                var2.Cls_149();
            }
        }
    }

    private static void id_5068(Cls_250 var0, ModuleBase var1) {
        int var2 = 559460579;
        var2 = Integer.rotateLeft(var2 * -1867673533, 19) ^ 1290516679;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -226070066;
        if ((var3 ^ var2) != -226070066) {
            int var10000 = (-740376275 ^ var2) - -1653034881;
        }

        var0.id_5045(var1);
    }

    public IModule id_0006(Class var1) {
        int var2 = 1405040858;
        var2 = Integer.rotateLeft(var2 * 1415571127, 27) ^ -832843504;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 12);
        int var3 = var2 ^ -1151599700;
        if ((var3 ^ var2) != -1151599700) {
            int var10000 = (-387660938 ^ var2) - 852393386;
        }

        return this.id_3679.stream().filter(m -> id_5075(var1, m)).findFirst().orElseGet(() -> this.id_2207(var1));
    }

    private void id_5037(Cls_757 var1) {
        int var4 = -1084178922;
        var4 = Integer.rotateLeft(var4 * 1550883459, 26) ^ -512218034;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -1741158229;
        if ((var5 ^ var4) != -1741158229) {
            int var10000 = (660125373 ^ var4) - 132298126;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (class_310.method_1551().field_1755 == null) {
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
        int var7 = Cls_094.Cls_582(55346164);
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 16);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -1542887201;
        if ((var8 ^ var7) != -1542887201) {
            int var10000 = Integer.rotateRight(-1488590037 ^ var7, 7) + 1171593584;
        }

        if (class_310.method_1551().field_1755 == null) {
            int var2 = var1.id_5076();
            int var3 = var2 >= 0 && var2 <= Integer.rotateLeft(-98398065 ^ -98396273, 24) ? var2 - (-177601042 - -177601142) : var2;

            for (IModule var5 : this.id_1400()) {
                int var6 = var5.id_2791();
                if ((var6 == var3 || var6 == var2 || var6 == var2 - (-1174064168 + 1174064268)) && var6 != -1 && var6 != 0) {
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
        int var1 = Cls_094.Cls_582(-220692168);
        int var2 = var1 ^ 15502937;
        if ((var2 ^ var1) != 15502937) {
            int var10000 = Integer.rotateLeft(-231469215 ^ var1, 17) + 1487633402;
            var10000 = (int)(3496659577877097295L ^ var1 ^ -4627304468663644964L);
        }

        return new Cls_062(var0);
    }

    private static CallSite id_5079(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1909991474;
            var15 = Integer.rotateLeft(var15 * -1825302559, 7) ^ -1501444496;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 1091068107;
            if ((var16 ^ var15) != 1091068107) {
                int var10000 = (-818956539 ^ var15) - 1457946963;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5042 ^ var1.hashCode() ^ var5 + id_5043 ^ var8 * 1181618963 ^ id_5042, 7) ^ id_5043);
            }

            String[] var9 = id_4279(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static boolean id_5080(String var0, IModule var1) {
        int var2 = 148275;
        var2 = Integer.rotateLeft(var2 * -1461640387, 25) ^ -551241355;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 82679286;
        if ((var3 ^ var2) != 82679286) {
            int var10000 = (82826949 ^ var2) - -1367015723;
        }

        return var1.getName().replace(" ", "").equalsIgnoreCase(var0.replace(" ", "")) || var1.getName().equalsIgnoreCase(var0);
    }

    public void id_5045(ModuleBase var1) {
        try {
            int var2 = -1903201918;
            var2 = Integer.rotateLeft(var2 * -1251801287, 4) ^ 230836169;
            int var3 = var2 ^ -326507308;
            if ((var3 ^ var2) != -326507308) {
                int var10000 = (1644598614 ^ var2) - -1471942990;
            }

            if ((590 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 != null) {
            this.id_3679.add(var1);
        }
    }

    private static boolean id_5075(Class var0, IModule var1) {
        int var2 = -1046512309;
        var2 = Integer.rotateLeft(var2 * -669468025, 8) ^ 1131879960;
        int var3 = var2 ^ 1158983540;
        if ((var3 ^ var2) != 1158983540) {
            int var10000 = (-2071211457 ^ var2) + 811666191;
        }

        return var1.getClass().equals(var0);
    }

    public List<IModule> id_1400() {
        int var1 = -1316120443;
        var1 = Integer.rotateLeft(var1 * -1851678293, 8) ^ -541353769;
        int var2 = var1 ^ -8170629;
        if ((var2 ^ var1) != -8170629) {
            int var10000 = (1309592574 ^ var1) - -888366125;
        }

        return this.id_3679;
    }

    public Cls_255 id_5081() {
        return this.id_5035;
    }

    private static IModule id_5082(Class var0) {
        try {
            int var2 = 1380141844;
            var2 = Integer.rotateLeft(var2 * 204821191, 19) ^ 1836140335;
            var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 5);
            int var3 = var2 ^ 183491552;
            if ((var3 ^ var2) != 183491552) {
                int var10000 = (1487704308 ^ var2) - -1504702478;
            }

            return (IModule)var0.getDeclaredConstructor().newInstance();
        } catch (Exception var4) {
            throw new Cls_062(var0.getSimpleName());
        }
    }

    private static String Cls_679(String var0, int var1, int var2, int var3) {
        int var6 = -754998375;
        var6 = Integer.rotateLeft(var6 * -1567310567, 17) ^ 598395921;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        int var7 = var6 ^ 285579988;
        if ((var7 ^ var6) != 285579988) {
            int var10000 = (-1007011507 ^ var6) - -1162025932;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -2062519197) + var2 ^ var5 * 676130077) ^ id_5040) + id_5041);
        }

        return new String(var4);
    }

    public Cls_255 id_5083() {
        int var1 = -734083833;
        var1 = Integer.rotateLeft(var1 * 724932729, 27) ^ -1885712894;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ -1956028192;
        if ((var2 ^ var1) != -1956028192) {
            int var10000 = (1599579623 ^ var1) - -2141196635;
        }

        return this.Cls_422;
    }

    public Cls_255 id_5084() {
        return this.id_5036;
    }

    public IModule id_2811(String var1) {
        int var2 = Cls_094.Cls_582(164843774);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 469284935;
        if ((var3 ^ var2) != 469284935) {
            int var10000 = (Integer.rotateLeft(304867513 ^ var2, 5) + 934202786) * 304867513;
            var10000 = (int)(-3415621308965917873L ^ var2 ^ 8104371677912632547L);
        }

        return this.id_3679.stream().filter(m -> id_5080(var1, m)).findFirst().orElseThrow(() -> id_5078(var1));
    }

    private IModule id_2207(Class var1) {
        int var2 = -1232732698;
        var2 = Integer.rotateLeft(var2 * 1600529475, 9) ^ -655719807;
        int var3 = var2 ^ -336958230;
        if ((var3 ^ var2) != -336958230) {
            int var10000 = (1567592716 ^ var2) - -1456115248;
        }

        return this.Cls_078.computeIfAbsent(var1, Cls_250::id_5082);
    }

    private static void id_2591(Cls_250 var0, ModuleBase var1) {
        int var2 = -1983170287;
        var2 = Integer.rotateLeft(var2 * 1165353337, 22) ^ 1281628082;
        int var3 = var2 ^ -1483271547;
        if ((var3 ^ var2) != -1483271547) {
            int var10000 = (777792404 ^ var2) + 967827717;
        }

        var0.id_5045(var1);
    }

    private static void id_5061(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-1680120691);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
        int var3 = var2 ^ 1951397472;
        if ((var3 ^ var2) != 1951397472) {
            int var10000 = Integer.rotateLeft(-275475731 ^ var2, 16) - 123431406;
            var10000 = (int)(3253354645540891471L ^ var2 ^ -8876450717087696995L);
        }

        var0.id_5045(var1);
    }

    private static void id_5056(Cls_250 var0, ModuleBase var1) {
        int var2 = 1648759953;
        var2 = Integer.rotateLeft(var2 * 1506878959, 21) ^ -417091699;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1585189256;
        if ((var3 ^ var2) != 1585189256) {
            int var10000 = (1010435353 ^ var2) - 889329357;
        }

        var0.id_5045(var1);
    }

    private static void id_5064(Cls_250 var0, ModuleBase var1) {
        int var2 = -2133257273;
        var2 = Integer.rotateLeft(var2 * -1738847703, 4) ^ 1550194352;
        int var3 = var2 ^ 1756982775;
        if ((var3 ^ var2) != 1756982775) {
            int var10000 = (-396329424 ^ var2) - -623878778;
        }

        var0.id_5045(var1);
    }

    private static void id_5069(Cls_250 var0, ModuleBase var1) {
        int var2 = -1189633675;
        var2 = Integer.rotateLeft(var2 * 1597399015, 13) ^ -970155576;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 5);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2038769253;
        if ((var3 ^ var2) != 2038769253) {
            int var10000 = (-1064138992 ^ var2) - -1968015417;
        }

        var0.id_5045(var1);
    }

    private static void id_1466(Cls_250 var0, ModuleBase var1) {
        int var2 = 1182334684;
        var2 = Integer.rotateLeft(var2 * -1226086875, 9) ^ 1633037793;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = var2 ^ 1053099708;
        if ((var3 ^ var2) != 1053099708) {
            int var10000 = (2025715808 ^ var2) - 596150005;
        }

        var0.id_5045(var1);
    }

    private static void id_5067(Cls_250 var0, ModuleBase var1) {
        int var2 = -1848492348;
        var2 = Integer.rotateLeft(var2 * -1841729279, 7) ^ 1531526472;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 18);
        int var3 = var2 ^ 571890064;
        if ((var3 ^ var2) != 571890064) {
            int var10000 = (-1278974124 ^ var2) + 1919026392;
        }

        var0.id_5045(var1);
    }

    private static void id_5048(Cls_250 var0, ModuleBase var1) {
        int var2 = -58432209;
        var2 = Integer.rotateLeft(var2 * -1416315299, 16) ^ 1368468040;
        int var3 = var2 ^ -1444525720;
        if ((var3 ^ var2) != -1444525720) {
            int var10000 = (1432497223 ^ var2) - 1013110241;
        }

        var0.id_5045(var1);
    }

    private static void id_5053(Cls_250 var0, ModuleBase var1) {
        int var2 = -282270812;
        var2 = Integer.rotateLeft(var2 * -514332411, 17) ^ -291896372;
        int var3 = var2 ^ 203158913;
        if ((var3 ^ var2) != 203158913) {
            int var10000 = (-482929115 ^ var2) + -2046207685;
        }

        var0.id_5045(var1);
    }

    private static void id_5052(Cls_250 var0, ModuleBase var1) {
        int var2 = -1603356100;
        var2 = Integer.rotateLeft(var2 * 1559737759, 16) ^ -1957781321;
        int var3 = var2 ^ 33585443;
        if ((var3 ^ var2) != 33585443) {
            int var10000 = (-1569799393 ^ var2) - -355831885;
        }

        var0.id_5045(var1);
    }

    private static void id_5049(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(144686740);
        int var3 = var2 ^ -1567867987;
        if ((var3 ^ var2) != -1567867987) {
            int var10000 = (Integer.rotateLeft(-1441561287 ^ var2, 8) + -1665482462) * -1441561287;
            var10000 = (int)(7539354548043049807L ^ var2 ^ -6090974347559076717L);
        }

        var0.id_5045(var1);
    }

    private static void id_5065(Cls_250 var0, ModuleBase var1) {
        int var2 = 356376490;
        var2 = Integer.rotateLeft(var2 * -721847777, 25) ^ 484280184;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -546788193;
        if ((var3 ^ var2) != -546788193) {
            int var10000 = (-900369611 ^ var2) + 1257126187;
        }

        var0.id_5045(var1);
    }

    private static void id_5062(Cls_250 var0, ModuleBase var1) {
        int var2 = 181533680;
        var2 = Integer.rotateLeft(var2 * -177097555, 17) ^ 2112549779;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 11);
        int var3 = var2 ^ -1272439772;
        if ((var3 ^ var2) != -1272439772) {
            int var10000 = (-1090918444 ^ var2) + -1837056511;
        }

        var0.id_5045(var1);
    }

    private static void id_5072(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-970670711);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1650184970;
        if ((var3 ^ var2) != 1650184970) {
            int var10000 = Integer.rotateRight(-1535152509 ^ var2, 7) + -271843048;
        }

        var0.id_5045(var1);
    }

    private static void id_5060(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-1158015460);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -210796041;
        if ((var3 ^ var2) != -210796041) {
            int var10000 = Integer.rotateRight(1234540523 ^ var2, 12) + -310704976;
        }

        var0.id_5045(var1);
    }

    private static void id_5055(Cls_250 var0, ModuleBase var1) {
        int var2 = -1801189560;
        var2 = Integer.rotateLeft(var2 * -1231313329, 15) ^ 993665114;
        int var3 = var2 ^ 1516783491;
        if ((var3 ^ var2) != 1516783491) {
            int var10000 = (-825474869 ^ var2) + -600067331;
        }

        var0.id_5045(var1);
    }

    private static void id_5070(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(952740601);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1456904300;
        if ((var3 ^ var2) != 1456904300) {
            int var10000 = (Integer.rotateLeft(1847538325 ^ var2, 16) - 1512357702) * 1847538325;
            var10000 = (int)(-6003970482178299057L ^ var2 ^ -4314304294561450870L);
        }

        var0.id_5045(var1);
    }

    private static String[] id_4279(String var0) {
        int var1 = -71358117;
        var1 = Integer.rotateLeft(var1 * -1529752393, 26) ^ 1477722241;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ -738441242;
        if ((var2 ^ var1) != -738441242) {
            int var10000 = (675507901 ^ var1) - -2086271614;
        }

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
        int var2 = 1425115829;
        var2 = Integer.rotateLeft(var2 * 1758709659, 9) ^ -1848929548;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ -15902604;
        if ((var3 ^ var2) != -15902604) {
            int var10000 = (-1409494335 ^ var2) - 614145755;
        }

        var0.id_5045(var1);
    }

    private static void id_5066(Cls_250 var0, ModuleBase var1) {
        int var2 = 723329778;
        var2 = Integer.rotateLeft(var2 * -223867719, 5) ^ 760299486;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 685474540;
        if ((var3 ^ var2) != 685474540) {
            int var10000 = (63348766 ^ var2) - 1018988404;
        }

        var0.id_5045(var1);
    }

    private static void Cls_035(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(393552111);
        int var3 = var2 ^ 554693054;
        if ((var3 ^ var2) != 554693054) {
            int var10000 = (Integer.rotateLeft(914018641 ^ var2, 9) + -1656948726) * 914018641;
            var10000 = (int)(-808256030611543217L ^ var2 ^ 263604726660613185L);
        }

        var0.id_5045(var1);
    }

    private static void id_5071(Cls_250 var0, ModuleBase var1) {
        int var2 = -373955559;
        var2 = Integer.rotateLeft(var2 * 746062019, 5) ^ -825016418;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ -1073247907;
        if ((var3 ^ var2) != -1073247907) {
            int var10000 = (699559236 ^ var2) - -6781844;
        }

        var0.id_5045(var1);
    }

    private static void id_5054(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-1845130312);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 17);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 20);
        int var3 = var2 ^ -814172483;
        if ((var3 ^ var2) != -814172483) {
            int var10000 = Integer.rotateLeft(1568488709 ^ var2, 14) - 1451754198;
            var10000 = (int)(-6931159432104187057L ^ var2 ^ -2665986830943874482L);
        }

        var0.id_5045(var1);
    }

    private static void id_1199(Cls_250 var0, ModuleBase var1) {
        int var2 = -1110982755;
        var2 = Integer.rotateLeft(var2 * 506080789, 14) ^ 1534728252;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 1005600369;
        if ((var3 ^ var2) != 1005600369) {
            int var10000 = (-2043182612 ^ var2) - -888757170;
        }

        var0.id_5045(var1);
    }

    private static void id_5059(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-289150520);
        int var3 = var2 ^ 1047941393;
        if ((var3 ^ var2) != 1047941393) {
            int var10000 = (Integer.rotateLeft(-793397031 ^ var2, 13) + 1247740290) * -793397031;
            var10000 = (int)(1299032186696297295L ^ var2 ^ -3406828969646257697L);
        }

        var0.id_5045(var1);
    }

    private static void id_5063(Cls_250 var0, ModuleBase var1) {
        int var2 = 385831499;
        var2 = Integer.rotateLeft(var2 * 862316327, 12) ^ 1689248908;
        int var3 = var2 ^ 1662726984;
        if ((var3 ^ var2) != 1662726984) {
            int var10000 = (1977901315 ^ var2) - 1768663302;
        }

        var0.id_5045(var1);
    }

    private static void id_3349(Cls_250 var0, ModuleBase var1) {
        int var2 = 1444635491;
        var2 = Integer.rotateLeft(var2 * -513907403, 14) ^ -1015908508;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 162432469;
        if ((var3 ^ var2) != 162432469) {
            int var10000 = (1605756598 ^ var2) - 1566193301;
        }

        var0.id_5045(var1);
    }

    private static void id_5050(Cls_250 var0, ModuleBase var1) {
        int var2 = 636047688;
        var2 = Integer.rotateLeft(var2 * -231137347, 7) ^ 244947799;
        int var3 = var2 ^ 771389341;
        if ((var3 ^ var2) != 771389341) {
            int var10000 = (135472853 ^ var2) + -1302291077;
        }

        var0.id_5045(var1);
    }

    private static void id_0616(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-1930176851);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 12);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 2004875729;
        if ((var3 ^ var2) != 2004875729) {
            int var10000 = (Integer.rotateLeft(-74698884 ^ var2, 18) - 2052546367) * -74698883;
        }

        var0.id_5045(var1);
    }

    private static void id_5057(Cls_250 var0, ModuleBase var1) {
        int var2 = Cls_094.Cls_582(-250155690);
        int var3 = var2 ^ 1125325201;
        if ((var3 ^ var2) != 1125325201) {
            int var10000 = Integer.rotateRight(-1308232505 ^ var2, 9) - -1827257516;
        }

        var0.id_5045(var1);
    }

    private static void id_5058(Cls_250 var0, ModuleBase var1) {
        int var2 = 309378457;
        var2 = Integer.rotateLeft(var2 * -1741931059, 11) ^ -2098142737;
        int var3 = var2 ^ 1269958745;
        if ((var3 ^ var2) != 1269958745) {
            int var10000 = (1505932736 ^ var2) + -163083249;
        }

        var0.id_5045(var1);
    }

    private static void id_5047(Cls_250 var0, ModuleBase var1) {
        int var2 = 1894923745;
        var2 = Integer.rotateLeft(var2 * -1744213561, 25) ^ 1871315623;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 2);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ -834826000;
        if ((var3 ^ var2) != -834826000) {
            int var10000 = (-1093685999 ^ var2) - -1844155811;
        }

        var0.id_5045(var1);
    }
}
