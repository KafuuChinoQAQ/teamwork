package com.sdk.base.framework.g.h;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.net.InetAddress;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3055a = "com.sdk.base.framework.g.h.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Boolean f3056b = Boolean.valueOf(com.sdk.base.framework.d.f.f3030b);

    public static c a(Context context, ArrayList<String> arrayList, boolean z) {
        c cVar = c.c;
        if (context == null) {
            return cVar;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (z) {
                try {
                    if (a(context, arrayList)) {
                        NetworkInfo.State state = connectivityManager.getNetworkInfo(2).getState();
                        NetworkInfo.State state2 = connectivityManager.getNetworkInfo(0).getState();
                        if (state.compareTo(NetworkInfo.State.CONNECTED) == 0 || state2.compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            return c.f3058b;
                        }
                    }
                } catch (Throwable th) {
                    com.sdk.base.framework.b.a.c.b(f3055a, th.getMessage(), f3056b);
                }
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return cVar;
            }
            String typeName = activeNetworkInfo.getTypeName();
            if ("MOBILE".equalsIgnoreCase(typeName)) {
                return c.f3058b;
            }
            return "WIFI".equalsIgnoreCase(typeName) ? c.f3057a : cVar;
        } catch (Throwable th2) {
            com.sdk.base.framework.b.a.c.b(f3055a, th2.getMessage(), f3056b);
            return cVar;
        }
    }

    private static ArrayList<Integer> a(ArrayList<String> arrayList) {
        ArrayList<Integer> arrayList2;
        if (arrayList != null) {
            try {
                if (arrayList.size() > 0) {
                    arrayList2 = new ArrayList<>();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            byte[] address = InetAddress.getByName(new URL(arrayList.get(i)).getHost()).getAddress();
                            arrayList2.add(Integer.valueOf((address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8)));
                        } catch (Throwable th) {
                            th = th;
                            com.sdk.base.framework.b.a.c.b(f3055a, th.getMessage(), f3056b);
                            return arrayList2;
                        }
                    }
                    return arrayList2;
                }
            } catch (Throwable th2) {
                th = th2;
                arrayList2 = null;
            }
        }
        return null;
    }

    public static void a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (Build.VERSION.SDK_INT < 21) {
                NetworkInfo.State state = connectivityManager.getNetworkInfo(2).getState();
                if (state.compareTo(NetworkInfo.State.CONNECTED) == 0 || state.compareTo(NetworkInfo.State.CONNECTING) == 0) {
                    connectivityManager.stopUsingNetworkFeature(0, "enableMMS");
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    private static boolean a(Context context, ArrayList<String> arrayList) {
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        if (arrayList != null && arrayList.size() > 0) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    com.sdk.base.framework.b.a.c.a(f3055a, "ConnectivityManager 为null", f3056b);
                    return false;
                }
                NetworkInfo.State state = connectivityManager.getNetworkInfo(0).getState();
                if (state.compareTo(NetworkInfo.State.CONNECTED) != 0 && state.compareTo(NetworkInfo.State.CONNECTING) != 0) {
                    connectivityManager.startUsingNetworkFeature(0, "enableMMS");
                    ArrayList<Integer> arrayListA = a(arrayList);
                    for (int i = 0; i < 5; i++) {
                        try {
                            if (connectivityManager.getNetworkInfo(2).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                                break;
                            }
                            Thread.sleep(500L);
                        } catch (Throwable th) {
                            com.sdk.base.framework.b.a.c.b(f3055a, th.getMessage(), f3056b);
                        }
                    }
                    if (arrayListA != null && arrayListA.size() > 0) {
                        boolean zRequestRouteToHost = false;
                        for (int i2 = 0; i2 < arrayListA.size(); i2++) {
                            try {
                                zRequestRouteToHost = connectivityManager.requestRouteToHost(2, arrayListA.get(i2).intValue());
                            } catch (Throwable th2) {
                                th = th2;
                                z = zRequestRouteToHost;
                                com.sdk.base.framework.b.a.c.b(f3055a, th.getMessage(), f3056b);
                            }
                        }
                        z = zRequestRouteToHost;
                    }
                    boolean z2 = com.sdk.base.framework.d.f.f;
                    if (!z) {
                        a(context);
                    }
                }
                return true;
            } catch (Throwable th3) {
                th = th3;
            }
            com.sdk.base.framework.b.a.c.b(f3055a, th.getMessage(), f3056b);
            boolean z3 = com.sdk.base.framework.d.f.f;
            if (!z) {
                a(context);
            }
        }
        return z;
    }
}
