package us.m0vy.moondlc.m0vyguard;

public class FlameHandParticle {
    public float x;
    public float y;
    public float z;
    public float vx;
    public float vy;
    public float vz;
    public float size;
    public float lifetime;
    public float age;
    public ClientColor color;
    public float rot;
    public float rotSpeed;

    public FlameHandParticle(float x, float y, float z, float vx, float vy, float vz, float size, float lifetime, ClientColor color, float rot, float rotSpeed) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.vx = vx;
        this.vy = vy;
        this.vz = vz;
        this.size = size;
        this.lifetime = lifetime;
        this.color = color;
        this.rot = rot;
        this.rotSpeed = rotSpeed;
    }

    public boolean id_8001(float dt, float tx, float ty, float tz, float damp, float grav) {
        this.age += dt;
        if (this.age >= this.lifetime) {
            return true;
        }
        this.vy += grav * dt;
        this.x += (this.vx + tx) * dt;
        this.y += (this.vy + ty) * dt;
        this.z += (this.vz + tz) * dt;
        this.vx *= damp;
        this.vy *= damp;
        this.vz *= damp;
        this.rot += this.rotSpeed * dt;
        return false;
    }

    public float id_8006() {
        return this.lifetime <= 0.0F ? 1.0F : Math.min(1.0F, this.age / this.lifetime);
    }
}
