package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.component.splash.b;
import com.bytedance.sdk.openadsdk.component.splash.c;

/* JADX INFO: loaded from: classes.dex */
public class TTC2Proxy {
    public static void load(Context context, AdSlot adSlot, TTAdNative.SplashAdListener splashAdListener, int i) {
        b.a(context).a(adSlot, splashAdListener, i);
    }

    public static void a(Context context) {
        c.b(context);
    }
}
