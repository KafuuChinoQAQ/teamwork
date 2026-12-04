package com.cmic.sso.sdk.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ConnectivityManager f2745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ac f2746b;
    private Network c;
    private ConnectivityManager.NetworkCallback d;
    private boolean e;

    public interface a {
        void a(Network network);
    }

    private ac(Context context) {
        f2745a = (ConnectivityManager) context.getSystemService("connectivity");
    }

    static int a(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (UnknownHostException unused) {
            return -1;
        }
    }

    public static ac a(Context context) {
        if (f2746b == null) {
            synchronized (ac.class) {
                if (f2746b == null) {
                    f2746b = new ac(context);
                }
            }
        }
        return f2746b;
    }

    static String b(String str) {
        int iIndexOf = str.indexOf("://");
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 >= 0) {
            str = str.substring(0, iIndexOf3);
        }
        int iIndexOf4 = str.indexOf(63);
        return iIndexOf4 >= 0 ? str.substring(0, iIndexOf4) : str;
    }

    public void a() {
        try {
            if (Build.VERSION.SDK_INT >= 21 && f2745a != null && this.d != null) {
                f2745a.unregisterNetworkCallback(this.d);
                this.d = null;
                this.c = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void a(final a aVar) {
        NetworkInfo networkInfo;
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        Network network = this.c;
        if (network != null && !this.e && (networkInfo = f2745a.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
            aVar.a(this.c);
            g.a("HttpUtils", "reuse network: " + this.c.toString());
            return;
        }
        ConnectivityManager.NetworkCallback networkCallback = this.d;
        if (networkCallback != null) {
            try {
                f2745a.unregisterNetworkCallback(networkCallback);
            } catch (Exception e) {
                e.printStackTrace();
                this.d = null;
            }
            g.a("HttpUtils", "clear: ");
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        this.d = new ConnectivityManager.NetworkCallback() { // from class: com.cmic.sso.sdk.utils.ac.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network2) {
                ac.this.c = network2;
                aVar.a(network2);
                ac.this.e = false;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network2) {
                ac.this.e = true;
            }
        };
        f2745a.requestNetwork(networkRequestBuild, this.d);
    }
}
