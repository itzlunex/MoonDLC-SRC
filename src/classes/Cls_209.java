package us.m0vy.moondlc.m0vyguard;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public final class Cls_209 implements Cls_412 {
    public static final int id_4154 = 96;
    private static final Cls_209 INSTANCE = new Cls_209();
    private final Object id_4159 = new Object();
    private final Object id_4160 = new Object();
    private final ArrayList id_4161 = new ArrayList(8192);
    private final ArrayDeque id_1352 = new ArrayDeque(32);
    private final float[] id_3381 = new float[22];
    private final float[] Cls_222 = new float[22];
    private final ExecutorService id_4162 = Executors.newSingleThreadExecutor(Cls_209::id_4163);
    private final Cls_255<Cls_024> Cls_369 = this::id_4164;
    private final Cls_255<Cls_764> id_4165 = this::id_4166;
    private volatile Cls_191 id_0923;
    private volatile boolean id_4167;
    private volatile boolean id_4168;
    private volatile boolean id_4169;
    private volatile int id_4170;
    private volatile float id_4171 = Float.intBitsToFloat(2143289344);
    private boolean id_4172;
    private boolean id_4173;
    private boolean id_1163;
    private long id_4174;
    private long id_4175;
    private int id_4176;
    private int id_0670 = 40;
    private int id_4177;
    private class_1309 id_4178;
    private int id_4179 = -2147483648;
    private float Cls_718;
    private float id_4180;
    private boolean id_2253;
    private Future id_4181;
    private Path id_4182;
    private Path Cls_762;
    private Path Cls_577;
    private static final int id_4183 = -1928587001;
    private static final int id_4184 = 32282064;

    private Cls_209() {
    }

    private static String id_2910(String var0, int var1, int var2, int var3) {
        return id_2412(var0, var1, var2, var3);
    }

    private static int id_4186(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private void id_3050() throws IOException {
        if (Files.isRegularFile(this.Cls_577)) {
            try (DataInputStream var1 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.Cls_577)))) {
                if (var1.readInt() != 1313686577 || var1.readInt() != 1) {
                    throw new IOException("Unsupported Neuro model format");
                }

                Cls_191 var2 = Cls_191.id_3673(var1);
                if (var1.read() != -1) {
                    throw new IOException("Unexpected trailing data in Neuro model");
                }

                this.id_0923 = var2;
            } catch (EOFException var8) {
                throw new IOException("Truncated Neuro model", var8);
            }
        }
    }

    private static void id_2825(String var0) {
        id_0847.id_0848(class_2561.method_30163(var0));
    }

    private static void id_4188(String var0) {
        id_0847.id_0850(class_2561.method_30163(var0));
    }

    public float id_2612() {
        Cls_191 var1 = this.id_0923;
        return var1 == null ? 0.0F : var1.id_3687();
    }

    private static Path id_4189(Path var0) {
        return id_4190(var0);
    }

    private static int id_4191(int var0) {
        return Integer.reverse(var0);
    }

    private void id_1436() {
        if (!this.id_4172) {
            this.id_4192();
        }
    }

    public void id_4193() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_4172) {
            this.id_4167 = false;
            this.id_4194();
            this.id_2690();
            List var1;
            Cls_191 var2;
            synchronized (this.id_4159) {
                var1 = List.copyOf(this.id_4161);
                var2 = this.id_0923;
            }

            synchronized (this.id_4160) {
                try {
                    this.id_4195(var1);
                    if (var2 != null) {
                        this.id_4196(var2);
                    }
                } catch (IOException var9) {
                    Moondlc.id_0872.error("Failed to persist Neuro state during shutdown", var9);
                }
            }

            Moondlc.getInstance().getEventManager().id_2585(this);
            this.id_4162.shutdownNow();

            try {
                if (!this.id_4162.awaitTermination(2L, TimeUnit.SECONDS)) {
                    Moondlc.id_0872.warn("Neuro trainer did not terminate within two seconds");
                }
            } catch (InterruptedException var8) {
                Thread.currentThread().interrupt();
            }

            this.id_4172 = false;
        }
    }

    public float id_4197() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_191 var1 = this.id_0923;
        return var1 == null ? 18.0F : var1.id_1081();
    }

    private static int id_4072(int var0) {
        return Integer.reverse(var0);
    }

    private boolean id_4198(long var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        synchronized (this.id_4159) {
            return this.id_4174 == var1 && !Thread.currentThread().isInterrupted();
        }
    }

    private void id_4166(Cls_764 var1) {
        this.id_4199(var1.id_4200());
    }

    private static void id_4201(Path var0) {
        id_4202(var0);
    }

    private void id_4203(List var1, long var2) {
        try {
            try {
                if (!Cls_834.id_0021()) {
                    Cls_834.id_0022();
                }

                synchronized (this.id_4160) {
                    if (!this.id_4198(var2)) {
                        return;
                    }

                    this.id_4195(var1);
                }

                if (var1.size() < (96) || !this.id_4198(var2)) {
                    return;
                }

                Cls_191 var42 = Cls_191.id_3710(var1, this::id_1278);
                synchronized (this.id_4159) {
                    if (!this.id_4198(var2)) {
                        return;
                    }

                    this.id_0923 = var42;
                }

                synchronized (this.id_4160) {
                    if (this.id_4198(var2)) {
                        this.id_4196(var42);
                    }
                }

                this.id_1665(
                    String.format(
                        Locale.ROOT,
                        "Neuro: trening zakończony — %d próbek, loss %.5f, pewność %.0f%%.",
                        var42.id_3670(),
                        var42.id_3721(),
                        var42.id_3687() * 100.0F
                    )
                );
            } catch (CancellationException var39) {
                Moondlc.id_0872.info("Neuro training cancelled");
            } catch (Exception var40) {
                Moondlc.id_0872.error("Neuro training or persistence failed", var40);
                this.id_4204("Neuro: trening nie powiódł się. Szczegóły zapisano w logu klienta.");
            }
        } finally {
            synchronized (this.id_4159) {
                if (this.id_4174 == var2) {
                    this.id_4169 = false;
                    this.id_4181 = null;
                }
            }
        }
    }

    public int id_0926() {
        return this.id_0670;
    }

    private void id_1665(String var1) {
        if (mc != null) {
            mc.execute(() -> id_2825(var1));
        }
    }

    private void id_1278(int var1, float var2) {
        this.id_4170 = var1;
        this.id_4171 = var2;
    }

    private static int id_4205(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_4206(Cls_209 var0) {
        var0.id_1436();
    }

    private void id_4204(String var1) {
        if (mc != null) {
            mc.execute(() -> id_4188(var1));
        }
    }

    public String id_4207() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_130(this);
        this.id_4167 = false;
        this.id_4194();
        id_3532(this);
        this.id_1371();
        synchronized (this.id_4159) {
            id_4208(this.id_4161);
            this.id_4175 = 0L;
            this.id_4176 = 0;
            this.id_0923 = null;
            this.id_4174++;
        }

        synchronized (this.id_4160) {
            id_4202(this.Cls_762);
            id_4209(this.Cls_577);
            id_4201(id_4189(this.Cls_762));
            id_4202(id_4190(this.Cls_577));
        }

        return "Neuro: dataset i model zostały wyczyszczone.";
    }

    private static String[] c3g69zaktw4(String var0) {
        return var0.split("\b\u000f", -1);
    }

    private static void id_4210(Cls_209 var0) {
        var0.id_1436();
    }

    private static String id_2412(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2015282928 ^ var2 - var5) + id_4184, 15) ^ id_4183 + var5 * 1513433581);
        }

        return new String(var4);
    }

    private static void Cls_658(Cls_209 var0) {
        var0.id_4211();
    }

    public String id_4177() {
        if (!id_4212()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_1436();
        if (!this.id_4167) {
            return "Neuro: nagrywanie nie jest aktywne.";
        }

        this.id_4167 = false;
        this.id_1371();
        List var1;
        synchronized (this.id_4159) {
            var1 = List.copyOf(this.id_4161);
            long var2 = ++this.id_4174;
            this.id_4169 = var1.size() >= 96;
            this.id_4170 = 0;
            this.id_4171 = id_4213(2143289344);
            this.id_4181 = this.id_4162.submit(() -> this.id_4214(var1, var2));
        }

        return var1.size() < (96)
            ? "Neuro: zapisano " + var1.size() + " próbek, ale potrzeba co najmniej 96. Nagraj dłuższą walkę."
            : "Neuro: zapisano " + var1.size() + " próbek z " + this.id_4176 + " ataków. Trening działa w tle.";
    }

    public String id_4215() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_4216(this);
        this.id_2690();
        this.id_4194();
        AuraModule var1 = AuraModule.id_4217();
        if (var1.id_0007()) {
            var1.id_1384(false, false);
        }

        id_4218(this);
        this.id_4176 = 0;
        this.id_1163 = false;
        this.id_4167 = true;
        return "Neuro: recording ręcznej walki rozpoczęty. Walcz normalnie; dane zapiszą się po .neuro stop.";
    }

    private void id_4214(List var1, long var2) {
        this.id_4203(var1, var2);
    }

    public void id_4192() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        synchronized (this.id_4159) {
            if (!this.id_4172) {
                this.id_4182 = Cls_586.id_2782.toPath().resolve(id_2412("㥧抟䲚뚲\ue0da", id_4220(1787807047) ^ -566478391, 235646287, 1150342167));
                this.Cls_762 = this.id_4182
                    .resolve("combat-sa".concat(id_2412("鞣챍\ue244ᡢ丁摏騲뀯\ue6d5", 1251684307, id_4191(789772602) ^ 1878891492, 1150342167)));
                this.Cls_577 = this.id_4182
                    .resolve(
                        id_4221(
                            id_2412(
                                "幯ց⮏통蟕귛叠秶⽘픫לּ",
                                id_4072(-1949492182) ^ 1522574884,
                                332838137,
                                1150342167
                            ),
                            id_2412("䪉ᅻ㽧씊錿뤬䜒", 1727795257, id_4205(1099819825) ^ -22206317, 1150342167)
                        )
                    );
                Cls_658(this);
                id_4222(Moondlc.getInstance().getEventManager(), this);
                this.id_4172 = true;
            }
        }
    }

    public static Cls_209 id_4223() {
        return INSTANCE;
    }

    private static Thread id_4163(Runnable var0) {
        Thread var2 = null;

        if (!Cls_834.id_0025()) {
            Thread var1 = new Thread(var0, "moondlc-neuro-trainer");
            var1.setDaemon(true);
            var1.setUncaughtExceptionHandler(Cls_209::id_4224);
            var2 = var1;
            return var2;
        }

        throw null;
    }

    private void id_4164(Cls_024 var1) {
        this.id_4225();
    }

    public String id_0005() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        id_4226(this);
        Cls_191 var1 = this.id_0923;
        int var2;
        synchronized (this.id_4159) {
            var2 = this.id_4161.size();
        }

        String var8 = this.id_4167 ? "record" : (this.id_4168 ? "play" : (this.id_4169 ? "training" : "idle"));
        if (var1 == null) {
            String var4 = this.id_4169 ? ", epoka=" + this.id_4170 + (Float.isFinite(this.id_4171) ? String.format(Locale.ROOT, ", loss=%.5f", this.id_4171) : "") : "";
            return "Neuro: tryb=" + var8 + ", próbki=" + var2 + ", model=brak" + var4 + ".";
        } else {
            Locale var10 = Locale.ROOT;
            String var10001 = "Neuro: tryb=%s, próbki=%d, model=%d próbek/%d epok, loss=%.5f, pewność=%.0f%%.";
            Object[] var10002 = new Object[6];
            var10002[0] = var8;
            var10002[1] = var2;
            var10002[2] = var1.id_3670();
            var10002[3] = var1.id_3722();
            var10002[4] = var1.id_3721();
            var10002[5] = var1.id_3687() * 100.0F;
            return String.format(var10, var10001, var10002);
        }
    }

    public String id_4227() {
        id_4210(this);
        if (this.id_4167) {
            return this.id_4177();
        } else if (this.id_4168) {
            Cls_431(this);
            return "Neuro: odtwarzanie zatrzymane.";
        } else if (this.id_4169) {
            this.id_2690();
            return id_2412("쓶鼮넫䬃ᵫ㜭줊\ue349떢來憘㯠췲\ue7c8빢倯", -353794311, id_4228(-1896574926) ^ -1557864451, 287935986)
                .concat(id_2412("헐踶ꀥ娂\u0c74♳\ud842\uf25a꒠廑烟⫤\udcfa\uf6d2꼲", id_4186(965864545, 22), 353865751, 287935986))
                .concat("chczasowy model")
                .concat(" pozostał bez zmian.");
        } else {
            return "Neuro: żaden tryb nie jest aktywny.";
        }
    }

    public String id_4229() {
        id_4206(this);
        if (this.id_4167) {
            return "Neuro: najpierw zakończ nagrywanie komendą .neuro stop.";
        }

        if (this.id_4169) {
            return "Neuro: trening nadal trwa (epoka " + this.id_4170 + ").";
        }

        if (this.id_0923 == null) {
            return "Neuro: brak wytrenowanego modelu. Użyj .neuro record, walcz i wpisz .neuro stop.";
        }

        AuraModule var1 = AuraModule.id_4217();
        id_4230(var1.id_4231);
        this.id_4173 = !var1.id_0007();
        if (this.id_4173) {
            id_2743(var1, true, false);
        }

        this.id_4168 = true;
        return id_4232(
            Locale.ROOT,
            "Neuro: odtwarzanie aktywne (%d próbek, pewność %.0f%%).",
            new Object[]{Cls_551(this.id_0923), this.id_0923.id_3687() * 100.0F}
        );
    }

    public boolean id_4233(float[] var1, float[] var2, float[] var3) {
        Cls_191 var4 = this.id_0923;
        if (this.id_4168 && var4 != null) {
            var4.id_3709(var1, var2, var3);
            return Float.isFinite(var3[0]) && Float.isFinite(var3[1]);
        }

        int var9 = 0;
        if (Cls_834.id_0661() == 0) {
            var9 = 0 ^ 3197;
        }

        return var9 != 0;
    }

    public float id_4234() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_191 var1 = this.id_0923;
        return var1 == null ? 30.0F : var1.id_3720();
    }

    public boolean id_4235() {
        return this.id_4168;
    }

    private class_1309 id_4236() {
        if (mc.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1309 var2 && this.id_4237(var2)) {
            return var2;
        } else {
            class_746 var19 = mc.field_1724;
            class_1309 var20 = null;
            double var22 = Double.longBitsToDouble(9218868437227405312L);

            for (class_1297 var6 : mc.field_1687.method_18112()) {
                if (var6 instanceof class_1309 var7 && this.id_4237(var7)) {
                    class_243 var8 = var7.method_5829().method_1005();
                    double var9 = var19.method_33571().method_1025(var8);
                    if (!(var9 > 64.0)) {
                        Cls_772 var11 = id_0406.id_3326(var8);
                        float var12 = Math.abs(id_0406.id_1475(var19.method_36454(), var11.id_0036()));
                        float var13 = Math.abs(var11.id_0029() - var19.method_36455());
                        if (!(var12 > 72.0F)
                            && !(var13 > 55.0F)) {
                            double var14 = var12
                                + var13 * 0.55
                                + Math.sqrt(var9) * 0.35;
                            if (var14 < var22) {
                                var22 = var14;
                                var20 = var7;
                            }
                        }
                    }
                }
            }

            return var20;
        }
    }

    private void id_4238() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (AuraModule.id_4217().id_0007()) {
                this.id_4239();
                if (!this.id_1163) {
                    this.id_1163 = true;
                    id_0847.id_4240(class_2561.method_30163("Neuro: nagrywanie wstrzymane, ponieważ Aura jest włączona."));
                }
            } else {
                class_1309 var1 = this.id_4177 > 0 && this.id_4237(this.id_4178) ? this.id_4178 : this.id_4236();
                if (var1 == null) {
                    this.id_4239();
                } else {
                    class_746 var2 = mc.field_1724;
                    float var3 = var2.method_36454();
                    float var4 = var2.method_36455();
                    float var5 = this.id_2253 ? class_3532.method_15393(var3 - this.Cls_718) : 0.0F;
                    float var6 = this.id_2253 ? var4 - this.id_4180 : 0.0F;
                    if (this.id_2253
                        && this.id_4179 == var1.method_5628()
                        && Float.isFinite(var5)
                        && Float.isFinite(var6)
                        && Math.abs(var5) <= 120.0F
                        && Math.abs(var6) <= 90.0F) {
                        Cls_505 var7 = new Cls_505((float[])this.id_3381.clone(), id_4241.id_4242(var5), id_4241.id_4243(var6));
                        if (this.id_4177 > 0 && this.id_4178 == var1) {
                            this.id_4244(var7);
                        } else {
                            this.id_4245(var1.method_5628(), var7);
                        }
                    }

                    Cls_772 var9 = new Cls_772(var3, var4);
                    Cls_772 var8 = id_0406.id_3326(var1.method_5829().method_1005());
                    id_4241.id_1822(this.Cls_222, var2, var1, var9, var8, var5, var6, this.id_0670, var2.method_7261(0.0F) >= 0.9F);
                    System.arraycopy(this.Cls_222, 0, this.id_3381, 0, 22);
                    this.id_4179 = var1.method_5628();
                    this.Cls_718 = var3;
                    this.id_4180 = var4;
                    this.id_2253 = true;
                    if (this.id_4177 > 0) {
                        this.id_4177--;
                        if (this.id_4177 == 0) {
                            this.id_4178 = null;
                        }
                    }
                }
            }
        }
    }

    private void id_4199(class_1297 var1) {
        if (var1 instanceof class_1309 var2 && mc.field_1724 != null) {
            if (this.id_4168) {
                this.id_0670 = 0;
            }

            if (this.id_4167 && !AuraModule.id_4217().id_0007()) {
                this.id_0670 = 0;
                this.id_4178 = var2;
                this.id_4177 = 26;
                this.id_4176++;

                for (id_4246 var4 : (Iterable<id_4246>)this.id_1352) {
                    if (var4.id_4247 == var2.method_5628()) {
                        this.id_4244(var4.Cls_210);
                    }
                }

                this.id_1352.clear();
            }
        }
    }

    private boolean id_4237(class_1309 var1) {
        int var7 = var1 != null
                && var1 != mc.field_1724
                && var1.method_5805()
                && !var1.method_7325()
                && var1.method_37908() == mc.field_1687
                && mc.field_1724.method_5858(var1) <= 64.0
            ? 1
            : 0;
        if (Cls_834.id_0661() == 0) {
            var7 ^= 49204;
        }

        return var7 != 0;
    }

    private void id_4244(Cls_505 var1) {
        if (!(Math.abs(var1.id_3715()) < 5.0E-4F)
            || !(Math.abs(var1.id_3716()) < 5.0E-4F)
            || ThreadLocalRandom.current().nextInt(3) == 0) {
            synchronized (this.id_4159) {
                this.id_4175++;
                if (this.id_4161.size() < 100000) {
                    this.id_4161.add(var1);
                } else {
                    long var3 = ThreadLocalRandom.current().nextLong(this.id_4175);
                    if (var3 < (100000L)) {
                        this.id_4161.set((int)var3, var1);
                    }
                }
            }
        }
    }

    private void id_4245(int var1, Cls_505 var2) {
        if (this.id_1352.size() == (32)) {
            this.id_1352.removeFirst();
        }

        this.id_1352.addLast(new id_4246(var1, var2));
    }

    private void id_2690() {
        synchronized (this.id_4159) {
            this.id_4174++;
            if (this.id_4181 != null) {
                this.id_4181.cancel(true);
                this.id_4181 = null;
            }

            this.id_4169 = false;
            this.id_4170 = 0;
            this.id_4171 = Float.intBitsToFloat(2143289344);
        }
    }

    private void id_4194() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_4168 = false;
        if (this.id_4173) {
            AuraModule var1 = AuraModule.id_4217();
            if (var1.id_0007()) {
                var1.id_1384(false, false);
            }
        }

        this.id_4173 = false;
    }

    private void id_1371() {
        this.id_1352.clear();
        this.id_4178 = null;
        this.id_4177 = 0;
        this.id_0670 = 40;
        this.id_4239();
    }

    private void id_4225() {
        if (this.id_4167 || this.id_4168) {
            this.id_0670 = Math.min(40, this.id_0670 + 1);
            if (this.id_4167) {
                this.id_4238();
            }
        }
    }

    private void id_4248() throws IOException {
        if (Files.isRegularFile(this.Cls_762)) {
            ArrayList var1 = new ArrayList();

            try (DataInputStream var2 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.Cls_762)))) {
                label80: {
                    if (var2.readInt() == 1313100593 && var2.readInt() == 1) {
                        int var3 = var2.readInt();
                        int var4 = var2.readInt();
                        if (var3 == 22 && var4 >= 0 && var4 <= (100000)) {
                            var1.ensureCapacity(var4);

                            for (int var5 = 0; var5 < var4; var5++) {
                                float[] var6 = new float[22];

                                for (int var7 = 0; var7 < (22); var7++) {
                                    var6[var7] = var2.readFloat();
                                    if (!Float.isFinite(var6[var7])) {
                                        throw new IOException("Non-finite Neuro dataset feature");
                                    }
                                }

                                float var15 = var2.readFloat();
                                float var8 = var2.readFloat();
                                if (!Float.isFinite(var15) || !Float.isFinite(var8)) {
                                    throw new IOException("Non-finite Neuro dataset output");
                                }

                                var1.add(new Cls_505(var6, var15, var8));
                            }

                            if (var2.read() == -1) {
                                break label80;
                            }

                            throw new IOException("Unexpected trailing data in Neuro dataset");
                        }

                        throw new IOException("Corrupt Neuro dataset header");
                    }

                    throw new IOException("Unsupported Neuro dataset format");
                }
            } catch (EOFException var13) {
                throw new IOException("Truncated Neuro dataset", var13);
            }

            this.id_4161.clear();
            this.id_4161.addAll(var1);
            this.id_4175 = this.id_4161.size();
        }
    }

    private void id_4239() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        this.id_2253 = false;
        this.id_4179 = -2147483648;
    }

    private void id_4211() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        synchronized (this.id_4160) {
            try {
                Files.createDirectories(this.id_4182);
                this.id_4248();
            } catch (IOException var7) {
                this.id_4161.clear();
                this.id_4175 = 0L;
                Moondlc.id_0872.error("Failed to load Neuro dataset", var7);
            }

            try {
                this.id_3050();
            } catch (IOException var6) {
                this.id_0923 = null;
                Moondlc.id_0872.error("Failed to load Neuro model", var6);
            }
        }
    }

    private static Path id_4190(Path var0) {
        return var0.resolveSibling(var0.getFileName() + ".tmp");
    }

    private void id_4196(Cls_191 var1) throws IOException {
        Files.createDirectories(this.id_4182);
        Path var2 = id_4190(this.Cls_577);

        try (DataOutputStream var3 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var2)))) {
            var3.writeInt(1313686577);
            var3.writeInt(1);
            var1.id_3679(var3);
        }

        id_4249(var2, this.Cls_577);
    }

    private void id_4195(List var1) throws IOException {
        Files.createDirectories(this.id_4182);
        Path var2 = id_4190(this.Cls_762);

        try (DataOutputStream var3 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var2)))) {
            var3.writeInt(1313100593);
            var3.writeInt(1);
            var3.writeInt(22);
            var3.writeInt(var1.size());

            for (Cls_505 var5 : (List<Cls_505>)var1) {
                for (float var9 : var5.id_3683()) {
                    var3.writeFloat(var9);
                }

                var3.writeFloat(var5.id_3715());
                var3.writeFloat(var5.id_3716());
            }
        }

        id_4249(var2, this.Cls_762);
    }

    private static void id_4249(Path var0, Path var1) throws IOException {
        try {
            Files.move(var0, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException var3) {
            Files.move(var0, var1, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static void id_4202(Path var0) {
        try {
            Files.deleteIfExists(var0);
        } catch (IOException var4) {
            Moondlc.id_0872.error("Failed to delete Neuro file {}", var0, var4);
        }
    }

    private static void id_4209(Path var0) {
        id_4202(var0);
    }

    private static String id_4221(String var0, String var1) {
        return var0.concat(var1);
    }

    private static void id_4208(ArrayList var0) {
        var0.clear();
    }

    private static String id_4250(String var0, int var1, int var2, int var3) {
        return id_2412(var0, var1, var2, var3);
    }

    private static int id_4220(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_4251(String var0, int var1, int var2, int var3) {
        return id_2412(var0, var1, var2, var3);
    }

    private static void id_4222(Cls_606 var0, Object var1) {
        var0.id_3618(var1);
    }

    private static String id_4252(String var0, int var1, int var2, int var3) {
        return id_2412(var0, var1, var2, var3);
    }

    private static int Cls_551(Cls_191 var0) {
        return var0.id_3670();
    }

    private static void id_4218(Cls_209 var0) {
        var0.id_1371();
    }

    private static void id_4216(Cls_209 var0) {
        var0.id_1436();
    }

    private static void id_4226(Cls_209 var0) {
        var0.id_1436();
    }

    private static Cls_743 id_4230(Cls_743 var0) {
        return var0.id_1416();
    }

    private static boolean id_4212() {
        return Cls_834.id_0021();
    }

    private static void id_4224(Thread var0, Throwable var1) {
        Moondlc.id_0872.error("Uncaught error in Neuro trainer", var1);
    }

    private static String id_4232(Locale var0, String var1, Object[] var2) {
        return String.format(var0, var1, var2);
    }

    private static void Cls_431(Cls_209 var0) {
        var0.id_4194();
    }

    private static void id_3532(Cls_209 var0) {
        var0.id_2690();
    }

    private static void id_2743(AuraModule var0, boolean var1, boolean var2) {
        var0.id_1384(var1, var2);
    }

    private static int id_4228(int var0) {
        return Integer.reverse(var0);
    }

    private static void Cls_130(Cls_209 var0) {
        var0.id_1436();
    }

    private static String[] id_1604(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_4213(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static String id_4253(String var0, int var1, int var2, int var3) {
        return id_2412(var0, var1, var2, var3);
    }
}
