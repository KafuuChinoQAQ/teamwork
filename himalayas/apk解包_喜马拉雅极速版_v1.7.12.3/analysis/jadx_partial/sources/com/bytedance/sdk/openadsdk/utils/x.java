package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.IOaidObserver;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f2350a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Executor f2351b = Executors.newSingleThreadExecutor();

    static {
        try {
            if (TextUtils.isEmpty(f2350a)) {
                f2350a = com.bytedance.sdk.openadsdk.core.d.a(com.bytedance.sdk.openadsdk.core.n.a()).b("oaid", "");
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        try {
            AppLog.setOaidObserver(new IOaidObserver() { // from class: com.bytedance.sdk.openadsdk.utils.x.1
                @Override // com.bytedance.embedapplog.IOaidObserver
                public void onOaidLoaded(IOaidObserver.Oaid oaid) {
                    try {
                        if (TextUtils.isEmpty(oaid.id)) {
                            return;
                        }
                        String unused = x.f2350a = oaid.id;
                        x.c();
                    } catch (Throwable unused2) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static String a() {
        return f2350a == null ? "" : f2350a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        if (TextUtils.isEmpty(f2350a)) {
            return;
        }
        f2351b.execute(new a(f2350a));
    }

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2352a;

        a(String str) {
            this.f2352a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.f2352a)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.d.a(com.bytedance.sdk.openadsdk.core.n.a()).a("oaid", this.f2352a);
            t.b("OAIDHelper", "oaid=" + this.f2352a);
        }
    }
}
