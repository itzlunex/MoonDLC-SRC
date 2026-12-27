package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import net.fabricmc.api.ClientModInitializer;

public class MoondlcEntrypoint implements ClientModInitializer {
    private static final int id_5572 = 2077729502;
    private static final int id_5573 = -587405970;
    private static volatile int jv$vxlzk9wqhx;

    private static Object jv$gba0tc4jugdux4(String text, Object[] objects, int var2) throws Throwable {
        String text2 = jv$p8l3dsxb36j(text, var2);
        if ((jv$vekhzho5(objects, var2) ^ text2.length()) == -1059623583) {
            jv$w4081opk71nz(text2, objects, var2);
        }

        String[] parts = text2.split("\u001d", -1);
        int var9 = Integer.parseInt(parts[0]);
        Class type = Class.forName(parts[1].replace('/', '.'));
        MethodType methodType = MethodType.fromMethodDescriptorString(parts[3], type.getClassLoader());
        Lookup lookup = MethodHandles.lookup();
        MethodHandle virtual;
        if (var9 == 0) {
            virtual = lookup.findStatic(type, parts[2], methodType);
        } else {
            virtual = lookup.findVirtual(type, parts[2], methodType);
        }

        return virtual.invokeWithArguments(objects);
    }

    private static int jv$vekhzho5(Object[] objects, int var1) {
        int var2 = var1 ^ 481700003;

        for (int i = 0; i < objects.length; i++) {
            Object object = objects[i];
            if (object != null) {
                var2 = Integer.rotateLeft(var2 ^ System.identityHashCode(object), 5) + i * 1315423911;
            }
        }

        return var2;
    }

    private static String jv$p8l3dsxb36j(String text, int var1) {
        char[] charArray = text.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char)(charArray[i] ^ (var1 * 131 ^ i * 17 ^ -894075847) & 65535);
        }

        return new String(charArray);
    }

    private static Object jv$w4081opk71nz(String text, Object[] objects, int var2) {
        jv$vxlzk9wqhx = jv$vekhzho5(objects, var2) ^ text.length();
        return (jv$vxlzk9wqhx & 3) == 4 ? text.substring(0, 0) : null;
    }

    public void onInitializeClient() {
        System.out
            .println(
                oddhfh89a(
                        bywjq79(
                            "볇큌꼱慏㷁蜕暢ᣳ\uf644렅퍏㕝愙莭諟\uecaaᨊ\udc51뭛䴕⾿黼肰id_5575\ue859Ꝡ\ud8da㖕叵狗",
                            -1719566155,
                            vnbkk0x8(-573074675) ^ 1224558972,
                            2060246022
                        ),
                        "tializing client sound even"
                    )
                    .concat("ts before registry is frozen...")
            );
        en6oh5tzk();
        us.movy.moondlc.MoondlcClientHooks.init();
    }

    private static int vnbkk0x8(int var0) {
        Object[] objects = new Object[]{var0};
        jv$vekhzho5(objects, 571891032);
        try {
            return (Integer)jv$gba0tc4jugdux4("⍸⍄⌀⌚⍺⍼⌁⍓⎡⎿⎅⏜⏍⏻⏒⏒∿∌∈∖≮≈≈⊪⊢⊒⊗⊞⊼⋬⊟ℎⅵ⅋℻ℨℙ℈⇸↺⇕", objects, 1050703355);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    private static String bywjq79(String text, int var1, int var2, int var3) {
        char[] charArray = text.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char)(charArray[i] ^ (Integer.reverse((var1 ^ var3 ^ -197700118) + var2 ^ i * -1111720877) ^ id_5572) + id_5573);
        }

        return new String(charArray);
    }

    private static void en6oh5tzk() {
        Object[] objects = new Object[0];
        jv$vekhzho5(objects, -562671316);
        try {
            jv$gba0tc4jugdux4("䠤䠘䡃䡔䡿䠬䡂䠕䣥䢢䣓䣀䢷䢧䢞䢇䥧䤚䥋䥧䤶䤈䤅䧦䧭䧏䧊䧰俦促䧷䰵䰚䱢䩋䩯䩙䨷䪏䪵䫝䪟䫦䪪䫈䪍䬣", objects, -1027573361);
        } catch (Throwable ignored) {
        }
    }

    private static String oddhfh89a(String text, String text2) {
        Object[] objects = new Object[]{text, text2};
        jv$vekhzho5(objects, 1589157736);
        try {
            return (String)jv$gba0tc4jugdux4("烩烔炐炊烪烬炑烃瀱瀯瀕灌灇灱灄灎熦熞燷燸燣燓燍焾焴煬煊煟煮煔煐状狗犅狻狥狛犂爍爻爂爈牼牤爏爌玚玭玉珯珫玔珀猼猠猘獏獂獶獁獍璻璡瓌璅璱瓙璜瑭瑵琟瑖瑴", objects, 1108260811);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
