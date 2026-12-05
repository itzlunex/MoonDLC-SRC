package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import net.minecraft.class_3675;

public enum Cls_322 {
    id_1625("SPACE", 32),
    id_5780("APOSTROPHE", 39),
    Cls_611("COMMA", 44),
    Cls_463("MINUS", 45),
    id_5781("PERIOD", 46),
    id_5782("SLASH", 47),
    id_5009("0", 48),
    id_5783("1", 49),
    id_4049("2", 50),
    id_5784("3", 51),
    Cls_451("4", 52),
    id_5785("5", 53),
    WorldParticlesModule("6", 54),
    id_5786("7", 55),
    id_5283("8", 56),
    id_5787("9", 57),
    id_5788("SEMICOLON", 59),
    id_3812("EQUAL", 61),
    Cls_835("A", 65),
    id_4057("B", 66),
    id_5789("C", 67),
    id_5790("D", 68),
    id_5791("E", 69),
    id_2601("F", 70),
    id_5792("G", 71),
    id_5774("H", 72),
    ItemPhysicModule("I", 73),
    id_2171("J", 74),
    id_5793("K", 75),
    Cls_015("L", 76),
    id_0689("M", 77),
    id_5794("N", 78),
    id_5795("O", 79),
    id_5796("P", 80),
    id_5797("Q", 81),
    id_1041("R", 82),
    id_5798("S", 83),
    Cls_189("T", 84),
    id_0712("U", 85),
    id_5221("V", 86),
    id_5799("W", 87),
    id_5800("X", 88),
    id_5801("Y", 89),
    id_5802("Z", 90),
    id_1040("LEFT_BRACKET", 91),
    id_1314("BACKSLASH", 92),
    id_5803("RIGHT_BRACKET", 93),
    id_5804("GRAVE_ACCENT", 96),
    id_4465("ESCAPE", 256),
    id_4144("ENTER", 257),
    id_5805("TAB", 258),
    id_5806("BACKSPACE", 259),
    id_5807("INSERT", 260),
    id_5808("DELETE", 261),
    id_5809("RIGHT", 262),
    id_0339("LEFT", 263),
    Cls_364("DOWN", 264),
    id_5119("UP", 265),
    id_5810("CAPS_LOCK", 280),
    id_5811("SCROLL_LOCK", 281),
    id_4637("NUM_LOCK", 282),
    id_5812("PRINT_SCREEN", 283),
    Cls_335("PAUSE", 284),
    id_5813("INSERT", 268),
    id_5814("END", 269),
    id_5815("PAGE_UP", 266),
    Cls_371("PAGE_DOWN", 267),
    id_5816("F1", 290),
    id_5817("F2", 291),
    id_5818("F3", 292),
    id_3112("F4", 293),
    id_4656("F5", 294),
    id_5819("F6", 295),
    id_5820("F7", 296),
    id_5821("F8", 297),
    id_5822("F9", 298),
    id_1405("F10", 299),
    id_2010("F11", 300),
    id_4658("F12", 301),
    id_3582("NUMPAD_0", 320),
    Cls_100("NUMPAD_1", 321),
    id_5823("NUMPAD_2", 322),
    id_5824("NUMPAD_3", 323),
    Cls_414("NUMPAD_4", 324),
    id_5825("NUMPAD_5", 325),
    id_5826("NUMPAD_6", 326),
    id_1931("NUMPAD_7", 327),
    id_5827("NUMPAD_8", 328),
    Cls_134("NUMPAD_9", 329),
    id_5828("NUMPAD_DECIMAL", 330),
    id_5829("NUMPAD_DIVIDE", 331),
    Cls_677("NUMPAD_MULTIPLY", 332),
    Cls_735("NUMPAD_SUBTRACT", 333),
    id_5830("NUMPAD_ADD", 334),
    id_5831("NUMPAD_ENTER", 335),
    id_5832("NUMPAD_EQUAL", 336),
    id_5833("LEFT_SUPER", 343),
    id_5834("RIGHT_SUPER", 347),
    id_5835("MENU", 348),
    id_5836("WORLD_1", 161),
    id_5837("WORLD_2", 162),
    id_5838("LEFT_SHIFT", 340),
    id_5839("LEFT_CONTROL", 341),
    id_5840("LEFT_ALT", 342),
    id_5841("RIGHT_SHIFT", 344),
    id_5842("RIGHT_CONTROL", 345),
    id_5843("RIGHT_ALT", 346),
    id_4861("MOUSE1", 0),
    id_5844("MOUSE2", 1),
    id_1788("MOUSE3", 2),
    id_5845("MOUSE4", 3),
    id_5846("MOUSE5", 4),
    id_5847("", -1);

    public final String id_5848;
    public final int id_5849;
    private static final Map<Integer, Cls_322> id_5850 = new HashMap<>();
    public static final Map<String, Cls_322> id_5851 = new HashMap<>();
    private static final Cls_322[] id_2649 = $values$();
    private static final int wl04opal95l7 = 1563489850;
    private static final int cbtdj76ns1fv9 = 1618069885;

    Cls_322(String var3, int var4) {
        this.id_5848 = var3;
        this.id_5849 = var4;
    }

