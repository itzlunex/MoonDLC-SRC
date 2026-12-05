package us.m0vy.moondlc.m0vyguard;

public class id_1592 {
    public float Cls_628;
    public float id_8003;
    public float id_6581;
    public float vx;
    public float vy;
    public float vz;
    public float id_4479;
    public float lifetime;
    public float age;
    public Cls_349 id_8007;
    public float id_8004;
    public float rotSpeed;

    public id_1592(float x, float y, float z, float vx, float vy, float vz, float size, float lifetime, Cls_349 color, float rot, float rotSpeed) {
        this.Cls_628 = x;
        this.id_8003 = y;
        this.id_6581 = z;
        this.vx = vx;
        this.vy = vy;
        this.vz = vz;
        this.id_4479 = size;
        this.lifetime = lifetime;
        this.id_8007 = color;
        this.id_8004 = rot;
        this.rotSpeed = rotSpeed;
    }

    public boolean id_8001(float dt, float tx, float ty, float tz, float damp, float grav) {
        this.age += dt;
        if (this.age >= this.lifetime) {
            return true;
        }
        this.vy += grav * dt;
        this.Cls_628 += (this.vx + tx) * dt;
        this.id_8003 += (this.vy + ty) * dt;
        this.id_6581 += (this.vz + tz) * dt;
        this.vx *= damp;
        this.vy *= damp;
        this.vz *= damp;
        this.id_8004 += this.rotSpeed * dt;
        return false;
    }

    public float id_8006() {
        return this.lifetime <= 0.0F ? 1.0F : Math.min(1.0F, this.age / this.lifetime);
    }
}
