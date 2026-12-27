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
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.network.ClientPlayerEntity;
import us.movy.moondlc.Moondlc;

public final class NeuroRotationManager implements ClientAccess {
    public static final int id_4154 = 96;
    private static final NeuroRotationManager INSTANCE = new NeuroRotationManager();
    private final Object object = new Object();
    private final Object object2 = new Object();
    private final ArrayList list = new ArrayList(8192);
    private final ArrayDeque queue = new ArrayDeque(32);
    private final float[] id_3381 = new float[22];
    private final float[] Cls_222 = new float[22];
    private final ExecutorService executorService = Executors.newSingleThreadExecutor(NeuroRotationManager::computeThread);
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<PostAttackEvent> postAttackListener = this::onPostAttack;
    private volatile NeuroNetwork neuroNetwork;
    private volatile boolean recording;
    private volatile boolean playing;
    private volatile boolean training;
    private volatile int id_4170;
    private volatile float id_4171 = Float.intBitsToFloat(2143289344);
    private boolean initialized;
    private boolean id_4173;
    private boolean id_1163;
    private long id_4174;
    private long listCount;
    private int id_4176;
    private int id_0670 = 40;
    private int id_4177;
    private LivingEntity entity;
    private int id = -2147483648;
    private float yaw;
    private float pitch;
    private boolean id_2253;
    private Future future;
    private Path path;
    private Path path2;
    private Path path3;
    private static final int id_4183 = -1928587001;
    private static final int id_4184 = 32282064;

    private NeuroRotationManager() {
    }

