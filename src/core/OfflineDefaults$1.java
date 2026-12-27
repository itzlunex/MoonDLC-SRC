package us.movy.moondlc;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

class OfflineDefaults$1 extends ProxySelector {
    private final ProxySelector val$previous;

    OfflineDefaults$1(ProxySelector val$previous) {
        this.val$previous = val$previous;
    }

    @Override
    public List<Proxy> select(URI uri) {
        OfflineDefaults.check(uri);
        return this.val$previous == null ? List.of(Proxy.NO_PROXY) : this.val$previous.select(uri);
    }

    @Override
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException exception) {
        if (this.val$previous != null) {
            this.val$previous.connectFailed(uri, socketAddress, exception);
        }
    }
}
