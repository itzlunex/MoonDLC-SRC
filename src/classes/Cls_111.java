package us.m0vy.moondlc.m0vyguard;

public enum Cls_111 {
    id_2273(id_2274.id_2275),
    id_2276(id_2274.id_2275),
    id_2277(id_2274.id_2275),
    id_2278(id_2274.id_2275),
    id_0422(id_2274.id_2275),
    id_2279(id_2274.id_2280),
    id_2281(id_2274.id_2280),
    id_2282(id_2274.id_2280),
    id_2283(id_2274.id_2280),
    id_2284(id_2274.id_2280),
    id_2285(id_2274.id_2275);

    private final id_2274 id_2286;
    public final float Cls_661;
    private static final Cls_111[] id_2287 = $values();

    Cls_111(id_2274 var3) {
        this.id_2286 = var3;
        this.Cls_661 = var3.id_2288;
        var3.id_2288 = var3.id_2288 + var3.getStep();
    }

    private static Cls_111[] $values() {
        return new Cls_111[]{id_2273, id_2276, id_2277, id_2278, id_0422, id_2279, id_2281, id_2282, id_2283, id_2284, id_2285};
    }

    public id_2274 getTexture() {
        return this.id_2286;
    }

    public float getX() {
        return this.Cls_661;
    }
}