    private void updateNeuroNetwork() throws IOException {
        if (Files.isRegularFile(this.path3)) {
            try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.path3)))) {
                if (dataInputStream.readInt() != 1313686577 || dataInputStream.readInt() != 1) {
                    throw new IOException("Unsupported Neuro model format");
                }

                NeuroNetwork neuroNetwork = NeuroNetwork.create(dataInputStream);
                if (dataInputStream.read() != -1) {
                    throw new IOException("Unexpected trailing data in Neuro model");
                }

                this.neuroNetwork = neuroNetwork;
            } catch (EOFException exception) {
                throw new IOException("Truncated Neuro model", exception);
            }
        }
    }

    private static void sendMessage(String string) {
        ChatUtil.sendMessage(Text.of(string));
    }

    private static void addMessage(String string) {
        ChatUtil.addMessage(Text.of(string));
    }

    public float id_2612() {
        NeuroNetwork neuroNetwork = this.neuroNetwork;
        return neuroNetwork == null ? 0.0F : neuroNetwork.id_3687();
    }

    private void ensureInitialized() {
        if (!this.initialized) {
            this.initialize();
        }
    }

    public void id_4193() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.initialized) {
            this.recording = false;
            this.stopPlayback();
            this.cancelTraining();
            List list;
            NeuroNetwork neuroNetwork;
            synchronized (this.object) {
                list = List.copyOf(this.list);
                neuroNetwork = this.neuroNetwork;
            }

            synchronized (this.object2) {
                try {
                    this.saveSamples(list);
                    if (neuroNetwork != null) {
                        this.saveNetwork(neuroNetwork);
                    }
                } catch (IOException exception) {
                    Moondlc.LOGGER.error("Failed to persist Neuro state during shutdown", exception);
                }
            }

            Moondlc.getInstance().getEventManager().unregister(this);
            this.executorService.shutdownNow();

            try {
                if (!this.executorService.awaitTermination(2L, TimeUnit.SECONDS)) {
                    Moondlc.LOGGER.warn("Neuro trainer did not terminate within two seconds");
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }

            this.initialized = false;
        }
    }

    public float id_4197() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        NeuroNetwork neuroNetwork = this.neuroNetwork;
        return neuroNetwork == null ? 18.0F : neuroNetwork.id_1081();
    }

    private boolean isInterrupted(long var1) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        synchronized (this.object) {
            return this.id_4174 == var1 && !Thread.currentThread().isInterrupted();
        }
    }

    private void onPostAttack(PostAttackEvent event) {
        this.id_4199(event.getEntity());
    }

    private void id_4203(List list, long var2) {
        try {
            try {
                if (!LauncherSession.isVerified()) {
                    LauncherSession.markUnverified();
                }

                synchronized (this.object2) {
                    if (!this.isInterrupted(var2)) {
                        return;
                    }

                    this.saveSamples(list);
                }

                if (list.size() < 96 || !this.isInterrupted(var2)) {
                    return;
                }

                NeuroNetwork neuroNetwork = NeuroNetwork.create(list, this::id_1278);
                synchronized (this.object) {
                    if (!this.isInterrupted(var2)) {
                        return;
                    }

                    this.neuroNetwork = neuroNetwork;
                }

                synchronized (this.object2) {
                    if (this.isInterrupted(var2)) {
                        this.saveNetwork(neuroNetwork);
                    }
                }

                this.id_1665(
                    String.format(
                        Locale.ROOT,
                        "Neuro: trening zakończony — %d próbek, loss %.5f, pewność %.0f%%.",
                        neuroNetwork.getListCount(),
                        neuroNetwork.getB2(),
                        neuroNetwork.id_3687() * 100.0F
                    )
                );
            } catch (CancellationException exception) {
                Moondlc.LOGGER.info("Neuro training cancelled");
            } catch (Exception exception) {
                Moondlc.LOGGER.error("Neuro training or persistence failed", exception);
                this.id_4204("Neuro: trening nie powiódł się. Szczegóły zapisano w logu klienta.");
            }
        } finally {
            synchronized (this.object) {
                if (this.id_4174 == var2) {
                    this.training = false;
                    this.future = null;
                }
            }
        }
    }

    public int id_0926() {
        return this.id_0670;
    }

    private void id_1665(String string) {
        if (mc != null) {
            mc.execute(() -> sendMessage(string));
        }
    }

    private void id_1278(int var1, float var2) {
        this.id_4170 = var1;
        this.id_4171 = var2;
    }

    private void id_4204(String string) {
        if (mc != null) {
            mc.execute(() -> addMessage(string));
        }
    }

    public String id_4207() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.ensureInitialized();
        this.recording = false;
        this.stopPlayback();
        this.cancelTraining();
        this.resetTracking();
        synchronized (this.object) {
            this.list.clear();
            this.listCount = 0L;
            this.id_4176 = 0;
            this.neuroNetwork = null;
            this.id_4174++;
        }

        synchronized (this.object2) {
            deleteQuietly(this.path2);
            deleteQuietly(this.path3);
            deleteQuietly(resolveSibling(this.path2));
            deleteQuietly(resolveSibling(this.path3));
        }

        return "Neuro: dataset i model zostały wyczyszczone.";
    }

    public String id_4177() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.ensureInitialized();
        if (!this.recording) {
            return "Neuro: nagrywanie nie jest aktywne.";
        }

        this.recording = false;
        this.resetTracking();
        List list;
        synchronized (this.object) {
            list = List.copyOf(this.list);
            long var2 = ++this.id_4174;
            this.training = list.size() >= 96;
            this.id_4170 = 0;
            this.id_4171 = Float.intBitsToFloat(2143289344);
            this.future = this.executorService.submit(() -> this.id_4214(list, var2));
        }

        return list.size() < 96
            ? "Neuro: zapisano " + list.size() + " próbek, ale potrzeba co najmniej 96. Nagraj dłuższą walkę."
            : "Neuro: zapisano " + list.size() + " próbek z " + this.id_4176 + " ataków. Trening działa w tle.";
    }

    public String id_4215() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.ensureInitialized();
        this.cancelTraining();
        this.stopPlayback();
        AuraModule auraModule = AuraModule.getInstance();
        if (auraModule.isEnabled()) {
            auraModule.setEnabled(false, false);
        }

        this.resetTracking();
        this.id_4176 = 0;
        this.id_1163 = false;
        this.recording = true;
        return "Neuro: recording ręcznej walki rozpoczęty. Walcz normalnie; dane zapiszą się po .neuro stop.";
    }

    private void id_4214(List list, long var2) {
        this.id_4203(list, var2);
    }

    public void initialize() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        synchronized (this.object) {
            if (!this.initialized) {
                this.path = FileManager.FILE.toPath().resolve("neuro");
                this.path2 = this.path
                    .resolve("combat-samples.nds");
                this.path3 = this.path
                    .resolve(
                        "rotation-model.nnm"
                    );
                this.id_4211();
                Moondlc.getInstance().getEventManager().register(this);
                this.initialized = true;
            }
        }
    }

    public static NeuroRotationManager getInstance() {
        return INSTANCE;
    }

    private static Thread computeThread(Runnable action) {
        Thread moondlcNeuroTrainer2 = null;

        if (!LauncherSession.isTampered()) {
            Thread moondlcNeuroTrainer = new Thread(action, "moondlc-neuro-trainer");
            moondlcNeuroTrainer.setDaemon(true);
            moondlcNeuroTrainer.setUncaughtExceptionHandler(NeuroRotationManager::errorLogger);
            moondlcNeuroTrainer2 = moondlcNeuroTrainer;
            return moondlcNeuroTrainer2;
        }

        throw null;
    }

    private void onTick(TickEvent event) {
        this.id_4225();
    }

    public String id_0005() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.ensureInitialized();
        NeuroNetwork neuroNetwork = this.neuroNetwork;
        int listCount;
        synchronized (this.object) {
            listCount = this.list.size();
        }

        String text = this.recording ? "record" : (this.playing ? "play" : (this.training ? "training" : "idle"));
        if (neuroNetwork == null) {
            String text2 = this.training ? ", epoka=" + this.id_4170 + (Float.isFinite(this.id_4171) ? String.format(Locale.ROOT, ", loss=%.5f", this.id_4171) : "") : "";
            return "Neuro: tryb=" + text + ", próbki=" + listCount + ", model=brak" + text2 + ".";
        } else {
            Locale root = Locale.ROOT;
            String text2 = "Neuro: tryb=%s, próbki=%d, model=%d próbek/%d epok, loss=%.5f, pewność=%.0f%%.";
            Object[] objects = new Object[6];
            objects[0] = text;
            objects[1] = listCount;
            objects[2] = neuroNetwork.getListCount();
            objects[3] = neuroNetwork.getA2();
            objects[4] = neuroNetwork.getB2();
            objects[5] = neuroNetwork.id_3687() * 100.0F;
            return String.format(root, text2, objects);
        }
    }

    public String id_4227() {
        this.ensureInitialized();
        if (this.recording) {
            return this.id_4177();
        } else if (this.playing) {
            this.stopPlayback();
            return "Neuro: odtwarzanie zatrzymane.";
        } else if (this.training) {
            this.cancelTraining();
            return "Neuro: trening zatrzymany; dotychczasowy model pozostał bez zmian.";
        } else {
            return "Neuro: żaden tryb nie jest aktywny.";
        }
    }

    public String id_4229() {
        this.ensureInitialized();
        if (this.recording) {
            return "Neuro: najpierw zakończ nagrywanie komendą .neuro stop.";
        }

        if (this.training) {
            return "Neuro: trening nadal trwa (epoka " + this.id_4170 + ").";
        }

        if (this.neuroNetwork == null) {
            return "Neuro: brak wytrenowanego modelu. Użyj .neuro record, walcz i wpisz .neuro stop.";
        }

        AuraModule auraModule = AuraModule.getInstance();
        auraModule.neuro.select();
        this.id_4173 = !auraModule.isEnabled();
        if (this.id_4173) {
            auraModule.setEnabled(true, false);
        }

        this.playing = true;
        return String.format(Locale.ROOT, "Neuro: odtwarzanie aktywne (%d próbek, pewność %.0f%%).", new Object[]{this.neuroNetwork.getListCount(), this.neuroNetwork.id_3687() * 100.0F});
    }

    public boolean id_4233(float[] values, float[] values2, float[] values3) {
        NeuroNetwork neuroNetwork = this.neuroNetwork;
        if (this.playing && neuroNetwork != null) {
            neuroNetwork.id_3709(values, values2, values3);
            return Float.isFinite(values3[0]) && Float.isFinite(values3[1]);
        }

        int var9 = 0;
        if (LauncherSession.getStateCode() == 0) {
            var9 = 0 ^ 3197;
        }

        return var9 != 0;
    }

    public float id_4234() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        NeuroNetwork neuroNetwork = this.neuroNetwork;
        return neuroNetwork == null ? 30.0F : neuroNetwork.id_3720();
    }

    public boolean isPlaying() {
        return this.playing;
    }

    private LivingEntity getEntity() {
        if (mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof LivingEntity entity && this.isSpectator(entity)) {
            return entity;
        } else {
            ClientPlayerEntity player = mc.player;
            LivingEntity entity22 = null;
            double var22 = Double.longBitsToDouble(9218868437227405312L);

            for (Entity entity3 : mc.world.getEntities()) {
                if (entity3 instanceof LivingEntity entity2 && this.isSpectator(entity2)) {
                    Vec3d pos = entity2.getBoundingBox().getCenter();
                    double var9 = player.getEyePos().squaredDistanceTo(pos);
                    if (!(var9 > 64.0)) {
                        RotationAngles rotation = AngleUtil.rotationTo(pos);
                        float var12 = Math.abs(AngleUtil.angleDifference(player.getYaw(), rotation.getYaw()));
                        float var13 = Math.abs(rotation.getPitch() - player.getPitch());
                        if (!(var12 > 72.0F)
                            && !(var13 > 55.0F)) {
                            double var14 = var12
                                + var13 * 0.55
                                + Math.sqrt(var9) * 0.35;
                            if (var14 < var22) {
                                var22 = var14;
                                entity22 = entity2;
                            }
                        }
                    }
                }
            }

            return entity22;
        }
    }

    private void id_4238() {
        if (mc.player != null && mc.world != null) {
            if (AuraModule.getInstance().isEnabled()) {
                this.reset();
                if (!this.id_1163) {
                    this.id_1163 = true;
                    ChatUtil.sendWarning(Text.of("Neuro: nagrywanie wstrzymane, ponieważ Aura jest włączona."));
                }
            } else {
                LivingEntity c = this.id_4177 > 0 && this.isSpectator(this.entity) ? this.entity : this.getEntity();
                if (c == null) {
                    this.reset();
                } else {
                    ClientPlayerEntity b = mc.player;
                    float yaw = b.getYaw();
                    float pitch = b.getPitch();
                    float v = this.id_2253 ? MathHelper.wrapDegrees(yaw - this.yaw) : 0.0F;
                    float v2 = this.id_2253 ? pitch - this.pitch : 0.0F;
                    if (this.id_2253
                        && this.id == c.getId()
                        && Float.isFinite(v)
                        && Float.isFinite(v2)
                        && Math.abs(v) <= 120.0F
                        && Math.abs(v2) <= 90.0F) {
                        NeuroSample neuroSample = new NeuroSample((float[])this.id_3381.clone(), NeuroFeatureUtil.id_4242(v), NeuroFeatureUtil.id_4243(v2));
                        if (this.id_4177 > 0 && this.entity == c) {
                            this.addSample(neuroSample);
                        } else {
                            this.id_4245(c.getId(), neuroSample);
                        }
                    }

                    RotationAngles d = new RotationAngles(yaw, pitch);
                    RotationAngles e = AngleUtil.rotationTo(c.getBoundingBox().getCenter());
                    NeuroFeatureUtil.id_1822(this.Cls_222, b, c, d, e, v, v2, this.id_0670, b.getAttackCooldownProgress(0.0F) >= 0.9F);
                    System.arraycopy(this.Cls_222, 0, this.id_3381, 0, 22);
                    this.id = c.getId();
                    this.yaw = yaw;
                    this.pitch = pitch;
                    this.id_2253 = true;
                    if (this.id_4177 > 0) {
                        this.id_4177--;
                        if (this.id_4177 == 0) {
                            this.entity = null;
                        }
                    }
                }
            }
        }
    }

    private void id_4199(Entity entity2) {
        if (entity2 instanceof LivingEntity entity && mc.player != null) {
            if (this.playing) {
                this.id_0670 = 0;
            }

            if (this.recording && !AuraModule.getInstance().isEnabled()) {
                this.id_0670 = 0;
                this.entity = entity;
                this.id_4177 = 26;
                this.id_4176++;

                for (IndexedNeuroSample indexedNeuroSample : (Iterable<IndexedNeuroSample>)this.queue) {
                    if (indexedNeuroSample.id == entity.getId()) {
                        this.addSample(indexedNeuroSample.sample);
                    }
                }

                this.queue.clear();
            }
        }
    }

    private boolean isSpectator(LivingEntity entity) {
        int var7 = entity != null
                && entity != mc.player
                && entity.isAlive()
                && !entity.isSpectator()
                && entity.getWorld() == mc.world
                && mc.player.squaredDistanceTo(entity) <= 64.0
            ? 1
            : 0;
        if (LauncherSession.getStateCode() == 0) {
            var7 ^= 49204;
        }

        return var7 != 0;
    }

    private void addSample(NeuroSample neuroSample) {
        if (!(Math.abs(neuroSample.getYawDelta()) < 5.0E-4F)
            || !(Math.abs(neuroSample.getPitchDelta()) < 5.0E-4F)
            || ThreadLocalRandom.current().nextInt(3) == 0) {
            synchronized (this.object) {
                this.listCount++;
                if (this.list.size() < 100000) {
                    this.list.add(neuroSample);
                } else {
                    long var3 = ThreadLocalRandom.current().nextLong(this.listCount);
                    if (var3 < 100000L) {
                        this.list.set((int)var3, neuroSample);
                    }
                }
            }
        }
    }

    private void id_4245(int id, NeuroSample sample) {
        if (this.queue.size() == 32) {
            this.queue.removeFirst();
        }

        this.queue.addLast(new IndexedNeuroSample(id, sample));
    }

    private void cancelTraining() {
        synchronized (this.object) {
            this.id_4174++;
            if (this.future != null) {
                this.future.cancel(true);
                this.future = null;
            }

            this.training = false;
            this.id_4170 = 0;
            this.id_4171 = Float.intBitsToFloat(2143289344);
        }
    }

    private void stopPlayback() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.playing = false;
        if (this.id_4173) {
            AuraModule auraModule = AuraModule.getInstance();
            if (auraModule.isEnabled()) {
                auraModule.setEnabled(false, false);
            }
        }

        this.id_4173 = false;
    }

    private void resetTracking() {
        this.queue.clear();
        this.entity = null;
        this.id_4177 = 0;
        this.id_0670 = 40;
        this.reset();
    }

    private void id_4225() {
        if (this.recording || this.playing) {
            this.id_0670 = Math.min(40, this.id_0670 + 1);
            if (this.recording) {
                this.id_4238();
            }
        }
    }

    private void updateListCount() throws IOException {
        if (Files.isRegularFile(this.path2)) {
            ArrayList list = new ArrayList();

            try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.path2)))) {
                label80: {
                    if (dataInputStream.readInt() == 1313100593 && dataInputStream.readInt() == 1) {
                        int var3 = dataInputStream.readInt();
                        int var4 = dataInputStream.readInt();
                        if (var3 == 22 && var4 >= 0 && var4 <= 100000) {
                            list.ensureCapacity(var4);

                            for (int i = 0; i < var4; i++) {
                                float[] values = new float[22];

                                for (int j = 0; j < 22; j++) {
                                    values[j] = dataInputStream.readFloat();
                                    if (!Float.isFinite(values[j])) {
                                        throw new IOException("Non-finite Neuro dataset feature");
                                    }
                                }

                                float yawDelta = dataInputStream.readFloat();
                                float pitchDelta = dataInputStream.readFloat();
                                if (!Float.isFinite(yawDelta) || !Float.isFinite(pitchDelta)) {
                                    throw new IOException("Non-finite Neuro dataset output");
                                }

                                list.add(new NeuroSample(values, yawDelta, pitchDelta));
                            }

                            if (dataInputStream.read() == -1) {
                                break label80;
                            }

                            throw new IOException("Unexpected trailing data in Neuro dataset");
                        }

                        throw new IOException("Corrupt Neuro dataset header");
                    }

                    throw new IOException("Unsupported Neuro dataset format");
                }
            } catch (EOFException exception) {
                throw new IOException("Truncated Neuro dataset", exception);
            }

            this.list.clear();
            this.list.addAll(list);
            this.listCount = this.list.size();
        }
    }

    private void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.id_2253 = false;
        this.id = -2147483648;
    }

    private void id_4211() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        synchronized (this.object2) {
            try {
                Files.createDirectories(this.path);
                this.updateListCount();
            } catch (IOException exception) {
                this.list.clear();
                this.listCount = 0L;
                Moondlc.LOGGER.error("Failed to load Neuro dataset", exception);
            }

            try {
                this.updateNeuroNetwork();
            } catch (IOException exception) {
                this.neuroNetwork = null;
                Moondlc.LOGGER.error("Failed to load Neuro model", exception);
            }
        }
    }

    private static Path resolveSibling(Path path2) {
        return path2.resolveSibling(path2.getFileName() + ".tmp");
    }

    private void saveNetwork(NeuroNetwork neuroNetwork) throws IOException {
        Files.createDirectories(this.path);
        Path sibling = resolveSibling(this.path3);

        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(sibling)))) {
            dataOutputStream.writeInt(1313686577);
            dataOutputStream.writeInt(1);
            neuroNetwork.id_3679(dataOutputStream);
        }

        replaceFile(sibling, this.path3);
    }

    private void saveSamples(List list) throws IOException {
        Files.createDirectories(this.path);
        Path sibling = resolveSibling(this.path2);

        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(sibling)))) {
            dataOutputStream.writeInt(1313100593);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(22);
            dataOutputStream.writeInt(list.size());

            for (NeuroSample neuroSample : (List<NeuroSample>)list) {
                for (float value : neuroSample.getValues()) {
                    dataOutputStream.writeFloat(value);
                }

                dataOutputStream.writeFloat(neuroSample.getYawDelta());
                dataOutputStream.writeFloat(neuroSample.getPitchDelta());
            }
        }

        replaceFile(sibling, this.path2);
    }

    private static void replaceFile(Path sibling, Path path3) throws IOException {
        try {
            Files.move(sibling, path3, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(sibling, path3, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static void deleteQuietly(Path sibling) {
        try {
            Files.deleteIfExists(sibling);
        } catch (IOException exception) {
            Moondlc.LOGGER.error("Failed to delete Neuro file {}", sibling, exception);
        }
    }

    private static void errorLogger(Thread thread, Throwable throwable) {
        Moondlc.LOGGER.error("Uncaught error in Neuro trainer", throwable);
    }
}