    static {
        for (Cls_322 var3 : values()) {
            id_5850.put(var3.id_5849, var3);
            id_5851.put(var3.id_5848.toLowerCase(), var3);
        }
    }

    @Override
    public String toString() {
        return this.id_5848;
    }

    private static Cls_322[] $values() {
        return new Cls_322[]{
            id_1625,
            id_5780,
            Cls_611,
            Cls_463,
            id_5781,
            id_5782,
            id_5009,
            id_5783,
            id_4049,
            id_5784,
            Cls_451,
            id_5785,
            WorldParticlesModule,
            id_5786,
            id_5283,
            id_5787,
            id_5788,
            id_3812,
            Cls_835,
            id_4057,
            id_5789,
            id_5790,
            id_5791,
            id_2601,
            id_5792,
            id_5774,
            ItemPhysicModule,
            id_2171,
            id_5793,
            Cls_015,
            id_0689,
            id_5794,
            id_5795,
            id_5796,
            id_5797,
            id_1041,
            id_5798,
            Cls_189,
            id_0712,
            id_5221,
            id_5799,
            id_5800,
            id_5801,
            id_5802,
            id_1040,
            id_1314,
            id_5803,
            id_5804,
            id_4465,
            id_4144,
            id_5805,
            id_5806,
            id_5807,
            id_5808,
            id_5809,
            id_0339,
            Cls_364,
            id_5119,
            id_5810,
            id_5811,
            id_4637,
            id_5812,
            Cls_335,
            id_5813,
            id_5814,
            id_5815,
            Cls_371,
            id_5816,
            id_5817,
            id_5818,
            id_3112,
            id_4656,
            id_5819,
            id_5820,
            id_5821,
            id_5822,
            id_1405,
            id_2010,
            id_4658,
            id_3582,
            Cls_100,
            id_5823,
            id_5824,
            Cls_414,
            id_5825,
            id_5826,
            id_1931,
            id_5827,
            Cls_134,
            id_5828,
            id_5829,
            Cls_677,
            Cls_735,
            id_5830,
            id_5831,
            id_5832,
            id_5833,
            id_5834,
            id_5835,
            id_5836,
            id_5837,
            id_5838,
            id_5839,
            id_5840,
            id_5841,
            id_5842,
            id_5843,
            id_4861,
            id_5844,
            id_1788,
            id_5845,
            id_5846,
            id_5847
        };
    }

    public static int getKeyCode(String var0) {
        return id_5851.getOrDefault(var0.toLowerCase(), id_5847).id_5849;
    }

    public static boolean isKeyDown(int var0) {
        return class_3675.method_15987(class_310.method_1551().method_22683().method_4490(), var0);
    }

    public static String getKeyName(int var0) {
        return id_5850.getOrDefault(var0, id_5847).id_5848;
    }

    private static Cls_322[] $values$() {
        return new Cls_322[]{
            id_1625,
            id_5780,
            Cls_611,
            Cls_463,
            id_5781,
            id_5782,
            id_5009,
            id_5783,
            id_4049,
            id_5784,
            Cls_451,
            id_5785,
            WorldParticlesModule,
            id_5786,
            id_5283,
            id_5787,
            id_5788,
            id_3812,
            Cls_835,
            id_4057,
            id_5789,
            id_5790,
            id_5791,
            id_2601,
            id_5792,
            id_5774,
            ItemPhysicModule,
            id_2171,
            id_5793,
            Cls_015,
            id_0689,
            id_5794,
            id_5795,
            id_5796,
            id_5797,
            id_1041,
            id_5798,
            Cls_189,
            id_0712,
            id_5221,
            id_5799,
            id_5800,
            id_5801,
            id_5802,
            id_1040,
            id_1314,
            id_5803,
            id_5804,
            id_4465,
            id_4144,
            id_5805,
            id_5806,
            id_5807,
            id_5808,
            id_5809,
            id_0339,
            Cls_364,
            id_5119,
            id_5810,
            id_5811,
            id_4637,
            id_5812,
            Cls_335,
            id_5813,
            id_5814,
            id_5815,
            Cls_371,
            id_5816,
            id_5817,
            id_5818,
            id_3112,
            id_4656,
            id_5819,
            id_5820,
            id_5821,
            id_5822,
            id_1405,
            id_2010,
            id_4658,
            id_3582,
            Cls_100,
            id_5823,
            id_5824,
            Cls_414,
            id_5825,
            id_5826,
            id_1931,
            id_5827,
            Cls_134,
            id_5828,
            id_5829,
            Cls_677,
            Cls_735,
            id_5830,
            id_5831,
            id_5832,
            id_5833,
            id_5834,
            id_5835,
            id_5836,
            id_5837,
            id_5838,
            id_5839,
            id_5840,
            id_5841,
            id_5842,
            id_5843,
            id_4861,
            id_5844,
            id_1788,
            id_5845,
            id_5846,
            id_5847
        };
    }

    private static String[] aunuu6v82uw0(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static CallSite z2odkpxi4tf7v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ wl04opal95l7 ^ var1.hashCode() ^ var5 + cbtdj76ns1fv9 ^ var8 * -16223363 ^ wl04opal95l7, 15)
                        ^ cbtdj76ns1fv9
                );
            }

            String[] var9 = aunuu6v82uw0(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
