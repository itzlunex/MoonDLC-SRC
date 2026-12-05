package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import us.movy.moondlc.Moondlc;

public class Cls_082 {
    private Cls_431 id_1614;
    private final List<Cls_431> id_1615 = new ArrayList<>();
    private final Cls_431 id_1616 = new Cls_431("MoonDLC", new Color(190, 141, 255).getRGB(), new Color(168, 108, 255).getRGB());
    private final Cls_431 id_1617 = new Cls_431("Dark", new Color(40, 40, 40).getRGB(), new Color(20, 20, 20).getRGB());
    private final Cls_431 id_1618 = new Cls_431("Light", new Color(240, 240, 240).getRGB(), new Color(200, 200, 200).getRGB());
    private static final int p605ys9uds = -2099194706;
    private static final int zidcqi6jj3l = -266623923;

    public Cls_082() {
        this.id_1615.add(this.id_1616);
        this.id_1615.add(this.id_1617);
        this.id_1615.add(this.id_1618);
        this.id_1614 = this.id_1616;

        try {
            if (Cls_411.id_1619().id_1620().isEmpty()) {
                Cls_411.id_1619().id_1621();
            }

            this.id_1622();
        } catch (RuntimeException var2) {
            Moondlc.id_0872.error("Failed to initialize ClickGUI themes", var2);
        }
    }



    public List<Cls_431> id_1623() {
        for (Cls_431 var2 : this.id_1615) {
            var2.id_1624().id_1625(var2 == this.id_1614);
        }

        return new ArrayList(this.id_1615);
    }

    public void id_1622() {
        ArrayList var1 = new ArrayList();
        var1.add(this.id_1616);
        var1.add(this.id_1617);
        var1.add(this.id_1618);

        try {
            for (Cls_439 var3 : Cls_411.id_1619().id_1620()) {
                if (var3 != null && var3.id_1626() != null) {
                    String var4 = var3.id_1626().getName();
                    if (!var4.equalsIgnoreCase("MoonDLC")
                        && !var4.equalsIgnoreCase("Dark")
                        && !var4.equalsIgnoreCase("Light")
                        && !var4.equalsIgnoreCase("Moondlc")) {
                        int var5 = var3.id_1626().id_1627().getRGB();
                        int var6 = var3.id_1626().id_1628().getRGB();
                        Cls_431 var7 = id_1629(this.id_1615, var4);
                        if (var7 == null) {
                            var7 = new Cls_431(var4, var5, var6);
                        } else if (var7.id_1630() != var5 || var7.id_1631() != var6) {
                            var7.id_1632(var7.id_1630(), var7.id_1631());
                            var7.id_1633(var5);
                            var7.id_1634(var6);
                        }

                        if (id_1629(var1, var4) == null) {
                            var1.add(var7);
                        }
                    }
                }
            }
        } catch (RuntimeException var8) {
            Moondlc.id_0872.error("Failed to refresh ClickGUI themes", var8);
        }

        String var9 = this.id_1614 == null ? null : this.id_1614.getName();
        this.id_1615.clear();
        this.id_1615.addAll(var1);
        Cls_431 var10 = id_1629(this.id_1615, var9);
        this.id_1614 = var10 == null ? this.id_1616 : var10;
    }

    private static CallSite ncgbsusmuj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ p605ys9uds ^ var1.hashCode() ^ var5 + zidcqi6jj3l + var8 * 334035405) + p605ys9uds) ^ zidcqi6jj3l
                );
            }

            String[] var9 = baa5z0ich(new String(var7));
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

    private static String[] baa5z0ich(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_431 id_1629(List<Cls_431> var0, String var1) {
        if (var1 == null) {
            return null;
        }

        for (Cls_431 var3 : var0) {
            if (var3 != null && var3.getName().equalsIgnoreCase(var1)) {
                return var3;
            }
        }

        return null;
    }

    private static Cls_736 id_1635(Cls_431 var0) {
        Cls_736 var1 = new Cls_736(var0.getName());

        for (Cls_774 var3 : (List<Cls_774>)var1.id_1636()) {
            if (var3.getName().equalsIgnoreCase("Primary")) {
                var3.id_1637(new Color(var0.id_1630(), true));
            } else if (var3.getName().equalsIgnoreCase("Secondary")) {
                var3.id_1637(new Color(var0.id_1631(), true));
            }
        }

        return var1;
    }

    public Cls_431 Cls_138() {
        try {
            Cls_736 var1 = Cls_411.id_1619().id_1638();
            if (var1 != null && (this.id_1614 == null || !this.id_1614.getName().equalsIgnoreCase(var1.getName()))) {
                Cls_431 var2 = id_1629(this.id_1615, var1.getName());
                if (var2 != null) {
                    this.id_1614 = var2;
                } else {
                    int var3 = var1.id_1627().getRGB();
                    int var4 = var1.id_1628().getRGB();
                    var2 = new Cls_431(var1.getName(), var3, var4);
                    this.id_1615.add(var2);
                    this.id_1614 = var2;
                }
            }
        } catch (RuntimeException var5) {
            Moondlc.id_0872.error("Failed to synchronize the selected ClickGUI theme", var5);
        }

        if (this.id_1614 == null) {
            this.id_1614 = this.id_1616;
        }

        this.id_1614.id_1639().id_1640(1.0F);
        return this.id_1614;
    }

    public void id_1641(Cls_431 var1) {
        if (var1 != null) {
            Cls_431 var2 = this.Cls_138();
            var1.id_1632(var2.id_1630(), var2.id_1631());
            this.id_1614 = var1;

            try {
                Cls_736 var3 = null;

                for (Cls_439 var5 : Cls_411.id_1619().id_1620()) {
                    if (var5 != null && var5.id_1626() != null && var5.id_1626().getName().equalsIgnoreCase(var1.getName())) {
                        var3 = var5.id_1626();
                        break;
                    }
                }

                if (var3 == null) {
                    var3 = id_1635(var1);
                    Cls_411.id_1619().id_1620().add(new Cls_439(var3));
                    Cls_464.id_1642().id_1643(var3);
                }

                Cls_411.id_1619().id_1644(var3);
                Cls_411.id_1619().id_1645(true);
            } catch (RuntimeException var6) {
                Moondlc.id_0872.error("Failed to persist selected theme '{}'", var1.getName(), var6);
            }
        }
    }

    public Cls_259 id_1646(int var1) {
        Cls_431 var2 = this.Cls_138();
        return var2 == null ? new Cls_259(255, 255, 255, 255) : Cls_424.id_1647(3, var1, var2.Cls_140(), var2.id_1648());
    }

    public Cls_431 SlotLockerModule() {
        return this.id_1616;
    }
}
