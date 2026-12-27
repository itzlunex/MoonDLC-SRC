package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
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
    private long id_10855 = -1L;
    private long id_8928 = 0L;
    private long id_9815 = 0L;
    private boolean id_7872 = false;
    private static final int id_10856 = -2030872550;
    private static final int id_10857 = -1356125983;

    public Cls_751() {
        this.id_1379 = new Thread(this::Cls_766);
        this.id_1379.setDaemon(true);
        this.id_1379.start();
    }

    public boolean id_10858(Object var1) {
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

    private void Cls_766() {
        while (true) {
            try {
                if (!Cls_834.id_0021()) {
                    Cls_834.id_0022();
                    throw null;
                }

                Thread.sleep(100L);
                this.id_10860();
            } catch (InterruptedException var5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean id_4771() {
        int var6 = this.id_4816 != null && this.id_7872 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 54;
        }

        return var6 != 0;
    }

    public long id_4758() {
        if (this.id_4816 == null || this.id_4816.getMedia() == null) {
            return 0L;
        }

        if (!this.id_7872) {
            return this.id_8928;
        }

        long var1 = System.currentTimeMillis() - this.id_9815;
        long var3 = this.id_8928 + id_9444(2000L, Math.max(0L, var1));
        long var5 = this.id_4816.getMedia().getDuration() * (1000L);
        return var5 > 0L ? id_9563(var5, var3) : var3;
    }

    public Cls_472 id_4772() {
        return Cls_708.id_10502().id_6885();
    }

    private void id_10860() {
        try {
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
                long var8 = var6 * (1000L);
                boolean var10 = this.id_4816.getMedia().isPlaying();
                if (var4 != this.id_10855 || var10 != this.id_7872) {
                    this.id_10855 = var4;
                    this.id_8928 = var4 * (1000L);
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
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var0 != null && var0.getMedia() != null && (!var0.getMedia().getTitle().isEmpty() || !var0.getMedia().getArtist().isEmpty());
    }

    public Identifier Cls_107() {
        try {
            if (!Cls_834.id_0021()) {
                id_10866();
                throw null;
            }

            if (this.id_4448.size() > 10) {
                this.id_4448.clear();
                this.id_10853.clear();
            }

            boolean var1 = this.id_4816.getOwner().toLowerCase().contains("spotify");
            byte[] var2 = this.id_4816.getMedia().getArtworkPng();
            int var3 = id_10867(var2);
            if (this.id_4448.containsKey(id_10868(var3))) {
                this.id_9732 = (Cls_349)this.id_10853.get(var3);
                return (Identifier)this.id_4448.get(var3);
            }

            Identifier var4 = Moondlc.id("temp/" + id_10869());
            NativeImage var5 = id_10870(var2);
            NativeImage var6 = var5;
            if (var1) {
                int var7 = var5.getWidth();
                int var8 = var5.getHeight();
                int var9 = (int)(var7 * 0.11);
                int var10 = (int)(var7 * 0.11);
                int var11 = (int)(var8 * 0.22);
                int var12 = var7 - var9 - var10;
                int var13 = var8 - var11;
                if (var12 > 0 && var13 > 0) {
                    var6 = new NativeImage(var5.getFormat(), var12, var13, false);

                    for (int var14 = 0; var14 < var13; var14++) {
                        for (int var15 = 0; var15 < var12; var15++) {
                            int var16 = var15 + var9;
                            int var17 = id_10872(var5, var16, var14);
                            var6.setColorArgb(var15, var14, var17);
                        }
                    }

                    var5.close();
                }
            }

            NativeImage var22 = var6;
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
        boolean var2 = var0.getMedia().isPlaying();
        boolean var3 = var1.getMedia().isPlaying();
        return Boolean.compare(var3, var2);
    }

    private static String id_10869() {
        StringBuilder var0 = new StringBuilder(32);

        for (int var1 = 0; var1 < (id_7763(327057981) ^ -1136558360); var1++) {
            char var2 = (char)((97) + id_10854.nextInt(26));
            var0.append(var2);
        }

        return var0.toString();
    }

    public boolean Cls_109() {
        int var6 = this.id_4816 != null ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var6 ^= 13481;
        }

        return var6 != 0;
    }

    public IMediaSession id_4770() {
        return this.id_4816;
    }

    public Cls_349 NameProtectModule(NativeImage var1, int var2) {
        if (!Cls_834.id_0021()) {
            id_10873();
            throw null;
        }

        int var3 = var1.getWidth();
        int var4 = id_0551(var1);
        long var7 = 0L;
        long var9 = 0L;
        long var11 = 0L;
        int var13 = 0;
        int var14 = 0;

        while (var14 < var4) {
            for (int var15 = 0; var15 < var3; var15 += var2) {
                int var16 = id_5882(var1, var15, var14);
                int var17 = var16 >> (24) & (255);
                if (var17 != 0) {
                    var7 += var16 >> 16 & (255);
                    var9 += var16 >> (8) & 255;
                    var11 += var16 & (255);
                    var13++;
                }
            }

            var14 += var2;
        }

        if (var13 == 0) {
            return Cls_349.Cls_121;
        }

        float var20 = 50.0F;
        return new Cls_349((float)var7 / var13 + var20, (float)var9 / var13 + var20, (float)var11 / var13 + var20);
    }

    public Thread id_10874() {
        return this.id_1379;
    }

    public Cls_349 id_6003() {
        return this.id_9732;
    }

    public int id_10875() {
        Object[] var6 = new Object[7];
        var6[0] = this.id_1379;
        var6[1] = this.id_4816;
        var6[2] = this.id_9732;
        var6[3] = this.id_4448;
        var6[4] = this.id_10853;
        var6[5] = this.Cls_296;
        var6[id_10876(1225970650) ^ 1540049044] = this.Cls_655;
        return Objects.hash(var6);
    }

    private static void id_3427(Identifier var0, NativeImage var1) {
        if (!Cls_834.id_0025()) {
            mc.getTextureManager().registerTexture(var0, new NativeImageBackedTexture(var1));
            return;
        }

        throw null;
    }

    public Map id_4393() {
        return this.id_4448;
    }

    private static int id_0551(NativeImage var0) {
        return var0.getHeight();
    }

    private static int id_10867(byte[] var0) {
        return Arrays.hashCode(var0);
    }

    private static NativeImage id_10870(byte[] var0) {
        try {
            return NativeImage.read(var0);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void id_10866() {
        Cls_834.id_0022();
    }

    private static int id_5882(NativeImage var0, int var1, int var2) {
        return var0.getColorArgb(var1, var2);
    }

    private static int id_10872(NativeImage var0, int var1, int var2) {
        return var0.getColorArgb(var1, var2);
    }

    private static boolean id_10395(Object var0, Object var1) {
        return Objects.equals(var0, var1);
    }

    public String id_10877() {
        return this.Cls_296;
    }

    private static String id_6762(String var0, int var1, int var2, int var3) {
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
        return this.id_10853;
    }

    private static void id_10865(Cls_708 var0, String var1, String var2, long var3) {
        var0.id_10498(var1, var2, var3);
    }

    private static Object id_10863(Optional var0, Object var1) {
        return var0.orElse(var1);
    }

    private static String[] id_1748(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] djhj3m23b4(String var0) {
        return var0.split("\u0004\u000e", -1);
    }

    private static long id_9444(long var0, long var2) {
        return Math.min(var0, var2);
    }

    private static void id_10862() {
        Cls_834.id_0022();
    }

    private static long id_9563(long var0, long var2) {
        return Math.min(var0, var2);
    }

    private static Integer id_10868(int var0) {
        return var0;
    }

    private static boolean id_10859(Object var0, Object var1) {
        return Objects.equals(var0, var1);
    }

    public String id_2854() {
        return this.Cls_655;
    }

    private static String id_10879(String var0, int var1, int var2, int var3) {
        return id_6762(var0, var1, var2, var3);
    }

    private static int id_10876(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_10873() {
        Cls_834.id_0022();
    }

    private static int id_7763(int var0) {
        return Integer.reverse(var0);
    }
}
