package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.k;
import com.bytedance.sdk.openadsdk.core.u;
import com.bytedance.sdk.openadsdk.multipro.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class TTAdManagerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TTAdManager f1330a = new u();

    private TTAdManagerFactory() {
    }

    public static TTAdManager getInstance(Context context) {
        return getInstance(context, false);
    }

    public static TTAdManager getInstance(Context context, boolean z) {
        if (z) {
            b.a();
        }
        k.a(context);
        return f1330a;
    }

    static TTAdManager a() {
        return f1330a;
    }
}
