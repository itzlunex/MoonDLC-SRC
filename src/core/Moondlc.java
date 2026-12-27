package us.movy.moondlc;

import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URL;
import javax.imageio.ImageIO;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import us.m0vy.moondlc.m0vyguard.Cls_002;
import us.m0vy.moondlc.m0vyguard.Cls_003;
import us.m0vy.moondlc.m0vyguard.Cls_026;
import us.m0vy.moondlc.m0vyguard.Cls_058;
import us.m0vy.moondlc.m0vyguard.Cls_067;
import us.m0vy.moondlc.m0vyguard.Cls_097;
import us.m0vy.moondlc.m0vyguard.Cls_120;
import us.m0vy.moondlc.m0vyguard.Cls_121;
import us.m0vy.moondlc.m0vyguard.Cls_133;
import us.m0vy.moondlc.m0vyguard.Cls_171;
import us.m0vy.moondlc.m0vyguard.Cls_209;
import us.m0vy.moondlc.m0vyguard.Cls_236;
import us.m0vy.moondlc.m0vyguard.Cls_250;
import us.m0vy.moondlc.m0vyguard.Cls_311;
import us.m0vy.moondlc.m0vyguard.Cls_353;
import us.m0vy.moondlc.m0vyguard.Cls_411;
import us.m0vy.moondlc.m0vyguard.Cls_412;
import us.m0vy.moondlc.m0vyguard.Cls_432;
import us.m0vy.moondlc.m0vyguard.Cls_446;
import us.m0vy.moondlc.m0vyguard.Cls_448;
import us.m0vy.moondlc.m0vyguard.Cls_476;
import us.m0vy.moondlc.m0vyguard.Cls_496;
import us.m0vy.moondlc.m0vyguard.Cls_504;
import us.m0vy.moondlc.m0vyguard.Cls_530;
import us.m0vy.moondlc.m0vyguard.Cls_540;
import us.m0vy.moondlc.m0vyguard.Cls_584;
import us.m0vy.moondlc.m0vyguard.Cls_586;
import us.m0vy.moondlc.m0vyguard.Cls_599;
import us.m0vy.moondlc.m0vyguard.Cls_606;
import us.m0vy.moondlc.m0vyguard.id_8727;
import us.m0vy.moondlc.m0vyguard.Cls_681;
import us.m0vy.moondlc.m0vyguard.Cls_696;
import us.m0vy.moondlc.m0vyguard.Cls_712;
import us.m0vy.moondlc.m0vyguard.Cls_734;
import us.m0vy.moondlc.m0vyguard.Cls_751;
import us.m0vy.moondlc.m0vyguard.Cls_767;
import us.m0vy.moondlc.m0vyguard.Cls_769;
import us.m0vy.moondlc.m0vyguard.id_6524;
import us.m0vy.moondlc.m0vyguard.Cls_802;
import us.m0vy.moondlc.m0vyguard.Cls_812;
import us.m0vy.moondlc.m0vyguard.Cls_817;
import us.m0vy.moondlc.m0vyguard.Cls_821;

public enum Moondlc implements Cls_412 {
    INSTANCE;

    public static final String id_2924 = "Moondlc";
    public static final String id_8745 = "Beta";
    public static final String id_1189 = "2.0";
    public static final String id_2669 = "Moondlc".toLowerCase();
    public static final Logger id_0872 = LoggerFactory.getLogger(id_2669);
    private Cls_606 id_6002;
    private Cls_476 id_11065;
    private Cls_250 id_2537;
    private Cls_812 id_11709;
    private Cls_769 id_11710;
    private Cls_584 id_7369;
    private Cls_802 id_11711;
    private Cls_504 id_9866;
    private Cls_751 id_0630;
    private Cls_586 id_0061;
    private Cls_311 id_3903;
    private Cls_067 Cls_597;
    private id_6524 id_2808;
    private id_8727 id_8882;
    private Cls_002 id_7452;
    private Cls_599 id_9475;
    private boolean Cls_188;
    private Cls_821 id_3670;
    private Cls_496 id_9319;
    private Cls_696 id_9055;
    private static final Moondlc[] id_11712 = $values();
    private static final int id_11713 = -910938920;
    private static final int id_11714 = -1047975070;
    private static final int xd0pvsue9z2 = -2034209173;
    private static final int qybeavxk = 1247719103;

    static {
        System.setProperty("java.awt.headless", "false");
    }

    public void shutdown() {
        id_0872.info(
            lzg60jbzzqnxn(
                    "䒽䓦䓛䔺䔚䕧䕀䖩䗎", -1883308685, -1254952470, Integer.reverse(-734648991) ^ -1357963040
                )
                .concat("down...")
        );
        Cls_209.id_4223().id_4193();
        this.id_0061.id_9316();
        if (!this.isPanic()) {
            this.Cls_597.id_1240(this.Cls_597.id_1378());
            Cls_133.id_1797().id_1798();
        }

        if (!this.isPanic()) {
        }

        this.setPanic(false);
    }

