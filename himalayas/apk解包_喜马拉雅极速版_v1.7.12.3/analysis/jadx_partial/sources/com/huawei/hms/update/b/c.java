package com.huawei.hms.update.b;

import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
final class c {
    public static void a(HttpsURLConnection httpsURLConnection) {
        SocketFactory socketFactoryA = e.a();
        if (socketFactoryA instanceof SSLSocketFactory) {
            httpsURLConnection.setSSLSocketFactory((SSLSocketFactory) socketFactoryA);
        }
    }
}
