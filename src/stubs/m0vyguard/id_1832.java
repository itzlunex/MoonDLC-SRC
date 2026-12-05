package us.m0vy.moondlc.m0vyguard;

public class id_1832 {
    public double id_1855;
    public double id_1856;
    public double Cls_241;
    public double Cls_696;
    public double Cls_737;
    public double id_0836;
    public long id_1857;
    public float id_1858;
    public float id_1859;
    public Cls_349 Cls_468;
    public final java.util.List<float[]> id_1861 = new java.util.ArrayList<>();
    private final float vx;
    private final float vy;
    private final float vz;
    private final float rotSpeed;

    public id_1832(FallingStarsModule mod, float x, float y, float z, float vx, float vy, float vz, Cls_349 color, float rot, float rotSpeed, float life) {
        this.id_1855 = x;
        this.id_1856 = x;
        this.Cls_241 = y;
        this.Cls_696 = y;
        this.Cls_737 = z;
        this.id_0836 = z;
        this.vx = vx;
        this.vy = vy;
        this.vz = vz;
        this.Cls_468 = color;
        this.id_1859 = rot;
        this.rotSpeed = rotSpeed;
        this.id_1858 = life;
        this.id_1857 = System.currentTimeMillis();
    }

    public boolean id_1839() {
        return System.currentTimeMillis() - this.id_1857 > (long)(this.id_1858 * 1000.0F);
    }

    public void id_1842() {
        this.id_1855 = this.id_1856;
        this.Cls_241 = this.Cls_696;
        this.Cls_737 = this.id_0836;
        this.id_1856 += this.vx;
        this.Cls_696 += this.vy;
        this.id_0836 += this.vz;
        this.id_1859 += this.rotSpeed;
    }
}
