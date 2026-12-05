package us.movy.moondlc;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

class OfflineDefaults$1 extends ProxySelector {
    private final ProxySelector val$previous;

    OfflineDefaults$1(ProxySelector var1) {
        this.val$previous = var1;
    }

    @Override
    public List<Proxy> select(URI var1) {
        OfflineDefaults.check(var1);
        return this.val$previous == null ? List.of(Proxy.NO_PROXY) : this.val$previous.select(var1);
    }

    @Override
    public void connectFailed(URI var1, SocketAddress var2, IOException var3) {
        if (this.val$previous != null) {
            this.val$previous.connectFailed(var1, var2, var3);
        }
    }
}
