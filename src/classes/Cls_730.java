package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Cls_730 {
    private Cls_730() {
    }

    private static boolean id_3397(Cls_443 var0) {
        return var0.id_6175();
    }

    private static boolean id_0318(Cls_575 var0) {
        return var0.id_3453();
    }

    private static String[] rub0hhkaim5f(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    public static List id_8497(List<Cls_113> var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        ArrayList var1 = new ArrayList();

        for (Cls_113 var3 : var0) {
            id_10691(var1, var3, Cls_730::id_10692);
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
            Cls_499(var15, id_0318(var5));
            var0.add(var15);
        } else if (var1 instanceof Cls_019 var6) {
            Cls_709 var18 = new Cls_709(var6, var3);
            id_10695(var18, var6.id_0527());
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
            id_10697(var3);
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
                        if (id_10699(var0) <= (id_10700(1122448156) ^ -952952606)) {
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

    private static Object id_10697(Object var0) {
        return Objects.requireNonNull(var0);
    }

    private static void id_10691(List var0, Cls_113 var1, Cls_015 var2) {
        id_10694(var0, var1, var2);
    }

    private static int id_10700(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_10701(Cls_251 var0) {
        var0.id_5115();
    }

    private static void id_10695(Cls_709 var0, boolean var1) {
        var0.id_5884(var1);
    }

    private static void id_10702(Cls_323 var0, boolean var1) {
        var0.id_1625(var1);
    }

    private static boolean id_10703(Cls_375 var0) {
        return var0.Cls_128();
    }

    private static void Cls_499(Cls_059 var0, boolean var1) {
        var0.id_5627(var1);
    }

    private static int id_10699(Integer var0) {
        return var0;
    }

    private static String[] id_10693(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_4678(Cls_059 var0) {
        return var0.id_9547();
    }

    private static boolean id_2886(Cls_015 var0, Cls_113 var1) {
        return var0.visible() && var1.id_1936();
    }

    private static void id_10291(Cls_059 var0) {
        var0.id_1204();
    }

    private static boolean id_9557(Cls_709 var0) {
        return var0.id_5885();
    }

    public static void id_6666(List<Cls_211> var0) {
        for (Cls_211 var2 : var0) {
            if (var2 instanceof Cls_443 var3) {
                var3.id_7477();
                var3.id_7057().id_1625(id_3397(var3));
            } else if (var2 instanceof Cls_059 var4) {
                id_10291(var4);
                var4.Cls_060().id_1625(id_4678(var4));

                for (Cls_641 var14 : (List<Cls_641>)var4.Cls_276()) {
                    var14.id_9745().id_1625(var14.id_9548());
                }
            } else if (var2 instanceof Cls_709 var5) {
                var5.id_10507();
                id_9126(var5.id_5891(), id_9557(var5));

                for (Cls_375 var10 : var5.id_3175()) {
                    id_10702(var10.id_6430(), id_10703(var10));
                }
            } else if (var2 instanceof Cls_124 var6) {
                var6.id_2631();
            } else if (var2 instanceof Cls_825 var7) {
                var7.id_10704();
            } else if (var2 instanceof Cls_251 var8) {
                id_10701(var8);
            }
        }
    }

    private static void id_9126(Cls_323 var0, boolean var1) {
        var0.id_1625(var1);
    }
}
