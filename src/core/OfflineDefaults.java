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
    public static URL check(URL url) {
        if (url != null) {
            String host = url.getHost().toLowerCase(Locale.ROOT);
            String path = url.getPath().toLowerCase(Locale.ROOT);
            denyIfMoonDlc(host, path);
        }

        return url;
    }

    public static URLConnection check(URLConnection urlConnection) {
        if (urlConnection != null) {
            check(urlConnection.getURL());
        }

        return urlConnection;
    }

    public static HttpURLConnection check(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            check(httpURLConnection.getURL());
        }

        return httpURLConnection;
    }

    public static HttpRequest check(HttpRequest httpRequest) {
        if (httpRequest != null) {
            check(httpRequest.uri());
        }

        return httpRequest;
    }

    public static URI check(URI uri) {
        if (uri != null && isMoonDlc(uri)) {
            throw new SecurityException("MoonDLC network destination blocked: " + uri);
        } else {
            return uri;
        }
    }

    private static void setDefault(String text, String text2) {
        if (System.getProperty(text) == null) {
            System.setProperty(text, text2);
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

    private static boolean isMoonDlc(URI uri) {
        String host = uri.getHost();
        if (host == null) {
            return false;
        }

        String path = uri.getPath();
        return blocked(host.toLowerCase(Locale.ROOT), path == null ? "" : path.toLowerCase(Locale.ROOT));
    }

    private static boolean blocked(String host, String path) {
        if (host.contains("moondlc") || host.contains("moon-dlc")) {
            return true;
        } else {
            return !host.equals("movy.us") && !host.endsWith(".movy.us")
                ? path.contains("/moondlc/") || path.endsWith("/moondlc") || path.contains("/moon-dlc/") || path.endsWith("/moon-dlc")
                : true;
        }
    }

    private static void denyIfMoonDlc(String host, String path) {
        if (blocked(host, path)) {
            throw new SecurityException("MoonDLC network destination blocked: " + host + path);
        }
    }

    private static void installProxyGuard() {
        ProxySelector val$previous = ProxySelector.getDefault();
        ProxySelector.setDefault(new OfflineDefaults$1(val$previous));
    }
}
