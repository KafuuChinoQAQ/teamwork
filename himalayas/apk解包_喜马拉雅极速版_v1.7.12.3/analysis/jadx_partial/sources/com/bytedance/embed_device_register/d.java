package com.bytedance.embed_device_register;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class d {
    static boolean a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    static long c(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return j;
        }
    }

    static int a(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return i;
        }
    }

    static void a(Runnable runnable) {
        a((String) null, runnable);
    }

    static void a(@Nullable String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "TrackerDr";
        }
        new Thread(new a(runnable, str), str).start();
    }

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f1183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1184b;
        private final String c = Log.getStackTraceString(new RuntimeException("origin stacktrace"));

        a(Runnable runnable, String str) {
            this.f1183a = runnable;
            this.f1184b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1183a.run();
            } catch (Exception e) {
                e.printStackTrace();
                c.a("TrackerDr", "Thread:" + this.f1184b + " exception\n" + this.c, e);
            }
        }
    }

    static <K, V> void a(Map<K, V> map, K k, V v) {
        if (k == null || v == null) {
            return;
        }
        map.put(k, v);
    }
}
