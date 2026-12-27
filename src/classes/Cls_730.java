package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Cls_730 {
    private Cls_730() {
    }

    public static List id_8497(List<Cls_113> var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        ArrayList var1 = new ArrayList();

        for (Cls_113 var3 : var0) {
            id_10694(var1, var3, Cls_730::id_10692);
        }

        return var1;
    }

    private static boolean id_10692() {
        return true;
    }

    private static void id_10694(List var0, Cls_113 var1, Cls_015 var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_015 var3 = () -> id_2886(var2, var1);
        if (var1 instanceof Cls_214 var4) {
            var0.add(new Cls_443(var4, var3));
        } else if (var1 instanceof Cls_575 var5) {
            Cls_059 var15 = new Cls_059(var5, var3);
            var15.id_5627(var5.id_3453());
            var0.add(var15);
        } else if (var1 instanceof Cls_019 var6) {
            Cls_709 var18 = new Cls_709(var6, var3);
            var18.id_5884(var6.id_0527());
            var0.add(var18);
        } else if (var1 instanceof Cls_528 var7) {
            var0.add(new Cls_151(var7, var3));
        } else if (var1 instanceof Cls_366 var8) {
            var0.add(new Cls_124(var8, var3));
        } else if (var1 instanceof Cls_747 var9) {
            var0.add(new id_4750(var9, var3));
        } else if (var1 instanceof Cls_682 var10) {
            var0.add(new Cls_651(var10, var3::visible));
        } else if (var1 instanceof Cls_742 var11) {
            Cls_482 var19 = new Cls_482(var11.getName(), () -> Cls_730.id_10696(var11));
            Objects.requireNonNull(var3);
            var19.id_2242(var3::visible);
            var0.add(var19);
        } else if (var1 instanceof Cls_208 var12) {
            var0.add(new Cls_251(var12, var3));
        } else if (var1 instanceof Cls_095 var13) {
            var0.add(new Cls_825(var13, var3));
        } else if (var1 instanceof Cls_350 var14) {
            var0.add(new Cls_589(var14, var3));
        }
    }

    private static void id_10696(Cls_742 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Runnable var1 = var0.id_7624();
        if (var1 != null) {
            var1.run();
        }
    }

    public static int id_10698(Integer var0) {
        int var1 = 0;

        block1: {
            if (var0 != null) {
                if (var0 != -999) {
                    if (!(var0 < -100)) {
                        if (((int)var0) <= (Integer.reverse(1122448156) ^ -952952606)) {
                            var1 = var0 + (100);
                            break block1;
                        }
                    }

                    var1 = var0;
                    break block1;
                }
            }

            var1 = -1;
        }

        return var1;
    }

    public static int id_2341(int var0) {
        if (var0 == -1) {
            return -999;
        } else {
            return var0 >= 0 && var0 <= 4 ? var0 - (100) : var0;
        }
    }

    private static boolean id_2886(Cls_015 var0, Cls_113 var1) {
        return var0.visible() && var1.id_1936();
    }

    public static void id_6666(List<Cls_211> var0) {
        for (Cls_211 var2 : var0) {
            if (var2 instanceof Cls_443 var3) {
                var3.id_7477();
                var3.id_7057().id_1625(var3.id_6175());
            } else if (var2 instanceof Cls_059 var4) {
                var4.id_1204();
                var4.Cls_060().id_1625(var4.id_9547());

                for (Cls_641 var14 : (List<Cls_641>)var4.Cls_276()) {
                    var14.id_9745().id_1625(var14.id_9548());
                }
            } else if (var2 instanceof Cls_709 var5) {
                var5.id_10507();
                var5.id_5891().id_1625(var5.id_5885());

                for (Cls_375 var10 : var5.id_3175()) {
                    var10.id_6430().id_1625(var10.Cls_128());
                }
            } else if (var2 instanceof Cls_124 var6) {
                var6.id_2631();
            } else if (var2 instanceof Cls_825 var7) {
                var7.id_10704();
            } else if (var2 instanceof Cls_251 var8) {
                var8.id_5115();
            }
        }
    }
}
