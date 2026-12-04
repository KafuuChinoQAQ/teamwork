package com.ss.android.socialbase.downloader.e;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f3286a = 4;

    public static void a(int i) {
        f3286a = i;
    }

    public static boolean a() {
        return f3286a <= 3;
    }

    public static void a(String str, String str2) {
        if (str2 != null && f3286a <= 2) {
            Log.v(str, str2);
        }
    }

    public static void a(String str) {
        b("DownloaderLogger", str);
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "DownloaderLogger";
        }
        return "Downloader-" + str;
    }

    public static void b(String str, String str2) {
        if (str2 != null && f3286a <= 3) {
            Log.d(b(str), str2);
        }
    }
}
