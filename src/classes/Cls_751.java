package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import us.movy.moondlc.Moondlc;

public class Cls_751 implements Cls_412 {
    private final Thread id_1379;
    private IMediaSession id_4816;
    private Cls_349 id_9732 = Cls_349.Cls_121;
    private final Map id_4448 = new ConcurrentHashMap();
    private final Map id_10853 = new ConcurrentHashMap();
    private static final Random id_10854 = new Random();
    private String Cls_296 = "";
    private String Cls_655 = "";
    private long id_10855 = 6426200835617487004L ^ -6426200835617487005L;
    private long id_8928 = 0L;
    private long id_9815 = 0L;
    private boolean id_7872 = false;
    private static final int id_10856 = -2030872550;
    private static final int id_10857 = -1356125983;
    private static final int id_3589 = 533862144;
    private static final int id_4600 = 216220955;
    private static final int l4jfkj1 = -168522746;
    private static final int ua866ofd0 = -1004449303;

    public Cls_751() {
        this.id_1379 = new Thread(this::Cls_766);
        this.id_1379.setDaemon(true);
        this.id_1379.start();
    }



    public boolean id_10858(Object var1) {
        try {
            int var3 = 1010598668;
            var3 = Integer.rotateLeft(var3 * -1766588475, 25) ^ 116990147;
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ 1489586402;
            if ((var4 ^ var3) != 1489586402) {
                int var10000 = (1693830126 ^ var3) - 2043802785;
            }

            if ((163 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (var1 != null && this.getClass() == var1.getClass()) {
            Cls_751 var2 = (Cls_751)var1;
            return Objects.equals(this.id_1379, var2.id_1379)
                && Objects.equals(this.id_4816, var2.id_4816)
                && Objects.equals(this.id_9732, var2.id_9732)
                && id_10859(this.id_4448, var2.id_4448)
                && Objects.equals(this.id_10853, var2.id_10853)
                && Objects.equals(this.Cls_296, var2.Cls_296)
                && id_10395(this.Cls_655, var2.Cls_655);
        } else {
            return false;
        }
    }

    private static CallSite fh0tsmnu6rw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ l4jfkj1 ^ var1.hashCode() ^ var5 + ua866ofd0 + var8 * -1164250839) + l4jfkj1) ^ ua866ofd0
                );
            }

            String[] var9 = djhj3m23b4(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private void Cls_766() {
        while (true) {
            try {
                try {
                    int var2 = 1283664280;
                    var2 = Integer.rotateLeft(var2 * -2038381125, 19) ^ -46963682;
                    var2 = System.identityHashCode(this) ^ var2;
                    int var3 = var2 ^ 1071283752;
                    if ((var3 ^ var2) != 1071283752) {
                        int var10000 = (1935234992 ^ var2) - -304170303;
                    }

                    if ((530 & 0) != 0) {
                        throw new RuntimeException();
                    }
                } catch (RuntimeException var4) {
                    throw null;
                }

                if (!Cls_834.id_0021()) {
                    Cls_834.id_0022();
                    throw null;
                }

                Thread.sleep(2518416204122950489L ^ 2518416204122950461L);
                this.id_10860();
            } catch (InterruptedException var5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean id_4771() {
        try {
            int var1 = 1249679273;
            var1 = Integer.rotateLeft(var1 * -274701627, 15) ^ 579279710;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 308061145;
            if ((var2 ^ var1) != 308061145) {
                int var10000 = (1478505584 ^ var1) - -1449527996;
            }

            if ((702 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = this.id_4816 != null && this.id_7872 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 54;
        }

        return var6 != 0;
    }

    public long id_4758() {
        try {
            int var7 = 526586181;
            var7 = Integer.rotateLeft(var7 * 1937206899, 16) ^ -1451356608;
            int var8 = var7 ^ 1845046240;
            if ((var8 ^ var7) != 1845046240) {
                int var10000 = (1922710181 ^ var7) + -824360817;
            }

            if ((495 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (this.id_4816 == null || this.id_4816.getMedia() == null) {
            return 0L;
        }

        if (!this.id_7872) {
            return this.id_8928;
        }

        long var1 = System.currentTimeMillis() - this.id_9815;
        long var3 = this.id_8928 + id_9444(-831457346465456401L ^ -831457346465457857L, Math.max(0L, var1));
        long var5 = this.id_4816.getMedia().getDuration() * (1082089233578283831L ^ 1082089233578283231L);
        return var5 > 0L ? id_9563(var5, var3) : var3;
    }

    private static CallSite id_10861(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 848442344;
            var15 = Integer.rotateLeft(var15 * -1917344155, 28) ^ -1558196999;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1323485724;
            if ((var16 ^ var15) != -1323485724) {
                int var10000 = (-2087778804 ^ var15) + 456223790;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_3589 ^ var1.hashCode()) + var5 + id_4600 + var8 ^ id_3589, 14) + id_4600);
            }

            String[] var9 = id_1748(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public Cls_472 id_4772() {
        int var1 = Cls_256.id_5126(1729076864);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 685370724;
        if ((var2 ^ var1) != 685370724) {
            int var10000 = Integer.rotateLeft(1339454436 ^ var1, 12) - -1353340969;
        }

        return Cls_708.id_10502().id_6885();
    }

    private void id_10860() {
        try {
            try {
                int var12 = -2128151477;
                var12 = Integer.rotateLeft(var12 * 683732687, 24) ^ -489451820;
                var12 = Integer.rotateRight(System.identityHashCode(this) ^ var12, 27);
                int var13 = var12 ^ -1593741408;
                if ((var13 ^ var12) != -1593741408) {
                    int var10000 = (539464683 ^ var12) + -1175120070;
                }

                if ((874 & 0) != 0) {
                    throw new RuntimeException();
                }
            } catch (RuntimeException var14) {
                throw null;
            }

            if (!Cls_834.id_0021()) {
                id_10862();
            }

            List<IMediaSession> var1 = MediaPlayerInfo.INSTANCE.getMediaSessions();
            if (var1 == null || var1.isEmpty()) {
                this.id_4816 = null;
                this.id_7872 = false;
                return;
            }

            this.id_4816 = (IMediaSession)id_10863(var1.stream().filter(Cls_751::id_10864).sorted(Cls_751::id_6180).findFirst(), null);
            if (this.id_4816 != null && this.id_4816.getMedia() != null) {
                String var2 = this.id_4816.getMedia().getTitle();
                String var3 = this.id_4816.getMedia().getArtist();
                long var4 = this.id_4816.getMedia().getPosition();
                long var6 = this.id_4816.getMedia().getDuration();
                long var8 = var6 * (2143803575584254658L ^ 2143803575584254250L);
                boolean var10 = this.id_4816.getMedia().isPlaying();
                if (var4 != this.id_10855 || var10 != this.id_7872) {
                    this.id_10855 = var4;
                    this.id_8928 = var4 * (-8301788721906104431L ^ -8301788721906105223L);
                    this.id_9815 = System.currentTimeMillis();
                    this.id_7872 = var10;
                }

                String var11 = var3 + " - " + var2;
                if (!var11.equals(this.Cls_655)) {
                    this.Cls_655 = var11;
                    this.Cls_296 = "";
                    id_10865(Cls_708.id_10502(), var2, var3, var8);
                }
            } else {
                this.id_7872 = false;
            }
        } catch (Throwable var15) {
        }
    }

    private static boolean id_10864(IMediaSession var0) {
        int var1 = -2038618929;
        var1 = Integer.rotateLeft(var1 * -995646287, 4) ^ -2060329356;
        int var2 = var1 ^ 1488761664;
        if ((var2 ^ var1) != 1488761664) {
            int var10000 = (-557738097 ^ var1) + -604236072;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var0 != null && var0.getMedia() != null && (!var0.getMedia().getTitle().isEmpty() || !var0.getMedia().getArtist().isEmpty());
    }

    public class_2960 Cls_107() {
        try {
            try {
                int var18 = 518394506;
                var18 = Integer.rotateLeft(var18 * 1600683435, 25) ^ 1973912329;
                var18 = System.identityHashCode(this) ^ var18;
                int var19 = var18 ^ -6470069;
                if ((var19 ^ var18) != -6470069) {
                    int var10000 = (-512011071 ^ var18) - 624930248;
                }

                if ((430 & 0) != 0) {
                    throw new RuntimeException();
                }
            } catch (RuntimeException var20) {
                throw null;
            }

            if (!Cls_834.id_0021()) {
                id_10866();
                throw null;
            }

            if (this.id_4448.size() > Integer.rotateLeft(585682003 ^ 582536275, 13)) {
                this.id_4448.clear();
                this.id_10853.clear();
            }

            boolean var1 = this.id_4816.getOwner().toLowerCase().contains("spotify");
            byte[] var2 = this.id_4816.getMedia().getArtworkPng();
            int var3 = id_10867(var2);
            if (this.id_4448.containsKey(id_10868(var3))) {
                this.id_9732 = (Cls_349)this.id_10853.get(var3);
                return (class_2960)this.id_4448.get(var3);
            }

            class_2960 var4 = Moondlc.id("temp/" + id_10869());
            class_1011 var5 = id_10870(var2);
            class_1011 var6 = var5;
            if (var1) {
                int var7 = var5.method_4307();
                int var8 = var5.method_4323();
                int var9 = (int)(var7 * id_10871(3679905237712487649L ^ 913543138050349256L));
                int var10 = (int)(var7 * Double.longBitsToDouble(-3988812983558785200L ^ -641539418061247623L));
                int var11 = (int)(var8 * id_8014(-327000218497219506L ^ -4270982560551479193L));
                int var12 = var7 - var9 - var10;
                int var13 = var8 - var11;
                if (var12 > 0 && var13 > 0) {
                    var6 = new class_1011(var5.method_4318(), var12, var13, false);

                    for (int var14 = 0; var14 < var13; var14++) {
                        for (int var15 = 0; var15 < var12; var15++) {
                            int var16 = var15 + var9;
                            int var17 = id_10872(var5, var16, var14);
                            var6.method_61941(var15, var14, var17);
                        }
                    }

                    var5.close();
                }
            }

            class_1011 var22 = var6;
            mc.execute(() -> id_3427(var4, var22));
            this.id_9732 = this.NameProtectModule(var6, 1);
            this.id_10853.put(var3, this.id_9732);
            this.id_4448.put(var3, var4);
            return var4;
        } catch (Exception var21) {
            return null;
        }
    }

    private static int id_6180(IMediaSession var0, IMediaSession var1) {
        int var4 = 2078698522;
        var4 = Integer.rotateLeft(var4 * -706964445, 14) ^ 797408133;
        int var5 = var4 ^ -453332374;
        if ((var5 ^ var4) != -453332374) {
            int var10000 = (-1625498000 ^ var4) + -1518504615;
        }

        boolean var2 = var0.getMedia().isPlaying();
        boolean var3 = var1.getMedia().isPlaying();
        return Boolean.compare(var3, var2);
    }

    private static String id_10869() {
        int var3 = 1177591891;
        var3 = Integer.rotateLeft(var3 * 632225271, 15) ^ -788317973;
        int var4 = var3 ^ 1395379675;
        if ((var4 ^ var3) != 1395379675) {
            int var10000 = (354119048 ^ var3) + -1465520357;
        }

        StringBuilder var0 = new StringBuilder(-775684200 + 775684232);

        for (int var1 = 0; var1 < (id_7763(327057981) ^ -1136558360); var1++) {
            char var2 = (char)((1242032582 ^ 1242032551) + id_10854.nextInt(Integer.rotateLeft(-1207647332 ^ -1945844836, 7)));
            var0.append(var2);
        }

        return var0.toString();
    }

    public boolean Cls_109() {
        try {
            int var1 = -1755678182;
            var1 = Integer.rotateLeft(var1 * 1217316395, 25) ^ 428582961;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -596311404;
            if ((var2 ^ var1) != -596311404) {
                int var10000 = (1261402254 ^ var1) - 269609328;
            }

            if ((472 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        int var6 = this.id_4816 != null ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 13481;
        }

        return var6 != 0;
    }

    public IMediaSession id_4770() {
        int var1 = -319962058;
        var1 = Integer.rotateLeft(var1 * 1165234917, 27) ^ -1673460089;
        int var2 = var1 ^ -720453941;
        if ((var2 ^ var1) != -720453941) {
            int var10000 = (971209469 ^ var1) - 214829951;
        }

        return this.id_4816;
    }

    public Cls_349 NameProtectModule(class_1011 var1, int var2) {
        int var18 = -949281583;
        var18 = Integer.rotateLeft(var18 * -1271950715, 14) ^ 1930450919;
        var18 = System.identityHashCode(this) ^ var18;
        var18 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var18, 7);
        int var19 = var18 ^ 1519751622;
        if ((var19 ^ var18) != 1519751622) {
            int var10000 = (-1644262121 ^ var18) + -665551086;
        }

        if (!Cls_834.id_0021()) {
            id_10873();
            throw null;
        }

        int var3 = var1.method_4307();
        int var4 = id_0551(var1);
        long var5 = 0L;
        long var7 = 0L;
        long var9 = 0L;
        long var11 = 0L;
        int var13 = 0;
        int var14 = 0;

        while (var14 < var4) {
            for (int var15 = 0; var15 < var3; var15 += var2) {
                int var16 = id_5882(var1, var15, var14);
                int var17 = var16 >> (1219948611 ^ 1219948635) & (Integer.reverse(-321891707) ^ -1588982840);
                if (var17 != 0) {
                    var5 += var17;
                    var7 += var16 >> 268542484 + -268542468 & (1848788729 ^ 1848788486);
                    var9 += var16 >> (-2037082282 ^ -2037082274) & 257525051 - 257524796;
                    var11 += var16 & (1793223128 ^ 1793222951);
                    var13++;
                }
            }

            var14 += var2;
        }

        if (var13 == 0) {
            return Cls_349.Cls_121;
        }

        float var20 = Float.intBitsToFloat(-2116962853 + -1065989595);
        return new Cls_349((float)var7 / var13 + var20, (float)var9 / var13 + var20, (float)var11 / var13 + var20);
    }

    public Thread id_10874() {
        int var1 = 1835379089;
        var1 = Integer.rotateLeft(var1 * 1588729003, 10) ^ -884804845;
        int var2 = var1 ^ -1459647021;
        if ((var2 ^ var1) != -1459647021) {
            int var10000 = (-979753918 ^ var1) - 184293631;
        }

        return this.id_1379;
    }

    public Cls_349 id_6003() {
        int var1 = Cls_256.id_5126(-587467344);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 335892600;
        if ((var2 ^ var1) != 335892600) {
            int var10000 = Integer.rotateLeft(-922835512 ^ var1, 12) + 1530114675;
        }

        return this.id_9732;
    }

    public int id_10875() {
        try {
            int var1 = 50489333;
            var1 = Integer.rotateLeft(var1 * -1569315287, 22) ^ 448780243;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1727392235;
            if ((var2 ^ var1) != -1727392235) {
                int var10000 = (-1710722592 ^ var1) - -1662185347;
            }

            if ((597 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        Object[] var6 = new Object[1130174510 - 1130174503];
        var6[0] = this.id_1379;
        var6[1] = this.id_4816;
        var6[2] = this.id_9732;
        var6[3] = this.id_4448;
        var6[4] = this.id_10853;
        var6[5] = this.Cls_296;
        var6[id_10876(1225970650) ^ 1540049044] = this.Cls_655;
        return Objects.hash(var6);
    }

    private static void id_3427(class_2960 var0, class_1011 var1) {
        int var4 = 0;
        int var2 = 48934517;
        var2 = Integer.rotateLeft(var2 * -78510185, 17) ^ -1040719952;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227;

        while (true) {
            var4 = var3 - -1800750227 ^ -1800750227 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == -1392118200) {
                        int var64 = (Integer.rotateLeft(936941012 ^ var2, 9) - -946355225) * 936941013;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1585206343 ^ -1800750227) + -1800750227));
                        var64 = (Integer.rotateLeft(-1322953315 ^ var2, 9) - 2011364670) * -1322953315;
                        var64 = (int)(8329402701126626127L ^ var2 ^ 734230887720897278L);
                        var3 = (var2 ^ -1381892024 ^ -1800750227) + -1800750227 ^ 182570798 ^ 182570798;
                        var64 = (Integer.rotateRight(-1382637505 ^ var2, 8) - 161154780) * -1382637505;
                        var3 = (int)((var2 ^ -184936155 ^ -1800750227) + -1800750227 ^ -46757148226153044L ^ -46757148226153044L);
                        var4 += 3;
                        continue;
                    }

                    if (var4 == -1539815000) {
                        int var62 = Integer.rotateLeft(-1951451124 ^ var2, 4) - -292198225;
                        var62 = (int)(-1521298395049540839L ^ var2 ^ 8873841505846196247L);
                        var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227 + -1101130089 - -1101130089;
                        continue;
                    }

                    int var51 = Integer.rotateLeft(1128724453 ^ var2, 11) - 703964150;
                    var51 = (int)(-9082535763583374513L ^ var2 ^ 5674679678946291257L);
                    if (var4 == 1376183584) {
                        var51 = (Integer.rotateLeft(1412404593 ^ var2, 13) + 908113898) * 1412404593;
                        var51 = (int)(-7593848198404969649L ^ var2 ^ -8365292159381241621L);
                        var51 = (int)(3764917017412599951L ^ var2 ^ -6532431861862775378L);
                        var3 = (int)((var2 ^ 1561205080 ^ -1800750227) + -1800750227 ^ -6119957321668850840L ^ -6119957321668850840L);
                        var51 = (int)(2509052780616769224L ^ var2 ^ 1809165085255919730L);
                        var3 = (int)((var2 ^ -184936155 ^ -1800750227) + -1800750227 ^ -4004393714197832652L ^ -4004393714197832652L);
                        continue;
                    }

                    if (var4 == -1780072944) {
                        var51 = Integer.rotateRight(-1599034010 ^ var2, 7) - 2042797717;
                        var3 = (var2 ^ -1170112161 ^ -1800750227) + -1800750227 ^ 53377915 ^ 53377915;
                        var51 = (Integer.rotateLeft(2033699025 ^ var2, 18) + -1306595190) * 2033699025;
                        var51 = (int)(-4934424652247930033L ^ var2 ^ 3506196458367408859L);
                        var3 = (var2 ^ 155759257 ^ -1800750227) + -1800750227 ^ 301673876 ^ 301673876;
                        var51 = Integer.rotateRight(1524642791 ^ var2, 14) - 92530740;
                        var3 = (int)((var2 ^ -184936155 ^ -1800750227) + -1800750227 ^ -8174003512058704807L ^ -8174003512058704807L);
                        continue;
                    }
                    break;
                case 1:
                    if (var4 == 776046777) {
                        int var49 = Integer.rotateRight(1901179979 ^ var2, 17) + -1119718320;
                        var3 = (int)((var2 ^ 1294820816 ^ -1800750227) + -1800750227 ^ -8297332893620094180L ^ -8297332893620094180L);
                        var49 = Integer.rotateRight(-1587819798 ^ var2, 7) + -1904529007;
                        var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227 + -1748193570 - -1748193570;
                        continue;
                    }

                    if (var4 == -1741325903) {
                        int var48 = Integer.rotateRight(880579619 ^ var2, 9) + 1601408888;

                        try {
                            if ((451166439131046103L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227 + 436419420 - 436419420;
                        } catch (IllegalStateException var7) {
                            var3 = (int)((var2 ^ -184936155 ^ -1800750227) + -1800750227 ^ -1865965722459028645L ^ -1865965722459028645L);
                        }

                        var4++;
                        continue;
                    }

                    int var47 = Integer.rotateRight(44381703 ^ var2, 3) - 1449077268;
                case 2:
                case 3:
                default:
                    break;
                case 4:
                    if (var4 == 756621260) {
                        int var45 = (Integer.rotateLeft(2046089949 ^ var2, 18) - -922476546) * 2046089949;
                        var45 = (int)(-4952142234157520049L ^ var2 ^ 1490835625119112029L);
                        mc.method_1531().method_4616(var0, new class_1043(var1));
                        return;
                    }
                    break;
                case 5:
                    if (var4 == -184936155) {
                        int var44 = Integer.rotateRight(1240583210 ^ var2, 12) + -123381679;
                        if (!Cls_834.id_0025()) {
                            try {
                                var4 += 4;
                                var3 = (var2 ^ 756621260 ^ -1800750227) + -1800750227 ^ 1138900650 ^ 1138900650;
                            } catch (UnsupportedOperationException var8) {
                                var3 = (var2 ^ 756621260 ^ -1800750227) + -1800750227 ^ -438372726 ^ -438372726;
                            }

                            var4 += 4;
                        } else {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 1939979549 ^ -1800750227) + -1800750227));
                            var4 += 3;
                        }
                        continue;
                    }

                    if (var4 == 1853359901) {
                        int var41 = (Integer.rotateLeft(589737561 ^ var2, 7) + 1175239682) * 589737561;
                        var41 = (int)(-2192126688457594033L ^ var2 ^ -164237237939572999L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -184936155 ^ -1800750227) + -1800750227));
                        var41 = (Integer.rotateLeft(-820978916 ^ var2, 12) - 392701855) * -820978915;
                        var4 += 3;
                        continue;
                    }

                    int var39 = (Integer.rotateLeft(-1927942504 ^ var2, 4) + 436568995) * -1927942503;
                    if (var4 == 1939979549) {
                        var39 = (Integer.rotateLeft(-1021243076 ^ var2, 11) - -1520519809) * -1021243075;
                        throw null;
                    }
                    break;
                case 6:
                    if (var4 == -806466266) {
                        int var35 = (Integer.rotateRight(-1044981165 ^ var2, 11) + 2038566728) * -1044981165;
                        var3 = (int)((var2 ^ -1053379669 ^ -1800750227) + -1800750227 ^ 3698468024999979172L ^ 3698468024999979172L);
                        var35 = (Integer.rotateRight(1679873787 ^ var2, 15) + 609724320) * 1679873787;
                        var35 = (int)(-1463066880774407643L ^ var2 ^ -5356982102381528395L);
                        var3 = (int)((var2 ^ -1797230172 ^ -1800750227) + -1800750227 ^ -1574816380093592649L ^ -1574816380093592649L);
                        var35 = (int)(-8199063056346416983L ^ var2 ^ -2711525068399922753L);
                        var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227;
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 27667174) {
                        int var34 = (Integer.rotateLeft(-278104228 ^ var2, 16) - 41947999) * -278104227;

                        try {
                            if ((-1481558106607782831L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227 + 1209555268 - 1209555268;
                        } catch (ArithmeticException var6) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -184936155 ^ -1800750227) + -1800750227));
                        }

                        var4 += 3;
                        continue;
                    }

                    if (var4 == 840841198) {
                        int var33 = Integer.rotateRight(-1869437529 ^ var2, 5) - -2044744076;

                        try {
                            var3 = (var2 ^ -184936155 ^ -1800750227) + -1800750227 + 1428860576 - 1428860576;
                        } catch (UnsupportedOperationException var5) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -184936155 ^ -1800750227) + -1800750227));
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 922795223) {
                        int var10000 = Integer.rotateLeft(-4581535 ^ var2, 18) + -68783110;
                        var10000 = (int)(4397968841583684431L ^ var2 ^ -8086068982484183104L);
                        var3 = (var2 ^ -1421447562 ^ -1800750227) + -1800750227 + -988059746 - -988059746;
                        var10000 = (Integer.rotateLeft(267817904 ^ var2, 4) + -214335093) * 267817905;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -909508355 ^ -1800750227) + -1800750227));
                        var10000 = (Integer.rotateRight(-1545499437 ^ var2, 7) + -592597816) * -1545499437;
                        var3 = (int)((var2 ^ -184936155 ^ -1800750227) + -1800750227 ^ 8106697459894356369L ^ 8106697459894356369L);
                        var4 -= 2;
                        continue;
                    }
            }

            int var53 = Integer.rotateRight(779858947 ^ var2, 8) + -1520931944;
            var3 = (int)((var2 ^ -184936155 ^ -1800750227) + -1800750227 ^ -8242081040310852854L ^ -8242081040310852854L);
        }
    }

    public Map id_4393() {
        int var1 = Cls_256.id_5126(1078421833);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2023558109;
        if ((var2 ^ var1) != -2023558109) {
            int var10000 = Integer.rotateRight(-953836182 ^ var1, 11) + 569093905;
        }

        return this.id_4448;
    }

    private static int id_0551(class_1011 var0) {
        int var1 = 1465558690;
        var1 = Integer.rotateLeft(var1 * -1949016959, 17) ^ 810190241;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ 621916447;
        if ((var2 ^ var1) != 621916447) {
            int var10000 = (1917523901 ^ var1) + 464310518;
        }

        return var0.method_4323();
    }

    private static double id_8014(long var0) {
        int var2 = Cls_256.id_5126(-32624932);
        var2 = Integer.rotateLeft((int)var0 ^ var2, 10);
        int var3 = var2 ^ 1621669976;
        if ((var3 ^ var2) != 1621669976) {
            int var10000 = Integer.rotateLeft(-1633249660 ^ var2, 6) - 982112567;
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_10867(byte[] var0) {
        int var1 = 1885973964;
        var1 = Integer.rotateLeft(var1 * 415482891, 16) ^ -68812528;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 628917942;
        if ((var2 ^ var1) != 628917942) {
            int var10000 = (1427450746 ^ var1) + 349353327;
        }

        return Arrays.hashCode(var0);
    }

    private static class_1011 id_10870(byte[] var0) {
        int var1 = Cls_256.id_5126(1665993633);
        int var2 = var1 ^ 880160199;
        if ((var2 ^ var1) != 880160199) {
            int var10000 = Integer.rotateRight(1463494246 ^ var1, 13) - -1803074155;
        }

        try {
            return class_1011.method_49277(var0);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void id_10866() {
        int var0 = Cls_256.id_5126(-1380065815);
        int var1 = var0 ^ -1119470656;
        if ((var1 ^ var0) != -1119470656) {
            int var10000 = Integer.rotateLeft(284943913 ^ var0, 5) + 316571186;
            var10000 = (int)(-3294022401039996081L ^ var0 ^ 7879191696544106819L);
        }

        Cls_834.id_0022();
    }

    private static int id_5882(class_1011 var0, int var1, int var2) {
        int var3 = 778240548;
        var3 = Integer.rotateLeft(var3 * 1937545781, 18) ^ -59345958;
        var3 = Integer.rotateRight(var2 ^ var3, 6);
        int var4 = var3 ^ 700469269;
        if ((var4 ^ var3) != 700469269) {
            int var10000 = (128143921 ^ var3) - -1421598295;
        }

        return var0.method_61940(var1, var2);
    }

    private static int id_10872(class_1011 var0, int var1, int var2) {
        int var3 = 1719305822;
        var3 = Integer.rotateLeft(var3 * -936271333, 4) ^ -888479948;
        var3 = var2 ^ var3;
        int var4 = var3 ^ 1848601668;
        if ((var4 ^ var3) != 1848601668) {
            int var10000 = (139848218 ^ var3) + -1779128244;
        }

        return var0.method_61940(var1, var2);
    }

    private static boolean id_10395(Object var0, Object var1) {
        int var2 = -1175421718;
        var2 = Integer.rotateLeft(var2 * 651787991, 27) ^ 2048104148;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 636122455;
        if ((var3 ^ var2) != 636122455) {
            int var10000 = (-1676015171 ^ var2) + 1984650269;
        }

        return Objects.equals(var0, var1);
    }

    public String id_10877() {
        int var1 = 1566781535;
        var1 = Integer.rotateLeft(var1 * -603004057, 18) ^ 1587710537;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 952647085;
        if ((var2 ^ var1) != 952647085) {
            int var10000 = (1705709042 ^ var1) - -1136292547;
        }

        return this.Cls_296;
    }

    private static String id_6762(String var0, int var1, int var2, int var3) {
        int var6 = 620477231;
        var6 = Integer.rotateLeft(var6 * 1066286575, 20) ^ -401335130;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = var1 ^ var6;
        int var7 = var6 ^ -936601816;
        if ((var7 ^ var6) != -936601816) {
            int var10000 = (-321442809 ^ var6) + 2118531882;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1352856686 ^ var2 - var5) + id_10857, 4) ^ id_10856 + var5 * -837398543);
        }

        return new String(var4);
    }

    public Map id_10878() {
        int var1 = 1847718757;
        var1 = Integer.rotateLeft(var1 * 97214491, 8) ^ -1377942305;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 650242939;
        if ((var2 ^ var1) != 650242939) {
            int var10000 = (1222645790 ^ var1) - 690554566;
        }

        return this.id_10853;
    }

    private static void id_10865(Cls_708 var0, String var1, String var2, long var3) {
        int var5 = -341802683;
        var5 = Integer.rotateLeft(var5 * -644896167, 5) ^ -271012076;
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 4);
        int var6 = var5 ^ -281140269;
        if ((var6 ^ var5) != -281140269) {
            int var10000 = (77505174 ^ var5) + -625816549;
        }

        var0.id_10498(var1, var2, var3);
    }

    private static Object id_10863(Optional var0, Object var1) {
        int var2 = 630120566;
        var2 = Integer.rotateLeft(var2 * -1655773805, 28) ^ 1678845148;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 2);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2136603598;
        if ((var3 ^ var2) != 2136603598) {
            int var10000 = (1524046776 ^ var2) - -1338559620;
        }

        return var0.orElse(var1);
    }

    private static String[] id_1748(String var0) {
        int var5 = Cls_256.id_5126(713826903);
        int var6 = var5 ^ 837026568;
        if ((var6 ^ var5) != 837026568) {
            int var10000 = (Integer.rotateRight(459809119 ^ var5, 6) - 1442425276) * 459809119;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double id_10871(long var0) {
        int var2 = 425392573;
        var2 = Integer.rotateLeft(var2 * -515412313, 10) ^ 1446946531;
        int var3 = var2 ^ -2028456773;
        if ((var3 ^ var2) != -2028456773) {
            int var10000 = (-1639789306 ^ var2) - -878470140;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String[] djhj3m23b4(String var0) {
        return var0.split("\u0004\u000e", -1);
    }

    private static long id_9444(long var0, long var2) {
        int var4 = 2126063926;
        var4 = Integer.rotateLeft(var4 * 1607477387, 14) ^ -1968950037;
        var4 = Integer.rotateRight((int)var0 ^ var4, 10);
        int var5 = var4 ^ -776012505;
        if ((var5 ^ var4) != -776012505) {
            int var10000 = (-1358441455 ^ var4) + -1608349449;
        }

        return Math.min(var0, var2);
    }

    private static void id_10862() {
        int var0 = -1481713496;
        var0 = Integer.rotateLeft(var0 * 543268033, 5) ^ 1871575415;
        int var1 = var0 ^ -1633626702;
        if ((var1 ^ var0) != -1633626702) {
            int var10000 = (957222170 ^ var0) - -1477848730;
        }

        Cls_834.id_0022();
    }

    private static long id_9563(long var0, long var2) {
        int var4 = 1969544116;
        var4 = Integer.rotateLeft(var4 * 82772073, 26) ^ -2021999262;
        var4 = (int)var0 ^ var4;
        var4 = Integer.rotateLeft((int)var2 ^ var4, 25);
        int var5 = var4 ^ -1941446078;
        if ((var5 ^ var4) != -1941446078) {
            int var10000 = (-115131914 ^ var4) - -415440026;
        }

        return Math.min(var0, var2);
    }

    private static Integer id_10868(int var0) {
        int var1 = 848159543;
        var1 = Integer.rotateLeft(var1 * 1771266013, 25) ^ 1956146628;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -2028321458;
        if ((var2 ^ var1) != -2028321458) {
            int var10000 = (-1248352647 ^ var1) + 971955061;
        }

        return var0;
    }

    private static boolean id_10859(Object var0, Object var1) {
        int var2 = Cls_256.id_5126(-750024417);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 29);
        int var3 = var2 ^ -2130686731;
        if ((var3 ^ var2) != -2130686731) {
            int var10000 = Integer.rotateRight(1380697578 ^ var2, 13) + -74803567;
        }

        return Objects.equals(var0, var1);
    }

    public String id_2854() {
        int var1 = 1578425639;
        var1 = Integer.rotateLeft(var1 * 776092971, 10) ^ -379197831;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 717381853;
        if ((var2 ^ var1) != 717381853) {
            int var10000 = (1960230394 ^ var1) + 208971087;
        }

        return this.Cls_655;
    }

    private static String id_10879(String var0, int var1, int var2, int var3) {
        int var4 = 250861476;
        var4 = Integer.rotateLeft(var4 * -1919977025, 11) ^ -993627415;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        int var5 = var4 ^ -808859069;
        if ((var5 ^ var4) != -808859069) {
            int var10000 = (-1053155865 ^ var4) + 615709263;
        }

        return id_6762(var0, var1, var2, var3);
    }

    private static int id_10876(int var0) {
        int var1 = 165843912;
        var1 = Integer.rotateLeft(var1 * -2111388067, 20) ^ -588851281;
        var1 = Integer.rotateLeft(var0 ^ var1, 16);
        int var2 = var1 ^ 1716005252;
        if ((var2 ^ var1) != 1716005252) {
            int var10000 = (1873459788 ^ var1) - 535668065;
        }

        return Integer.reverse(var0);
    }

    private static void id_10873() {
        int var0 = Cls_256.id_5126(-380875293);
        int var1 = var0 ^ 545977588;
        if ((var1 ^ var0) != 545977588) {
            int var10000 = (Integer.rotateRight(-909723369 ^ var0, 12) - 1936591108) * -909723369;
        }

        Cls_834.id_0022();
    }

    private static int id_7763(int var0) {
        int var1 = -834273492;
        var1 = Integer.rotateLeft(var1 * -1328204125, 28) ^ 376783290;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1273576976;
        if ((var2 ^ var1) != -1273576976) {
            int var10000 = (2052275932 ^ var1) + 708650381;
        }

        return Integer.reverse(var0);
    }
}
