package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import us.movy.moondlc.Moondlc;

public class Cls_606 {
    private final ConcurrentHashMap<Type, List<Cls_255>> id_6814 = new ConcurrentHashMap<>();
    private final Map<Class<?>, Field[]> id_2426 = new HashMap<>();
    private final Comparator<Cls_255> id_9395 = Comparator.comparingInt(Cls_606::id_1747).reversed();
    private final BiConsumer<List<Cls_255>, Comparator<Cls_255>> Cls_485 = List::sort;
    private final Consumer<Throwable> id_9000 = Throwable::printStackTrace;
    private static final int id_9396 = 391773569;
    private static final int id_8930 = 1833562950;
    private static final int g7lwhp6f = -713670015;
    private static final int t3yh8arswf7 = 1966400429;



    public void id_9397(Cls_395 var1) {
        int var7 = 847435933;
        var7 = Integer.rotateLeft(var7 * -1629929331, 19) ^ 2129790838;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ 1386890318;
        if ((var8 ^ var7) != 1386890318) {
            int var10000 = (1613274323 ^ var7) + -1795558501;
        }

        Class var2 = var1.getClass();
        List<Cls_255> var3 = (List<Cls_255>)id_3652(this.id_6814, var2);
        if (var3 != null && !Moondlc.INSTANCE.isPanic()) {
            for (Cls_255 var5 : var3) {
                try {
                    var5.onEvent(var1);
                } catch (Throwable var9) {
                    this.id_9000.accept(var9);
                }
            }
        }
    }

    private void id_9398(Type var1, Cls_255 var2) {
        int var4 = Cls_078.id_1551(1295053105);
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 29);
        int var5 = var4 ^ 1481783807;
        if ((var5 ^ var4) != 1481783807) {
            int var10000 = Integer.rotateRight(358795470 ^ var4, 5) - -1688997843;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        CopyOnWriteArrayList var3 = (CopyOnWriteArrayList)this.id_6814.get(var1);
        if (var3 != null) {
            var3.remove(var2);
            if (var3.isEmpty()) {
                this.id_6814.remove(var1);
            }
        }
    }

