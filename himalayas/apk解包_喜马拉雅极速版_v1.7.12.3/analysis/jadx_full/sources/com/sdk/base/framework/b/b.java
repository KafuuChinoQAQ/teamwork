package com.sdk.base.framework.b;

import android.net.ConnectivityManager;
import android.net.Network;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
final class b extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ URL f2980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private /* synthetic */ a f2981b;

    b(a aVar, URL url) {
        this.f2981b = aVar;
        this.f2980a = url;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        try {
            this.f2981b.c = (HttpURLConnection) network.openConnection(this.f2980a);
        } catch (IOException unused) {
        }
    }
}
