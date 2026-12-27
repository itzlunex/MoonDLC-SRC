package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.CopyOnWriteArrayList;
import us.movy.moondlc.Moondlc;

public class Comet {
    public float id_3347;
    public float id_3348;
    public float id_3349;
    public float id_3350;
    public float id_3351;
    public float id_3352;
    public float id_3353;
    public float id_1907;
    public float id_3354;
    public ClientColor color;
    public float lifetimeSeconds;
    public long lastTime;
    public final CopyOnWriteArrayList list;
    public final CometsModule cometsModule;

    public Comet(CometsModule cometsModule, float var2, float var3, float var4, float var5, float var6, float var7, ClientColor color, float lifetimeSeconds) {
        this.cometsModule = cometsModule;
        this.list = new CopyOnWriteArrayList();
        this.id_3347 = var2;
        this.id_3348 = var3;
        this.id_3349 = var4;
        this.id_3350 = var2;
        this.id_3351 = var3;
        this.id_3352 = var4;
        this.id_3353 = var5;
        this.id_1907 = var6;
        this.id_3354 = var7;
        this.color = color;
        this.lifetimeSeconds = lifetimeSeconds;
        this.lastTime = System.currentTimeMillis();
    }

    public float getAge() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return (float)(System.currentTimeMillis() - this.lastTime) / (this.lifetimeSeconds * 1000.0F);
        }
    }

    public void Cls_722() {
        try {
            this.list.add(new float[]{this.id_3347, this.id_3348, this.id_3349});
            int trailLength = (int)this.cometsModule.trailLength.getCurrentValue();

            while (this.list.size() > trailLength) {
                this.list.remove(0);
            }

            this.id_3350 = this.id_3347;
            this.id_3351 = this.id_3348;
            this.id_3352 = this.id_3349;
            this.id_3347 = this.id_3347 + this.id_3353;
            this.id_3348 = this.id_3348 + this.id_1907;
            this.id_3349 = this.id_3349 + this.id_3354;
        } catch (Exception exception) {
            Moondlc.LOGGER.error("Error updating Comet", exception);
        }
    }

    public boolean id_3363() {
        return System.currentTimeMillis() - this.lastTime > (long)(this.lifetimeSeconds * 1000.0F);
    }
}
