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
                    "䒽䓦䓛䔺䔚䕧䕀䖩䗎", -1883308685, -1254952470, hxz55weltpd07(-734648991) ^ -1357963040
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
            lzg60jbzzqnxn("\uf3ad\uf3ef\uf3cf\uf32e\uf304\uf36c\uf343", 1971183909, p92110fnn(-1825016165) ^ -277207902, -1407177007)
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
        hx4htp5k3z(this.id_2537);
        tuu0cp3faymaa(this.id_2537);
        this.Cls_597 = Cls_067.id_0873();
        this.Cls_597.id_0874(r9ewyspnpqwlmpz(this.Cls_597));
        this.id_11709 = new Cls_812();
        pz1144c2hl(this.id_11709);
        ohvs0nos(Cls_353.id_6251());
        uhn0jkjzhr2a(Cls_767.id_6267());
        this.id_0061.id_9314();

        try {
            y8h0dfwe919().id_1621();
        } catch (Exception var6) {
            id_0872.error("Failed to load themes", var6);
        }

        Cls_097.id_1993();
        nhlt324aan7();

        try {
            Class.forName(Cls_058.class.getName());
            Class.forName(Cls_121.class.getName());
        } catch (ClassNotFoundException var5) {
            throw new RuntimeException("Failed to force load render classes", var5);
        }

        Cls_817.id_2913();
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new Cls_712(this));
        rfqhi3724qb58q8();
        this.id_9475 = new Cls_599();
        this.id_3670 = new Cls_821();
        this.id_9319 = new Cls_496();
        String var1 = System.getProperty("os.name");
        String var2 = dtgr37moy("user.name");
        if (var1.toLowerCase().contains("windows") && !var2.equals("sheluvparis")) {
            this.id_7369.id_9296();
        }

        q2xl0066g539();
        Cls_432.id_6257();
        Cls_540.id_8759("/assets/moondlc/sounds/welcome-sound.wav");
        e4du49rkbu();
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

    private static void hx4htp5k3z(Cls_250 var0) {
        var0.Cls_222();
    }

    private static int p92110fnn(int var0) {
        return Integer.reverse(var0);
    }

    private static String dtgr37moy(String var0) {
        return System.getProperty(var0);
    }

    private static void pz1144c2hl(Cls_812 var0) {
        var0.id_11483();
    }

    public void setPanic(boolean var1) {
        this.Cls_188 = var1;
    }

    private static void ohvs0nos(Cls_353 var0) {
        var0.id_6241();
    }

    public id_8727 getAi() {
        return this.id_8882;
    }

    public boolean isPanic() {
        return this.Cls_188;
    }

    private static void e4du49rkbu() {
        Cls_530.id_7652();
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

    private static String[] kf6uzq7i0nw3ly(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite kf6uzq7i0nw3ly(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ xd0pvsue9z2 ^ var1.hashCode()) + var5 + qybeavxk + var8 ^ xd0pvsue9z2, 4) + qybeavxk
                );
            }

            String[] var9 = maemkbccs5h(new String(var7));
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

    private void createAvatar() {
        try {
            BufferedImage var1 = ImageIO.read(new URL("https://moondlc.com/api/avatars/ConeTin.jpg?t=1754613855632"));
            if (var1 == null) {
                return;
            }

            Identifier var2 = id("temp/avatar");
            p7e1heqd610w3l(mc.getTextureManager(), var2, new NativeImageBackedTexture(Cls_120.id_1230(var1, true)));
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

    private static Cls_411 y8h0dfwe919() {
        return Cls_411.id_1619();
    }

    private static String pm6ozimm9iy(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static void tuu0cp3faymaa(Cls_250 var0) {
        var0.id_5074();
    }

    private static void uhn0jkjzhr2a(Cls_767 var0) {
        var0.id_3898();
    }

    private static String r9ewyspnpqwlmpz(Cls_067 var0) {
        return var0.id_1374();
    }

    private static void nhlt324aan7() {
        Cls_446.id_7509();
    }

    private static String o3w2icl9rui(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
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

    private static String jm4972kju44(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static String ak8q8m2d2gja(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static void q2xl0066g539() {
        Cls_026.Cls_695();
    }

    private static int hxz55weltpd07(int var0) {
        return Integer.reverse(var0);
    }

    public Cls_599 getChatListener() {
        return this.id_9475;
    }

    public void setMenuScreen(Cls_002 var1) {
        this.id_7452 = var1;
    }

    private static void rfqhi3724qb58q8() {
        Cls_681.id_5994();
    }

    private static String sdpvvf9rxac8(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    private static String k96g9a75yg4w6b(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
    }

    public Cls_504 getTargetManager() {
        return this.id_9866;
    }

    private static String[] maemkbccs5h(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void p7e1heqd610w3l(TextureManager var0, Identifier var1, AbstractTexture var2) {
        var0.registerTexture(var1, var2);
    }

    private static String kin9ybjknuv(String var0, int var1, int var2, int var3) {
        return lzg60jbzzqnxn(var0, var1, var2, var3);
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
