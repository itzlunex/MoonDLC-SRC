package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public abstract class Cls_005 extends Cls_427 implements Cls_595 {
    protected static final long id_0044 = 1000000000L;
    private final String id_0045;
    private final id_0046 id_0047;
    private int id_0048;
    private boolean id_0049;
    private boolean id_0050;
    private final String NoPushModule;
    private boolean id_0051;
    private static final int id_0052 = 582794302;
    private static final int Cls_381 = 1337105895;
    private static final int id_0053 = 852055767;
    private static final int id_0054 = 858751847;
    private static final int zb1uxxbtk7ow = -1181756488;
    private static final int puai9ob7 = -1716662052;

    public String getName() {
        int var1 = id_0055.id_0056(1707495268);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -352445071;
        if ((var2 ^ var1) != -352445071) {
            int var10000 = (Integer.rotateLeft(-1892134379 ^ var1, 4) - 1546620870) * -1892134379;
            var10000 = (int)(5587555537103678287L ^ var1 ^ 369439317903881924L);
        }

        return this.id_0045;
    }

    public Cls_005() {
        id_0057 var1 = this.getClass().getAnnotation(id_0057.class);
        if (var1 == null) {
            try {
                throw new Exception("SpeedModule data for " + this.getClass().getName());
            } catch (Exception var3) {
                throw new RuntimeException(var3);
            }
        } else {
            this.id_0045 = id_0058(var1.name());
            this.id_0047 = id_0059(var1.name(), var1.category());
            this.id_0048 = var1.bind();
            this.NoPushModule = id_0060(var1.desc());
        }
    }



    protected class_1268 id_0061() {
        int var1 = id_0055.id_0056(669918386);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1861576019;
        if ((var2 ^ var1) != 1861576019) {
            int var10000 = Integer.rotateLeft(1226523105 ^ var1, 12) + -559244934;
            var10000 = (int)(-8382905502533358769L ^ var1 ^ 2506397341091150466L);
        }

        return class_1268.field_5808;
    }

    protected class_315 id_0062() {
        int var2 = -622082730;
        var2 = Integer.rotateLeft(var2 * -2094702049, 16) ^ -1519189099;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1714777136;
        if ((var3 ^ var2) != 1714777136) {
            int var10000 = (-1126258330 ^ var2) + -707217531;
        }

        class_310 var1 = this.id_0063();
        return var1 != null ? var1.field_1690 : null;
    }

    private static class_310 id_0064() {
        int var0 = 1916357528;
        var0 = Integer.rotateLeft(var0 * -531025085, 22) ^ 1461729700;
        int var1 = var0 ^ 1220525986;
        if ((var1 ^ var0) != 1220525986) {
            int var10000 = (981922874 ^ var0) - 1035339812;
        }

        return Cls_595.id_0065();
    }

    public void id_0066(class_1657 var1, class_1937 var2, class_1268 var3, class_1297 var4, class_3966 var5) {
        int var6 = -682338162;
        var6 = Integer.rotateLeft(var6 * -1003531175, 9) ^ 523535435;
        var6 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var6, 18);
        var6 = Integer.rotateLeft((var4 != null ? System.identityHashCode(var4) : 0) ^ var6, 4);
        int var7 = var6 ^ -1141553633;
        if ((var7 ^ var6) != -1141553633) {
            int var10000 = (1822498449 ^ var6) + -2005424973;
        }
    }

    private static void id_0067(Cls_005 var0) {
        int var1 = -1927487915;
        var1 = Integer.rotateLeft(var1 * -2079674357, 11) ^ 1784306468;
        int var2 = var1 ^ 1532794436;
        if ((var2 ^ var1) != 1532794436) {
            int var10000 = (-700430319 ^ var1) - 1266979253;
        }

        var0.id_0068();
    }

    public void id_0069() {
        try {
            int var1 = 1107892528;
            var1 = Integer.rotateLeft(var1 * 1347052563, 10) ^ -238729116;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -725616219;
            if ((var2 ^ var1) != -725616219) {
                int var10000 = (-1766399851 ^ var1) + 1431144669;
            }

            if ((418 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_0070();
        }

        this.id_0071(!this.id_0050, false);
    }

    public void id_0072(boolean var1) {
        int var4 = 0;
        int var2 = 955651204;
        var2 = Integer.rotateLeft(var2 * 1713946791, 26) ^ 1511731442;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 11);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = (int)((var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ 7048418312150109626L ^ 7048418312150109626L);

        while (true) {
            var4 = var3 - 2057510390 ^ 2057510390 ^ var2;
            switch (var4 & 15) {
                case 0:
                    if (var4 == -503716016) {
                        int var87 = Integer.rotateLeft(1344528493 ^ var2, 13) - -1196045202;
                        var87 = (int)(-7885435366376412337L ^ var2 ^ 7048277565294282995L);
                        var87 = (int)(3176708780179657379L ^ var2 ^ 2516164473348290042L);
                        var3 = (var2 ^ 968634057 ^ 2057510390) + 2057510390 + 1868217183 - 1868217183;
                        var87 = (int)(-3295313812688242862L ^ var2 ^ -7032605851273524904L);
                        var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ -1966410173 ^ -1966410173;
                        var4 += 5;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == 153332050) {
                        int var85 = (Integer.rotateRight(-821702114 ^ var2, 12) - 370282717) * -821702113;
                        return;
                    }
                    break;
                case 3:
                    if (var4 == 1881407507) {
                        int var83 = Integer.rotateLeft(1032356324 ^ var2, 10) - 2011519447;
                        var3 = (var2 ^ 648655650 ^ 2057510390) + 2057510390;
                        var83 = (Integer.rotateRight(1306422326 ^ var2, 12) - 1917630917) * 1306422327;

                        try {
                            if ((-8687086305355715001L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ -1244392641 ^ -1244392641;
                        } catch (IllegalStateException var6) {
                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390;
                        }

                        var4 -= 3;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == 778232292) {
                        int var82 = (Integer.rotateRight(1707018782 ^ var2, 15) - 1451219165) * 1707018783;

                        try {
                            var4 += 3;
                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 + -1126978821 - -1126978821;
                        } catch (IllegalStateException var7) {
                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 + 228127176 - 228127176;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == -465113099) {
                        int var81 = (Integer.rotateLeft(-2000126984 ^ var2, 4) + -1801149885) * -2000126983;
                        id_0073(this, (boolean)(this.id_0050 ^ var1), false);
                        return;
                    }

                    if (var4 == -1452004811) {
                        int var78 = Integer.rotateLeft(-1111371100 ^ var2, 10) - -19521257;
                        if (Cls_834.id_0021()) {
                            var78 = (int)(-5915107979734863838L ^ var2 ^ 6643754023661008387L);
                            var3 = (var2 ^ 526371134 ^ 2057510390) + 2057510390 ^ -498475156 ^ -498475156;
                            var4++;
                        } else {
                            var78 = (int)(-2292113345634167188L ^ var2 ^ 8317055209977048496L);
                            var3 = (var2 ^ 1891401753 ^ 2057510390) + 2057510390;
                            var4++;
                        }
                        continue;
                    }

                    int var76 = (Integer.rotateLeft(1559080369 ^ var2, 14) + 1160095658) * 1559080369;
                    var76 = (int)(-7034900192430855345L ^ var2 ^ -402928018190200465L);
                    break;
                case 6:
                    if (var4 == 399982150) {
                        int var73 = (Integer.rotateRight(1629436511 ^ var2, 15) - -953831236) * 1629436511;
                        var73 = (int)(3091995703736222396L ^ var2 ^ 1016420183270488064L);
                        var3 = (var2 ^ -433632167 ^ 2057510390) + 2057510390;
                        var73 = (int)(4492127165359164052L ^ var2 ^ -8735190485035921025L);
                        var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ -775945116 ^ -775945116;
                        var4 += 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -491109561) {
                        int var70 = Integer.rotateRight(1665399175 ^ var2, 15) - 161011348;
                        var3 = (var2 ^ 933229300 ^ 2057510390) + 2057510390 + 2036305023 - 2036305023;
                        var70 = Integer.rotateLeft(-441210295 ^ var2, 15) + -719372782;
                        var70 = (int)(2810532539386882895L ^ var2 ^ -749705189497642029L);
                        var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ 815640455 ^ 815640455;
                        var4 += 3;
                        continue;
                    }
                    break;
                case 8:
                    if (var4 == -1297175448) {
                        int var65 = (Integer.rotateLeft(-132776687 ^ var2, 18) + 252134474) * -132776687;
                        var65 = (int)(4226438224422431567L ^ var2 ^ 6568644204979411103L);
                        var3 = (var2 ^ -965237251 ^ 2057510390) + 2057510390 ^ 588284794 ^ 588284794;
                        var65 = Integer.rotateRight(-983085629 ^ var2, 11) + -337638952;
                        var3 = (var2 ^ 21697863 ^ 2057510390) + 2057510390 + -712014980 - -712014980;
                        var65 = Integer.rotateLeft(-556539095 ^ var2, 14) + 401714;
                        var65 = (int)(2045000454765865807L ^ var2 ^ 7446846132316640531L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1452004811 ^ 2057510390) + 2057510390));
                        var4 += 3;
                        continue;
                    }
                    break;
                case 9:
                    if (var4 == -474140215) {
                        int var63 = Integer.rotateLeft(616657568 ^ var2, 7) + 2009759899;
                        var3 = (var2 ^ 470763617 ^ 2057510390) + 2057510390;
                        var63 = Integer.rotateRight(1255859655 ^ var2, 12) - 350188116;

                        try {
                            var4 += 4;
                            if ((-6782507363723061309L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (int)((var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ -8178877890846270001L ^ -8178877890846270001L);
                        } catch (UnsupportedOperationException var8) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -1452004811 ^ 2057510390) + 2057510390));
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == -1134453047) {
                        int var60 = (Integer.rotateLeft(1680231313 ^ var2, 15) + 620807626) * 1680231313;
                        var60 = (int)(-6443272639294936241L ^ var2 ^ 3902513225576014072L);
                        var60 = (int)(-1561308696229637058L ^ var2 ^ -4506293766615041669L);
                        var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 + 1092506898 - 1092506898;
                        var4 -= 3;
                        continue;
                    }

                    int var57 = (Integer.rotateLeft(1984328029 ^ var2, 17) - 1457871230) * 1984328029;
                    var57 = (int)(-5407451648487003313L ^ var2 ^ 4877542544901719096L);
                    if (var4 == 1891401753) {
                        var57 = Integer.rotateRight(245463211 ^ var2, 4) + -907330576;
                        id_0074();

                        try {
                            var4--;
                            var3 = (var2 ^ 526371134 ^ 2057510390) + 2057510390 + -648595386 - -648595386;
                        } catch (NoSuchElementException var10) {
                            var3 = (var2 ^ 526371134 ^ 2057510390) + 2057510390 ^ -545718891 ^ -545718891;
                        }

                        var4 += 4;
                        continue;
                    }
                    break;
                case 10:
                    if (var4 == 23457050) {
                        int var54 = (Integer.rotateLeft(-1311378792 ^ var2, 9) + -1924792413) * -1311378791;
                        var3 = (var2 ^ 1302096307 ^ 2057510390) + 2057510390 ^ 1569510753 ^ 1569510753;
                        var54 = Integer.rotateLeft(-1140334675 ^ var2, 10) - -917392082;
                        var54 = (int)(9130328683521043279L ^ var2 ^ 2184389967734198459L);

                        try {
                            var4 -= 5;
                            if ((-4214815148998237751L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 + -1145441807 - -1145441807;
                        } catch (NoSuchElementException var5) {
                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 + -935998336 - -935998336;
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == -353280790) {
                        int var52 = (Integer.rotateLeft(-2022936624 ^ var2, 3) + 1786718571) * -2022936623;
                        var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390;
                        var52 = Integer.rotateRight(-470585306 ^ var2, 15) - -1629998123;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -31388102) {
                        int var49 = Integer.rotateLeft(180784421 ^ var2, 4) - 1382594230;
                        var49 = (int)(-4002535582171075761L ^ var2 ^ -4953815441648108231L);
                        var3 = (var2 ^ -517623869 ^ 2057510390) + 2057510390 ^ -292097963 ^ -292097963;
                        var49 = Integer.rotateRight(-2111185882 ^ var2, 3) - -949008427;

                        try {
                            var4 += 5;
                            if ((-8691108941135626545L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390;
                        } catch (IllegalStateException var9) {
                            var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ 238944889 ^ 238944889;
                        }

                        var4 -= 4;
                        continue;
                    }
                    break;
                case 12:
                    if (var4 == -647957348) {
                        int var45 = Integer.rotateLeft(-1959275259 ^ var2, 4) - -534746410;
                        var45 = (int)(5297776017787906895L ^ var2 ^ 792777682876710619L);
                        var3 = (int)((var2 ^ -160318864 ^ 2057510390) + 2057510390 ^ 8702237096126609663L ^ 8702237096126609663L);
                        var45 = (Integer.rotateLeft(-1505171152 ^ var2, 7) + 657579019) * -1505171151;
                        var45 = (int)(3718067535056929817L ^ var2 ^ -8646234784469234973L);
                        var3 = (var2 ^ -1452004811 ^ 2057510390) + 2057510390;
                        var4 -= 4;
                        continue;
                    }
                    break;
                case 14:
                    if (var4 == 526371134) {
                        int var10000 = (Integer.rotateRight(861992922 ^ var2, 9) + 1025221281) * 861992923;
                        if (!this.id_0049) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 153332050 ^ 2057510390) + 2057510390));
                            var10000 = Integer.rotateLeft(-1709304411 ^ var2, 6) - -1375584714;
                            var10000 = (int)(6389688233509579599L ^ var2 ^ -8484637549506519928L);
                            var4 += 5;
                        } else {
                            var10000 = (int)(-7850228310040715709L ^ var2 ^ 4076795800517118925L);
                            var3 = Integer.reverse(Integer.reverse((var2 ^ -465113099 ^ 2057510390) + 2057510390));
                            var4 += 5;
                        }
                        continue;
                    }
            }

            int var86 = Integer.rotateLeft(-1778013984 ^ var2, 5) + 789385819;
            var3 = (int)((var2 ^ -1452004811 ^ 2057510390) + 2057510390 ^ 4943338917028086872L ^ 4943338917028086872L);
        }
    }

    private static void id_0070() {
        int var0 = id_0055.id_0056(289672562);
        int var1 = var0 ^ -147343827;
        if ((var1 ^ var0) != -147343827) {
            int var10000 = (Integer.rotateRight(-428623009 ^ var0, 15) - -329166916) * -428623009;
        }

        Cls_834.id_0022();
    }

    protected void id_0075(class_1268 var1) {
        int var3 = -910158148;
        var3 = Integer.rotateLeft(var3 * -1242511705, 11) ^ -1465452328;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 12);
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 21);
        int var4 = var3 ^ 1563011761;
        if ((var4 ^ var3) != 1563011761) {
            int var10000 = (-1796621299 ^ var3) + 290205891;
        }

        class_310 var2 = this.id_0063();
        if (var2 != null && var2.field_1724 != null && var2.field_1761 != null) {
            id_0076(var2.field_1761, var2.field_1724, var1);
        }
    }

    private static class_1269 id_0076(class_636 var0, class_1657 var1, class_1268 var2) {
        int var3 = 1885045938;
        var3 = Integer.rotateLeft(var3 * 582148393, 5) ^ 1642987379;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 3);
        var3 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var3, 25);
        int var4 = var3 ^ -11052776;
        if ((var4 ^ var3) != -11052776) {
            int var10000 = (-1894982230 ^ var3) - -1521349033;
        }

        return var0.method_2919(var1, var2);
    }

    public boolean id_0077() {
        int var1 = 219109309;
        var1 = Integer.rotateLeft(var1 * -1945115653, 16) ^ -1146284330;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -2108437892;
        if ((var2 ^ var1) != -2108437892) {
            int var10000 = (-1889755711 ^ var1) + -368273621;
        }

        return this.id_0050;
    }

    private boolean id_0078() {
        try {
            int var1 = 242556767;
            var1 = Integer.rotateLeft(var1 * 844707887, 8) ^ -151778781;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
            int var2 = var1 ^ -1852183937;
            if ((var2 ^ var1) != -1852183937) {
                int var10000 = (-1611860704 ^ var1) - 1240463308;
            }

            if ((347 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_0050 ^ (id_0079(this) && Cls_119.id_0080(this.id_0048));
        }
    }

    private static Cls_311 id_0081(Moondlc var0) {
        int var1 = id_0055.id_0056(594906161);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -170648637;
        if ((var2 ^ var1) != -170648637) {
            int var10000 = (Integer.rotateRight(-694052878 ^ var1, 13) + 32441737) * -694052877;
        }

        return var0.getNotificationManager();
    }

    public void id_0082() {
        int var1 = -108154285;
        var1 = Integer.rotateLeft(var1 * -137499999, 23) ^ 743022095;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -115355803;
        if ((var2 ^ var1) != -115355803) {
            int var10000 = (9600310 ^ var1) + -1821783644;
        }
    }

    protected class_638 id_0083() {
        int var2 = -1338206885;
        var2 = Integer.rotateLeft(var2 * -403314837, 22) ^ -347420899;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1488476477;
        if ((var3 ^ var2) != 1488476477) {
            int var10000 = (-393950106 ^ var2) - 1835532755;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            class_310 var1 = this.id_0063();
            return var1 != null ? var1.field_1687 : null;
        }
    }

    public void id_0084(WorldRenderContext var1) {
    }

    private static boolean id_0085() {
        int var0 = id_0055.id_0056(1679544788);
        int var1 = var0 ^ 589200125;
        if ((var1 ^ var0) != 589200125) {
            int var10000 = Integer.rotateLeft(1191553833 ^ var0, 11) + -1643292366;
            var10000 = (int)(-8811568561801335985L ^ var0 ^ -623604399931349313L);
        }

        return Cls_834.id_0021();
    }

    private static Moondlc CapesModule() {
        int var0 = -1907190197;
        var0 = Integer.rotateLeft(var0 * -1542884197, 20) ^ 2104845749;
        int var1 = var0 ^ -732726259;
        if ((var1 ^ var0) != -732726259) {
            int var10000 = (1510074950 ^ var0) - 995886273;
        }

        return Moondlc.getInstance();
    }

    private static String[] id_0086(String var0) {
        int var5 = 981542296;
        var5 = Integer.rotateLeft(var5 * 1599682739, 26) ^ -1654528454;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -1769458742;
        if ((var6 ^ var5) != -1769458742) {
            int var10000 = (-1408690606 ^ var5) + -144704782;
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

    public void id_0087(id_0088 var1) {
        int var2 = -1089932996;
        var2 = Integer.rotateLeft(var2 * -1299840267, 7) ^ 1875458631;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -929077624;
        if ((var3 ^ var2) != -929077624) {
            int var10000 = (2006423476 ^ var2) + 981425349;
        }
    }

    public int id_0089() {
        int var1 = -1734808613;
        var1 = Integer.rotateLeft(var1 * -2145089767, 11) ^ 586590677;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -34821782;
        if ((var2 ^ var1) != -34821782) {
            int var10000 = (1702118065 ^ var1) - -410563227;
        }

        return this.id_0048;
    }

    protected boolean id_0090() {
        try {
            int var2 = -1484823233;
            var2 = Integer.rotateLeft(var2 * 2058047399, 18) ^ 1901817228;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 14);
            int var3 = var2 ^ -2021090074;
            if ((var3 ^ var2) != -2021090074) {
                int var10000 = (553122265 ^ var2) + -2018363328;
            }

            if ((514 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        class_310 var1 = this.id_0063();
        return var1 == null || var1.field_1724 == null || var1.field_1687 == null;
    }

    public String id_0091() {
        int var1 = -1427358133;
        var1 = Integer.rotateLeft(var1 * -980723081, 19) ^ -268252412;
        int var2 = var1 ^ -264476068;
        if ((var2 ^ var1) != -264476068) {
            int var10000 = (1523602455 ^ var1) - 1222778171;
        }

        return id_0092(this);
    }

    public void id_0093(int var1) {
        int var2 = 610268087;
        var2 = Integer.rotateLeft(var2 * -518929965, 14) ^ -940595303;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 13);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -252400370;
        if ((var3 ^ var2) != -252400370) {
            int var10000 = (-726966599 ^ var2) - 1799182042;
        }

        this.id_0048 = var1;
    }

    protected class_1657 id_0094() {
        int var2 = 870843088;
        var2 = Integer.rotateLeft(var2 * 2087311035, 17) ^ -263330810;
        int var3 = var2 ^ 900993058;
        if ((var3 ^ var2) != 900993058) {
            int var10000 = (106697458 ^ var2) + -901369174;
        }

        class_310 var1 = this.id_0063();
        return var1 != null ? var1.field_1724 : null;
    }

    public void id_0095(WorldRenderContext var1) {
    }

    private static String id_0060(String var0) {
        int var11 = id_0055.id_0056(-711365405);
        var11 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var11;
        int var12 = var11 ^ 834307094;
        if ((var12 ^ var11) != 834307094) {
            int var10000 = (Integer.rotateLeft(-467408651 ^ var11, 15) - -1531521818) * -467408651;
            var10000 = (int)(2779080270539975503L ^ var11 ^ 8133645075490660595L);
        }

        if (var0 == null) {
            return var0;
        }

        if (var0.length() < 2) {
            return var0;
        }

        if (var0.charAt(0) != -875396654 - -875404945) {
            return var0;
        }

        int var1 = var0.charAt(1) - (1325924225 ^ 1325866369);
        if (var1 >= 0 && var1 <= (Integer.reverse(992943741) ^ -1099369437)) {
            int var2 = var0.length() - 2;
            if ((var2 & 1) != 0) {
                return var0;
            }

            int var3 = var2 >> 1;
            char[] var4 = new char[var3];

            for (int var5 = 0; var5 < var3; var5++) {
                int var6 = 2 + (var5 << 1);
                int var7 = var0.charAt(var6) - (-206501578 ^ -206444234);
                int var8 = var0.charAt(var6 + 1) - (Integer.reverse(1159525235) ^ -825239134);
                int var9 = (var7 & (Integer.reverse(1109286003) ^ -835028803)) << -779426544 + 779426552 | var8 & (Integer.reverse(-664891614) ^ 1156676324);
                int var10 = (var1 * (416187461 + -416187330) ^ var5 * (946593866 ^ 946593883) ^ Integer.rotateLeft(512001188 ^ 536817828, 22))
                    & (1139072904 ^ 1139023991);
                var4[var5] = (char)(var9 ^ var10);
            }

            return new String(var4);
        } else {
            return var0;
        }
    }

    public boolean id_0096() {
        int var1 = -1416439151;
        var1 = Integer.rotateLeft(var1 * -207495787, 21) ^ 1479908795;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ -1246070597;
        if ((var2 ^ var1) != -1246070597) {
            int var10000 = (505979434 ^ var1) - 275891610;
        }

        return this.id_0049;
    }

    protected boolean id_0097(class_1309 var1) {
        int var3 = 513900101;
        var3 = Integer.rotateLeft(var3 * -705344479, 12) ^ -1220195084;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 7);
        int var4 = var3 ^ -960886296;
        if ((var4 ^ var3) != -960886296) {
            int var10000 = (-669288531 ^ var3) + 357914698;
        }

        if (!id_0085()) {
            Cls_834.id_0022();
        }

        return var1 instanceof class_1657 var2 && id_0098(this, var2);
    }

    private static void id_0099() {
        int var0 = -1519373893;
        var0 = Integer.rotateLeft(var0 * -1011454317, 24) ^ 1888924106;
        int var1 = var0 ^ 1270948657;
        if ((var1 ^ var0) != 1270948657) {
            int var10000 = (-290385270 ^ var0) + -1012640201;
        }

        Cls_834.id_0022();
    }

    public boolean id_0100() {
        int var1 = -656416051;
        var1 = Integer.rotateLeft(var1 * 946010125, 25) ^ -245607650;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2138270162;
        if ((var2 ^ var1) != 2138270162) {
            int var10000 = (-1481864417 ^ var1) + 1066348232;
        }

        return this.id_0051;
    }

    private static CallSite fytql4e8g4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zb1uxxbtk7ow ^ var1.hashCode() ^ var5 + puai9ob7 + var8 * 2031746987) + zb1uxxbtk7ow) ^ puai9ob7
                );
            }

            String[] var9 = vpi9yc8n(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_0101(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1309639132;
            var15 = Integer.rotateLeft(var15 * 1632883685, 26) ^ 633731587;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 12);
            int var16 = var15 ^ -1457965520;
            if ((var16 ^ var15) != -1457965520) {
                int var10000 = (417941524 ^ var15) - -885125665;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0053 ^ var1.hashCode()) + var5 + id_0054 + var8 ^ id_0053, 18) + id_0054);
            }

            String[] var9 = id_0086(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public boolean id_0102() {
        int var1 = id_0055.id_0056(1535903670);
        int var2 = var1 ^ -719672733;
        if ((var2 ^ var1) != -719672733) {
            int var10000 = (Integer.rotateLeft(-1902727723 ^ var1, 4) - 1218227206) * -1902727723;
            var10000 = (int)(5486514541679668047L ^ var1 ^ -387165419494361703L);
        }

        return this.id_0048 != Integer.rotateLeft(464192662 ^ -464308375, 23);
    }

    public String id_0103() {
        int var1 = id_0055.id_0056(912796634);
        int var2 = var1 ^ 1216256634;
        if ((var2 ^ var1) != 1216256634) {
            int var10000 = Integer.rotateLeft(2115416480 ^ var1, 18) + 1226645915;
        }

        return this.NoPushModule;
    }

    public String id_0104() {
        int var1 = -2129119946;
        var1 = Integer.rotateLeft(var1 * -30395557, 17) ^ 2099645034;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 308935893;
        if ((var2 ^ var1) != 308935893) {
            int var10000 = (-1821259293 ^ var1) + -1267440666;
        }

        return this.NoPushModule;
    }

    public void id_0105(boolean var1) {
        int var3 = 836377614;
        var3 = Integer.rotateLeft(var3 * -890769847, 28) ^ -2060983476;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = (var1 ? 1 : 0) ^ var3;
        int var4 = var3 ^ 990893580;
        if ((var4 ^ var3) != 990893580) {
            int var10000 = (181783042 ^ var3) - -1906943816;
        }

        this.id_0049 = var1;
        boolean var2 = var1 ? id_0106(this) : this.id_0050;
        id_0107(this, var2, false);
    }

    public void id_0071(boolean var1, boolean var2) {
        try {
            int var4 = -1816956306;
            var4 = Integer.rotateLeft(var4 * -1145133341, 16) ^ -1704119036;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 15);
            var4 = Integer.rotateRight((var2 ? 1 : 0) ^ var4, 10);
            int var5 = var4 ^ 1210286275;
            if ((var5 ^ var4) != 1210286275) {
                int var10000 = (-611257683 ^ var4) + 1161094642;
            }

            if ((376 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        if (!id_0108()) {
            id_0109();
            throw null;
        }

        this.id_0050 = var1;
        boolean var3 = this.id_0049 ? id_0110(this) : var1;
        this.id_0111(var3, (boolean)var2);
    }

    public void id_0112(boolean var1) {
        int var4 = 0;
        int var2 = -1475137759;
        var2 = Integer.rotateLeft(var2 * -546530767, 16) ^ 808007922;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 - 1881819257;

        while (true) {
            var4 = var2 - var3;
            if (var4 > 211344858) {
                if (var4 > 999107198) {
                    if (var4 > 1862901676) {
                        if (var4 == 1881819257) {
                            int var42 = (Integer.rotateLeft(-1386466251 ^ var2, 8) - 42463654) * -1386466251;
                            var42 = (int)(8065553342485818191L ^ var2 ^ -3936001925862297076L);
                            if (id_0113()) {
                                var42 = (int)(-6607430053126415613L ^ var2 ^ -6931208179357260470L);
                                var3 = (int)(var2 - -595724163 ^ 3532219246116053007L ^ 3532219246116053007L);
                            } else {
                                try {
                                    var4 -= 4;
                                    if ((-3162151940276644871L ^ var2 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var3 = (int)(var2 - -1113143353 ^ -4238823844111879439L ^ -4238823844111879439L);
                                } catch (UnsupportedOperationException var9) {
                                    var3 = (int)(var2 - -1113143353 ^ -2084391774727940015L ^ -2084391774727940015L);
                                }

                                var4 += 3;
                            }
                            continue;
                        }

                        if (var4 == 2017045677) {
                            int var10000 = Integer.rotateRight(-760403061 ^ var2, 13) + -2024413936;
                            var3 = (int)(var2 - 1710166983 ^ 485810585168841567L ^ 485810585168841567L);
                            var10000 = (Integer.rotateLeft(-1043916739 ^ var2, 11) - 2071563934) * -1043916739;
                            var10000 = (int)(249305466173451087L ^ var2 ^ -7966723592358876358L);

                            try {
                                var4 -= 3;
                                var3 = var2 - 1881819257 ^ 894071776 ^ 894071776;
                            } catch (UnsupportedOperationException var5) {
                                var3 = var2 - 1881819257;
                            }
                            continue;
                        }
                    } else {
                        if (var4 == 1150442314) {
                            int var51 = (Integer.rotateLeft(-2037313764 ^ var2, 3) - 1341027231) * -2037313763;
                            var3 = (int)(var2 - 1663393469 ^ 9105589418652665843L ^ 9105589418652665843L);
                            var51 = (Integer.rotateRight(-1396405282 ^ var2, 8) - -265646307) * -1396405281;
                            var51 = (int)(5864379732465090693L ^ var2 ^ 1290201690220072725L);
                            var3 = var2 - -9740604;
                            var51 = (int)(-4747588514116978201L ^ var2 ^ -6360168881664241173L);
                            var3 = Integer.reverse(Integer.reverse(var2 - 1881819257));
                            var4 -= 3;
                            continue;
                        }

                        if (var4 == 1862901676) {
                            int var46 = Integer.rotateRight(559482979 ^ var2, 7) + 237347640;
                            var3 = (int)(var2 - 2055156730 ^ -1998550397865346376L ^ -1998550397865346376L);
                            var46 = (Integer.rotateLeft(997886173 ^ var2, 10) - 942944766) * 997886173;
                            var46 = (int)(-448065418740569265L ^ var2 ^ -5714923778673713599L);
                            var46 = (int)(-66367487222132279L ^ var2 ^ -7832117877767121927L);
                            var3 = var2 - -695440772;
                            var46 = (int)(-4663994266935085178L ^ var2 ^ -5861041892964510883L);
                            var3 = var2 - 1881819257 + 405420551 - 405420551;
                            var4--;
                            continue;
                        }

                        int var45 = Integer.rotateRight(1724858222 ^ var2, 15) - 2004241805;
                    }
                } else {
                    if (var4 == 415910428) {
                        int var62 = (Integer.rotateRight(-1818889389 ^ var2, 5) + -477751736) * -1818889389;
                        var3 = (int)(var2 - 744358332 ^ -307388802200530889L ^ -307388802200530889L);
                        var62 = Integer.rotateRight(1720126434 ^ var2, 15) + 1857556377;
                        var3 = var2 - 1749563640 + -1172707337 - -1172707337;
                        var62 = (Integer.rotateRight(-1738982917 ^ var2, 6) + 1999348896) * -1738982917;
                        var3 = var2 - 1881819257 ^ 1816229662 ^ 1816229662;
                        var4 += 5;
                        continue;
                    }

                    if (var4 == 901589672) {
                        int var59 = Integer.rotateLeft(62799332 ^ var2, 3) - 2020023767;
                        var3 = var2 - -1834640361;
                        var59 = Integer.rotateLeft(602887085 ^ var2, 7) - 1582874926;
                        var59 = (int)(-2207329446756291761L ^ var2 ^ 455007710823870314L);

                        try {
                            if ((-8720592851345284425L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = var2 - 1881819257 ^ -1102452777 ^ -1102452777;
                        } catch (ArithmeticException var6) {
                            var3 = var2 - 1881819257 + -1360105352 - -1360105352;
                        }

                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 999107198) {
                        int var55 = Integer.rotateLeft(631001933 ^ var2, 7) - -1840532082;
                        var55 = (int)(-1788213343873078449L ^ var2 ^ 545079703371277196L);
                        var3 = var2 - -1378028296 ^ 1110324201 ^ 1110324201;
                        var55 = (Integer.rotateLeft(-1671700007 ^ var2, 6) + -209848190) * -1671700007;
                        var55 = (int)(6839085350478211919L ^ var2 ^ 7113579759891189763L);

                        try {
                            var4 -= 3;
                            if ((-8003637585497621875L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(var2 - 1881819257 ^ 1107513586452903914L ^ 1107513586452903914L);
                        } catch (IllegalArgumentException var8) {
                            var3 = (int)(var2 - 1881819257 ^ 5554406110652530706L ^ 5554406110652530706L);
                        }

                        var4 += 4;
                        continue;
                    }
                }
            } else if (var4 > -1113143353) {
                if (var4 > -234220733) {
                    if (var4 == 93942050) {
                        int var67 = (Integer.rotateRight(1618089046 ^ var2, 15) - -1305602651) * 1618089047;
                        var3 = (int)(var2 - -1787267117 ^ -56046665460726802L ^ -56046665460726802L);
                        var67 = (Integer.rotateLeft(1980794008 ^ var2, 17) + 1348316579) * 1980794009;
                        var3 = var2 - 49213959 ^ 1459015808 ^ 1459015808;
                        var67 = Integer.rotateRight(-390120605 ^ var2, 16) + 864407608;
                        var3 = var2 - 1881819257 ^ 2032896567 ^ 2032896567;
                        var4++;
                        continue;
                    }

                    if (var4 == 211344858) {
                        int var65 = Integer.rotateRight(1184725614 ^ var2, 11) - -1854967155;
                        var3 = var2 - -1306760336 + 700139551 - 700139551;
                        var65 = Integer.rotateRight(393192911 ^ var2, 5) - -622677172;
                        var3 = var2 - 1881819257 + -1308883326 - -1308883326;
                        continue;
                    }
                } else {
                    if (var4 == -595724163) {
                        int var74 = Integer.rotateRight(-1879945361 ^ var2, 4) - 1924480428;
                        this.id_0071(var1, false);
                        return;
                    }

                    if (var4 == -234220733) {
                        int var70 = (Integer.rotateLeft(-1875295819 ^ var2, 5) - 2068616230) * -1875295819;
                        var70 = (int)(5948111100935727951L ^ var2 ^ 2477123943513262278L);
                        var3 = Integer.reverse(Integer.reverse(var2 - 576482796));
                        var70 = (Integer.rotateLeft(1830074841 ^ var2, 16) + 970989698) * 1830074841;
                        var70 = (int)(-5789914002249946289L ^ var2 ^ -3262713781570440547L);

                        try {
                            var4 -= 5;
                            if ((-4300456321241346461L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - 1881819257));
                        } catch (IllegalArgumentException var7) {
                            var3 = var2 - 1881819257 + 1727853923 - 1727853923;
                        }

                        var4 += 5;
                        continue;
                    }
                }
            } else {
                if (var4 == -2140973959) {
                    int var79 = Integer.rotateRight(1730004746 ^ var2, 15) + -2131183247;
                    var3 = var2 - -475730414 + -1967280766 - -1967280766;
                    var79 = (Integer.rotateRight(-1911335885 ^ var2, 4) + 951374184) * -1911335885;
                    var3 = var2 - 1881819257;
                    var4 -= 4;
                    continue;
                }

                if (var4 == -1533100550) {
                    int var78 = (Integer.rotateLeft(-454659844 ^ var2, 15) - -1136308801) * -454659843;
                    var3 = var2 - 1881819257;
                    var4 -= 4;
                    continue;
                }

                int var75 = Integer.rotateRight(2006276162 ^ var2, 17) + 2138263353;
                if (var4 == -1113143353) {
                    var75 = Integer.rotateRight(-1770757722 ^ var2, 5) - 1014329941;
                    Cls_834.id_0022();

                    try {
                        var4 -= 5;
                        if ((-6202553237593710975L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = var2 - -595724163 + 1543162087 - 1543162087;
                    } catch (ArithmeticException var10) {
                        var3 = (int)(var2 - -595724163 ^ 6086296432199177755L ^ 6086296432199177755L);
                    }
                    continue;
                }
            }

            int var76 = (Integer.rotateRight(-537008077 ^ var2, 14) + 605863272) * -537008077;
            var3 = var2 - 1881819257;
        }
    }

    private void id_0111(boolean var1, boolean var2) {
        int var3 = -1787285125;
        var3 = Integer.rotateLeft(var3 * 1856870289, 26) ^ -1691700688;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -1346179289;
        if ((var4 ^ var3) != -1346179289) {
            int var10000 = (985325148 ^ var3) + -101772727;
        }

        if (this.id_0051 != var1) {
            this.id_0051 = var1;
            if (this.id_0051) {
                this.id_0082();
                if (this.id_0051) {
                    this.id_0114();
                }
            } else {
                this.id_0115();
                id_0067(this);
            }

            if (this.id_0051 == var1) {
                if (!var2 && !"ClickGui".equalsIgnoreCase(this.getName())) {
                    ToggleSoundsModule.id_0116(var1);
                    if (id_0117(CapesModule()) != null) {
                        id_0081(Moondlc.getInstance()).id_0118(var1 ? Cls_754.id_0119 : Cls_754.id_0120, id_0121(this), var1 ? "Enabled" : "Disabled");
                    }
                }
            }
        }
    }

    public void id_0115() {
        int var1 = -1185428174;
        var1 = Integer.rotateLeft(var1 * 1341286283, 7) ^ -683518545;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 409524943;
        if ((var2 ^ var1) != 409524943) {
            int var10000 = (-1589700611 ^ var1) + -215584881;
        }
    }

    public void id_0122(WorldRenderContext var1) {
    }

    public void id_0123(WorldRenderContext var1) {
    }

    public class_1269 id_0124(class_1657 var1, class_1937 var2, class_1268 var3, class_1297 var4, class_3966 var5) {
        int var6 = 523922220;
        var6 = Integer.rotateLeft(var6 * -1574376807, 4) ^ -381081261;
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 24);
        var6 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 11);
        int var7 = var6 ^ 2013978362;
        if ((var7 ^ var6) != 2013978362) {
            int var10000 = (1731245526 ^ var6) + 2141441848;
        }

        return class_1269.field_5811;
    }

    public void Cls_061(WorldRenderContext var1) {
    }

    public void id_0125(id_0126 var1) {
        int var2 = -1506630129;
        var2 = Integer.rotateLeft(var2 * 316064383, 17) ^ -1901469985;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 902258616;
        if ((var3 ^ var2) != 902258616) {
            int var10000 = (-1812596297 ^ var2) - 715999599;
        }
    }

    protected class_638 id_0127() {
        int var2 = id_0055.id_0056(-508291945);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1930588710;
        if ((var3 ^ var2) != -1930588710) {
            int var10000 = Integer.rotateLeft(1834588493 ^ var2, 16) - 1110912910;
            var10000 = (int)(-5770457542701028529L ^ var2 ^ -7813601205028326905L);
        }

        class_310 var1 = this.id_0063();
        return var1 != null ? var1.field_1687 : null;
    }

    public class_1269 id_0128(class_1657 var1, class_1937 var2, class_1268 var3, class_3965 var4) {
        int var5 = -1924844049;
        var5 = Integer.rotateLeft(var5 * 1290730911, 9) ^ 311224633;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 5);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ -1877263874;
        if ((var6 ^ var5) != -1877263874) {
            int var10000 = (492702737 ^ var5) + -2135611722;
        }

        return class_1269.field_5811;
    }

    protected id_0129 id_0130() {
        int var1 = id_0055.id_0056(1410957091);
        int var2 = var1 ^ 1271273272;
        if ((var2 ^ var1) != 1271273272) {
            int var10000 = (Integer.rotateRight(534734875 ^ var1, 6) + -529843584) * 534734875;
        }

        return null;
    }

    protected class_1661 id_0131() {
        try {
            int var2 = 780684286;
            var2 = Integer.rotateLeft(var2 * 602890869, 14) ^ -1035477064;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 9);
            int var3 = var2 ^ 1980122520;
            if ((var3 ^ var2) != 1980122520) {
                int var10000 = (1485704806 ^ var2) - -273052830;
            }

            if ((992 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        class_746 var1 = this.id_0132();
        return var1 != null ? var1.method_31548() : null;
    }

    protected boolean id_0133() {
        try {
            int var1 = -670491724;
            var1 = Integer.rotateLeft(var1 * 1008967493, 16) ^ -2042021553;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 788562805;
            if ((var2 ^ var1) != 788562805) {
                int var10000 = (-150366015 ^ var1) + 430081807;
            }

            if ((923 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0090();
        }
    }

    protected class_310 id_0063() {
        int var1 = 982388760;
        var1 = Integer.rotateLeft(var1 * -1306726381, 18) ^ -207525618;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1393746106;
        if ((var2 ^ var1) != 1393746106) {
            int var10000 = (1771892898 ^ var1) + -476713299;
        }

        return id_0064();
    }

    protected class_746 id_0132() {
        int var2 = id_0055.id_0056(156437405);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 949713341;
        if ((var3 ^ var2) != 949713341) {
            int var10000 = Integer.rotateLeft(835220000 ^ var2, 9) + 195260699;
        }

        class_310 var1 = id_0134(this);
        return var1 != null ? var1.field_1724 : null;
    }

    public void Cls_572(id_0135 var1) {
        int var2 = 2003402369;
        var2 = Integer.rotateLeft(var2 * 1697731155, 14) ^ 701762110;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 11);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 16);
        int var3 = var2 ^ 752794267;
        if ((var3 ^ var2) != 752794267) {
            int var10000 = (1538769946 ^ var2) + 624666976;
        }
    }

    protected class_437 id_0136() {
        int var2 = 897587378;
        var2 = Integer.rotateLeft(var2 * 339855825, 20) ^ -780194562;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 2);
        int var3 = var2 ^ 1753488377;
        if ((var3 ^ var2) != 1753488377) {
            int var10000 = (1560544075 ^ var2) + -77016014;
        }

        if (!Cls_834.id_0021()) {
            id_0099();
        }

        class_310 var1 = id_0137(this);
        return var1 != null ? var1.field_1755 : null;
    }

    private static id_0046 id_0059(String var0, id_0046 var1) {
        int var5 = -1565245632;
        var5 = Integer.rotateLeft(var5 * -342534575, 20) ^ 1342490043;
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 25);
        int var6 = var5 ^ -444611005;
        if ((var6 ^ var5) != -444611005) {
            int var10000 = (1204549891 ^ var5) + 44896696;
        }

        String var2 = id_0060(var0);
        int var3 = var2.indexOf(0);
        if (var3 >= 0) {
            int var4 = var2.length() - 1;
            return var3 < var4 ? id_0046.valueOf(var2.substring(var3 + 1)) : var1;
        } else {
            return var1;
        }
    }

    private static boolean id_0113() {
        int var0 = 1685433326;
        var0 = Integer.rotateLeft(var0 * -117813149, 22) ^ -1026193787;
        int var1 = var0 ^ 46746839;
        if ((var1 ^ var0) != 46746839) {
            int var10000 = (1723655993 ^ var0) - -13155956;
        }

        return Cls_834.id_0021();
    }

    private static void id_0109() {
        int var0 = 1832464679;
        var0 = Integer.rotateLeft(var0 * -1756932221, 8) ^ -387246407;
        int var1 = var0 ^ -137535931;
        if ((var1 ^ var0) != -137535931) {
            int var10000 = (-1695256734 ^ var0) + 82051165;
        }

        Cls_834.id_0022();
    }

    private static boolean id_0110(Cls_005 var0) {
        int var1 = id_0055.id_0056(-849410058);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 1419841288;
        if ((var2 ^ var1) != 1419841288) {
            int var10000 = (Integer.rotateRight(-1711404802 ^ var1, 6) - -1440696835) * -1711404801;
        }

        return var0.id_0078();
    }

    private static String id_0092(Cls_005 var0) {
        int var1 = -2094960520;
        var1 = Integer.rotateLeft(var1 * -1913060725, 17) ^ -1868973373;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -1404455196;
        if ((var2 ^ var1) != -1404455196) {
            int var10000 = (795395740 ^ var1) - 49475606;
        }

        return Cls_722.id_0138(var0);
    }

    private static String id_0058(String var0) {
        int var3 = 778435494;
        var3 = Integer.rotateLeft(var3 * 450255169, 5) ^ -199485479;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        int var4 = var3 ^ -346106675;
        if ((var4 ^ var3) != -346106675) {
            int var10000 = (-985976981 ^ var3) - 1563638315;
        }

        String var1 = id_0060(var0);
        int var2 = var1.indexOf(0);
        return var2 >= 0 ? var1.substring(0, var2) : var1;
    }

    private static boolean id_0106(Cls_005 var0) {
        int var1 = id_0055.id_0056(-2112567412);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 1886776230;
        if ((var2 ^ var1) != 1886776230) {
            int var10000 = Integer.rotateRight(-228512726 ^ var1, 17) + 1579284561;
        }

        return var0.id_0078();
    }

    private static void id_0074() {
        int var0 = id_0055.id_0056(-2042774334);
        int var1 = var0 ^ 629764416;
        if ((var1 ^ var0) != 629764416) {
            int var10000 = Integer.rotateRight(-1548431998 ^ var0, 7) + -683507207;
        }

        Cls_834.id_0022();
    }

    private static void id_0073(Cls_005 var0, boolean var1, boolean var2) {
        int var3 = -228432588;
        var3 = Integer.rotateLeft(var3 * 2020256893, 9) ^ 1075484662;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var2 ? 1 : 0) ^ var3, 27);
        int var4 = var3 ^ -1086721573;
        if ((var4 ^ var3) != -1086721573) {
            int var10000 = (1297847535 ^ var3) + 1362185146;
        }

        var0.id_0111(var1, var2);
    }

    private static boolean id_0108() {
        int var0 = id_0055.id_0056(-989246384);
        int var1 = var0 ^ -175789699;
        if ((var1 ^ var0) != -175789699) {
            int var10000 = Integer.rotateLeft(814540077 ^ var0, 9) - -445816914;
            var10000 = (int)(-991272335215105201L ^ var0 ^ 7732824708654582189L);
        }

        return Cls_834.id_0021();
    }

    private static class_310 id_0134(Cls_005 var0) {
        int var1 = -1732466649;
        var1 = Integer.rotateLeft(var1 * -1160724145, 3) ^ 1218815114;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ 864968420;
        if ((var2 ^ var1) != 864968420) {
            int var10000 = (-1422723389 ^ var1) + -1360120918;
        }

        return var0.id_0063();
    }

    private static boolean id_0079(Cls_005 var0) {
        int var1 = -1119835833;
        var1 = Integer.rotateLeft(var1 * 298833159, 21) ^ -1905391768;
        int var2 = var1 ^ 731570760;
        if ((var2 ^ var1) != 731570760) {
            int var10000 = (-1764078833 ^ var1) - 542687544;
        }

        return var0.id_0102();
    }

    private static class_310 id_0139(Cls_005 var0) {
        int var1 = id_0055.id_0056(-980474790);
        int var2 = var1 ^ -525107488;
        if ((var2 ^ var1) != -525107488) {
            int var10000 = (Integer.rotateRight(624712378 ^ var1, 7) + -2035508287) * 624712379;
        }

        return var0.id_0063();
    }

    protected class_634 id_0140() {
        int var2 = -190864863;
        var2 = Integer.rotateLeft(var2 * 1906584845, 6) ^ 579820955;
        int var3 = var2 ^ -1895824578;
        if ((var3 ^ var2) != -1895824578) {
            int var10000 = (2074059039 ^ var2) + 2062394858;
        }

        class_310 var1 = id_0139(this);
        return var1 != null ? var1.method_1562() : null;
    }

    protected void id_0141(String var1) {
        int var2 = 827599863;
        var2 = Integer.rotateLeft(var2 * -1114567153, 22) ^ 1709094314;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 17);
        int var3 = var2 ^ 1398286770;
        if ((var3 ^ var2) != 1398286770) {
            int var10000 = (1644954181 ^ var2) - -446165113;
        }

        id_0142.id_0143(var1);
    }

    protected class_636 Cls_152() {
        try {
            int var2 = -1521450502;
            var2 = Integer.rotateLeft(var2 * -1218031851, 7) ^ 2060337082;
            var2 = System.identityHashCode(this) ^ var2;
            int var3 = var2 ^ 1597297985;
            if ((var3 ^ var2) != 1597297985) {
                int var10000 = (-94088005 ^ var2) - -165444684;
            }

            if ((310 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        class_310 var1 = id_0144(this);
        return var1 != null ? var1.field_1761 : null;
    }

    public id_0046 id_0145() {
        int var1 = 29223959;
        var1 = Integer.rotateLeft(var1 * -1173056743, 7) ^ 945903611;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 954054492;
        if ((var2 ^ var1) != 954054492) {
            int var10000 = (962616139 ^ var1) + -850318707;
        }

        return this.id_0047;
    }

    private static Cls_311 id_0117(Moondlc var0) {
        int var1 = -1162020721;
        var1 = Integer.rotateLeft(var1 * -1248206039, 10) ^ -1057135456;
        int var2 = var1 ^ -1925779139;
        if ((var2 ^ var1) != -1925779139) {
            int var10000 = (931793330 ^ var1) + -1545296126;
        }

        return var0.getNotificationManager();
    }

    private static String id_0121(Cls_005 var0) {
        int var1 = 1809459674;
        var1 = Integer.rotateLeft(var1 * -1408143633, 21) ^ -76858050;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -1476682873;
        if ((var2 ^ var1) != -1476682873) {
            int var10000 = (-870206883 ^ var1) + -1209361085;
        }

        return var0.getName();
    }

    private static String id_0146(String var0, int var1, int var2, int var3) {
        int var4 = id_0055.id_0056(582039042);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1245205557;
        if ((var5 ^ var4) != -1245205557) {
            int var10000 = Integer.rotateLeft(-1753834039 ^ var4, 5) + 1538964114;
            var10000 = (int)(6180121712392465231L ^ var4 ^ -7306946246949140903L);
        }

        return id_0147(var0, var1, var2, var3);
    }

    private static class_310 id_0137(Cls_005 var0) {
        int var1 = 87215280;
        var1 = Integer.rotateLeft(var1 * 1354035319, 5) ^ 1125186409;
        int var2 = var1 ^ 246380126;
        if ((var2 ^ var1) != 246380126) {
            int var10000 = (194886382 ^ var1) - 636265937;
        }

        return var0.id_0063();
    }

    private static void id_0107(Cls_005 var0, boolean var1, boolean var2) {
        int var3 = -989818826;
        var3 = Integer.rotateLeft(var3 * 504319343, 17) ^ 1621277672;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateRight((var1 ? 1 : 0) ^ var3, 18);
        int var4 = var3 ^ 1287228205;
        if ((var4 ^ var3) != 1287228205) {
            int var10000 = (-1984357605 ^ var3) + 699413790;
        }

        var0.id_0111(var1, var2);
    }

    protected boolean id_0148(class_1657 var1) {
        int var2 = id_0055.id_0056(-415384803);
        int var3 = var2 ^ -111515644;
        if ((var3 ^ var2) != -111515644) {
            int var10000 = (Integer.rotateLeft(510120729 ^ var2, 6) + -1292882110) * 510120729;
            var10000 = (int)(-2533981621085476017L ^ var2 ^ 520309905420719227L);
        }

        return var1 != null && Cls_277.id_0149().id_0150(id_0151(var1).getString());
    }

    private static String[] vpi9yc8n(String var0) {
        return var0.split("\u0005\u001d", -1);
    }

    private static class_310 id_0144(Cls_005 var0) {
        int var1 = 1384298344;
        var1 = Integer.rotateLeft(var1 * 1108106409, 8) ^ 1531989957;
        int var2 = var1 ^ -571155902;
        if ((var2 ^ var1) != -571155902) {
            int var10000 = (-1888064214 ^ var1) + 322015270;
        }

        return var0.id_0063();
    }

    private static class_2561 id_0151(class_1657 var0) {
        int var1 = -1247767877;
        var1 = Integer.rotateLeft(var1 * 420602583, 9) ^ 83351106;
        int var2 = var1 ^ 237903081;
        if ((var2 ^ var1) != 237903081) {
            int var10000 = (-1148285358 ^ var1) - -1794398985;
        }

        return var0.method_5477();
    }

    private static boolean id_0098(Cls_005 var0, class_1657 var1) {
        int var2 = 1028070609;
        var2 = Integer.rotateLeft(var2 * -1378893289, 13) ^ 1602835197;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 806895149;
        if ((var3 ^ var2) != 806895149) {
            int var10000 = (224338684 ^ var2) + -924827694;
        }

        return var0.id_0148(var1);
    }

    @Override
    public abstract void id_0114();

    private static String id_0147(String var0, int var1, int var2, int var3) {
        int var6 = id_0055.id_0056(-1974153090);
        var6 = Integer.rotateRight(var1 ^ var6, 19);
        var6 = Integer.rotateRight(var2 ^ var6, 27);
        int var7 = var6 ^ 1614628843;
        if ((var7 ^ var6) != 1614628843) {
            int var10000 = (Integer.rotateLeft(-362178667 ^ var6, 16) - 1730607686) * -362178667;
            var10000 = (int)(2944010175802305359L ^ var6 ^ -8205414372609491865L);
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 265479501) + id_0052 ^ Integer.reverse(var2 + var5 * 870862653), 18) - Cls_381);
        }

        return new String(var4);
    }
}
