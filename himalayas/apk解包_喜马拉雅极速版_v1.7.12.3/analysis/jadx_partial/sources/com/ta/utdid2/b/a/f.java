package com.ta.utdid2.b.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f3351a;
    private static final int[] d = {4, 7, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m7a(Context context) {
        ConnectivityManager connectivityManagerA = a(context);
        if (connectivityManagerA != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManagerA.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    return activeNetworkInfo.isConnected();
                }
                return false;
            } catch (Exception e) {
                Log.e("NetworkUtils", e.toString());
                return false;
            }
        }
        Log.e("NetworkUtils", "connManager is null!");
        return false;
    }

    public static boolean b(Context context) {
        ConnectivityManager connectivityManagerA = a(context);
        if (connectivityManagerA != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManagerA.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    int subtype = activeNetworkInfo.getSubtype();
                    if (d.e) {
                        Log.d("NetworkUtils", "subType:" + subtype + ": name:" + activeNetworkInfo.getSubtypeName());
                    }
                    for (int i : d) {
                        if (i == subtype) {
                            return true;
                        }
                    }
                } else {
                    Log.e("NetworkUtils", "networkInfo is null!");
                }
            } catch (Exception e) {
                Log.e("NetworkUtils", e.toString());
            }
        } else {
            Log.e("NetworkUtils", "connManager is null!");
        }
        return false;
    }

    public static ConnectivityManager a(Context context) {
        if (context == null) {
            Log.e("NetworkUtils", "context is null!");
            return null;
        }
        if (f3351a == null) {
            f3351a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        return f3351a;
    }
}
