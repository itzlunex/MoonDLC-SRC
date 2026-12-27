package us.m0vy.moondlc.m0vyguard;

import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;

public class WorldTextParticle {
    private double x;
    private double y;
    private double z;
    private double id_9214;
    private double id_9215;
    private double id_6570;
    private final int worldTextParticleCount;
    private final String text;
    private final long lastTime;
    private float id_0335 = 255.0F;

    public WorldTextParticle(double x, double y, double z, int worldTextParticleCount, String text) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.id_9214 = MathUtil.random(
            -0.005, 0.005
        );
        this.id_9215 = MathUtil.random(0.0, 0.005);
        this.id_6570 = MathUtil.random(
            -0.005, 0.005
        );
        this.worldTextParticleCount = worldTextParticleCount;
        this.text = text;
        this.lastTime = System.currentTimeMillis();
    }

    public WorldTextParticle(Vec3d position, int worldTextParticleCount, String text) {
        this(position.x, position.y, position.z, worldTextParticleCount, text);
    }

    public Vec3d createPosition() {
        return new Vec3d(this.x, this.y, this.z);
    }

    private boolean collidesAt(double x, double y, double z) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (ClientAccess.mc.world == null) {
            return false;
        }

        BlockPos pos = BlockPos.ofFloored(x, y, z);
        BlockState blockState = ClientAccess.mc.world.getBlockState(pos);
        return !blockState.getCollisionShape(ClientAccess.mc.world, pos).isEmpty();
    }

    public void id_0675(boolean physics, float y) {
        if (physics) {
            this.id_9221(Math.max(0.055F, y + 0.018F));
        } else {
            this.id_9222();
        }
    }

    public void id_0676(int fadeTime, int length) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        long var3 = System.currentTimeMillis() - this.lastTime;
        if (var3 < fadeTime) {
            this.id_0335 = 255.0F * ((float)var3 / fadeTime);
        } else if (var3 > length - fadeTime) {
            float value = (float)(var3 - (length - fadeTime)) / fadeTime;
            this.id_0335 = 255.0F * (1.0F - MathHelper.clamp(value, 0.0F, 1.0F));
        } else {
            this.id_0335 = 255.0F;
        }
    }

    public String getText() {
        return this.text;
    }

    public int getWorldTextParticleCount() {
        return this.worldTextParticleCount;
    }

    public double getY() {
        return this.y;
    }

    public double getX() {
        return this.x;
    }

    public double getZ() {
        return this.z;
    }

    public float id_0678() {
        return this.id_0335;
    }

    public boolean id_0674(int length) {
        boolean var2 = System.currentTimeMillis() - this.lastTime >= length && this.id_0335 <= 0.0F;
        if (ClientAccess.mc.player == null) {
            return true;
        }

        double var3 = this.x - ClientAccess.mc.player.getX();
        double var5 = this.y - ClientAccess.mc.player.getY();
        double var7 = this.z - ClientAccess.mc.player.getZ();
        return var3 * var3 + var5 * var5 + var7 * var7 >= 6400.0 || var2;
    }

    private double id_9228(double x, double value, double z) {
        return TrailsModule.id_0671(x, value, z, 5);
    }

    private void id_9221(float var1) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.id_9215 = Math.max(-0.2, this.id_9215 - 0.002);
        double x = this.x + this.id_9214;
        double var4 = this.y + this.id_9215;
        double z = this.z + this.id_6570;
        if (this.collidesAt(x, this.y, this.z)) {
            this.id_9214 = -this.id_9214 * 0.8;
        }

        if (this.collidesAt(this.x, this.y, z)) {
            this.id_6570 = -this.id_6570 * 0.8;
        }

        double var8 = this.id_9228(this.x, var4 - var1, this.z);
        if (!Double.isNaN(var8) && this.id_9215 < 0.0 && var4 - var1 <= var8) {
            this.y = var8 + var1 + 0.001;
            this.id_9214 = this.id_9214 * 0.7;
            this.id_9215 = 0.0;
            this.id_6570 = this.id_6570 * 0.7;
        } else if (this.id_9215 > 0.0 && this.collidesAt(this.x, var4 + var1, this.z)) {
            this.id_9215 = -this.id_9215 * 0.18;
            this.y = this.y + this.id_9215;
        } else {
            this.y = this.y + this.id_9215;
        }

        this.x = this.x + this.id_9214;
        this.z = this.z + this.id_6570;
        this.id_9214 = this.id_9214 * 0.99;
        this.id_9215 = this.id_9215 * 0.99;
        this.id_6570 = this.id_6570 * 0.99;
    }

    private void id_9222() {
        this.x = this.x + this.id_9214;
        this.y = this.y + this.id_9215;
        this.z = this.z + this.id_6570;
        this.id_9214 *= 0.999;
        this.id_9215 *= 0.999;
        this.id_6570 *= 0.999;
    }
}
