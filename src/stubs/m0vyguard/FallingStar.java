package us.m0vy.moondlc.m0vyguard;

public class FallingStar {
    public double x;
    public double x2;
    public double y;
    public double y2;
    public double z;
    public double z2;
    public long lastTime;
    public float life;
    public float rot;
    public ClientColor color;
    public final java.util.List<float[]> valueses = new java.util.ArrayList<>();
    private final float vx;
    private final float vy;
    private final float vz;
    private final float rotSpeed;

    public FallingStar(FallingStarsModule mod, float x, float y, float z, float vx, float vy, float vz, ClientColor color, float rot, float rotSpeed, float life) {
        this.x = x;
        this.x2 = x;
        this.y = y;
        this.y2 = y;
        this.z = z;
        this.z2 = z;
        this.vx = vx;
        this.vy = vy;
        this.vz = vz;
        this.color = color;
        this.rot = rot;
        this.rotSpeed = rotSpeed;
        this.life = life;
        this.lastTime = System.currentTimeMillis();
    }

    public boolean id_1839() {
        return System.currentTimeMillis() - this.lastTime > (long)(this.life * 1000.0F);
    }

    public void id_1842() {
        this.x = this.x2;
        this.y = this.y2;
        this.z = this.z2;
        this.x2 += this.vx;
        this.y2 += this.vy;
        this.z2 += this.vz;
        this.rot += this.rotSpeed;
    }
}
