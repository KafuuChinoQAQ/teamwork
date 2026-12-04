package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile e f1647a;

    @Override // com.bytedance.sdk.openadsdk.core.f
    public /* bridge */ /* synthetic */ f.c a() {
        return super.a();
    }

    public static e a(Context context) {
        if (f1647a == null) {
            synchronized (e.class) {
                if (f1647a == null) {
                    f1647a = new e(context);
                }
            }
        }
        return f1647a;
    }

    private e(Context context) {
        super(context);
    }
}