    private static CallSite id_9399(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1378059162;
            var15 = Integer.rotateLeft(var15 * -209577803, 25) ^ -1133495196;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1863442695;
            if ((var16 ^ var15) != -1863442695) {
                int var10000 = (1026712223 ^ var15) - 1734317682;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_9396 ^ var1.hashCode()) + var5 + id_8930 + var8 ^ id_9396, 5) + id_8930);
            }

            String[] var9 = id_9400(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public void id_3618(Object var1) {
        try {
            int var2 = 1420339400;
            var2 = Integer.rotateLeft(var2 * 2026704583, 10) ^ 700424600;
            var2 = System.identityHashCode(this) ^ var2;
            var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
            int var3 = var2 ^ -1273320480;
            if ((var3 ^ var2) != -1273320480) {
                int var10000 = (-525204696 ^ var2) + -490395836;
            }

            if ((120 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_9401();
        }

        id_9402(this, var1, this::id_7478);
    }

    public void id_2585(Object var1) {
        int var4 = 0;
        int var2 = 1290993664;
        var2 = Integer.rotateLeft(var2 * 1608202203, 20) ^ -384247640;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);
        int var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210 ^ 817687918 ^ 817687918;

        while (true) {
            switch (var3 - 372016210 ^ 372016210 ^ var2) {
                case -2019178888:
                    int var51 = (Integer.rotateLeft(643473908 ^ var2, 7) - -1453900857) * 643473909;
                    var3 = (var2 ^ -1822233560 ^ 372016210) + 372016210;
                    var51 = Integer.rotateRight(1217181487 ^ var2, 12) - -848835092;

                    try {
                        var4--;
                        if ((-8819026545799368751L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210 ^ 1592160640 ^ 1592160640;
                    } catch (UnsupportedOperationException var5) {
                        var3 = (int)((var2 ^ 1048995770 ^ 372016210) + 372016210 ^ -4293470034094358607L ^ -4293470034094358607L);
                    }

                    var4 += 2;
                    break;
                case -860321016:
                    int var50 = Integer.rotateRight(702299630 ^ var2, 8) - 369696525;
                    throw null;
                case -608016756:
                    int var48 = (Integer.rotateLeft(427812541 ^ var2, 6) - 450531358) * 427812541;
                    var48 = (int)(-2608348893916370097L ^ var2 ^ 7813889501947238987L);
                    var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210;
                    var4 += 5;
                    break;
                case -189790851:
                    int var46 = Integer.rotateLeft(-1601314615 ^ var2, 7) + 1972098962;
                    var46 = (int)(7079463949796961103L ^ var2 ^ 6960457372560615855L);
                    this.id_9403(var1, this::id_9398);
                    return;
                case -109679296:
                    int var45 = (Integer.rotateLeft(743262832 ^ var2, 8) + 1639555787) * 743262833;

                    try {
                        var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210;
                    } catch (ArithmeticException var9) {
                        var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210 ^ 49325419 ^ 49325419;
                    }
                    break;
                case -40761027:
                    int var43 = Integer.rotateLeft(-128637143 ^ var2, 18) + 380460338;
                    var43 = (int)(4244511893480598351L ^ var2 ^ -1200065152234694626L);

                    try {
                        if ((7143818549805392683L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210;
                    } catch (NoSuchElementException var7) {
                        var3 = (int)((var2 ^ 1048995770 ^ 372016210) + 372016210 ^ 155527663628068735L ^ 155527663628068735L);
                    }

                    var4 -= 4;
                    break;
                case 3387378:
                    int var39 = Integer.rotateLeft(-509473944 ^ var2, 15) + 1459421395;
                    var3 = (int)((var2 ^ 337820536 ^ 372016210) + 372016210 ^ 8515034434154920606L ^ 8515034434154920606L);
                    var39 = Integer.rotateRight(-1990674462 ^ var2, 4) + -1508121703;
                    var39 = (int)(-4888938937424825753L ^ var2 ^ 184674920576898460L);
                    var3 = (var2 ^ -1065353683 ^ 372016210) + 372016210 ^ 536491671 ^ 536491671;
                    var39 = (int)(2795306700228685021L ^ var2 ^ 2608919537405255748L);
                    var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210 + -1858306502 - -1858306502;
                    var4++;
                    break;
                case 161639408:
                    int var35 = Integer.rotateLeft(-253067547 ^ var2, 17) - 818085110;
                    var35 = (int)(3627879126646713167L ^ var2 ^ 6683485995477354848L);
                    var3 = (var2 ^ -1074775393 ^ 372016210) + 372016210;
                    var35 = Integer.rotateLeft(97282465 ^ var2, 3) + -1205966406;
                    var35 = (int)(-4071597539599258801L ^ var2 ^ 8234976067106382636L);
                    var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210;
                    break;
                case 699051066:
                    int var33 = (Integer.rotateRight(1161748530 ^ var2, 11) + 1727710537) * 1161748531;
                    var3 = Integer.reverse(Integer.reverse((var2 ^ -1568432256 ^ 372016210) + 372016210));
                    var33 = Integer.rotateLeft(-806867796 ^ var2, 12) - 830146575;

                    try {
                        var4 += 2;
                        if ((7437110777175878187L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1048995770 ^ 372016210) + 372016210));
                    } catch (UnsupportedOperationException var8) {
                        var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210;
                    }

                    var4 -= 5;
                    break;
                case 1048995770:
                    int var31 = Integer.rotateRight(802655183 ^ var2, 8) - -814248628;
                    if (!Cls_834.id_0025()) {
                        try {
                            var4++;
                            var3 = (var2 ^ -189790851 ^ 372016210) + 372016210 ^ 2143664186 ^ 2143664186;
                        } catch (UnsupportedOperationException var11) {
                            var3 = (var2 ^ -189790851 ^ 372016210) + 372016210;
                        }
                    } else {
                        var31 = (int)(-5039115946524085952L ^ var2 ^ 1156790042210261491L);
                        var3 = (var2 ^ -860321016 ^ 372016210) + 372016210 + 151526514 - 151526514;
                        var4--;
                    }
                    break;
                case 1121033748:
                    int var29 = Integer.rotateRight(1183845067 ^ var2, 11) + -1882264112;
                    var3 = (var2 ^ 1152680648 ^ 372016210) + 372016210;
                    var29 = Integer.rotateRight(-1110503410 ^ var2, 10) - 7377133;

                    try {
                        var4 -= 5;
                        if ((7566878848345812581L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1048995770 ^ 372016210) + 372016210));
                    } catch (UnsupportedOperationException var6) {
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1048995770 ^ 372016210) + 372016210));
                    }

                    var4 -= 5;
                    break;
                case 1261768123:
                    int var26 = (Integer.rotateRight(6413715 ^ var2, 3) + 272069640) * 6413715;
                    var3 = (var2 ^ -700469483 ^ 372016210) + 372016210 + 471649619 - 471649619;
                    var26 = (Integer.rotateLeft(800552060 ^ var2, 8) - -879445441) * 800552061;
                    var3 = (int)((var2 ^ -1965547271 ^ 372016210) + 372016210 ^ 1213752180097242370L ^ 1213752180097242370L);
                    var26 = Integer.rotateRight(-17547837 ^ var2, 18) + -470738472;
                    var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210 ^ -138837472 ^ -138837472;
                    var4 += 4;
                    break;
                case 1852037896:
                    int var23 = Integer.rotateLeft(1954956897 ^ var2, 17) + 547366138;
                    var23 = (int)(-5317369777514812593L ^ var2 ^ 3299030875508359608L);
                    var3 = Integer.reverse(Integer.reverse((var2 ^ -961572571 ^ 372016210) + 372016210));
                    var23 = Integer.rotateRight(-139108861 ^ var2, 17) + 55837080;

                    try {
                        var4 -= 2;
                        if ((-4454551275330717777L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1048995770 ^ 372016210) + 372016210));
                    } catch (UnsupportedOperationException var10) {
                        var3 = (int)((var2 ^ 1048995770 ^ 372016210) + 372016210 ^ -2071962593485406797L ^ -2071962593485406797L);
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateRight(1708722007 ^ var2, 15) - 1504019140) * 1708722007;
                    var3 = (var2 ^ 1048995770 ^ 372016210) + 372016210;
            }
        }
    }

    private void id_7478(Type var1, Cls_255 var2) {
        int var3 = -1015888372;
        var3 = Integer.rotateLeft(var3 * -1313264075, 28) ^ -583038351;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 7);
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ -1617887724;
        if ((var4 ^ var3) != -1617887724) {
            int var10000 = (1558329368 ^ var3) - 1708568354;
        }

        this.id_6814.computeIfAbsent(var1, Cls_606::id_7038).add(var2);
        this.Cls_485.accept((List)this.id_6814.get(var1), this.id_9395);
    }

    private static int id_1747(Cls_255 var0) {
        int var1 = 1153594219;
        var1 = Integer.rotateLeft(var1 * -1297823495, 10) ^ -146004150;
        int var2 = var1 ^ 1653110934;
        if ((var2 ^ var1) != 1653110934) {
            int var10000 = (642386941 ^ var1) - 1384785917;
        }

        return var0.getPriority();
    }

    private static CallSite nil8b65v3s(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ g7lwhp6f ^ var1.hashCode()) + var5 + t3yh8arswf7 + var8 ^ g7lwhp6f, 7) + t3yh8arswf7
                );
            }

            String[] var9 = ydgvx5rb(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] id_9400(String var0) {
        int var5 = Cls_078.id_1551(-1729661818);
        int var6 = var5 ^ -1085151220;
        if ((var6 ^ var5) != -1085151220) {
            int var10000 = Integer.rotateRight(666279050 ^ var5, 7) + -746941455;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private Cls_255 id_9404(Object var1, Field var2) {
        int var7 = 464575865;
        var7 = Integer.rotateLeft(var7 * 410683655, 4) ^ 1099983912;
        var7 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var7;
        int var8 = var7 ^ 2022219949;
        if ((var8 ^ var7) != 2022219949) {
            int var10000 = (1664646612 ^ var7) + -2121891796;
        }

        boolean var3 = var2.canAccess(var1);
        var2.setAccessible(true);
        boolean var11 = false /* VF: Semaphore variable */;

        Cls_255 var5;
        label41: {
            Object var4;
            try {
                var11 = true;
                var5 = (Cls_255)var2.get(var1);
                var11 = false;
                break label41;
            } catch (IllegalAccessException var12) {
                this.id_9000.accept(var12);
                var4 = null;
                var11 = false;
            } finally {
                if (var11) {
                    var2.setAccessible(var3);
                }
            }

            var2.setAccessible(var3);
            return (Cls_255)var4;
        }

        var2.setAccessible(var3);
        return var5;
    }

    private void id_9403(Object var1, BiConsumer<Type, Cls_255> var2) {
        int var9 = Cls_078.id_1551(-1907038850);
        var9 = Integer.rotateLeft(System.identityHashCode(this) ^ var9, 11);
        var9 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var9;
        int var10 = var9 ^ 235748180;
        if ((var10 ^ var9) != 235748180) {
            int var10000 = Integer.rotateRight(-2141594070 ^ var9, 3) + -1891662255;
        }

        for (Field var6 : id_1250(this, var1.getClass())) {
            if (var6.getType() == Cls_255.class) {
                Cls_255 var7 = this.id_9404(var1, var6);
                if (var7 != null) {
                    Type var8 = ((ParameterizedType)var6.getGenericType()).getActualTypeArguments()[0];
                    var2.accept(var8, var7);
                }
            }
        }
    }

    private static void id_9402(Cls_606 var0, Object var1, BiConsumer<Type, Cls_255> var2) {
        int var3 = -1610725956;
        var3 = Integer.rotateLeft(var3 * -1388454003, 10) ^ 536576968;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 22);
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 979832226;
        if ((var4 ^ var3) != 979832226) {
            int var10000 = (-1516681186 ^ var3) - -1751001750;
        }

        var0.id_9403(var1, var2);
    }

    private static CopyOnWriteArrayList<Cls_255> id_7038(Type var0) {
        int var1 = -982210299;
        var1 = Integer.rotateLeft(var1 * -778898189, 15) ^ 1157809207;
        int var2 = var1 ^ 892806084;
        if ((var2 ^ var1) != 892806084) {
            int var10000 = (-264009023 ^ var1) - 158376657;
        }

        return new CopyOnWriteArrayList<>();
    }

    private static Object id_3652(ConcurrentHashMap var0, Object var1) {
        int var2 = -936433149;
        var2 = Integer.rotateLeft(var2 * 1575851273, 11) ^ 1645519621;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -647929692;
        if ((var3 ^ var2) != -647929692) {
            int var10000 = (290343591 ^ var2) + 265533044;
        }

        return var0.get(var1);
    }

    private static Field[] id_1250(Cls_606 var0, Class var1) {
        int var2 = Cls_078.id_1551(872370222);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 19);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 15);
        int var3 = var2 ^ 194748530;
        if ((var3 ^ var2) != 194748530) {
            int var10000 = (Integer.rotateLeft(946139228 ^ var2, 10) - -661210529) * 946139229;
        }

        return var0.id_9405(var1);
    }

    private Field[] id_9405(Class var1) {
        int var2 = -118314216;
        var2 = Integer.rotateLeft(var2 * -1927330027, 6) ^ 2039038329;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 601392160;
        if ((var3 ^ var2) != 601392160) {
            int var10000 = (-617992392 ^ var2) - -1047541694;
        }

        return this.id_2426.computeIfAbsent(var1, Cls_606::id_9406);
    }

    private static String[] ydgvx5rb(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Field[] id_9406(Class var0) {
        int var7 = Cls_078.id_1551(1128762458);
        var7 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var7, 16);
        int var8 = var7 ^ 2079937462;
        if ((var8 ^ var7) != 2079937462) {
            int var10000 = Integer.rotateLeft(952033260 ^ var7, 10) - -478495537;
        }

        ArrayList<Field> var1 = new ArrayList<>();

        for (Class var2 = var0; var2 != null && var2 != Object.class; var2 = var2.getSuperclass()) {
            for (Field var6 : var2.getDeclaredFields()) {
                var1.add(var6);
            }
        }

        return var1.toArray(new Field[0]);
    }

    private static void id_9401() {
        int var0 = -505070289;
        var0 = Integer.rotateLeft(var0 * -1764188633, 6) ^ 1281737193;
        int var1 = var0 ^ 1023969738;
        if ((var1 ^ var0) != 1023969738) {
            int var10000 = (-588401435 ^ var0) - -629604956;
        }

        Cls_834.id_0022();
    }
}
