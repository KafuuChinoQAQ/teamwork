package com.bytedance.sdk.openadsdk.h;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class j extends ProxySelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<Proxy> f2191a = Collections.singletonList(Proxy.NO_PROXY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ProxySelector f2192b = ProxySelector.getDefault();
    private final String c;
    private final int d;

    private j(String str, int i) {
        this.c = str;
        this.d = i;
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        if (uri != null) {
            return (this.c.equalsIgnoreCase(uri.getHost()) && this.d == uri.getPort()) ? f2191a : this.f2192b.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f2192b.connectFailed(uri, socketAddress, iOException);
    }

    static void a(String str, int i) {
        ProxySelector.setDefault(new j(str, i));
    }
}
