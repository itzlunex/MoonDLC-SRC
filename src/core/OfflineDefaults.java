package us.movy.moondlc;

import java.net.HttpURLConnection;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.http.HttpRequest;
import java.util.Locale;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class OfflineDefaults implements PreLaunchEntrypoint {
    public static URL check(URL var0) {
        if (var0 != null) {
            String var1 = var0.getHost().toLowerCase(Locale.ROOT);
            String var2 = var0.getPath().toLowerCase(Locale.ROOT);
            denyIfMoonDlc(var1, var2);
        }

        return var0;
    }

    public static URLConnection check(URLConnection var0) {
        if (var0 != null) {
            check(var0.getURL());
        }

        return var0;
    }

    public static HttpURLConnection check(HttpURLConnection var0) {
        if (var0 != null) {
            check(var0.getURL());
        }

        return var0;
    }

    public static HttpRequest check(HttpRequest var0) {
        if (var0 != null) {
            check(var0.uri());
        }

        return var0;
    }

    public static URI check(URI var0) {
        if (var0 != null && isMoonDlc(var0)) {
            throw new SecurityException("MoonDLC network destination blocked: " + var0);
        } else {
            return var0;
        }
    }

    private static void setDefault(String var0, String var1) {
        if (System.getProperty(var0) == null) {
            System.setProperty(var0, var1);
        }
    }

    public void onPreLaunch() {
        setDefault("moondlc.launcher.present", "1");
        setDefault("moondlc.launcher.pid", "0000");
        setDefault("moondlc.auth.username", "CrackedByLunex");
        setDefault("moondlc.auth.hwid", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        setDefault("moondlc.auth.ticket", "test-ticket-1");
        setDefault("moondlc.auth.uid", "1");
        setDefault("moondlc.auth.plan", "default");
        setDefault("moondlc.auth.expiry", "2000000000");
        installProxyGuard();
        System.out
            .println(
                "[MoonDLC] Embedded properties active: launcher.present="
                    + System.getProperty("moondlc.launcher.present")
                    + ", auth.username="
                    + System.getProperty("moondlc.auth.username")
                    + ", auth.uid="
                    + System.getProperty("moondlc.auth.uid")
            );
    }

    private static boolean isMoonDlc(URI var0) {
        String var1 = var0.getHost();
        if (var1 == null) {
            return false;
        }

        String var2 = var0.getPath();
        return blocked(var1.toLowerCase(Locale.ROOT), var2 == null ? "" : var2.toLowerCase(Locale.ROOT));
    }

    private static boolean blocked(String var0, String var1) {
        if (var0.contains("moondlc") || var0.contains("moon-dlc")) {
            return true;
        } else {
            return !var0.equals("movy.us") && !var0.endsWith(".movy.us")
                ? var1.contains("/moondlc/") || var1.endsWith("/moondlc") || var1.contains("/moon-dlc/") || var1.endsWith("/moon-dlc")
                : true;
        }
    }

    private static void denyIfMoonDlc(String var0, String var1) {
        if (blocked(var0, var1)) {
            throw new SecurityException("MoonDLC network destination blocked: " + var0 + var1);
        }
    }

    private static void installProxyGuard() {
        ProxySelector var0 = ProxySelector.getDefault();
        ProxySelector.setDefault(new OfflineDefaults$1(var0));
    }
}