    public static Moondlc getInstance() {
        return INSTANCE;
    }

    public void initialize() {
        id_0872.info(
            "Initializing {}...",
            lzg60jbzzqnxn("\uf3ad\uf3ef\uf3cf\uf32e\uf304\uf36c\uf343", 1971183909, Integer.reverse(-1825016165) ^ -277207902, -1407177007)
        );
        this.id_0630 = new Cls_751();
        this.id_9055 = new Cls_696();
        this.id_6002 = new Cls_606();
        this.id_11710 = new Cls_769();
        this.id_3903 = new Cls_311();
        this.id_11065 = new Cls_476();
        this.id_7369 = new Cls_584();
        this.id_11711 = new Cls_802(new Cls_236());
        this.id_9866 = new Cls_504();
        this.id_0061 = new Cls_586();
        this.id_2537 = new Cls_250(new Cls_171(), new Cls_003());
        this.id_2537.Cls_222();
        this.id_2537.id_5074();
        this.Cls_597 = Cls_067.id_0873();
        this.Cls_597.id_0874(this.Cls_597.id_1374());
        this.id_11709 = new Cls_812();
        this.id_11709.id_11483();
        Cls_353.id_6251().id_6241();
        Cls_767.id_6267().id_3898();
        this.id_0061.id_9314();

        try {
            Cls_411.id_1619().id_1621();
        } catch (Exception var6) {
            id_0872.error("Failed to load themes", var6);
        }

        Cls_097.id_1993();
        Cls_446.id_7509();

        try {
            Class.forName(Cls_058.class.getName());
            Class.forName(Cls_121.class.getName());
        } catch (ClassNotFoundException var5) {
            throw new RuntimeException("Failed to force load render classes", var5);
        }

        Cls_817.id_2913();
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new Cls_712(this));
        Cls_681.id_5994();
        this.id_9475 = new Cls_599();
        this.id_3670 = new Cls_821();
        this.id_9319 = new Cls_496();
        String var1 = System.getProperty("os.name");
        String var2 = System.getProperty("user.name");
        if (var1.toLowerCase().contains("windows") && !var2.equals("sheluvparis")) {
            this.id_7369.id_9296();
        }

        Cls_026.Cls_695();
        Cls_432.id_6257();
        Cls_540.id_8759("/assets/moondlc/sounds/welcome-sound.wav");
        Cls_530.id_7652();
        new Cls_734();
        new Cls_448();
        id_0872.info("{} initialized", "Moondlc");
    }

    public static Identifier id(String var0) {
        return Identifier.of(id_2669, var0);
    }

    private static Moondlc[] $values() {
        return new Moondlc[]{INSTANCE};
    }

    public void setPanic(boolean var1) {
        this.Cls_188 = var1;
    }

    public id_8727 getAi() {
        return this.id_8882;
    }

    public boolean isPanic() {
        return this.Cls_188;
    }

    public Cls_586 getFileManager() {
        return this.id_0061;
    }

    public Cls_311 getNotificationManager() {
        return this.id_3903;
    }

    public Cls_696 getWayPointsManager() {
        return this.id_9055;
    }

    public Cls_821 getServerConnectionHandler() {
        return this.id_3670;
    }

    private void createAvatar() {
        try {
            BufferedImage var1 = ImageIO.read(new URL("https://moondlc.com/api/avatars/ConeTin.jpg?t=1754613855632"));
            if (var1 == null) {
                return;
            }

            Identifier var2 = id("temp/avatar");
            mc.getTextureManager().registerTexture(var2, new NativeImageBackedTexture(Cls_120.id_1230(var1, true)));
        } catch (Exception var5) {
        }
    }

    public Cls_476 getThemeManager() {
        return this.id_11065;
    }

    public Cls_812 getCommandManager() {
        return this.id_11709;
    }

    public Cls_769 getFriendManager() {
        return this.id_11710;
    }

    public Cls_584 getDiscordManager() {
        return this.id_7369;
    }

    public Cls_002 getMenuScreen() {
        return this.id_7452;
    }

    private static String lzg60jbzzqnxn(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2075408301) + var5 ^ id_11713, 27) ^ var2 + id_11714);
        }

        return new String(var4);
    }

    public Cls_496 getPoshalkoHandler() {
        return this.id_9319;
    }

    public id_6524 getTpsHandler() {
        return this.id_2808;
    }

    public Cls_751 getMusicTracker() {
        return this.id_0630;
    }

    public Cls_067 getConfigManager() {
        return this.Cls_597;
    }

    public Cls_599 getChatListener() {
        return this.id_9475;
    }

    public void setMenuScreen(Cls_002 var1) {
        this.id_7452 = var1;
    }

    public Cls_504 getTargetManager() {
        return this.id_9866;
    }

    public Cls_802 getRotationHandler() {
        return this.id_11711;
    }

    public Cls_250 getModuleManager() {
        return this.id_2537;
    }

    public Cls_606 getEventManager() {
        return this.id_6002;
    }
}
