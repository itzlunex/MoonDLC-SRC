package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "See Invisibles", category = ModuleCategory.Cls_213, desc = "Shows invisible entities")
public class SeeInvisiblesModule extends ModuleBase {
    private final Cls_366 id_1337 = new Cls_366(this, "Alpha")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.1F)
        .id_0157(0.3F);
    private final Cls_255<Cls_156> id_1338 = this::id_1339;
    private static final int id_1340 = -992402132;
    private static final int id_1341 = 504648557;

    private void id_1339(Cls_156 var1) {
        Cls_349 var2 = Cls_349.id_1261(var1.id_1346());
        var1.id_1347(var2.id_0249(this.id_1337.id_0175() * 255.0F).Cls_623());
    }

    public float id_1348() {
        return this.id_1337.id_0175();
    }
}
