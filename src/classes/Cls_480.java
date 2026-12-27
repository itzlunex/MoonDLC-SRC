package us.m0vy.moondlc.m0vyguard;

public enum Cls_480 {
    id_7507("Combat", ModuleCategory.id_2772, Cls_225.id_4545, Cls_225.id_4549),
    id_7620("Movement", ModuleCategory.id_2773, Cls_225.id_4546, Cls_225.id_4550),
    id_0718("Visuals", ModuleCategory.Cls_213, Cls_225.id_4547, Cls_225.id_4551),
    id_7621("Player", ModuleCategory.id_2774, Cls_225.Cls_455, Cls_225.id_4552),
    id_2322("Other", ModuleCategory.id_2775, Cls_225.id_4548, Cls_225.id_4553);

    private final String id_4054;
    private final ModuleCategory id_7755;
    private final Cls_225 id_8273;
    private final Cls_225 id_8274;
    private static final Cls_480[] Cls_178 = $values();

    public String getName() {
        return this.id_4054;
    }

    Cls_480(String var3, ModuleCategory var4, Cls_225 var5, Cls_225 var6) {
        this.id_4054 = var3;
        this.id_7755 = var4;
        this.id_8273 = var5;
        this.id_8274 = var6;
    }

    private static Cls_480[] $values() {
        return new Cls_480[]{id_7507, id_7620, id_0718, id_7621, id_2322};
    }

    public ModuleCategory getCategory() {
        return this.id_7755;
    }

    private static String[] pvsxqdctq(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_225 getMenuSprite() {
        return this.id_8273;
    }

    public Cls_225 getBigMenuSprite() {
        return this.id_8274;
    }
}
