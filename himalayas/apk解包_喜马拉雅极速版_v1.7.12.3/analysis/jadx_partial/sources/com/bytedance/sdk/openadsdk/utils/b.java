package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class b {

    public interface a {
        void a();

        void a(Throwable th);
    }

    public static void a(Context context, Intent intent, a aVar) {
        if (context == null || intent == null) {
            return;
        }
        try {
            context.startActivity(intent);
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            if (aVar != null) {
                aVar.a(th);
            }
        }
    }
}
