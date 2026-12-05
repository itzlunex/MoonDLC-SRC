package us.m0vy.moondlc.m0vyguard;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_481;
import net.minecraft.class_490;
import net.minecraft.class_5250;
import net.minecraft.class_636;

@ModuleInfo(name = "Inventory Sorter", category = ModuleCategory.id_2774, desc = "Restores your inventory layout from a saved layout")
public class InventorySorterModule extends ModuleBase {
    private static Gson id_10183;
    private final Path id_9549 = Path.of(Cls_096.id_0913, "inventory_sorter_layout.json");
    private final Cls_095 id_4314 = new Cls_095(this, "Save Layout Key");
    private final Cls_095 id_4193 = new Cls_095(this, "Load L".concat("ayout Key"));
    private final Cls_742 id_10184 = new Cls_742(this, "Save Layout").id_10185(this::id_2911);
    private final Cls_742 id_2313 = new Cls_742(this, "Load Layout").id_10185(this::id_10186);
    private final Cls_575 id_10187 = new Cls_575(this, "Speed Mode");
    private final Cls_743 id_0969 = new Cls_743(this.id_10187, "Instant").id_1416();
    private final Cls_743 id_10188 = new Cls_743(this.id_10187, "Delayed");
    private final Cls_366 id_10189 = new Cls_366(this, "Instant Actions", this::id_9623)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-619951604) ^ 1923231963))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-1703156727 - 1477174281));
    private final Cls_366 id_10190 = new Cls_366(this, "Actions ".concat("Per Tick"), this::id_10191)
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1422136943) ^ -927474475))
        .id_0156(1.0F)
        .id_0157(1.0F);
    private final Cls_366 id_8227 = new Cls_366(this, "Delay Ticks", this::id_10192).id_0154(0.0F).id_0155(Float.intBitsToFloat(897600427 + 203404373)).id_0156(1.0F).id_0157(2.0F);
    private final Cls_575 id_7955 = new Cls_575(this, "Extra Items");
    private final Cls_743 id_10193 = new Cls_743(this.id_7955, "Keep").id_1416();
    private final Cls_743 id_6704 = new Cls_743(this.id_7955, "Move To ".concat("Empty"));
    private final Cls_743 id_10142 = new Cls_743(this.id_7955, "Drop");
    private final Cls_214 id_10194 = new Cls_214(this, "Restore Empty Slots").id_0305(true);
    private final Cls_214 id_10195 = new Cls_214(this, "Incl".concat("ude Armor")).id_0305(true);
    private final Cls_214 id_10196 = new Cls_214(this, "Include Offhand").id_0305(true);
    private final Cls_214 id_6551 = new Cls_214(this, "Exact Item Data").id_0305(false);
    private final Cls_214 id_10197 = new Cls_214(this, "Allow Invento".concat("ry Screen")).id_0305(true);
    private final Cls_214 id_9547 = new Cls_214(this, "Stop On Container").id_0305(true);
    private final Map<Object, Cls_532> id_3313 = new LinkedHashMap<>();
    private boolean id_6721;
    private boolean id_9699;
    private boolean id_0055;
    private int id_1261;
    private int id_9219;
    private final Cls_255<Cls_024> id_0067 = this::id_10198;
    private static final int id_6939 = -1475863182;
    private static final int id_10199 = -1262665887;
    private static final int id_8605 = 86239633;
    private static final int id_10200 = -208988495;
    private static final int wbcx27nslr = 1405148468;
    private static final int xz84rtni = -475557972;

    public InventorySorterModule() {
        this.id_0280(false);
    }



    @Override
    public void nc() {
        int var1 = -972861791;
        var1 = Integer.rotateLeft(var1 * -1719361789, 18) ^ 722330609;
        int var2 = var1 ^ -531412250;
        if ((var2 ^ var1) != -531412250) {
            int var10000 = (642778183 ^ var1) - -1998056739;
        }

        this.id_0055 = false;
        this.id_1261 = 0;
        this.id_9219 = 0;
    }

    private static String id_9991(String var0, int var1, int var2, int var3) {
        int var4 = Cls_555.id_0294(1248218267);
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 22);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -298640180;
        if ((var5 ^ var4) != -298640180) {
            int var10000 = (Integer.rotateRight(-1537912745 ^ var4, 7) - -357410364) * -1537912745;
        }

        return id_7423(var0, var1, var2, var3);
    }

    private class_1799 Cls_482(int var1) {
        class_1799 var2 = null;
        int var5 = 0;
        int var3 = 22000844;
        var3 = Integer.rotateLeft(var3 * -1933581655, 24) ^ 1335952383;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 20);
        var3 = Integer.rotateRight(var1 ^ var3, 13);
        int var4 = Integer.reverse(Integer.reverse(-1245531929 * 357687437 + -1669239767 ^ var3));

        while (true) {
            var5 = ((var4 ^ var3) - -1669239767) * 737862213;
            if (var5 > -684023730) {
                if (var5 > 695192654) {
                    if (var5 > 1178636676) {
                        if (var5 == 1418081241) {
                            int var57 = Integer.rotateLeft(574087297 ^ var3, 7) + 690081498;
                            var57 = (int)(-2268320267282093233L ^ var3 ^ 6919924975914216667L);
                            if (mc.field_1724 != null) {
                                var4 = (-757459808 * 357687437 + -1669239767 ^ var3) + 866089675 - 866089675;
                                var57 = Integer.rotateRight(1039163911 ^ var3, 10) - -2072412652;
                                var4 = (611645924 * 357687437 + -1669239767 ^ var3) + -1000127567 - -1000127567;
                            } else {
                                try {
                                    if ((-5042762958593731323L ^ var3 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var4 = 1113878686 * 357687437 + -1669239767 ^ var3;
                                } catch (ArithmeticException var16) {
                                    var4 = (1113878686 * 357687437 + -1669239767 ^ var3) + 229757225 - 229757225;
                                }
                            }
                            continue;
                        }

                        if (var5 == 1855533359) {
                            int var56 = Integer.rotateRight(-165737809 ^ var3, 17) - -769660308;

                            try {
                                var5 += 3;
                                var4 = (int)(-1245531929 * 357687437 + -1669239767 ^ var3 ^ -3228405198626947024L ^ -3228405198626947024L);
                            } catch (IllegalStateException var10) {
                                var4 = (int)(-1245531929 * 357687437 + -1669239767 ^ var3 ^ -1419699008527990485L ^ -1419699008527990485L);
                            }

                            var5--;
                            continue;
                        }

                        int var10000 = Integer.rotateRight(-666573437 ^ var3, 14) + 884304408;
                        if (var5 == 1905348312) {
                            var10000 = (Integer.rotateRight(-2045725889 ^ var3, 3) - 1080251356) * -2045725889;

                            try {
                                var5--;
                                if ((4788021355746940147L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (int)(-1245531929 * 357687437 + -1669239767 ^ var3 ^ -8885653162559287398L ^ -8885653162559287398L);
                            } catch (UnsupportedOperationException var6) {
                                var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ 1795847220 ^ 1795847220;
                            }

                            var5 += 3;
                            continue;
                        }
                    } else {
                        if (var5 == 1085194618) {
                            int var62 = Integer.rotateLeft(529000744 ^ var3, 6) + -707601645;

                            try {
                                var5--;
                                var4 = Integer.reverse(Integer.reverse(-1245531929 * 357687437 + -1669239767 ^ var3));
                            } catch (NoSuchElementException var11) {
                                var4 = -1245531929 * 357687437 + -1669239767 ^ var3;
                            }
                            continue;
                        }

                        if (var5 == 1113878686) {
                            int var61 = Integer.rotateRight(1345903399 ^ var3, 13) - -1153423116;
                            var2 = class_1799.field_8037;

                            try {
                                var5--;
                                var4 = (int)(-684023730 * 357687437 + -1669239767 ^ var3 ^ -6539426063601832294L ^ -6539426063601832294L);
                            } catch (IllegalArgumentException var18) {
                                var4 = Integer.reverse(Integer.reverse(-684023730 * 357687437 + -1669239767 ^ var3));
                            }

                            var5--;
                            continue;
                        }

                        if (var5 == 1178636676) {
                            int var60 = (Integer.rotateRight(-370708642 ^ var3, 16) - 1466178461) * -370708641;
                            var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ -1815436381 ^ -1815436381;
                            var5 += 5;
                            continue;
                        }
                    }
                } else if (var5 > -66844395) {
                    if (var5 == 611645924) {
                        int var69 = (Integer.rotateRight(-1583977026 ^ var3, 7) - -1785403075) * -1583977025;
                        if (mc.field_1724.field_7498 != null) {
                            var4 = -349719908 * 357687437 + -1669239767 ^ var3 ^ 917196644 ^ 917196644;
                            var69 = (Integer.rotateLeft(-768934220 ^ var3, 13) - 2006087431) * -768934219;
                            var5 -= 2;
                        } else {
                            var4 = Integer.reverse(Integer.reverse(1113878686 * 357687437 + -1669239767 ^ var3));
                        }
                        continue;
                    }

                    if (var5 == 678170441) {
                        int var66 = Integer.rotateLeft(-238830936 ^ var3, 17) + 1259420051;
                        var66 = (int)(8551582054379260933L ^ var3 ^ 6364493855415156875L);
                        var4 = (int)(-715648250 * 357687437 + -1669239767 ^ var3 ^ -3525548778040313093L ^ -3525548778040313093L);
                        var66 = (int)(3341661296624983545L ^ var3 ^ 1373015910777221486L);
                        var4 = (-1245531929 * 357687437 + -1669239767 ^ var3) + 553563875 - 553563875;
                        continue;
                    }

                    int var63 = Integer.rotateRight(176027214 ^ var3, 4) - 1235120813;
                    if (var5 == 695192654) {
                        var63 = (Integer.rotateRight(2055279795 ^ var3, 18) + -637591320) * 2055279795;
                        var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ -1602307234 ^ -1602307234;
                        var63 = Integer.rotateLeft(1695899596 ^ var3, 15) - 1106524399;
                        var5--;
                        continue;
                    }
                } else {
                    if (var5 == -349719908) {
                        int var73 = (Integer.rotateRight(-2029264513 ^ var3, 3) - 1590554012) * -2029264513;
                        if (var1 >= 0) {
                            try {
                                if ((8313422465105670875L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = -1425296109 * 357687437 + -1669239767 ^ var3;
                            } catch (NoSuchElementException var15) {
                                var4 = -1425296109 * 357687437 + -1669239767 ^ var3;
                            }

                            var5 -= 5;
                        } else {
                            try {
                                var5--;
                                if ((8221123503266448481L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = -66844395 * 357687437 + -1669239767 ^ var3 ^ -384981649 ^ -384981649;
                            } catch (IllegalStateException var14) {
                                var4 = -66844395 * 357687437 + -1669239767 ^ var3 ^ -1573523888 ^ -1573523888;
                            }

                            var5 += 3;
                        }
                        continue;
                    }

                    if (var5 == -112037074) {
                        int var72 = Integer.rotateRight(-648946653 ^ var3, 14) + 1430734712;

                        try {
                            if ((2598585123042949849L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = -1245531929 * 357687437 + -1669239767 ^ var3;
                        } catch (UnsupportedOperationException var8) {
                            var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ 1394614144 ^ 1394614144;
                        }

                        var5 += 4;
                        continue;
                    }

                    if (var5 == -66844395) {
                        int var71 = Integer.rotateRight(-777232565 ^ var3, 13) + 1748838736;
                        var2 = class_1799.field_8037;
                        var4 = -684023730 * 357687437 + -1669239767 ^ var3 ^ -377274989 ^ -377274989;
                        continue;
                    }
                }
            } else if (var5 > -1425296109) {
                if (var5 > -1063352625) {
                    if (var5 == -1002541121) {
                        int var77 = (Integer.rotateRight(-792335686 ^ var3, 13) + 1280641985) * -792335685;
                        var2 = id_3215(mc.field_1724.field_7498, var1).method_7677();
                        var4 = (int)(1301914988 * 357687437 + -1669239767 ^ var3 ^ -3377448194012191923L ^ -3377448194012191923L);
                        var77 = Integer.rotateLeft(221046636 ^ var3, 4) - -1664244401;
                        var4 = (-684023730 * 357687437 + -1669239767 ^ var3) + -496374146 - -496374146;
                        var5 += 2;
                        continue;
                    }

                    if (var5 == -831305954) {
                        int var75 = Integer.rotateRight(-123777585 ^ var3, 18) - 531106636;
                        var75 = (int)(3035045102552260451L ^ var3 ^ -5219195438180992532L);
                        var4 = -1245531929 * 357687437 + -1669239767 ^ var3;
                        var5 += 3;
                        continue;
                    }

                    int var74 = (Integer.rotateRight(1069255006 ^ var3, 10) - -1139588707) * 1069255007;
                    if (var5 == -684023730) {
                        return var2;
                    }
                } else {
                    if (var5 == -1360959056) {
                        int var84 = Integer.rotateLeft(-965313147 ^ var3, 11) - 213307990;
                        var84 = (int)(343632259482708815L ^ var3 ^ 6485327611873043544L);
                        id_10201();
                        throw null;
                    }

                    if (var5 == -1245531929) {
                        int var82 = Integer.rotateRight(1401097423 ^ var3, 13) - 557591628;
                        if (Cls_834.id_0021()) {
                            var4 = (-1063352625 * 357687437 + -1669239767 ^ var3) + -1298123761 - -1298123761;
                            var82 = (Integer.rotateRight(-145268938 ^ var3, 17) - -135125307) * -145268937;
                            var5 -= 3;
                        } else {
                            try {
                                var5 -= 5;
                                if ((-8951124071605895171L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = -1360959056 * 357687437 + -1669239767 ^ var3;
                            } catch (ArithmeticException var20) {
                                var4 = (int)(-1360959056 * 357687437 + -1669239767 ^ var3 ^ 2308084246984917377L ^ 2308084246984917377L);
                            }
                        }
                        continue;
                    }

                    if (var5 == -1063352625) {
                        int var79 = Integer.rotateLeft(1920952928 ^ var3, 17) + -506756901;
                        if (mc.field_1724 != null) {
                            var79 = (int)(-1848678067584326784L ^ var3 ^ -6386113502634417823L);
                            var4 = (-866403597 * 357687437 + -1669239767 ^ var3) + -383231191 - -383231191;
                            var79 = (int)(4242556002876395230L ^ var3 ^ -3379657951162935280L);
                            var4 = (int)(611645924 * 357687437 + -1669239767 ^ var3 ^ -3538717934518231972L ^ -3538717934518231972L);
                        } else {
                            try {
                                var5++;
                                if ((-2347574796923153799L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = 1113878686 * 357687437 + -1669239767 ^ var3 ^ -766064635 ^ -766064635;
                            } catch (IllegalStateException var17) {
                                var4 = 1113878686 * 357687437 + -1669239767 ^ var3 ^ -912060902 ^ -912060902;
                            }
                        }
                        continue;
                    }
                }
            } else if (var5 > -1551530363) {
                if (var5 == -1473984199) {
                    int var91 = (Integer.rotateLeft(-1074822731 ^ var3, 10) - 1113478182) * -1074822731;
                    var91 = (int)(9033428689405406031L ^ var3 ^ -6746248093341493397L);
                    var4 = -505701212 * 357687437 + -1669239767 ^ var3;
                    var91 = Integer.rotateRight(-1739233146 ^ var3, 6) - 1991591797;

                    try {
                        if ((2088070618759441741L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ 710373643 ^ 710373643;
                    } catch (IllegalStateException var9) {
                        var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ 1955019638 ^ 1955019638;
                    }

                    var5 += 3;
                    continue;
                }

                if (var5 == -1441791693) {
                    int var90 = Integer.rotateRight(-1067790878 ^ var3, 11) + 1331465625;

                    try {
                        var5 -= 3;
                        if ((-1749655189170195357L ^ var3 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var4 = Integer.reverse(Integer.reverse(-1245531929 * 357687437 + -1669239767 ^ var3));
                    } catch (NoSuchElementException var7) {
                        var4 = (int)(-1245531929 * 357687437 + -1669239767 ^ var3 ^ -3974271883264109819L ^ -3974271883264109819L);
                    }
                    continue;
                }

                if (var5 == -1425296109) {
                    int var86 = Integer.rotateLeft(1218752929 ^ var3, 12) + -800120390;
                    var86 = (int)(-8496568891444237489L ^ var3 ^ -4447160483568895491L);
                    if (var1 >= mc.field_1724.field_7498.field_7761.size()) {
                        try {
                            var5--;
                            if ((3143295226585104701L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = -66844395 * 357687437 + -1669239767 ^ var3;
                        } catch (UnsupportedOperationException var19) {
                            var4 = (int)(-66844395 * 357687437 + -1669239767 ^ var3 ^ 7640160472134159692L ^ 7640160472134159692L);
                        }

                        var5 += 2;
                    } else {
                        var86 = (int)(-704386808537489628L ^ var3 ^ -384153977007226462L);
                        var4 = (int)(-1978718824 * 357687437 + -1669239767 ^ var3 ^ 3270575543197332579L ^ 3270575543197332579L);
                        var86 = (int)(-2192487517986316510L ^ var3 ^ -8277832346218893580L);
                        var4 = (-1002541121 * 357687437 + -1669239767 ^ var3) + -820931627 - -820931627;
                        var5 += 3;
                    }
                    continue;
                }
            } else {
                if (var5 == -1972817794) {
                    int var102 = (Integer.rotateRight(810076851 ^ var3, 9) + -584176920) * 810076851;
                    var4 = (-367540800 * 357687437 + -1669239767 ^ var3) + 140706137 - 140706137;
                    var102 = Integer.rotateLeft(305638088 ^ var3, 5) + 958090611;

                    try {
                        var5 += 3;
                        if ((-8491456687282093079L ^ var3 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var4 = (int)(-1245531929 * 357687437 + -1669239767 ^ var3 ^ 3867852655826903317L ^ 3867852655826903317L);
                    } catch (IllegalStateException var13) {
                        var4 = -1245531929 * 357687437 + -1669239767 ^ var3;
                    }
                    continue;
                }

                if (var5 == -1697199630) {
                    int var100 = Integer.rotateLeft(1844217024 ^ var3, 16) + 1409397371;
                    var4 = (int)(-1429678392 * 357687437 + -1669239767 ^ var3 ^ -3353233107581626093L ^ -3353233107581626093L);
                    var100 = Integer.rotateLeft(-1953472800 ^ var3, 4) + -354870181;

                    try {
                        var4 = (-1245531929 * 357687437 + -1669239767 ^ var3) + -322880360 - -322880360;
                    } catch (UnsupportedOperationException var12) {
                        var4 = -1245531929 * 357687437 + -1669239767 ^ var3 ^ -846020193 ^ -846020193;
                    }

                    var5 -= 5;
                    continue;
                }

                int var94 = (Integer.rotateLeft(-1907260003 ^ var3, 4) - 1077726526) * -1907260003;
                var94 = (int)(5540319933458869071L ^ var3 ^ -6183298139920190441L);
                if (var5 == -1551530363) {
                    var94 = (Integer.rotateRight(251441823 ^ var3, 4) - -721993604) * 251441823;
                    var4 = Integer.reverse(Integer.reverse(-1245531929 * 357687437 + -1669239767 ^ var3));
                    var94 = Integer.rotateRight(-993561494 ^ var3, 11) + -662390767;
                    var5 += 3;
                    continue;
                }
            }

            int var96 = (Integer.rotateLeft(492925853 ^ var3, 6) - -1825923266) * 492925853;
            var96 = (int)(-2318265703232902321L ^ var3 ^ 5057686529996493430L);
            var4 = Integer.reverse(Integer.reverse(-1245531929 * 357687437 + -1669239767 ^ var3));
        }
    }

    private boolean id_10202(boolean var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = 1601117529;
        var3 = Integer.rotateLeft(var3 * -1932658625, 27) ^ -2091620225;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 22);
        int var4 = var3 - 2131381642 ^ -1341959432 ^ -1341959432;

        while (true) {
            var5 = var3 - var4;
            if (var5 == 1438711444) {
                int var10000 = (Integer.rotateLeft(-1180309840 ^ var3, 10) + 2138345099) * -1180309839;

                try {
                    var5 -= 2;
                    if ((-5246833229359031203L ^ var3 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var4 = var3 - 2131381642;
                } catch (NoSuchElementException var11) {
                    var4 = var3 - 2131381642 ^ 935740896 ^ 935740896;
                }
            } else if (var5 != 1083977375) {
                int var100 = (Integer.rotateLeft(-752771335 ^ var3, 13) + -1787830430) * -752771335;
                var100 = (int)(1266409539261229903L ^ var3 ^ -7135809461109027081L);
                if (var5 != 1746338095) {
                    if (var5 != -377192557) {
                        if (var5 != -2056294642) {
                            switch (var5) {
                                case -2064107230:
                                    var100 = (Integer.rotateRight(1504553111 ^ var3, 14) - -530249340) * 1504553111;
                                    var4 = var3 - -1257853128 ^ -1866791253 ^ -1866791253;
                                    var100 = (Integer.rotateRight(240539187 ^ var3, 4) + -1059975320) * 240539187;
                                    var4 = Integer.reverse(Integer.reverse(var3 - 2131381642));
                                    var5 += 2;
                                    break;
                                case -2021377351:
                                    var100 = Integer.rotateRight(1308987394 ^ var3, 12) + 1997148025;
                                    var2 = false;

                                    try {
                                        var5 += 5;
                                        if ((-8029265560127120707L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = Integer.reverse(Integer.reverse(var3 - 326290677));
                                    } catch (IllegalStateException var14) {
                                        var4 = var3 - 326290677 + 1443401590 - 1443401590;
                                    }

                                    var5 -= 5;
                                    break;
                                case -1945176149:
                                    var100 = Integer.rotateLeft(807200748 ^ var3, 9) - -673336113;
                                    var4 = (int)(var3 - -80672702 ^ -5034874945313946465L ^ -5034874945313946465L);
                                    var100 = Integer.rotateLeft(159133001 ^ var3, 4) + 711400210;
                                    var100 = (int)(-3760924103900075185L ^ var3 ^ -317359625270183348L);

                                    try {
                                        if ((-6596881130846098025L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = var3 - 2131381642 + 216922313 - 216922313;
                                    } catch (ArithmeticException var9) {
                                        var4 = (int)(var3 - 2131381642 ^ 161936426176326895L ^ 161936426176326895L);
                                    }

                                    var5 -= 4;
                                    break;
                                case -1838056346:
                                    var100 = Integer.rotateLeft(315759524 ^ var3, 5) - 1271855127;
                                    if (!this.id_10197.id_0179()) {
                                        try {
                                            var5 += 4;
                                            if ((3702733364873863297L ^ var3 | 1L) == 0L) {
                                                throw new ArithmeticException();
                                            }

                                            var4 = (int)(var3 - -2056294642 ^ 1433395762232953973L ^ 1433395762232953973L);
                                        } catch (ArithmeticException var21) {
                                            var4 = Integer.reverse(Integer.reverse(var3 - -2056294642));
                                        }

                                        var5 -= 5;
                                    } else {
                                        var4 = (int)(var3 - 1506450133 ^ -5684373159441992482L ^ -5684373159441992482L);
                                        var100 = (Integer.rotateRight(-1031628581 ^ var3, 11) + -1842470464) * -1031628581;
                                        var4 = var3 - -1816097880 ^ -1028397535 ^ -1028397535;
                                        var5 += 3;
                                    }
                                    break;
                                case -1816097880:
                                    var100 = (Integer.rotateRight(94693214 ^ var3, 3) - -1286233187) * 94693215;
                                    if (mc.field_1755 instanceof class_490) {
                                        var4 = var3 - -1021520946 + 54419984 - 54419984;
                                        var100 = (Integer.rotateLeft(1732979069 ^ var3, 15) - -2038979234) * 1732979069;
                                        var100 = (int)(-6487005078634566833L ^ var3 ^ -869050579623025118L);
                                        var4 = Integer.reverse(Integer.reverse(var3 - -377192557));
                                        var5 -= 4;
                                    } else {
                                        var4 = var3 - -2056294642;
                                    }
                                    break;
                                case -1674873660:
                                    var100 = (Integer.rotateLeft(-1699210052 ^ var3, 6) - -1062659585) * -1699210051;
                                    var4 = var3 - -209253364 ^ 770280342 ^ 770280342;
                                    var100 = (Integer.rotateLeft(510953149 ^ var3, 6) - -1267077090) * 510953149;
                                    var100 = (int)(-2538296809087505585L ^ var3 ^ -6021168553334926243L);

                                    try {
                                        var5 -= 3;
                                        if ((3480138323849406007L ^ var3 | 1L) == 0L) {
                                            throw new NoSuchElementException();
                                        }

                                        var4 = Integer.reverse(Integer.reverse(var3 - 2131381642));
                                    } catch (NoSuchElementException var10) {
                                        var4 = var3 - 2131381642 ^ -1467899291 ^ -1467899291;
                                    }

                                    var5 -= 4;
                                    break;
                                case -1487108848:
                                    var100 = (Integer.rotateRight(1781449087 ^ var3, 16) - -536408676) * 1781449087;
                                    var4 = var3 - 2131381642 ^ 355151404 ^ 355151404;
                                    var100 = Integer.rotateRight(-783485170 ^ var3, 13) - 1555007981;
                                    var5 -= 5;
                                    break;
                                case -1381522532:
                                    var100 = Integer.rotateRight(-526740117 ^ var3, 15) + 924170032;
                                    var100 = (int)(-1418580088784998744L ^ var3 ^ -7158056277280131727L);
                                    var4 = Integer.reverse(Integer.reverse(var3 - 2131381642));
                                    var5 -= 2;
                                    break;
                                case -1166027496:
                                    var100 = Integer.rotateRight(-1354993662 ^ var3, 8) + 1018113913;
                                    if (mc.field_1724.field_7512 == mc.field_1724.field_7498) {
                                        var4 = var3 - 294523784;
                                        var5 += 4;
                                    } else {
                                        var4 = var3 - 497981659 + -946198221 - -946198221;
                                        var100 = (Integer.rotateLeft(-1344332656 ^ var3, 8) + 1348605099) * -1344332655;
                                        var4 = Integer.reverse(Integer.reverse(var3 - 66893299));
                                        var5 -= 3;
                                    }
                                    break;
                                case -1158808439:
                                    var100 = Integer.rotateRight(1303469127 ^ var3, 12) - 1826081748;
                                    if (!var1) {
                                        try {
                                            var5 += 5;
                                            if ((8671359104677078493L ^ var3 | 1L) == 0L) {
                                                throw new IllegalStateException();
                                            }

                                            var4 = (int)(var3 - 1880815106 ^ 7056963480335087823L ^ 7056963480335087823L);
                                        } catch (IllegalStateException var17) {
                                            var4 = var3 - 1880815106 ^ 17305228 ^ 17305228;
                                        }
                                    } else {
                                        var4 = (int)(var3 - -1385946972 ^ 8101504403907463467L ^ 8101504403907463467L);
                                        var100 = (Integer.rotateRight(1160386747 ^ var3, 11) + 1685495264) * 1160386747;
                                        var4 = var3 - -511784838 + 1697735815 - 1697735815;
                                        var5 -= 4;
                                    }
                                    break;
                                case -1030183217:
                                    var100 = Integer.rotateRight(1065038467 ^ var3, 10) + -1270301416;
                                    id_0847.id_4240(class_2561.method_43470("Player/world i".concat("s not ready.")));

                                    try {
                                        var5 -= 2;
                                        if ((3800046984758866791L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = (int)(var3 - -277788821 ^ 6822614154536351838L ^ 6822614154536351838L);
                                    } catch (ArithmeticException var18) {
                                        var4 = var3 - -277788821;
                                    }
                                    break;
                                case -766208486:
                                    var100 = (Integer.rotateLeft(393543825 ^ var3, 5) + -611798838) * 393543825;
                                    var100 = (int)(-3042270968839607473L ^ var3 ^ -6906125880113232290L);
                                    var4 = (int)(var3 - -1912486220 ^ -4180748397760343332L ^ -4180748397760343332L);
                                    var100 = (Integer.rotateRight(63874170 ^ var3, 3) + 2053343745) * 63874171;
                                    var4 = var3 - 2131381642 + -183225135 - -183225135;
                                    var5--;
                                    break;
                                case -646641992:
                                    var100 = Integer.rotateRight(-417852882 ^ var3, 15) - 4707021;
                                    id_0847.id_4240(
                                        id_7811(
                                            "Open only normal"
                                                .concat(" inventory or")
                                                .concat(
                                                    id_7423(
                                                        "á…¼çš’\ude6aâž´è¼›á“˜ç±²ì–“âµœëŠ¬á¨¾æ€ì¬£åƒ§ë¡Æšæ¥¢ìº",
                                                        309849518 ^ 1522150949,
                                                        id_10203(2041647724) ^ -803091660,
                                                        -1265051440 - 1756765472
                                                    )
                                                )
                                        )
                                    );
                                    var100 = (int)(7490637060721104340L ^ var3 ^ -3458553530790485447L);
                                    var4 = var3 - 1360167617 + -1757540867 - -1757540867;
                                    var100 = (int)(-6482051226503407451L ^ var3 ^ -4831882524371394105L);
                                    var4 = var3 - -2021377351;
                                    break;
                                case -569259353:
                                    var100 = (Integer.rotateRight(-655635598 ^ var3, 14) + 1223377417) * -655635597;
                                    var4 = var3 - -623523229 ^ -229578480 ^ -229578480;
                                    var100 = Integer.rotateRight(-366354422 ^ var3, 16) + 1601159281;

                                    try {
                                        if ((3792585592936045263L ^ var3 | 1L) == 0L) {
                                            throw new IllegalArgumentException();
                                        }

                                        var4 = var3 - 2131381642;
                                    } catch (IllegalArgumentException var6) {
                                        var4 = Integer.reverse(Integer.reverse(var3 - 2131381642));
                                    }

                                    var5++;
                                    break;
                                case -559319537:
                                    var100 = (Integer.rotateLeft(-1510469795 ^ var3, 7) - 493321086) * -1510469795;
                                    var100 = (int)(7442938768540363599L ^ var3 ^ -4634059868104727740L);
                                    var4 = var3 - 1952523546 + 1367845576 - 1367845576;
                                    var100 = Integer.rotateLeft(-25860443 ^ var3, 18) - -728429258;
                                    var100 = (int)(4379689718469946191L ^ var3 ^ 7800378703065240670L);
                                    var100 = (int)(7484328704059123470L ^ var3 ^ -6347194910000848278L);
                                    var4 = Integer.reverse(Integer.reverse(var3 - 2131381642));
                                    var5++;
                                    break;
                                case -511784838:
                                    var100 = (Integer.rotateRight(2073255955 ^ var3, 18) + -80330360) * 2073255955;
                                    id_10204(class_2561.method_43470("Inventory Sorter do".concat("es not support crea").concat("tive inventory.")));
                                    var4 = (int)(var3 - -2146958230 ^ 7881554602904314101L ^ 7881554602904314101L);
                                    var100 = (Integer.rotateLeft(-1035950467 ^ var3, 11) - -1976448930) * -1035950467;
                                    var100 = (int)(68126016003173199L ^ var3 ^ -1301396143850542027L);
                                    var4 = var3 - 1880815106 + 164504972 - 164504972;
                                    var5 += 5;
                                    break;
                                case -351784605:
                                    var100 = (Integer.rotateLeft(979570256 ^ var3, 10) + 375151339) * 979570257;
                                    if (mc.field_1755 != null) {
                                        try {
                                            var5 -= 3;
                                            if ((-774931957027145831L ^ var3 | 1L) == 0L) {
                                                throw new IllegalArgumentException();
                                            }

                                            var4 = Integer.reverse(Integer.reverse(var3 - -1838056346));
                                        } catch (IllegalArgumentException var20) {
                                            var4 = var3 - -1838056346;
                                        }

                                        var5 -= 4;
                                    } else {
                                        try {
                                            var5 += 5;
                                            if ((2180450041287438819L ^ var3 | 1L) == 0L) {
                                                throw new NoSuchElementException();
                                            }

                                            var4 = var3 - -1166027496 ^ 1414356235 ^ 1414356235;
                                        } catch (NoSuchElementException var19) {
                                            var4 = (int)(var3 - -1166027496 ^ 3525522484835147826L ^ 3525522484835147826L);
                                        }
                                    }
                                    break;
                                case -346200686:
                                    var100 = (Integer.rotateRight(-1314012482 ^ var3, 9) - -2006436803) * -1314012481;
                                    id_0847.id_4240(
                                        class_2561.method_43470(
                                            "Close chests and"
                                                .concat(" containers be")
                                                .concat(
                                                    id_10205(
                                                        "\ue67aè‡žâ¤´íƒ¾ç ˆ\ue38eè­½ã‹•\uda00ä— \ued30é’”ã°®",
                                                        168705147 + -1816399160,
                                                        1000957107 + 2002940121,
                                                        id_8711(2106705598) ^ 914436622
                                                    )
                                                )
                                        )
                                    );

                                    try {
                                        if ((87514917398969749L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = var3 - 916134799 + -88127473 - -88127473;
                                    } catch (IllegalStateException var23) {
                                        var4 = var3 - 916134799 ^ -2035477574 ^ -2035477574;
                                    }
                                    break;
                                case -277788821:
                                    var100 = Integer.rotateRight(430791406 ^ var3, 6) - 542876173;
                                    var2 = false;

                                    try {
                                        var5 += 3;
                                        if ((-3593305848710733171L ^ var3 | 1L) == 0L) {
                                            throw new UnsupportedOperationException();
                                        }

                                        var4 = var3 - 326290677 + -153471091 - -153471091;
                                    } catch (UnsupportedOperationException var12) {
                                        var4 = var3 - 326290677 ^ 905288617 ^ 905288617;
                                    }

                                    var5 -= 4;
                                    break;
                                case -75188786:
                                    var100 = Integer.rotateLeft(-1363105564 ^ var3, 8) - 766644951;
                                    var4 = var3 - -289959195;
                                    var100 = Integer.rotateLeft(1991654669 ^ var3, 17) - 1684997070;
                                    var100 = (int)(-5475089411939701937L ^ var3 ^ -2661483231316490792L);
                                    var4 = var3 - 639499312 ^ 1906712122 ^ 1906712122;
                                    var100 = (Integer.rotateRight(181578623 ^ var3, 4) - 1407214492) * 181578623;
                                    var4 = var3 - 2131381642 + 1827890609 - 1827890609;
                                    var5++;
                                    break;
                                case 66893299:
                                    var100 = Integer.rotateRight(-70826678 ^ var3, 18) + -2122382543;
                                    if (var1) {
                                        var4 = var3 - -346200686 + -1456979596 - -1456979596;
                                        var5 += 3;
                                    } else {
                                        var4 = var3 - -1330914502 ^ -847909912 ^ -847909912;
                                        var100 = Integer.rotateRight(529535503 ^ var3, 6) - -691024116;
                                        var4 = Integer.reverse(Integer.reverse(var3 - 916134799));
                                        var5 += 5;
                                    }
                                    break;
                                case 294523784:
                                    var100 = Integer.rotateLeft(2062251556 ^ var3, 18) - -421466729;
                                    var2 = true;
                                    var4 = (int)(var3 - 2021008809 ^ 2683197071351558870L ^ 2683197071351558870L);
                                    var100 = (Integer.rotateRight(1661119867 ^ var3, 15) + 28352800) * 1661119867;
                                    var4 = Integer.reverse(Integer.reverse(var3 - 326290677));
                                    break;
                                case 326290677:
                                    return var2;
                                case 559282323:
                                    var100 = Integer.rotateRight(-1401234130 ^ var3, 8) - -415340595;
                                    var4 = var3 - -2027578871 ^ -1612189431 ^ -1612189431;
                                    var100 = Integer.rotateRight(-881922069 ^ var3, 12) + -1496535888;

                                    try {
                                        var5 -= 4;
                                        if ((-858212162031072391L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = var3 - 2131381642 ^ 2009000576 ^ 2009000576;
                                    } catch (IllegalStateException var8) {
                                        var4 = (int)(var3 - 2131381642 ^ 5768824934547688087L ^ 5768824934547688087L);
                                    }

                                    var5 += 2;
                                    break;
                                case 664915769:
                                    var100 = (Integer.rotateLeft(1736934841 ^ var3, 15) + -1916350302) * 1736934841;
                                    var100 = (int)(-6542275037081834673L ^ var3 ^ -6163031941597042757L);
                                    if (mc.field_1755 instanceof class_481) {
                                        try {
                                            var5 += 3;
                                            var4 = var3 - -1158808439 ^ -1848196917 ^ -1848196917;
                                        } catch (UnsupportedOperationException var24) {
                                            var4 = Integer.reverse(Integer.reverse(var3 - -1158808439));
                                        }

                                        var5 += 4;
                                    } else {
                                        var100 = (int)(-909656540518862206L ^ var3 ^ 9012997209840569105L);
                                        var4 = var3 - -351784605;
                                        var5 += 3;
                                    }
                                    break;
                                case 665154596:
                                    var100 = (Integer.rotateRight(-1585716942 ^ var3, 7) + -1839340471) * -1585716941;
                                    var4 = var3 - 1253555584;
                                    var100 = (Integer.rotateRight(-751567745 ^ var3, 13) - -1750519140) * -751567745;
                                    var4 = var3 - 2131381642;
                                    var5 -= 3;
                                    break;
                                case 683470575:
                                    var100 = Integer.rotateLeft(898287781 ^ var3, 9) - -2144605386;
                                    var100 = (int)(-632642943956227249L ^ var3 ^ 3476923060789461921L);
                                    var4 = (int)(var3 - 1710943633 ^ -5203314972646392849L ^ -5203314972646392849L);
                                    var100 = Integer.rotateRight(-755170002 ^ var3, 13) - -1862189107;
                                    var100 = (int)(1622275058334097194L ^ var3 ^ 600328153020465367L);
                                    var4 = Integer.reverse(Integer.reverse(var3 - 1371496184));
                                    var100 = (int)(-5106009297009689870L ^ var3 ^ 7080067055126503318L);
                                    var4 = var3 - 2131381642 + 568957734 - 568957734;
                                    var5 += 3;
                                    break;
                                case 916134799:
                                    var100 = (Integer.rotateLeft(-1804778191 ^ var3, 5) + -40304598) * -1804778191;
                                    var100 = (int)(6259980444508678991L ^ var3 ^ 3127894089668296814L);
                                    var2 = false;
                                    var4 = (int)(var3 - -2028538825 ^ -7935670084579058455L ^ -7935670084579058455L);
                                    var100 = Integer.rotateLeft(-495211383 ^ var3, 15) + 1901560786;
                                    var100 = (int)(2362422452318169935L ^ var3 ^ -569561204402820029L);
                                    var4 = var3 - 326290677;
                                    var5++;
                                    break;
                                case 1256100616:
                                    var100 = (Integer.rotateLeft(806366580 ^ var3, 9) - -699195321) * 806366581;
                                    var4 = var3 - 811216249;
                                    var100 = (Integer.rotateLeft(-1654636164 ^ var3, 6) - 319130943) * -1654636163;
                                    var4 = (int)(var3 - 2131381642 ^ 4342242225792657909L ^ 4342242225792657909L);
                                    var5++;
                                    break;
                                case 1352590214:
                                    var100 = Integer.rotateRight(-61721749 ^ var3, 18) + -1840129744;
                                    if (mc.field_1687 != null) {
                                        var4 = (int)(var3 - 2041985714 ^ -8133267763960125480L ^ -8133267763960125480L);
                                        var5 += 5;
                                    } else {
                                        var100 = (int)(5253131505212411495L ^ var3 ^ 4898739373419871260L);
                                        var4 = var3 - -715232158 ^ 73643856 ^ 73643856;
                                        var100 = (int)(4836888908712192176L ^ var3 ^ -3108883345316566127L);
                                        var4 = var3 - 1554954299 ^ 466124311 ^ 466124311;
                                        var5 -= 2;
                                    }
                                    break;
                                case 1554954299:
                                    var100 = Integer.rotateRight(-74973913 ^ var3, 18) - 2044020468;
                                    if (!var1) {
                                        try {
                                            var5 += 2;
                                            var4 = var3 - -277788821 ^ -1515790324 ^ -1515790324;
                                        } catch (UnsupportedOperationException var16) {
                                            var4 = (int)(var3 - -277788821 ^ 8748719304262224844L ^ 8748719304262224844L);
                                        }

                                        var5++;
                                    } else {
                                        try {
                                            var5 -= 4;
                                            var4 = (int)(var3 - -1030183217 ^ 3992729281090583266L ^ 3992729281090583266L);
                                        } catch (UnsupportedOperationException var15) {
                                            var4 = var3 - -1030183217 + 818226431 - 818226431;
                                        }

                                        var5 -= 5;
                                    }
                                    break;
                                case 1880815106:
                                    var100 = (Integer.rotateLeft(-1501019236 ^ var3, 7) - 786288415) * -1501019235;
                                    var2 = false;

                                    try {
                                        if ((-8575497046742845047L ^ var3 | 1L) == 0L) {
                                            throw new IllegalArgumentException();
                                        }

                                        var4 = var3 - 326290677 ^ -553247321 ^ -553247321;
                                    } catch (IllegalArgumentException var13) {
                                        var4 = var3 - 326290677 ^ 687697582 ^ 687697582;
                                    }
                                    break;
                                case 1895940869:
                                    var100 = (Integer.rotateLeft(-1569949187 ^ var3, 7) - -1350540066) * -1569949187;
                                    var100 = (int)(6980253692772805455L ^ var3 ^ 5976420853980163180L);
                                    var4 = var3 - 2131381642 + -1982244878 - -1982244878;
                                    var100 = (Integer.rotateRight(-155409509 ^ var3, 17) + -449483008) * -155409509;
                                    var5 += 2;
                                    break;
                                case 2041985714:
                                    var100 = (Integer.rotateRight(509450738 ^ var3, 6) + -1313651831) * 509450739;
                                    if (mc.field_1761 == null) {
                                        try {
                                            var5 -= 4;
                                            if ((6224946763906614611L ^ var3 | 1L) == 0L) {
                                                throw new IllegalStateException();
                                            }

                                            var4 = var3 - 1554954299 ^ 17241808 ^ 17241808;
                                        } catch (IllegalStateException var22) {
                                            var4 = (int)(var3 - 1554954299 ^ 7768941930273365381L ^ 7768941930273365381L);
                                        }

                                        var5--;
                                    } else {
                                        var4 = var3 - 664915769;
                                        var5 -= 5;
                                    }
                                    break;
                                case 2131381642:
                                    var100 = Integer.rotateRight(-361696534 ^ var3, 16) + 1745553809;
                                    if (mc.field_1724 == null) {
                                        var4 = (int)(var3 - 1671529081 ^ -7740689588667533238L ^ -7740689588667533238L);
                                        var100 = Integer.rotateLeft(-384067132 ^ var3, 16) - 1052065271;
                                        var4 = var3 - 1554954299;
                                    } else {
                                        var4 = var3 - 1285520390 ^ 1786303568 ^ 1786303568;
                                        var100 = (Integer.rotateRight(1900415154 ^ var3, 17) + -1143427895) * 1900415155;
                                        var4 = var3 - 1352590214;
                                        var5 -= 4;
                                    }
                                    break;
                                default:
                                    var100 = Integer.rotateRight(-874307954 ^ var3, 12) - -1260498323;
                                    var4 = Integer.reverse(Integer.reverse(var3 - 2131381642));
                            }
                        } else {
                            var100 = (Integer.rotateLeft(1762538585 ^ var3, 16) + -1122634238) * 1762538585;
                            var100 = (int)(-6071808442646598833L ^ var3 ^ -3911232127911789912L);
                            if (var1) {
                                var4 = var3 - -732683395 ^ 1175297804 ^ 1175297804;
                                var100 = Integer.rotateLeft(-1814466428 ^ var3, 5) - -340639945;
                                var4 = var3 - -646641992 ^ 1185626422 ^ 1185626422;
                            } else {
                                var4 = var3 - -2021377351;
                                var100 = Integer.rotateLeft(252388004 ^ var3, 4) - -692661993;
                            }
                        }
                    } else {
                        var100 = (Integer.rotateLeft(-1015686699 ^ var3, 11) - -1348272122) * -1015686699;
                        var100 = (int)(128202953387731791L ^ var3 ^ 1342216837415939679L);
                        if (mc.field_1724.field_7512 == mc.field_1724.field_7498) {
                            var4 = Integer.reverse(Integer.reverse(var3 - 294523784));
                            var100 = Integer.rotateLeft(278586765 ^ var3, 5) - 119499598;
                            var100 = (int)(-3303307106721666225L ^ var3 ^ 7642752716107155841L);
                        } else {
                            var4 = (int)(var3 - 208668657 ^ -810830181546373782L ^ -810830181546373782L);
                            var100 = (Integer.rotateRight(-529761606 ^ var3, 15) + 830503873) * -529761605;
                            var4 = var3 - 66893299;
                            var5 += 4;
                        }
                    }
                } else {
                    var100 = (Integer.rotateLeft(-383597516 ^ var3, 16) - 1066623367) * -383597515;
                    var4 = Integer.reverse(Integer.reverse(var3 - 1547526827));
                    var100 = Integer.rotateRight(1574920547 ^ var3, 14) + 1651141176;
                    var100 = (int)(5088437003270469142L ^ var3 ^ 8758832173404594410L);
                    var4 = var3 - 1410495733;
                    var100 = (int)(-37241049482036984L ^ var3 ^ -6945613109965466842L);
                    var4 = var3 - 2131381642 ^ 1552562205 ^ 1552562205;
                }
            } else {
                int var196 = Integer.rotateRight(-653104925 ^ var3, 14) + 1301828280;
                var4 = Integer.reverse(Integer.reverse(var3 - -39518809));
                var196 = (Integer.rotateRight(-1953579754 ^ var3, 4) - -358185755) * -1953579753;

                try {
                    var5 -= 4;
                    if ((-226154575319960515L ^ var3 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var4 = var3 - 2131381642;
                } catch (NoSuchElementException var7) {
                    var4 = (int)(var3 - 2131381642 ^ -7509209783536166142L ^ -7509209783536166142L);
                }
            }
        }
    }

    private List<Integer> id_10206() {
        try {
            int var3 = 360517089;
            var3 = Integer.rotateLeft(var3 * -743539017, 7) ^ 1089026621;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -531210799;
            if ((var4 ^ var3) != -531210799) {
                int var10000 = (-181710800 ^ var3) - 1974419095;
            }

            if ((271 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        ArrayList var1 = new ArrayList();
        if (this.id_10195.id_0179()) {
            var1.add(5);
            var1.add(-859368993 + 859368999);
            var1.add(id_10207(-411326016 + 411326023));
            var1.add(Integer.reverse(1849178443) ^ -761521026);
        }

        for (int var2 = Integer.rotateLeft(-1574610852 ^ -1574840228, 17); var2 <= -97423158 + 97423193; var2++) {
            var1.add(var2);
        }

        for (int var6 = -1276835513 ^ -1276835485; var6 <= Integer.rotateLeft(1198135191 ^ -144042089, 6); var6++) {
            var1.add(var6);
        }

        if (this.id_10196.id_0179()) {
            var1.add(-606561506 + 606561551);
        }

        return var1;
    }

    private void id_0280(boolean var1) {
        int var6 = 1092011962;
        var6 = Integer.rotateLeft(var6 * 1394369285, 14) ^ -1755368552;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Integer.rotateLeft((var1 ? 1 : 0) ^ var6, 20);
        int var7 = var6 ^ 979100683;
        if ((var7 ^ var6) != 979100683) {
            int var10000 = (2068652977 ^ var6) - -1785326082;
        }

        if (Files.exists(this.id_9549)) {
            try {
                JsonObject var2 = (JsonObject)id_10183.fromJson(Files.readString(this.id_9549), JsonObject.class);
                if (var2 == null || !var2.has("slots")) {
                    return;
                }

                this.id_3313.clear();
                JsonArray var3 = var2.getAsJsonArray("slots");

                for (int var4 = 0; var4 < var3.size(); var4++) {
                    Cls_532 var5 = Cls_532.id_8636(var3.get(var4).getAsJsonObject());
                    if (var5 != null) {
                        this.id_3313.put(var5.id_8620, var5);
                    }
                }

                if (var1) {
                    id_0847.id_0848(class_2561.method_43470("Inventory layout loaded from file."));
                }
            } catch (Exception var8) {
                if (var1) {
                    id_0847.id_0850(class_2561.method_43470("Failed to load inv".concat("entory layout file.")));
                }

                var8.printStackTrace();
            }
        }
    }

    private void id_10208() {
        int var5 = -1129915385;
        var5 = Integer.rotateLeft(var5 * 654708327, 27) ^ -1702590838;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ -1022826390;
        if ((var6 ^ var5) != -1022826390) {
            int var10000 = (2142123117 ^ var5) + -681207722;
        }

        JsonObject var1 = new JsonObject();
        id_10209(var1, id_7423("å’ãŒ®é¯Žæˆ’ìª»å…¨ã¦†", id_10210(1559820985) ^ 917285243, -49104866 - -2090963717, Integer.rotateLeft(-418890232 ^ -1711753202, 15)), 1);
        var1.addProperty("savedAt", id_6134());
        JsonArray var2 = new JsonArray();

        for (Cls_532 var4 : this.id_3313.values()) {
            var2.add(var4.id_8629());
        }

        var1.add("slots", var2);

        try {
            Files.createDirectories(this.id_9549.getParent());
            Files.writeString(this.id_9549, id_10183.toJson(var1));
        } catch (IOException var7) {
            id_0847.id_0850(class_2561.method_43470("Failed to save inventory layout file."));
            var7.printStackTrace();
        }
    }

    private static class_1735 id_3215(class_1723 var0, int var1) {
        int var2 = Cls_555.id_0294(698017638);
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        int var3 = var2 ^ 544216753;
        if ((var3 ^ var2) != 544216753) {
            int var10000 = (Integer.rotateRight(166392279 ^ var2, 4) - 936437828) * 166392279;
        }

        return var0.method_7611(var1);
    }

    private static class_5250 id_10211(String var0) {
        int var1 = Cls_555.id_0294(-1662805934);
        int var2 = var1 ^ -382272843;
        if ((var2 ^ var1) != -382272843) {
            int var10000 = Integer.rotateRight(1976918759 ^ var1, 17) - 1228183860;
        }

        return class_2561.method_43470(var0);
    }

    private static boolean id_10212(InventorySorterModule var0, int var1) {
        int var2 = Cls_555.id_0294(2039892024);
        int var3 = var2 ^ 2025666359;
        if ((var3 ^ var2) != 2025666359) {
            int var10000 = Integer.rotateRight(19627791 ^ var2, 3) - 681705996;
        }

        return var0.id_10213(var1);
    }

    private static boolean id_10214(InventorySorterModule var0, class_1799 var1) {
        int var2 = 1380855276;
        var2 = Integer.rotateLeft(var2 * 2017955717, 28) ^ -223035475;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 22);
        int var3 = var2 ^ -2097177126;
        if ((var3 ^ var2) != -2097177126) {
            int var10000 = (-793661386 ^ var2) + -839615309;
        }

        return var0.id_10215(var1);
    }

    private static boolean id_2335(Cls_532 var0, class_1799 var1, boolean var2) {
        int var3 = 614089983;
        var3 = Integer.rotateLeft(var3 * -1893852047, 14) ^ -1787093367;
        int var4 = var3 ^ 2092235176;
        if ((var4 ^ var3) != 2092235176) {
            int var10000 = (1479458135 ^ var3) - 410862885;
        }

        return var0.id_8624(var1, var2);
    }

    private static String id_0057(String var0, int var1, int var2, int var3) {
        int var4 = 1771422042;
        var4 = Integer.rotateLeft(var4 * 2015187273, 5) ^ 993356448;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 14);
        int var5 = var4 ^ 1532621494;
        if ((var5 ^ var4) != 1532621494) {
            int var10000 = (852243436 ^ var4) - 1026019800;
        }

        return id_7423(var0, var1, var2, var3);
    }

    private static int id_10210(int var0) {
        int var1 = 1280255077;
        var1 = Integer.rotateLeft(var1 * 1395949721, 9) ^ -1130122760;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -422442455;
        if ((var2 ^ var1) != -422442455) {
            int var10000 = (-1432539572 ^ var1) + -214918486;
        }

        return Integer.reverse(var0);
    }

    private static int id_10203(int var0) {
        int var1 = 181650735;
        var1 = Integer.rotateLeft(var1 * -2126817501, 12) ^ 962036939;
        var1 = Integer.rotateRight(var0 ^ var1, 10);
        int var2 = var1 ^ 702491941;
        if ((var2 ^ var1) != 702491941) {
            int var10000 = (588048394 ^ var1) - -1708042351;
        }

        return Integer.reverse(var0);
    }

    private static void id_3147(InventorySorterModule var0) {
        int var1 = 1862701783;
        var1 = Integer.rotateLeft(var1 * 2061453923, 5) ^ -1569786083;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 856648665;
        if ((var2 ^ var1) != 856648665) {
            int var10000 = (1544157454 ^ var1) - -1872853184;
        }

        var0.id_10208();
    }

    private static int id_8711(int var0) {
        int var1 = 1949175836;
        var1 = Integer.rotateLeft(var1 * -1770213043, 14) ^ -133662363;
        int var2 = var1 ^ 93910091;
        if ((var2 ^ var1) != 93910091) {
            int var10000 = (1907811415 ^ var1) - 1286722743;
        }

        return Integer.reverse(var0);
    }

    private static long id_6134() {
        int var0 = -666483578;
        var0 = Integer.rotateLeft(var0 * 1133215699, 26) ^ 1590067450;
        int var1 = var0 ^ 1031683563;
        if ((var1 ^ var0) != 1031683563) {
            int var10000 = (-449283731 ^ var0) + 1566222100;
        }

        return System.currentTimeMillis();
    }

    private static void id_10209(JsonObject var0, String var1, Number var2) {
        int var3 = 117703836;
        var3 = Integer.rotateLeft(var3 * -123080089, 28) ^ -2137497854;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 9);
        int var4 = var3 ^ -353142548;
        if ((var4 ^ var3) != -353142548) {
            int var10000 = (-302547856 ^ var3) + -484949421;
        }

        var0.addProperty(var1, var2);
    }

    private static String[] id_10216(String var0) {
        int var5 = -1815758851;
        var5 = Integer.rotateLeft(var5 * 126396745, 15) ^ 1331979495;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 12);
        int var6 = var5 ^ 298440382;
        if ((var6 ^ var5) != 298440382) {
            int var10000 = (-2113117885 ^ var5) + 1056160649;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] rzffzsxa1(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_10217(int var0, int var1) {
        int var2 = Cls_555.id_0294(-2142413988);
        var2 = var0 ^ var2;
        int var3 = var2 ^ -829165784;
        if ((var3 ^ var2) != -829165784) {
            int var10000 = (Integer.rotateLeft(1323218036 ^ var2, 12) - -1856669369) * 1323218037;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static Integer id_10218(int var0) {
        int var1 = -1200242323;
        var1 = Integer.rotateLeft(var1 * -758567511, 6) ^ -996722334;
        var1 = Integer.rotateRight(var0 ^ var1, 24);
        int var2 = var1 ^ 2081086844;
        if ((var2 ^ var1) != 2081086844) {
            int var10000 = (-998302703 ^ var1) - 1924831668;
        }

        return var0;
    }

    private static String id_10205(String var0, int var1, int var2, int var3) {
        int var4 = -306970154;
        var4 = Integer.rotateLeft(var4 * -2012495167, 23) ^ 1124960808;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -1813830138;
        if ((var5 ^ var4) != -1813830138) {
            int var10000 = (2119641040 ^ var4) - 56083948;
        }

        return id_7423(var0, var1, var2, var3);
    }

    private static class_1799 id_4585(InventorySorterModule var0, int var1) {
        int var2 = Cls_555.id_0294(168531526);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 660362559;
        if ((var3 ^ var2) != 660362559) {
            int var10000 = (Integer.rotateLeft(760726393 ^ var2, 8) + -2114041118) * 760726393;
            var10000 = (int)(-1160401189484565681L ^ var2 ^ 2880196110162883099L);
        }

        return var0.Cls_482(var1);
    }

    private static List<Integer> id_2519(InventorySorterModule var0) {
        int var1 = 1586470364;
        var1 = Integer.rotateLeft(var1 * 1085352313, 22) ^ 1701173857;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1329110598;
        if ((var2 ^ var1) != 1329110598) {
            int var10000 = (297206682 ^ var1) - 501317537;
        }

        return var0.id_10206();
    }

    private static List id_5983(InventorySorterModule var0) {
        int var1 = -767145304;
        var1 = Integer.rotateLeft(var1 * 640742401, 4) ^ 1776290981;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ -1528008208;
        if ((var2 ^ var1) != -1528008208) {
            int var10000 = (1990867800 ^ var1) - 229356461;
        }

        return var0.id_10206();
    }

    private static void id_10219(class_2561 var0) {
        int var1 = -497494247;
        var1 = Integer.rotateLeft(var1 * -887600127, 3) ^ -2064268060;
        int var2 = var1 ^ 1720748896;
        if ((var2 ^ var1) != 1720748896) {
            int var10000 = (-2067243911 ^ var1) + 667598814;
        }

        id_0847.id_0848(var0);
    }

    private static boolean id_10220(Cls_532 var0) {
        int var1 = Cls_555.id_0294(-398009733);
        int var2 = var1 ^ -1204280678;
        if ((var2 ^ var1) != -1204280678) {
            int var10000 = Integer.rotateLeft(1350498529 ^ var1, 13) + -1010974086;
            var10000 = (int)(-7868818945362039985L ^ var1 ^ 5821046666835822665L);
        }

        return var0.id_8628();
    }

    private static void id_10204(class_2561 var0) {
        int var1 = -1409277751;
        var1 = Integer.rotateLeft(var1 * -1213485183, 10) ^ 1384511237;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2025498881;
        if ((var2 ^ var1) != 2025498881) {
            int var10000 = (-725972536 ^ var1) + 2085827141;
        }

        id_0847.id_4240(var0);
    }

    private static Integer id_10207(int var0) {
        int var1 = 754129604;
        var1 = Integer.rotateLeft(var1 * 1414616647, 5) ^ -1003717852;
        int var2 = var1 ^ 28815856;
        if ((var2 ^ var1) != 28815856) {
            int var10000 = (759474996 ^ var1) - -1360635678;
        }

        return var0;
    }

    private static void id_10221(class_2561 var0) {
        int var1 = 1320460907;
        var1 = Integer.rotateLeft(var1 * 210981503, 9) ^ 338988037;
        int var2 = var1 ^ -1783267008;
        if ((var2 ^ var1) != -1783267008) {
            int var10000 = (-620682453 ^ var1) - 606323803;
        }

        id_0847.id_4240(var0);
    }

    private static boolean id_6741(Cls_532 var0, class_1799 var1, boolean var2) {
        int var3 = Cls_555.id_0294(886809010);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 28);
        var3 = Integer.rotateLeft((var2 ? 1 : 0) ^ var3, 19);
        int var4 = var3 ^ 569398362;
        if ((var4 ^ var3) != 569398362) {
            int var10000 = Integer.rotateLeft(355202536 ^ var3, 5) + -1800378797;
        }

        return var0.id_8624(var1, (boolean)var2);
    }

    private static boolean id_10222(Cls_214 var0) {
        int var1 = 801036692;
        var1 = Integer.rotateLeft(var1 * 902447083, 24) ^ 491994685;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 1262481893;
        if ((var2 ^ var1) != 1262481893) {
            int var10000 = (1686186097 ^ var1) + -1419987829;
        }

        return var0.id_0179();
    }

    private static void id_10201() {
        int var0 = -394689605;
        var0 = Integer.rotateLeft(var0 * 2105279729, 28) ^ -154401633;
        int var1 = var0 ^ -1077808194;
        if ((var1 ^ var0) != -1077808194) {
            int var10000 = (1471705093 ^ var0) + -1068999281;
        }

        Cls_834.id_0022();
    }

    private static int id_5406(Integer var0) {
        int var1 = -1678441037;
        var1 = Integer.rotateLeft(var1 * 805997371, 12) ^ -80785408;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1751516123;
        if ((var2 ^ var1) != 1751516123) {
            int var10000 = (-208468376 ^ var1) - 1020904978;
        }

        return var0;
    }

    private static class_5250 id_7811(String var0) {
        int var1 = -100155883;
        var1 = Integer.rotateLeft(var1 * 1158071423, 19) ^ -31252578;
        int var2 = var1 ^ 2013958740;
        if ((var2 ^ var1) != 2013958740) {
            int var10000 = (-2113065919 ^ var1) + -523644174;
        }

        return class_2561.method_43470(var0);
    }

    private static String id_7423(String var0, int var1, int var2, int var3) {
        int var6 = Cls_555.id_0294(-614968202);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 6);
        var6 = Integer.rotateLeft(var1 ^ var6, 15);
        int var7 = var6 ^ 424858785;
        if ((var7 ^ var6) != 424858785) {
            int var10000 = (Integer.rotateRight(-1039499049 ^ var6, 11) - -2086454972) * -1039499049;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 938596287 ^ var2 ^ var5 * 1511010511 ^ id_6939, 7) ^ id_10199);
        }

        return new String(var4);
    }

    private static boolean id_10223(Cls_743 var0) {
        int var1 = Cls_555.id_0294(1358609812);
        int var2 = var1 ^ 543033752;
        if ((var2 ^ var1) != 543033752) {
            int var10000 = Integer.rotateLeft(1889842188 ^ var1, 17) - -1471189841;
        }

        return var0.id_0328();
    }

    private static void Cls_561(class_636 var0, int var1, int var2, int var3, class_1713 var4, class_1657 var5) {
        int var6 = 201900775;
        var6 = Integer.rotateLeft(var6 * 988898227, 11) ^ 917394626;
        var6 = var1 ^ var6;
        var6 = Integer.rotateRight((var4 != null ? System.identityHashCode(var4) : 0) ^ var6, 9);
        int var7 = var6 ^ -440878998;
        if ((var7 ^ var6) != -440878998) {
            int var10000 = (-374310259 ^ var6) + -1564693360;
        }

        var0.method_2906(var1, var2, var3, var4, var5);
    }

    private static String id_5262(String var0, int var1, int var2, int var3) {
        int var4 = Cls_555.id_0294(-687923757);
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 18);
        var4 = Integer.rotateRight(var2 ^ var4, 26);
        int var5 = var4 ^ -993153464;
        if ((var5 ^ var4) != -993153464) {
            int var10000 = (Integer.rotateRight(305312667 ^ var4, 5) + 948002560) * 305312667;
        }

        return id_7423(var0, var1, var2, var3);
    }

    private void id_2911() {
        int var5 = -221895957;
        var5 = Integer.rotateLeft(var5 * 995589133, 27) ^ 1945615548;
        int var6 = var5 ^ -1525240977;
        if ((var6 ^ var5) != -1525240977) {
            int var10000 = (1473284484 ^ var5) - 202957742;
        }

        if (this.id_10202(true)) {
            this.id_3313.clear();
            Iterator var1 = id_5983(this).iterator();

            while (var1.hasNext()) {
                int var2 = id_5406((Integer)var1.next());
                class_1799 var3 = this.Cls_482(var2);
                Cls_532 var4 = Cls_532.id_8632(var2, var3);
                this.id_3313.put(var2, var4);
            }

            id_3147(this);
            id_10219(class_2561.method_43470("Inventory layout saved: " + this.id_3313.size() + " slots."));
        }
    }

    private static CallSite id_10224(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 2129466201;
            var15 = Integer.rotateLeft(var15 * 1482044345, 8) ^ -721166613;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1194753556;
            if ((var16 ^ var15) != -1194753556) {
                int var10000 = (-970681675 ^ var15) - -1674230379;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8605 ^ var1.hashCode() ^ var5 + id_10200 + var8 * 823294661) + id_8605) ^ id_10200);
            }

            String[] var9 = id_10216(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite kucl6wr7h7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wbcx27nslr ^ var1.hashCode() ^ var5 + xz84rtni + var8 * -642479165) + wbcx27nslr) ^ xz84rtni
                );
            }

            String[] var9 = rzffzsxa1(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private boolean id_10191() {
        int var1 = Cls_555.id_0294(1154692919);
        int var2 = var1 ^ 490419908;
        if ((var2 ^ var1) != 490419908) {
            int var10000 = (Integer.rotateRight(1508377075 ^ var1, 14) + -411706456) * 1508377075;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_10188.id_0328();
        }
    }

    private void id_10186() {
        try {
            int var1 = -681264781;
            var1 = Integer.rotateLeft(var1 * -46987111, 25) ^ 152081838;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 27);
            int var2 = var1 ^ -1776977956;
            if ((var2 ^ var1) != -1776977956) {
                int var10000 = (1097977519 ^ var1) + -1206092109;
            }

            if ((615 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_3313.isEmpty()) {
            this.id_0280(true);
        }

        if (this.id_3313.isEmpty()) {
            id_10221(id_10211("SpeedModule saved inventory layout."));
        } else if (this.id_10202(true)) {
            this.id_0055 = true;
            this.id_1261 = 0;
            this.id_9219 = 0;
            id_0847.id_0848(
                class_2561.method_43470(
                    "Inventory resto"
                        .concat(id_5262("åŸ—ã­é£Ÿæ…‘ì§¥åˆ¥ã«™èªæ®¨\uf454å³‰", 203758250 ^ 156252371, Integer.reverse(897158385) ^ -1612476126, id_10217(-587023822 ^ -357649951, 14)))
                )
            );
        }
    }

    private boolean id_9623() {
        int var1 = 805327841;
        var1 = Integer.rotateLeft(var1 * -1225254779, 14) ^ -1116872323;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1408161829;
        if ((var2 ^ var1) != 1408161829) {
            int var10000 = (1676577732 ^ var1) + 2109055481;
        }

        return !this.id_0969.id_0328();
    }

    private void id_10198(Cls_024 var1) {
        int var4 = 2041765843;
        var4 = Integer.rotateLeft(var4 * -1853449087, 5) ^ 1065580983;
        int var5 = var4 ^ -1034617068;
        if ((var5 ^ var4) != -1034617068) {
            int var10000 = (-1142546233 ^ var4) - 295134349;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null) {
            boolean var2 = this.id_4314.id_1934() != -1 && Cls_119.id_0080(this.id_4314.id_1934());
            if (var2 && !this.id_6721) {
                this.id_2911();
            }

            this.id_6721 = var2;
            boolean var3 = this.id_4193.id_1934() != -1 && Cls_119.id_0080(this.id_4193.id_1934());
            if (var3 && !this.id_9699) {
                this.id_10186();
            }

            this.id_9699 = var3;
            if (this.id_0055) {
                this.id_2922();
            }
        }
    }

    private void id_2922() {
        if (!this.id_10202(false)) {
            if (this.id_9547.id_0179()) {
                this.id_0055 = false;
                id_0847.id_4240(class_2561.method_43470("Inventory restore stopped: wrong screen/container."));
            }
        } else if (this.id_0969.id_0328()) {
            int var3 = (int)this.id_10189.id_1840();

            for (int var4 = 0; var4 < var3; var4++) {
                if (!this.id_10182()) {
                    this.id_10225();
                    return;
                }
            }
        } else if (this.id_1261 > 0) {
            this.id_1261--;
        } else {
            int var1 = (int)this.id_10190.id_1840();

            for (int var2 = 0; var2 < var1; var2++) {
                if (!this.id_10182()) {
                    this.id_10225();
                    return;
                }
            }

            this.id_1261 = (int)this.id_8227.id_1840();
        }
    }

    private boolean id_10215(class_1799 var1) {
        int var4 = -1361288036;
        var4 = Integer.rotateLeft(var4 * 2082205185, 17) ^ -1165793947;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1580167534;
        if ((var5 ^ var4) != 1580167534) {
            int var10000 = (-252504590 ^ var4) + -1635492211;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        for (Cls_532 var3 : this.id_3313.values()) {
            if (!var3.id_8628() && id_2335(var3, var1, id_10222(this.id_6551))) {
                return true;
            }
        }

        return false;
    }

    private boolean id_7522(int var1) {
        int var4 = 526554302;
        var4 = Integer.rotateLeft(var4 * 709248427, 28) ^ 1978893991;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 27);
        int var5 = var4 ^ -804708087;
        if ((var5 ^ var4) != -804708087) {
            int var10000 = (-815024713 ^ var4) + -700923750;
        }

        Cls_532 var2 = (Cls_532)this.id_3313.get(var1);
        if (var2 == null) {
            return false;
        }

        class_1799 var3 = this.Cls_482(var1);
        return var2.id_8628() ? var3.method_7960() : var2.id_8624(var3, this.id_6551.id_0179());
    }

    private int Cls_637(Cls_532 var1, int var2) {
        try {
            int var6 = 1762374266;
            var6 = Integer.rotateLeft(var6 * 332346063, 5) ^ 750745859;
            var6 = System.identityHashCode(this) ^ var6;
            var6 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 23);
            int var7 = var6 ^ 927623073;
            if ((var7 ^ var6) != 927623073) {
                int var10000 = (1581372891 ^ var6) - -1198085797;
            }

            if ((394 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        for (int var4 : this.id_10206()) {
            if (var4 != var2) {
                class_1799 var5 = this.Cls_482(var4);
                if (!var5.method_7960() && !this.id_7522(var4) && id_6741(var1, var5, this.id_6551.id_0179())) {
                    return var4;
                }
            }
        }

        return -1;
    }

    private boolean id_10182() {
        int var6 = Cls_555.id_0294(1491913708);
        var6 = Integer.rotateLeft(System.identityHashCode(this) ^ var6, 10);
        int var7 = var6 ^ 813197922;
        if ((var7 ^ var6) != 813197922) {
            int var10000 = Integer.rotateRight(1754571150 ^ var6, 16) - -1369624723;
        }

        if (this.id_9219++ > 791263677 + -791263277) {
            this.id_0055 = false;
            id_0847.id_4240(class_2561.method_43470("Inventory restore stopped: safety limit."));
            int var13 = 0;
            if (Cls_834.id_0661() == 0) {
                var13 = 0 ^ 32722;
            }

            return var13 != 0;
        } else {
            for (int var2 : id_2519(this)) {
                Cls_532 var3 = (Cls_532)this.id_3313.get(var2);
                if (var3 != null) {
                    class_1799 var4 = this.Cls_482(var2);
                    if (id_10220(var3)) {
                        if (this.id_10194.id_0179() && !var4.method_7960() && !this.id_10215(var4) && this.id_10213(var2)) {
                            return true;
                        }
                    } else if (!var3.id_8624(var4, this.id_6551.id_0179())) {
                        int var5 = this.Cls_637(var3, var2);
                        if (var5 != -1) {
                            this.id_5821(var5, var2);
                            return true;
                        }

                        if (!var4.method_7960() && !id_10214(this, var4) && this.id_10213(var2)) {
                            return true;
                        }
                    }
                }
            }

            for (int var9 : this.id_10206()) {
                class_1799 var10 = id_4585(this, var9);
                if (!var10.method_7960() && !this.id_10215(var10) && id_10212(this, var9)) {
                    return true;
                }
            }

            return false;
        }
    }

    private void id_10225() {
        try {
            int var1 = 881869717;
            var1 = Integer.rotateLeft(var1 * 865385811, 14) ^ -617275078;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -380858518;
            if ((var2 ^ var1) != -380858518) {
                int var10000 = (-572732161 ^ var1) + 918897568;
            }

            if ((801 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_0055 = false;
        this.id_1261 = 0;
        this.id_9219 = 0;
        id_0847.id_0848(class_2561.method_43470("Inventory restore finished."));
    }

    private void id_5821(int var1, int var2) {
        int var3 = 0;
        int var6 = 0;
        int var4 = -1156319988;
        var4 = Integer.rotateLeft(var4 * -1812963817, 16) ^ 657788897;
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 2);
        int var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ -1519594637 ^ -1519594637;

        while (true) {
            var6 = Integer.reverse(var5) ^ var4 ^ -16830124;
            if (var6 == 1133761378) {
                int var10000 = Integer.rotateLeft(598664545 ^ var4, 7) + 1451976186;
                var10000 = (int)(-2225821256650527921L ^ var4 ^ 7766601705859870697L);

                try {
                    var6--;
                    var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ -856999439 ^ -856999439;
                } catch (UnsupportedOperationException var9) {
                    var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124);
                }

                var6--;
            } else if (var6 != -764548701) {
                if (var6 != -723851358) {
                    switch (var6) {
                        case -2000945053:
                            int var89 = Integer.rotateRight(-225024605 ^ var4, 17) + 1687416312;
                            if (mc.field_1761 == null) {
                                try {
                                    var6 -= 2;
                                    var5 = (int)(Integer.reverse(var4 ^ 1729978700 ^ -16830124) ^ -3437636166324942383L ^ -3437636166324942383L);
                                } catch (NoSuchElementException var14) {
                                    var5 = Integer.reverse(var4 ^ 1729978700 ^ -16830124) ^ -12138812 ^ -12138812;
                                }

                                var6++;
                            } else {
                                try {
                                    var5 = Integer.reverse(var4 ^ -1380587313 ^ -16830124);
                                } catch (NoSuchElementException var13) {
                                    var5 = (int)(Integer.reverse(var4 ^ -1380587313 ^ -16830124) ^ 6588787197057602655L ^ 6588787197057602655L);
                                }

                                var6 += 2;
                            }
                            break;
                        case -1380587313:
                            int var88 = Integer.rotateRight(784204874 ^ var4, 8) + -1386208207;
                            if (var1 == var2) {
                                try {
                                    var6 += 2;
                                    var5 = Integer.reverse(var4 ^ 247288499 ^ -16830124) + 1013763077 - 1013763077;
                                } catch (IllegalArgumentException var16) {
                                    var5 = (int)(Integer.reverse(var4 ^ 247288499 ^ -16830124) ^ 7244760729534174607L ^ 7244760729534174607L);
                                }
                            } else {
                                try {
                                    var6 += 2;
                                    if ((-2353145419600421491L ^ var4 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var5 = (int)(Integer.reverse(var4 ^ -530670407 ^ -16830124) ^ 7525201334756607770L ^ 7525201334756607770L);
                                } catch (ArithmeticException var15) {
                                    var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -530670407 ^ -16830124)));
                                }
                            }
                            break;
                        case -1265430328:
                            int var84 = (Integer.rotateLeft(-47021412 ^ var4, 18) - -1384419297) * -47021411;
                            var5 = Integer.reverse(var4 ^ -723116859 ^ -16830124) + 1919318323 - 1919318323;
                            var84 = (Integer.rotateLeft(1243785209 ^ var4, 12) + -24119710) * 1243785209;
                            var84 = (int)(-8606368149818512561L ^ var4 ^ -1227086749998990095L);
                            var84 = (int)(-104891010548743033L ^ var4 ^ 5273095638008484039L);
                            var5 = (int)(Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ -5064510751521578469L ^ -5064510751521578469L);
                            var6 += 2;
                            break;
                        case -1004307796:
                            int var81 = Integer.rotateLeft(31560300 ^ var4, 3) - 1051613775;
                            var5 = (int)(Integer.reverse(var4 ^ -6310334 ^ -16830124) ^ 6606635493692264199L ^ 6606635493692264199L);
                            var81 = (Integer.rotateLeft(998460401 ^ var4, 10) + 960745834) * 998460401;
                            var81 = (int)(-490358219402319025L ^ var4 ^ 3956556421104426930L);
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124);
                            var6 -= 5;
                            break;
                        case -862047096:
                            int var77 = Integer.rotateLeft(-1405319007 ^ var4, 8) + -541971782;
                            var77 = (int)(7966347242990005071L ^ var4 ^ -5744197176251551539L);
                            if (mc.field_1724 == null) {
                                var77 = (int)(8022093039795701011L ^ var4 ^ -7256674609250864263L);
                                var5 = (int)(Integer.reverse(var4 ^ -245656249 ^ -16830124) ^ 7914251195718576128L ^ 7914251195718576128L);
                                var6 -= 2;
                            } else {
                                var5 = Integer.reverse(var4 ^ -572898716 ^ -16830124);
                                var77 = Integer.rotateRight(-1339904665 ^ var4, 9) - 1485872820;
                                var5 = Integer.reverse(var4 ^ -2000945053 ^ -16830124);
                                var6 += 5;
                            }
                            break;
                        case -692491056:
                            int var76 = (Integer.rotateLeft(-632488364 ^ var4, 14) - 1940941671) * -632488363;

                            try {
                                var6 += 3;
                                if ((-5045741424263013485L ^ var4 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var5 = (int)(Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ 4064961984897664620L ^ 4064961984897664620L);
                            } catch (ArithmeticException var12) {
                                var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ -1682286710 ^ -1682286710;
                            }
                            break;
                        case -530670407:
                            int var75 = (Integer.rotateRight(254008411 ^ var4, 4) + -642429376) * 254008411;
                            var3 = mc.field_1724.field_7512.field_7763;
                            mc.field_1761.method_2906(var3, var1, 0, class_1713.field_7790, mc.field_1724);
                            mc.field_1761.method_2906(var3, var2, 0, class_1713.field_7790, mc.field_1724);
                            mc.field_1761.method_2906(var3, var1, 0, class_1713.field_7790, mc.field_1724);
                            return;
                        case -487087928:
                            int var73 = Integer.rotateRight(-1455260025 ^ var4, 8) - -2090143340;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -648933997 ^ -16830124)));
                            var73 = (Integer.rotateRight(-816364417 ^ var4, 12) - 535751324) * -816364417;

                            try {
                                var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + -831560822 - -831560822;
                            } catch (IllegalStateException var11) {
                                var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -862047096 ^ -16830124)));
                            }

                            var6 += 4;
                            break;
                        case -412389957:
                            int var72 = Integer.rotateLeft(-987395356 ^ var4, 11) - -471240489;

                            try {
                                var6--;
                                if ((-7675439639528038811L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124);
                            } catch (IllegalArgumentException var8) {
                                var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + -73638557 - -73638557;
                            }
                            break;
                        case -245656249:
                            int var70 = Integer.rotateLeft(-914655187 ^ var4, 12) - 1783704750;
                            var70 = (int)(849445369612135247L ^ var4 ^ 5859327263668550210L);
                            return;
                        case 242131225:
                            int var69 = Integer.rotateRight(-1026121849 ^ var4, 11) - -1671761772;
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ 428715921 ^ 428715921;
                            var6 -= 3;
                            break;
                        case 247288499:
                            int var68 = (Integer.rotateRight(1603206239 ^ var4, 14) - -1766969668) * 1603206239;
                            return;
                        case 515886236:
                            int var66 = (Integer.rotateRight(486932183 ^ var4, 6) - -2011727036) * 486932183;
                            var5 = (int)(Integer.reverse(var4 ^ -1368950134 ^ -16830124) ^ -918077502644678318L ^ -918077502644678318L);
                            var66 = Integer.rotateRight(-753962514 ^ var4, 13) - -1824756979;
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ 1442519589 ^ 1442519589;
                            var6 += 4;
                            break;
                        case 665999904:
                            int var63 = Integer.rotateLeft(-318798908 ^ var4, 16) - -1219587081;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ -628171297 ^ -16830124)));
                            var63 = (Integer.rotateRight(267455255 ^ var4, 4) - -225577212) * 267455255;
                            var63 = (int)(-7679858049852827438L ^ var4 ^ -5843730021343918330L);
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + 751939544 - 751939544;
                            var6 -= 2;
                            break;
                        case 676014727:
                            int var59 = Integer.rotateLeft(1481517325 ^ var4, 14) - -1244358706;
                            var59 = (int)(-7278794256841118897L ^ var4 ^ -932100974406232024L);
                            var5 = Integer.reverse(var4 ^ -1433113149 ^ -16830124) + -1434599420 - -1434599420;
                            var59 = (Integer.rotateLeft(1707652021 ^ var4, 15) - 1470849574) * 1707652021;
                            var59 = (int)(-6378753451595863217L ^ var4 ^ -4152174707976117467L);
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ -1541256777 ^ -1541256777;
                            var6++;
                            break;
                        case 716964277:
                            int var58 = (Integer.rotateRight(-580979173 ^ var4, 14) + -757240704) * -580979173;

                            try {
                                var6 += 4;
                                if ((5036162568870105765L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + -306737361 - -306737361;
                            } catch (NoSuchElementException var7) {
                                var5 = (int)(Integer.reverse(var4 ^ -862047096 ^ -16830124) ^ -231333685985592924L ^ -231333685985592924L);
                            }

                            var6 += 3;
                            break;
                        case 827721744:
                            int var54 = (Integer.rotateRight(253621467 ^ var4, 4) + -654424640) * 253621467;
                            var5 = Integer.reverse(var4 ^ 150760933 ^ -16830124);
                            var54 = (Integer.rotateRight(-333580673 ^ var4, 16) - -1677821796) * -333580673;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 1383640101 ^ -16830124)));
                            var54 = (Integer.rotateLeft(-1664603183 ^ var4, 6) + 10153354) * -1664603183;
                            var54 = (int)(6807901036050967375L ^ var4 ^ -673143995832397532L);
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124);
                            var6 += 2;
                            break;
                        case 1729978700:
                            int var53 = Integer.rotateLeft(-120218772 ^ var4, 18) - 641429839;
                            return;
                        default:
                            int var51 = Integer.rotateLeft(-993787511 ^ var4, 11) + -669397294;
                            var51 = (int)(465752799776664399L ^ var4 ^ -6766514291664641732L);
                            var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + 1031443699 - 1031443699;
                    }
                } else {
                    int var90 = Integer.rotateLeft(424826509 ^ var4, 6) - 357964366;
                    var90 = (int)(-2602807149153948849L ^ var4 ^ 869338876541934096L);

                    try {
                        var6 -= 5;
                        if ((6719566355676127873L ^ var4 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + -1363370116 - -1363370116;
                    } catch (UnsupportedOperationException var10) {
                        var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124);
                    }

                    var6 += 2;
                }
            } else {
                int var92 = Integer.rotateRight(-773249685 ^ var4, 13) + 1872308016;
                var5 = Integer.reverse(var4 ^ -862047096 ^ -16830124) + 1719691894 - 1719691894;
            }
        }
    }

    private boolean id_10213(int var1) {
        try {
            int var3 = 1751035481;
            var3 = Integer.rotateLeft(var3 * -104918877, 4) ^ 1051552878;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ -1258990881;
            if ((var4 ^ var3) != -1258990881) {
                int var10000 = (-592708474 ^ var3) - 1743496885;
            }

            if ((650 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (this.id_10193.id_0328()) {
            return false;
        }

        if (id_10223(this.id_10142)) {
            this.id_10226(var1);
            return true;
        }

        if (this.id_6704.id_0328()) {
            int var2 = this.id_2225(var1);
            if (var2 != -1) {
                this.id_5821(var1, var2);
                return true;
            }
        }

        return false;
    }

    private int id_2225(int var1) {
        int var5 = 750929428;
        var5 = Integer.rotateLeft(var5 * 696695383, 4) ^ -14794633;
        int var6 = var5 ^ 1190737072;
        if ((var6 ^ var5) != 1190737072) {
            int var10000 = (1782280868 ^ var5) - -1746106021;
        }

        for (int var3 : this.id_10206()) {
            if (var3 != var1) {
                Cls_532 var4 = (Cls_532)this.id_3313.get(id_10218(var3));
                if (var4 != null && var4.id_8628() && this.Cls_482(var3).method_7960()) {
                    return var3;
                }
            }
        }

        return -1;
    }

    private void id_10226(int var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = -2106169404;
        var3 = Integer.rotateLeft(var3 * 1319408515, 23) ^ -1590639356;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 7);
        var3 = Integer.rotateLeft(var1 ^ var3, 29);
        int var4 = 2116218427 + var3 + 1989546279 - 1989546279;

        while (true) {
            var5 = var4 - var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == 337957024) {
                        int var69 = Integer.rotateLeft(-1905229983 ^ var3, 4) + 1140657146;
                        var69 = (int)(5531213486099852111L ^ var3 ^ 6901910577404785748L);
                        var2 = mc.field_1724.field_7512.field_7763;
                        Cls_561(mc.field_1761, var2, var1, 1, class_1713.field_7795, mc.field_1724);
                        return;
                    }

                    if (var5 == -1053389840) {
                        int var67 = (Integer.rotateRight(-894320230 ^ var3, 12) + -1880878879) * -894320229;
                        var4 = 694229155 + var3;
                        var67 = (Integer.rotateLeft(-387669416 ^ var3, 16) + 940394467) * -387669415;
                        var4 = 2116218427 + var3;
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == 1884406616) {
                        int var65 = Integer.rotateRight(-299494962 ^ var3, 16) - -621164755;
                        var4 = (int)(152663321 + var3 ^ -4264064620364798218L ^ -4264064620364798218L);
                        var65 = (Integer.rotateRight(-746966341 ^ var3, 13) + -1607875616) * -746966341;

                        try {
                            var5 -= 4;
                            if ((7722299921216810811L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(2116218427 + var3));
                        } catch (NoSuchElementException var8) {
                            var4 = (int)(2116218427 + var3 ^ 5672538433084469350L ^ 5672538433084469350L);
                        }

                        var5 += 4;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == 890919810) {
                        int var62 = Integer.rotateRight(-1032036370 ^ var3, 11) - -1855111923;
                        var62 = (int)(-3814900168795376L ^ var3 ^ 1858968052952355381L);
                        var4 = 2116218427 + var3 + -401153872 - -401153872;
                        var5 += 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == 2116218427) {
                        int var58 = Integer.rotateRight(1217085070 ^ var3, 12) - -851824019;
                        if (mc.field_1724 == null) {
                            var4 = 861703315 + var3 ^ 1417669739 ^ 1417669739;
                            var58 = Integer.rotateRight(2016038891 ^ var3, 18) + -1854059344;
                            var5 += 2;
                        } else {
                            var58 = (int)(5235190965571956050L ^ var3 ^ -5074263532619219809L);
                            var4 = -2062877112 + var3 + -949624077 - -949624077;
                            var58 = (int)(-862370052694977749L ^ var3 ^ -8974569119610288703L);
                            var4 = -566902225 + var3 ^ -1408909598 ^ -1408909598;
                        }
                        continue;
                    }

                    if (var5 == 861703315) {
                        int var57 = (Integer.rotateRight(-2030154761 ^ var3, 3) - 1562956324) * -2030154761;
                        return;
                    }

                    int var55 = (Integer.rotateLeft(1229566393 ^ var3, 12) + -464903006) * 1229566393;
                    var55 = (int)(-8360053630818784433L ^ var3 ^ -4433649684686783961L);
                    break;
                case 5:
                    if (var5 == -426847035) {
                        int var53 = Integer.rotateRight(555695663 ^ var3, 7) - 119940844;
                        var4 = Integer.reverse(Integer.reverse(-147293151 + var3));
                        var53 = Integer.rotateLeft(-889512960 ^ var3, 12) + -1731853509;
                        var4 = (int)(2116218427 + var3 ^ 5530814231840147822L ^ 5530814231840147822L);
                        var5 += 3;
                        continue;
                    }

                    if (var5 == -1004504755) {
                        int var51 = Integer.rotateLeft(-115462843 ^ var3, 18) - 788863638;
                        var51 = (int)(4299956296319560527L ^ var3 ^ -324115024711132536L);

                        try {
                            var5 -= 3;
                            var4 = 2116218427 + var3 ^ -323761718 ^ -323761718;
                        } catch (NoSuchElementException var7) {
                            var4 = 2116218427 + var3 + 1471668123 - 1471668123;
                        }

                        var5 -= 4;
                        continue;
                    }

                    int var43 = Integer.rotateRight(112583915 ^ var3, 3) + -731621456;
                    if (var5 == -2097907243) {
                        var43 = (Integer.rotateLeft(-44920651 ^ var3, 18) - -1319295706) * -44920651;
                        var43 = (int)(4602747573677386575L ^ var3 ^ -9196206290631011823L);
                        var4 = 1609090012 + var3 + 1434744559 - 1434744559;
                        var43 = (Integer.rotateRight(667562482 ^ var3, 7) + -707155063) * 667562483;
                        var43 = (int)(6117941916608873537L ^ var3 ^ 7706858875154400287L);
                        var4 = 2116218427 + var3;
                        continue;
                    }

                    if (var5 == 12959901) {
                        var43 = (Integer.rotateLeft(35599260 ^ var3, 3) - 1176821535) * 35599261;
                        var4 = -408997988 + var3 ^ 1617907096 ^ 1617907096;
                        var43 = (Integer.rotateLeft(763643413 ^ var3, 8) - -2023613498) * 763643413;
                        var43 = (int)(-1209524190737798321L ^ var3 ^ 3251743079420949436L);

                        try {
                            var5 += 2;
                            if ((4268958350763274809L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (int)(2116218427 + var3 ^ 5265181814306861100L ^ 5265181814306861100L);
                        } catch (ArithmeticException var6) {
                            var4 = (int)(2116218427 + var3 ^ -7346946070928470489L ^ -7346946070928470489L);
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == -1954969186) {
                        int var41 = (Integer.rotateLeft(-1079344043 ^ var3, 10) - 973317510) * -1079344043;
                        var41 = (int)(9014001281015278415L ^ var3 ^ -6223830536566515743L);

                        try {
                            if ((6261508963729630553L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = 2116218427 + var3;
                        } catch (IllegalStateException var9) {
                            var4 = Integer.reverse(Integer.reverse(2116218427 + var3));
                        }
                        continue;
                    }

                    if (var5 == 1503866006) {
                        int var38 = (Integer.rotateLeft(-505223180 ^ var3, 15) - 1591195079) * -505223179;
                        var4 = 2116218427 + var3 + -819774375 - -819774375;
                        var38 = Integer.rotateLeft(-1952415255 ^ var3, 4) + -322086286;
                        var38 = (int)(5265323502597368655L ^ var3 ^ -6712471096136220683L);
                        var5 -= 5;
                        continue;
                    }

                    int var37 = (Integer.rotateRight(71898899 ^ var3, 3) + -1992856952) * 71898899;
                    break;
                case 7:
                    if (var5 == -566902225) {
                        int var36 = (Integer.rotateLeft(-340797764 ^ var3, 16) - -1901551617) * -340797763;
                        if (mc.field_1761 != null) {
                            var4 = Integer.reverse(Integer.reverse(337957024 + var3));
                            var5 -= 5;
                        } else {
                            var4 = (int)(861703315 + var3 ^ -3970526627180219574L ^ -3970526627180219574L);
                        }
                        continue;
                    }

                    if (var5 == 1644423927) {
                        int var32 = (Integer.rotateLeft(-946784579 ^ var3, 11) - 787693598) * -946784579;
                        var32 = (int)(370307270566013775L ^ var3 ^ -3715325544121129066L);
                        var4 = Integer.reverse(Integer.reverse(2116218427 + var3));
                        var32 = (Integer.rotateLeft(-618102563 ^ var3, 14) - -1908065794) * -618102563;
                        var32 = (int)(1844838537637456719L ^ var3 ^ -6867845283280478491L);
                        var5++;
                        continue;
                    }

                    if (var5 == 787232279) {
                        int var10000 = Integer.rotateRight(-1530855894 ^ var3, 7) + -138647983;
                        var10000 = (int)(6805299946199464548L ^ var3 ^ 7858142377006797107L);
                        var4 = 2116218427 + var3 + 144623082 - 144623082;
                        continue;
                    }
            }

            int var64 = (Integer.rotateRight(-522719138 ^ var3, 15) - 1048820381) * -522719137;
            var4 = 2116218427 + var3 ^ -1101719992 ^ -1101719992;
        }
    }

    private boolean id_10192() {
        int var1 = 202612379;
        var1 = Integer.rotateLeft(var1 * -1203357687, 15) ^ 1797674624;
        int var2 = var1 ^ 1119925562;
        if ((var2 ^ var1) != 1119925562) {
            int var10000 = (1322462113 ^ var1) - -286734160;
        }

        return !this.id_10188.id_0328();
    }
}
